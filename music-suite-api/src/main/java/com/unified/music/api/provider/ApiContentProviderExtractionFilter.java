package com.unified.music.api.provider;

import java.io.IOException;
import java.sql.SQLException;
import java.text.ParseException;
import javax.annotation.Priority;
import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.HttpMethod;
import javax.ws.rs.container.ContainerRequestContext;
import javax.ws.rs.container.ContainerRequestFilter;
import javax.ws.rs.ext.Provider;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import com.unified.music.api.utils.extractor.UsernameExtractor;
import com.unified.music.entities.contentprovideraccess.ContentProviderAccess;
import com.unified.music.security.dao.mapper.SecurityDAO;

@Provider
@Priority(Integer.MIN_VALUE + 6)
public class ApiContentProviderExtractionFilter implements ContainerRequestFilter {

	private static final String AUTHENTICATION_SCHEME_BASIC = "basic";
	private static final String AUTHENTICATION_SCHEME_BEARER = "bearer";
	private static final String AUTHENTICATION_SCHEME_INVALID_TOKEN = "Invalid token";

	@Autowired
	HttpServletRequest httpServletRequest;

	@Autowired
	SecurityDAO securityDAO;

	private Logger logger = LoggerFactory.getLogger(this.getClass());

	@Override
	public void filter(ContainerRequestContext containerRequestContext) throws IOException {

		String path = containerRequestContext.getUriInfo().getPath();

		if (!path.equals("swagger.json") && !path.equals("swagger.yaml")) {

			if (path.startsWith("advertisement") 
					|| path.startsWith("artist") 
					|| path.startsWith("bundle") || path.startsWith("album")
					|| path.startsWith("content") || path.startsWith("record-label")
				) {

				String method = containerRequestContext.getMethod();

				if (method.equals(HttpMethod.GET) || method.equals(HttpMethod.POST)) {

					String authorization = containerRequestContext.getHeaderString(HttpHeaders.AUTHORIZATION);

					if (authorization != null && !authorization.isEmpty()) {

						String tokenType = getTokenType(authorization);
						String username = "";
						
						if (tokenType.equals(AUTHENTICATION_SCHEME_BEARER)) {
							String tokenBearer = authorization.substring(AUTHENTICATION_SCHEME_BEARER.length()).trim();
							try {
								username = UsernameExtractor.extractUsername(tokenBearer);
								ContentProviderAccess contentProviderAccess = this.securityDAO.getContentProviderAccessMapper().getByUsername(username);
								if (contentProviderAccess != null && contentProviderAccess.getContentProviderId() != null) {
									httpServletRequest.setAttribute("_cpId", contentProviderAccess.getContentProviderId());
									logger.info("ApiContentProviderExtractionFilter, setting _cpId: {}", contentProviderAccess.getContentProviderId());
								} else {
									httpServletRequest.setAttribute("_cpId", null);
									logger.info("ApiContentProviderExtractionFilter, current logged in user has no cpId.");
								}
							} catch (ParseException e) {
								logger.info("ParseException, ", e);
							} catch (SQLException e) {
								logger.info("SQLException: {}", e.getMessage());
							} catch (Exception e) {
								throw new IOException(e);
							}
						}
					}
				}
			}
		}
	}

	private String getTokenType(String authorizationHeader) {
		// The authentication scheme comparison should be case-insensitive
		if (authorizationHeader.toLowerCase().startsWith(AUTHENTICATION_SCHEME_BEARER)) {
			return AUTHENTICATION_SCHEME_BEARER;
		} else if (authorizationHeader.toLowerCase().startsWith(AUTHENTICATION_SCHEME_BASIC)) {
			return AUTHENTICATION_SCHEME_BASIC;
		} else {
			logger.warn("Unknown authorization header: {}", authorizationHeader);
			return AUTHENTICATION_SCHEME_INVALID_TOKEN;
		}
	}
}