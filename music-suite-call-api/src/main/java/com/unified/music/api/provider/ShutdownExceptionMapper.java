package com.unified.music.api.provider;

import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeansException;
import org.springframework.boot.ExitCodeGenerator;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

@Component
public class ShutdownExceptionMapper extends Exception implements ExceptionMapper<OutOfMemoryError>,
	ExitCodeGenerator, ApplicationContextAware {

	private static final long serialVersionUID = 183892L;

	private transient ApplicationContext ctx;
	
	private final transient Logger logger = LoggerFactory.getLogger(this.getClass());
	
	@Override
	public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
		this.ctx = applicationContext;
	}

	@Override
	public int getExitCode() {
		return 42; // some exit code
	}

	@Override
	public Response toResponse(OutOfMemoryError exception) {
    	logger.error("Exiting due OutOfMemoryError: ", exception);
    	System.exit(SpringApplication.exit(ctx, this));
    	return Response.status(HttpStatus.INTERNAL_SERVER_ERROR.value()).build(); // will never reach
	}

}
