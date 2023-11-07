package com.unified.music.api.provider;

import java.io.IOException;

import javax.annotation.Priority;
import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.container.ContainerRequestContext;
import javax.ws.rs.container.ContainerResponseContext;
import javax.ws.rs.container.ContainerResponseFilter;
import javax.ws.rs.ext.Provider;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.unified.music.api.services.CommonServices;

@Component
@Provider
@Priority(Integer.MIN_VALUE + 1)
public class ApiUserAuditAndNotificationFilter implements ContainerResponseFilter {
	
	@Autowired HttpServletRequest httpServletRequest;
	
	@Autowired CommonServices commonServices;

	@Override
	public void filter(ContainerRequestContext requestContext, ContainerResponseContext responseContext)
			throws IOException {
		commonServices.manualInsertAuditAndSendJson(httpServletRequest);
	}

}
