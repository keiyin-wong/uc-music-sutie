package com.unified.music.api.config;

import com.unified.music.api.provider.*;
import io.swagger.jaxrs.config.BeanConfig;
import io.swagger.jaxrs.config.SwaggerContextService;
import io.swagger.jaxrs.listing.ApiListingResource;
import io.swagger.jaxrs.listing.SwaggerSerializers;
import io.swagger.models.SecurityRequirement;
import io.swagger.models.Swagger;
import io.swagger.models.auth.ApiKeyAuthDefinition;
import io.swagger.models.auth.BasicAuthDefinition;
import io.swagger.models.auth.In;

import org.glassfish.jersey.media.multipart.MultiPartFeature;
import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.server.wadl.internal.WadlResource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.context.ServletConfigAware;

import javax.annotation.PostConstruct;
import javax.servlet.ServletConfig;

@Component
public class JerseyConfig extends ResourceConfig implements ServletConfigAware{

	
	@Value("${spring.jersey.application-path:/}") 	private String jerseyApplicationPath;
	    
    @Value("${swagger.auth.include.basic-auth}") 	private boolean swaggerIncludeBasicAuth;
    @Value("${swagger.auth.include.api-key}") 		private boolean swaggerIncludeApiKey;
    @Value("${swagger.auth.include.bearer}") 		private boolean swaggerIncludeBearerToken;
	
	@Value("${swagger.jaxrs.application-host}")		private String host;
	
	private ServletConfig servletConfig;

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


		/*
		//core
		this.register(AdvertisementResource.class);
		this.register(AlbumResource.class);
		this.register(ArtistResource.class);
		this.register(BundleResource.class);
		this.register(ContentProviderResource.class);
		this.register(ContentResource.class);
		this.register(GenreResource.class);
		this.register(LanguageResource.class);
		this.register(RecordLabelResource.class);
		this.register(SystemParameterResource.class);
		this.register(TagResource.class);

		//profile
		this.register(CallerBlacklistResource.class);
		this.register(CallerGroupResource.class);
		this.register(CallerListResource.class);
		this.register(CallHistoryResource.class);
		this.register(CollectionResource.class);
		this.register(DownloadedBundleResource.class);
		this.register(DownloadedContentResource.class);
		this.register(GreetingResource.class);
		this.register(KeymapResource.class);
		this.register(PlaylistResource.class);
		this.register(PrefixResource.class);
		this.register(ProfileExtensionResource.class);
		this.register(ProfileResource.class);
		this.register(RecordedContentResource.class);
		this.register(RecursiveScheduleResource.class);
		this.register(ScheduleResource.class);
		this.register(WishedContentResource.class);

		//functions
		this.register(CopyContentResource.class);
		this.register(GiftContentResource.class);
		this.register(GiftBundleResource.class);
		this.register(PlaybackResource.class);
		*/

		// Access through /<Jersey's servlet path>/application.wadl
		this.register(WadlResource.class);
		//to enable multipart/form-data
		this.register(MultiPartFeature.class);

	}

	private void registerProviders(){

		// this.packages("com.unified.api");
		// Filter for enabling/disabling CORS
		this.register(com.unified.api.filters.CorsFilter.class);
		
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
		this.register(ApiContentProviderSecurityFilter.class);
		this.register(ApiServiceAvailabilityFilter.class);
		this.register(ApiContentProviderExtractionFilter.class);

//      Start priority with Integer.MIN_VALUE, add 1 for next filter
//		Response Filters
//		ApiResponseFilter - 0 **(Response)
//		ApiUserAuditAndNotificationFilter - 1 **(Response)
		this.register(ApiResponseFilter.class); 
		this.register(ApiUserAuditAndNotificationFilter.class);
		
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
		config.setConfigId("music-suite-api");
		config.setTitle("Music Suite API");
		config.setVersion("v1.4.0");
		config.setContact("Unified Communication S/B");
		config.setSchemes(new String[] { "http", "https" });
		config.setBasePath(this.jerseyApplicationPath);
		//can have more than one resources packages, if more should be comma separated
		config.setResourcePackage("com.unified.music.api.resources");
		config.setPrettyPrint(true);
		config.setScan(true);
		if (!this.host.isEmpty()) {
			config.setHost(this.host);	
		}
		
		// Define security aspect of API
        Swagger swagger = new Swagger();
        
        // List all potential authentication methods
        swagger.securityDefinition("basicAuth", new BasicAuthDefinition());
        swagger.securityDefinition("headerApiKey", new ApiKeyAuthDefinition("apiKey", In.HEADER));
        swagger.securityDefinition("bearerToken", new ApiKeyAuthDefinition("Authorization", In.HEADER)); // FIXME, when migrate to OpenAPI 3, shal use real bearer 
        
        // define auth scheme to all API methods in swagger.json generated
        if (swaggerIncludeBasicAuth) { 
        	swagger.security(new SecurityRequirement().requirement("basicAuth"));
        }
        if (swaggerIncludeApiKey) { 
        	swagger.security(new SecurityRequirement().requirement("headerApiKey"));
        }
        if (swaggerIncludeBearerToken) { 
        	swagger.security(new SecurityRequirement().requirement("bearerToken"));
        }
        
        new SwaggerContextService().withServletConfig(servletConfig).updateSwagger(swagger);
	}

	@Override
	public void setServletConfig(ServletConfig servletConfig) {
		this.servletConfig = servletConfig;
	}

	public String getJerseyApplicationPath() {
		return jerseyApplicationPath;
	}

	
}
