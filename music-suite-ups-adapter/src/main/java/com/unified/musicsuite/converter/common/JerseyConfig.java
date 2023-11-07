package com.unified.musicsuite.converter.common;

import javax.annotation.PostConstruct;

import org.glassfish.jersey.server.ResourceConfig;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

import com.owlike.genson.Genson;
import com.unified.musicsuite.converter.endpoint.impl.ConverterMsImpl;

import io.swagger.jaxrs.config.BeanConfig;
import io.swagger.jaxrs.listing.ApiListingResource;
import io.swagger.jaxrs.listing.SwaggerSerializers;

/**
 * @author daniel_voon
 */
@Configuration
@Component
public class JerseyConfig extends ResourceConfig {

    @Value("${spring.jersey.application-path}")
    private String jerseyApplicationPath;

    @PostConstruct
    public void init() {
        // register end point
        register(ConverterMsImpl.class);

        configureSwagger();
    }

    private void configureSwagger() {

        // Available at localhost:port/api/swagger.json
        this.register(ApiListingResource.class);
        this.register(SwaggerSerializers.class);
        this.register(Genson.class);

        BeanConfig config = new BeanConfig();
        config.setConfigId("music-suite-converter-api");
        config.setTitle("Music Suite Converter API");
        config.setVersion("v1");
        config.setContact("Unified Communication S/B");
        config.setSchemes(new String[] { "http", "https" });
        config.setBasePath(jerseyApplicationPath);
        config.setResourcePackage("com.unified.ups.svcadapter.endpoint.resource");
        config.setPrettyPrint(true);
        config.setScan(true);
    }
}
