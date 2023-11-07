package com.unified.music.ups.config;

import java.time.Duration;

import org.apache.http.client.config.RequestConfig;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.impl.conn.PoolingHttpClientConnectionManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;
import springfox.documentation.builders.PathSelectors;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;
import springfox.documentation.swagger2.annotations.EnableSwagger2;

@Configuration
@EnableSwagger2
public class AppConfig {
	
	@Value("${http.client.max.connection:20}") private int httpMaxConenction;
	@Value("${http.client.connection.timeout:30000}") private int httpConnectionTimeout;
	@Value("${http.client.socket.timeout:60000}") private int httpSocketTimeout;
	@Value("${http.client.connection.request.timeout:30000}") private int httpConnectionRequestTimeout;

	private Logger logger = LoggerFactory.getLogger(this.getClass());
	
	@Bean
	public Docket api() {

		return new Docket(DocumentationType.SWAGGER_2)
				.select()
				.apis(RequestHandlerSelectors.basePackage("com.unified.music.ups.controller"))
				.paths(PathSelectors.any()).build();
	}

	@Bean
	public RestTemplate restTemplate(RestTemplateBuilder builder){
		return builder
				.setConnectTimeout(Duration.ofMillis(httpConnectionTimeout))
				.setReadTimeout(Duration.ofMillis(httpSocketTimeout))
				.requestFactory(() -> clientHttpRequestFactory())
				.build();
	}
	
	private HttpComponentsClientHttpRequestFactory clientHttpRequestFactory() {
		
		RequestConfig requestConfig = RequestConfig.custom()
                .setConnectionRequestTimeout(httpConnectionRequestTimeout)
                .setConnectTimeout(httpConnectionTimeout)
                .setSocketTimeout(httpSocketTimeout).build();
		
		logger.info("Connection Pool for callback: maxConnection = {}", httpMaxConenction);
		
		PoolingHttpClientConnectionManager poolingConnectionManager = new PoolingHttpClientConnectionManager();
        poolingConnectionManager.setMaxTotal(httpMaxConenction);
        poolingConnectionManager.setDefaultMaxPerRoute(httpMaxConenction);
 
        CloseableHttpClient httpClient =  
        	HttpClients.custom()
                .setDefaultRequestConfig(requestConfig)
                .setConnectionManager(poolingConnectionManager)
                .build();
		
		HttpComponentsClientHttpRequestFactory clientHttpRequestFactory = new HttpComponentsClientHttpRequestFactory();
        clientHttpRequestFactory.setHttpClient(httpClient);
        return clientHttpRequestFactory;
    }
}
