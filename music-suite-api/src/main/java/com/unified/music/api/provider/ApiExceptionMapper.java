package com.unified.music.api.provider;

import java.io.IOException;

import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.exception.fail.ApiFailException;
import com.unified.music.api.model.ApiResponse;
import com.unified.music.api.model.ApiResponseStatus;
import com.unified.music.api.utils.resolver.ExceptionResolver;
import com.unified.music.entities.usertransactionaudit.UserTransactionAudit;
import com.unified.ups.common.jms.model.JsonRequest;

/*
* note:
* in order for @Provider to work, have to be in the same package to where resource is scanned (?)
*
* */

@Provider
public class ApiExceptionMapper implements ExceptionMapper<Exception> {

	@Autowired HttpServletRequest httpServletRequest;
	
    @Autowired ExceptionResolver exceptionResolver;
    
    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public Response toResponse(Exception exception) {

    	Throwable throwable = exception;

    	//this is to unwrap IOException used when throwing exception from ContainerRequestFilter
        if(exception.getClass().equals(IOException.class) && exception.getCause() != null){
            throwable = exception.getCause();
            
        }

        //this is to unwrap RuntimeException used when throwing exception from a stream
        if(exception.getClass().equals(RuntimeException.class) && exception.getCause() != null){
        	throwable = exception.getCause();            
        }

        ApiResponse<String> apiResponse = new ApiResponse<>();
        apiResponse.setApiResponseStatus((throwable instanceof ApiFailException) ? ApiResponseStatus.FAILED : ApiResponseStatus.ERROR);

        ExceptionResolver.ExceptionHandler exceptionHandler = exceptionResolver.getHandler(throwable);
        apiResponse.setCode(exceptionHandler.getErrorCode());
        apiResponse.setMessage(exceptionHandler.getErrorMessage());
        
        apiResponse.setUnderlyingError(throwable.getClass() == null ? null : throwable.getClass().getName());
        
        if(!MusicSuiteConstants.EXCEPTION_DETAIL_ENABLED && exceptionHandler.getErrorCode() != 99999){
            logger.warn("Exception: Message: [{}], Cause: [{}]", throwable.getMessage(), throwable.getCause().getMessage());
        }
        else {
        	if (exceptionHandler.getErrorCode() == 99999) {
        		logger.error("Exception details", throwable);
        	}
        	else {
        		logger.info(exceptionHandler.getErrorMessage());
        	}
        }

        if(httpServletRequest.getAttribute(MusicSuiteConstants.ATTR_AUDIT) instanceof UserTransactionAudit){
        	UserTransactionAudit audit = (UserTransactionAudit) httpServletRequest.getAttribute(MusicSuiteConstants.ATTR_AUDIT);
        	audit.setResultCode(exceptionHandler.getErrorCode());
        	audit.setResultDescription(exceptionHandler.getErrorMessage());
        }
        
        if(httpServletRequest.getAttribute(MusicSuiteConstants.ATTR_EVENT) instanceof JsonRequest){
			JsonRequest event = (JsonRequest) httpServletRequest.getAttribute(MusicSuiteConstants.ATTR_EVENT);
			
			event.params().getEventResult().setResultCode("" +exceptionHandler.getErrorCode());        
        }


        return Response.status(HttpStatus.OK.value()).entity(apiResponse).type("application/json").build();
    }
}
