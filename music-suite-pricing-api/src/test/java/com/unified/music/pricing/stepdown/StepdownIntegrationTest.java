package com.unified.music.pricing.stepdown;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.jms.JMSException;
import javax.sql.DataSource;

import org.apache.commons.lang3.time.DateUtils;
import org.h2.tools.Server;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.Mock;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.context.ApplicationContext;
import org.springframework.http.MediaType;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.context.jdbc.SqlGroup;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.util.MultiValueMap;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.unified.music.core.dao.mapper.StepdownChargingSettingMapper;
import com.unified.music.entities.ActionCode;
import com.unified.music.pricing.ActiveMQSetupConfig;
import com.unified.music.pricing.RequestBuilder;
import com.unified.music.pricing.ResponseCode;
import com.unified.music.pricing.adapter.UpsSubqueryAdapter;
import com.unified.music.pricing.util.JmsTestUtils;
import com.unified.ups.common.jms.model.JsonResponse;

@SpringBootTest(webEnvironment = WebEnvironment.MOCK)
@AutoConfigureMockMvc
@Sql(scripts = "/sql/initialize_tables.sql")
class StepdownIntegrationTest {
	
	private Logger log = LoggerFactory.getLogger(this.getClass());
	
	@Autowired
    private MockMvc mockMvc;
	
	@Autowired
	ApplicationContext context;
	
	static ObjectMapper mapper = new ObjectMapper();
	
	private static final String refId = "123";
	
	@BeforeEach
	void init() {
		log.info("Reset db successfully");
	}
	
	@Test
	void noHeadersAndQueryParams_thenBadRequest() throws Exception {	
		String responseJson = mockMvc.perform(MockMvcRequestBuilders.get("/stepdown"))
                .andExpect(status().isBadRequest()).andReturn().getResponse().getContentAsString();
		assertThat(responseJson).isEmpty();
	}
	
	@Test
	void noQueryParams_thenBadRequest() throws Exception {	
		String responseJson = mockMvc.perform(MockMvcRequestBuilders.get("/stepdown")
        		.accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest()).andReturn().getResponse().getContentAsString();
		assertThat(responseJson).isEmpty();
	}
	
	@Test
	void noQueryParamsButWithReferenceId_thenValidationFail() throws Exception {	
		String responseJson = mockMvc.perform(MockMvcRequestBuilders.get("/stepdown").header("refId", refId)
        		.accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk()).andReturn().getResponse().getContentAsString();
		assertThat(mapper.readValue(responseJson, UserStepdownDTO.class))
			.hasFieldOrPropertyWithValue("stepdownChargingSetting", null)
			.hasFieldOrPropertyWithValue("message", ResponseCode.REQUEST_VALIDATION_FAIL.getMessage())
			.hasFieldOrPropertyWithValue("resultCode", ResponseCode.REQUEST_VALIDATION_FAIL.getCode())
			.hasFieldOrPropertyWithValue("balance", -1L)
			;
	}
	
	@Test
	void noReferenceId_thenBadRequest() throws Exception {
		RequestBuilder builder = new RequestBuilder()
					.withActionCode(ActionCode.DOWNLOAD_CONTENT_ATTEMPT)
					.withExpiryDate(DateUtils.addDays(new Date(), -10))
					.withExtendDayDuration(7)
					.withPriceId(1);
		
		String responseJson = mockMvc.perform(MockMvcRequestBuilders.get("/stepdown")
        		.params(builder.buildMultiValueMap())
        		.accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest()).andReturn().getResponse().getContentAsString();
		
		assertThat(responseJson).isEmpty();
	}
	
	@Test
	void expiryDateFormatInvalid_thenBadRequest() throws Exception {
		RequestBuilder builder = new RequestBuilder()
				.withActionCode(ActionCode.DOWNLOAD_CONTENT_ATTEMPT)
				.withExpiryDate(DateUtils.addDays(new Date(), -10))
				.withExtendDayDuration(7)
				.withPriceId(1);
		
		MultiValueMap<String, String> params = builder.buildMultiValueMap();
		params.remove("expiryDate");
		params.add("expiryDate", new Date().toString());
		
		String responseJson = mockMvc.perform(MockMvcRequestBuilders.get("/stepdown").header("refId", refId)
        		.params(params)
        		.accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest()).andReturn().getResponse().getContentAsString();
		
		assertThat(responseJson).isEmpty();
	}
	
