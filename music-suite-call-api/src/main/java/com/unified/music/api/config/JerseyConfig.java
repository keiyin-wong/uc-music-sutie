package com.unified.music.api.config;

import com.unified.music.api.provider.*;
import io.swagger.jaxrs.config.BeanConfig;
import io.swagger.jaxrs.listing.ApiListingResource;
import io.swagger.jaxrs.listing.SwaggerSerializers;
import org.glassfish.jersey.media.multipart.MultiPartFeature;
import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.server.wadl.internal.WadlResource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import javax.annotation.PostConstruct;

@Component
public class JerseyConfig extends ResourceConfig {

	@Value("${spring.jersey.application-path:/}")
	private String basePath;
	
	@Value("${spring.jersey.application-host}")
	private String host;

	public JerseyConfig() {
		// Register endpoints, providers, ...
		this.registerEndpoints();
		this.registerProviders();
	}

	@PostConstruct
	public void init() {
		// Register components where DI is needed
		this.configureSwagger();
	}

	private void registerEndpoints() {

		//TODO: consider to split packages based on functionality
		this.packages("com.unified.music.api.resources");

		//to enable multipart/form-data
		this.register(MultiPartFeature.class);

	}

	private void registerProviders(){

		
		// Start priority with Integer.MIN_VALUE, add 1 for next filter
//		RequestFilters
//		ApiLoggingRequestFilter - 0 (Request)
//		ApiChannelAvailabilityFilter - 1 (Request)
//		ApiContentProviderSecurityFilter - 2 (Request)
//		ApiServiceAvailabilityFilter - 3 (Request)
//		ApiProfileValidationFilter - 4 (Request)
//		ApiProfileExtensionValidation - 5 (Request)
//		ApiContentProviderExtractionFilter - 6 (Request)
		this.register(ApiLoggingRequestFilter.class);
		this.register(ApiChannelAvailabilityFilter.class);
		this.register(ApiServiceAvailabilityFilter.class);

//      Start priority with Integer.MIN_VALUE, add 1 for next filter
//		Response Filters
//		ApiResponseFilter - 0 **(Response)
//		ApiUserAuditAndNotificationFilter - 1 **(Response)
		this.register(ApiResponseFilter.class); 
		
        // Exception Mapper
        this.register(ApiExceptionMapper.class);
        this.register(ShutdownExceptionMapper.class);

		// To fix the problem of myBatis lazy loading + Jackson Serializer
		this.register(new ObjectMapperContextResolver());
    }

    private void configureSwagger() {
		// Available at localhost:port/${springfox.documentation.swagger.v2.path}

		this.register(ApiListingResource.class);
		this.register(SwaggerSerializers.class);

		BeanConfig config = new BeanConfig();
		config.setConfigId("music-suite-call-api");
		config.setTitle("Music Suite Call API");
		config.setVersion("v1");
		config.setContact("Unified Communication S/B");
		config.setSchemes(new String[] { "http", "https" });
		config.setBasePath(this.basePath);
		//can have more than one resources packages, if more should be comma separated
		config.setResourcePackage("com.unified.music.api.resources");
		config.setPrettyPrint(true);
		config.setScan(true);
		if (!this.host.isEmpty()) {
			config.setHost(this.host);	
		}
	}

	public String getBasePath() {
		return basePath;
	}
}
