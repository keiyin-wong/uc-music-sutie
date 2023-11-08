package com.unified.music.pricing.stepdown;

import java.sql.SQLException;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import javax.annotation.PostConstruct;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.unified.music.pricing.ResponseCode;

import de.jkeylockmanager.manager.KeyLockManager;
import de.jkeylockmanager.manager.KeyLockManagers;
import io.swagger.annotations.ApiParam;

@RestController
@RequestMapping("/stepdown")
public class UserStepdownController {
	
	private Logger logger = LoggerFactory.getLogger(this.getClass());
	
	@Value("${keylock.timeout:30000}")
    private Long keyLockTimeoutInMs;
	
	private final UserStepdownService service;
	
	private KeyLockManager lockManager;
	
	public UserStepdownController(UserStepdownService service) {
		this.service = service;
	}
	
	@PostConstruct
	public void init() {
		this.lockManager = KeyLockManagers.newLock(keyLockTimeoutInMs, TimeUnit.MILLISECONDS);
	}
	
	@GetMapping
	public UserStepdownDTO getStepdownInfo(
			@ApiParam(required = true, example = "bb9290d7-41da-443d-8767-b7d6a4b1db73")
			@RequestHeader("refId") String refId,
			UserStepdownRequest userStepdownRequest, 
			@RequestParam @ApiParam(required = false) Map<String, String> params) throws SQLException, JsonProcessingException {
		
		logger.info("refId: {}, userStepdownRequest: {}, params: {}", refId, userStepdownRequest, params);
		
		// Validate parameters
		if(refId == null || refId.isEmpty() || userStepdownRequest == null || !userStepdownRequest.hasRequiredParams()) {
			logger.info("Invalid request params");
			UserStepdownDTO userStepdownDTO = new UserStepdownDTO();
			userStepdownDTO.setResultCode(ResponseCode.REQUEST_VALIDATION_FAIL.getCode());
			userStepdownDTO.setMessage(ResponseCode.REQUEST_VALIDATION_FAIL.getMessage());
			return userStepdownDTO;
		}
		
		return lockManager.executeLocked(userStepdownRequest.getMsisdn(), () -> {
			try {
				MDC.put("referenceId", refId);
				MDC.put("msisdn", String.valueOf(userStepdownRequest.getMsisdn()));
				UserStepdownDTO userStepdownDTO = service.getStepdownInfo(refId, userStepdownRequest, params);
				logger.info("Response: {}", userStepdownDTO);
				return userStepdownDTO;
			} catch (SQLException e) {
				logger.error("getStepdownInfo: ", e);
			} finally {
				MDC.clear();
			}
			return new UserStepdownDTO();
		});
		
	}
}