	@Test
	void missingRequiredQueryParams_thenValidationFail() throws Exception {
		RequestBuilder builder = new RequestBuilder();
		
		assertThat(mapper.readValue(getResponseJson(builder.buildMultiValueMap()), UserStepdownDTO.class))
			.hasFieldOrPropertyWithValue("stepdownChargingSetting", null)
			.hasFieldOrPropertyWithValue("message", ResponseCode.REQUEST_VALIDATION_FAIL.getMessage())
			.hasFieldOrPropertyWithValue("resultCode", ResponseCode.REQUEST_VALIDATION_FAIL.getCode())
			.hasFieldOrPropertyWithValue("balance", -1L)
			;
	}
	
	@Test
	void priceIdNotFound_thenValidationFail() throws Exception {
		RequestBuilder builder = new RequestBuilder()
				.withActionCode(ActionCode.DOWNLOAD_CONTENT_ATTEMPT)
				.withExpiryDate(DateUtils.addDays(new Date(), -10))
				.withExtendDayDuration(7)
				.withPriceId(999);
		
		assertThat(mapper.readValue(getResponseJson(builder.buildMultiValueMap()), UserStepdownDTO.class))
			.hasFieldOrPropertyWithValue("stepdownChargingSetting", null)
			.hasFieldOrPropertyWithValue("message", ResponseCode.REQUEST_VALIDATION_FAIL.getMessage())
			.hasFieldOrPropertyWithValue("resultCode", ResponseCode.REQUEST_VALIDATION_FAIL.getCode())
			.hasFieldOrPropertyWithValue("balance", -1L)
			;
	}
	
	@Test
	void priceValueIsEqualZero_thenValidationFail() throws Exception {
		RequestBuilder builder = new RequestBuilder()
				.withActionCode(ActionCode.DOWNLOAD_CONTENT_ATTEMPT)
				.withExpiryDate(DateUtils.addDays(new Date(), -10))
				.withExtendDayDuration(7)
				.withPriceId(3);
		
		assertThat(mapper.readValue(getResponseJson(builder.buildMultiValueMap()), UserStepdownDTO.class))
			.hasFieldOrPropertyWithValue("stepdownChargingSetting", null)
			.hasFieldOrPropertyWithValue("message", ResponseCode.REQUEST_VALIDATION_FAIL.getMessage())
			.hasFieldOrPropertyWithValue("resultCode", ResponseCode.REQUEST_VALIDATION_FAIL.getCode())
			.hasFieldOrPropertyWithValue("balance", -1L)
			;
	}
	
	@Sql(scripts = "/sql/stepdown_mode_immediate.sql")
	@Test
	void noContentId_thenSuccess() throws Exception {
		RequestBuilder builder = new RequestBuilder()
				.withActionCode(ActionCode.DOWNLOAD_CONTENT)
				.withExpiryDate(DateUtils.addDays(new Date(), -10))
				.withExtendDayDuration(7)
				.withPriceId(1);
		MultiValueMap<String, String> params = builder.buildMultiValueMap();
		params.remove("contentId");
		assertThat(mapper.readValue(getResponseJson(params), UserStepdownDTO.class))
			.hasFieldOrPropertyWithValue("message", ResponseCode.SUCCESS.getMessage())
			.hasFieldOrPropertyWithValue("resultCode", ResponseCode.SUCCESS.getCode())
			;
	}
	
