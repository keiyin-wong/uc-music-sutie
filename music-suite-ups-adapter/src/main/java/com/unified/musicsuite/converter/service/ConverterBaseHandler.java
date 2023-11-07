package com.unified.musicsuite.converter.service;

import javax.ws.rs.core.Response;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import com.unified.musicsuite.converter.common.ResultMapping;
import com.unified.musicsuite.converter.endpoint.ConverterHttpClient;
import com.unified.musicsuite.converter.model.ApiResponseBoolean;
import com.unified.musicsuite.converter.exception.ServiceException;
import com.unified.ups.common.ResultCode;

public class ConverterBaseHandler {
	
	@Autowired
	protected ConverterHttpClient httpClient;
	
	private Logger logger = LoggerFactory.getLogger(ConverterBaseHandler.class);
	

    /**
     * validate http status
     *
     * @param httpResponse response object
     * @return true if is success status
     */
    protected boolean isSuccessHttpStatus(Response httpResponse) {

        Response.Status status = Response.Status.fromStatusCode(httpResponse.getStatus());
        logger.info("http status:[{}][{}]", httpResponse.getStatus(), status);
        switch (status) {
            case ACCEPTED:
            case OK:
                return true;
            default:
                return false;
        }
    }
    
    private void validateJsonResponse(ApiResponseBoolean jsonResponse) throws ServiceException {
    	if (jsonResponse == null) {
            logger.info("json response is null");
            throw new ServiceException(ResultMapping.SERVICE_ERROR, null);
        }

        logger.debug("json response result:[{}][{}][{}][{}][{}]", jsonResponse.getReferenceId(), jsonResponse.getCode(), jsonResponse.getStatus(), jsonResponse.getMessage(), jsonResponse.isisData());
        if (!ResultCode.GENERIC_SUCCESS.getCode().equals(Long.toString(jsonResponse.getCode()))) {
            throw new ServiceException(ResultMapping.SERVICE_ERROR, Long.toString(jsonResponse.getCode()));
        }
    }

    /**
     * validate json response
     *
     * @param jsonResponse json response object
     * @throws ServiceException not success
     */
    protected void validateGenSubJsonResponse(ApiResponseBoolean jsonResponse) throws ServiceException {
    	this.validateJsonResponse(jsonResponse);
    }
    
    protected void validateGenTerminateJsonResponse(ApiResponseBoolean jsonResponse) throws ServiceException {
    	this.validateJsonResponse(jsonResponse);
    }
    
    protected void validateGenRenewJsonResponse(ApiResponseBoolean jsonResponse) throws ServiceException {
    	this.validateJsonResponse(jsonResponse);
    }
    
    protected void validateGenSuspendJsonResponse(ApiResponseBoolean jsonResponse) throws ServiceException {
    	this.validateJsonResponse(jsonResponse);
    }
    
    protected void validateGenUnsuspendJsonResponse(ApiResponseBoolean jsonResponse) throws ServiceException {
    	this.validateJsonResponse(jsonResponse);
    }
}