	@Test
    void recognizedButInvalidActionCode_thenEmpty() throws Exception {
		
		RequestBuilder builder = new RequestBuilder()
				.withActionCode(ActionCode.SUBSCRIBE)
				.withExpiryDate(DateUtils.addDays(new Date(), -10))
				.withExtendDayDuration(7)
				.withPriceId(1);
        
        assertThat(mapper.readValue(getResponseJson(builder.buildMultiValueMap()), UserStepdownDTO.class))
	        .hasFieldOrPropertyWithValue("stepdownChargingSetting", null)
	        .hasFieldOrPropertyWithValue("message", ResponseCode.RESPONSE_EMPTY.getMessage())
			.hasFieldOrPropertyWithValue("resultCode", ResponseCode.RESPONSE_EMPTY.getCode())
			.hasFieldOrPropertyWithValue("balance", -1L)
		;
    }
	
	
	// Default step down
	@Sql(scripts = "/sql/stepdown_mode_immediate.sql")
    @ParameterizedTest
    @ValueSource(strings = {"41", "51", "61", "71"})
    void defaultStepdown_immediate_eligibleActionCode_thenVerifyResponse(String actionCode) throws Exception {
		RequestBuilder builder = new RequestBuilder()
				.withActionCode(actionCode)
				.withExpiryDate(DateUtils.addDays(new Date(), -10))
				.withExtendDayDuration(7)
				.withPriceId(1);
        if(actionCode.equals("41") || actionCode.equals("61")) {
        	assertThat(mapper.readValue(getResponseJson(builder.buildMultiValueMap()), UserStepdownDTO.class))
	        	.hasFieldOrPropertyWithValue("message", ResponseCode.RESPONSE_EMPTY.getMessage())
	        	.hasFieldOrPropertyWithValue("resultCode", ResponseCode.RESPONSE_EMPTY.getCode());
        	
        } else {
        	assertThat(mapper.readValue(getResponseJson(builder.buildMultiValueMap()), UserStepdownDTO.class))
	        	.hasFieldOrPropertyWithValue("message", ResponseCode.SUCCESS.getMessage())
	        	.hasFieldOrPropertyWithValue("resultCode", ResponseCode.SUCCESS.getCode());
        }
    }
	
	@Sql(scripts = "/sql/stepdown_mode_next_day.sql")
    @ParameterizedTest
    @ValueSource(strings = {"41", "51", "61", "71"})
    void defaultStepdown_nextDay_eligibleActionCode_thenVerifyResponse(String actionCode) throws Exception {
		RequestBuilder builder = new RequestBuilder()
				.withActionCode(actionCode)
				.withExpiryDate(DateUtils.addDays(new Date(), -10))
				.withExtendDayDuration(7)
				.withPriceId(1);
        String responseJson = mockMvc.perform(MockMvcRequestBuilders.get("/stepdown").header("refId", refId)
        		.params(builder.buildMultiValueMap())
        		.accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk()).andReturn().getResponse().getContentAsString();
        if(actionCode.equals("61")) {
        	assertThat(mapper.readValue(responseJson, UserStepdownDTO.class))
	        	.hasFieldOrPropertyWithValue("message", ResponseCode.SUCCESS.getMessage())
	        	.hasFieldOrPropertyWithValue("resultCode", ResponseCode.SUCCESS.getCode());
        } else {
        	assertThat(mapper.readValue(responseJson, UserStepdownDTO.class))
	        	.hasFieldOrPropertyWithValue("message", ResponseCode.RESPONSE_EMPTY.getMessage())
	        	.hasFieldOrPropertyWithValue("resultCode", ResponseCode.RESPONSE_EMPTY.getCode());
        }
        
        
    }
    
	@Sql(scripts = "/sql/stepdown_mode_none.sql")
    @ParameterizedTest
    @ValueSource(strings = {"41", "51", "61", "71"})
    void givenEligibleActionCodes_whenNone_thenEmptyResponse(String actionCode) throws Exception {
    	RequestBuilder builder = new RequestBuilder()
				.withActionCode(actionCode)
				.withExpiryDate(DateUtils.addDays(new Date(), -10))
				.withExtendDayDuration(7)
				.withPriceId(1);
        String responseJson = mockMvc.perform(MockMvcRequestBuilders.get("/stepdown").header("refId", refId)
        		.params(builder.buildMultiValueMap())
        		.accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk()).andReturn().getResponse().getContentAsString();
        
        assertThat(mapper.readValue(responseJson, UserStepdownDTO.class))
        	.hasFieldOrPropertyWithValue("message", ResponseCode.RESPONSE_EMPTY.getMessage())
        	.hasFieldOrPropertyWithValue("resultCode", ResponseCode.RESPONSE_EMPTY.getCode());
    }
	
	// Test ActiveMQ request response
//	@Test
//	void testQuery_resultSuccess() throws JsonProcessingException, JMSException {
//		
//		JmsTestUtils.scheduledDummySuccessResponseBeforeQueryUserBalance(refId, JmsTestUtils.getDummyBalance());
//		JsonResponse response = ActiveMQSetupConfig.getQueryBalanceAdapter().query(refId, JmsTestUtils.getDummyMsisdn());
//		
//		assertThat(response.getHeader())
//			.hasFieldOrPropertyWithValue("refId", refId)
//    		.hasFieldOrPropertyWithValue("msid", String.valueOf(JmsTestUtils.getDummyMsisdn()))
//			.hasFieldOrPropertyWithValue("msidType", JmsTestUtils.getDummyMsidType())
//			.hasFieldOrPropertyWithValue("subAction", JmsTestUtils.getDummySubAction())
//			.hasFieldOrPropertyWithValue("resultCode", JmsTestUtils.getDummyResultCode())
//			.hasFieldOrPropertyWithValue("resultDesc", JmsTestUtils.getDummyResultDesc());
//			
//		assertThat(response.getBody().getParams())
//			.hasFieldOrPropertyWithValue("balance", JmsTestUtils.getDummyBalance())
//			.hasFieldOrPropertyWithValue("subStatus", 1);
//	}
//	
//	@Test
//	void testQuery_resultSuccess2() throws JsonProcessingException, JMSException {
//		
//		List<String> actionCodes = Arrays.asList("41", "51", "61", "71");
//		for(String actionCode : actionCodes) {
//			JmsTestUtils.scheduledDummySuccessResponseBeforeQueryUserBalance(refId, actionCode);
//			JsonResponse response = ActiveMQSetupConfig.getQueryBalanceAdapter().query(refId, JmsTestUtils.getDummyMsisdn());
//			
//			assertThat(response.getHeader())
//				.hasFieldOrPropertyWithValue("refId", refId)
//	    		.hasFieldOrPropertyWithValue("msid", String.valueOf(JmsTestUtils.getDummyMsisdn()))
//				.hasFieldOrPropertyWithValue("msidType", JmsTestUtils.getDummyMsidType())
//				.hasFieldOrPropertyWithValue("subAction", JmsTestUtils.getDummySubAction())
//				.hasFieldOrPropertyWithValue("resultCode", JmsTestUtils.getDummyResultCode())
//				.hasFieldOrPropertyWithValue("resultDesc", JmsTestUtils.getDummyResultDesc());
//				
//			assertThat(response.getBody().getParams())
//				.hasFieldOrPropertyWithValue("balance", actionCode)
//				.hasFieldOrPropertyWithValue("subStatus", 1);	
//		}
//		
//		
//	}
	
	// Hit error due using adapter in servlet environment, instead using test environment 
	// Default query step down
//	@Sql(scripts = "/sql/stepdown_mode_immediate.sql")
//	@Sql(scripts = "/sql/external_query_flag_true.sql")
//    @Test
//    void givenImmediate_whenEligibleActionCode_thenLowBalance() throws Exception {
//		List<String> actionCodes = Arrays.asList("41", "51", "61", "71");
//		for(String actionCode : actionCodes) {
//			logger.info("inside givenImmediate_whenEligibleActionCode_thenLowBalance, actionCode: {}", actionCode);
//			RequestBuilder builder = new RequestBuilder()
//					.withActionCode(actionCode)
//					.withExpiryDate(DateUtils.addDays(new Date(), -10))
//					.withExtendDayDuration(7)
//					.withPriceId(1);
//	    	JmsTestUtils.scheduledDummySuccessResponseBeforeQueryUserBalance(refId, "0");
//	        String responseJson = mockMvc.perform(MockMvcRequestBuilders.get("/stepdown").header("refId", refId)
//	        		.params(builder.buildMultiValueMap())
//	        		.accept(MediaType.APPLICATION_JSON))
//	                .andExpect(status().isOk()).andReturn().getResponse().getContentAsString();
//	        
//	        assertThat(mapper.readValue(responseJson, UserStepdownDTO.class))
//	        	.hasFieldOrPropertyWithValue("message", ResponseCode.USER_LOW_BALANCE.getMessage())
//	        	.hasFieldOrPropertyWithValue("resultCode", ResponseCode.USER_LOW_BALANCE.getCode());
//		}
//    }
	
	
	private String getResponseJson(MultiValueMap<String, String> params) throws Exception {
		return mockMvc.perform(MockMvcRequestBuilders.get("/stepdown").header("refId", refId)
        		.params(params)
        		.accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk()).andReturn().getResponse().getContentAsString();
	}
	
	private void h2Debug() {
		try {
			Server.startWebServer(((DataSource)context.getBean("h2DataSource")).getConnection());
		} catch (BeansException | SQLException e) {
			e.printStackTrace();
		}
	}
}
