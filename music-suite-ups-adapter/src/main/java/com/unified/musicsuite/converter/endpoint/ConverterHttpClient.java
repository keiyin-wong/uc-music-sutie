package com.unified.musicsuite.converter.endpoint;

import javax.annotation.PostConstruct;
import javax.ws.rs.client.Client;
import javax.ws.rs.client.ClientBuilder;
import javax.ws.rs.client.ClientRequestFilter;

import org.apache.http.impl.conn.PoolingHttpClientConnectionManager;
import org.glassfish.jersey.apache.connector.ApacheClientProperties;
import org.glassfish.jersey.apache.connector.ApacheConnectorProvider;
import org.glassfish.jersey.client.ClientConfig;
import org.glassfish.jersey.client.ClientProperties;
import org.glassfish.jersey.client.proxy.WebResourceFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.jaxrs.json.JacksonJsonProvider;

@Component
public class ConverterHttpClient {
	
	
	@Value("${rest.ms_api.url}")
    private String musicSuiteUrl;
	
    @Value("${rest.ms_query_api.connection_timeout}")
    private int queryConnTimeout;

    @Value("${rest.ms_query_api.read_timeout}")
    private int queryReadTimeout;

    @Value("${rest.ms_query_api.max_connections}")
    private int queryMaxConnections;
    
    private PoolingHttpClientConnectionManager poolingConnMgr;

	
    /**
     * 
     * this method was initially for the purpose of setup HTTP connection pool for REST client
     * 
     */
	@PostConstruct
    void init() {
		this.poolingConnMgr = new PoolingHttpClientConnectionManager();
		poolingConnMgr.setMaxTotal(queryMaxConnections);
	}
	
	private ClientConfig constructClientConfig(){
		ClientConfig queryConf = new ClientConfig();
		
		queryConf.property(ClientProperties.CONNECT_TIMEOUT, queryConnTimeout);
        queryConf.property(ClientProperties.READ_TIMEOUT, queryReadTimeout);        
        queryConf.property(ClientProperties.SUPPRESS_HTTP_COMPLIANCE_VALIDATION, true);
        
        queryConf.connectorProvider(new ApacheConnectorProvider());
        queryConf.property(ApacheClientProperties.CONNECTION_MANAGER, this.poolingConnMgr);
        queryConf.property(ApacheClientProperties.CONNECTION_MANAGER_SHARED, true);   
        
        
        return queryConf;
	}
	
	public ProfileExtensionServicesApi getProfileService(ClientRequestFilter filter) {

	    ClientConfig queryConf = constructClientConfig();		
		
		Client queryClient = ClientBuilder.newClient(queryConf).register(filter);
        queryClient.register(JacksonJsonProvider.class);
        
        
        ProfileExtensionServicesApi profileService = WebResourceFactory.newResource(ProfileExtensionServicesApi.class, queryClient.target(musicSuiteUrl));
        
		return profileService;
	}

	public ProfileExtensionServicesApi getProfileService() {
		ClientConfig queryConf = constructClientConfig();		
		
		Client queryClient = ClientBuilder.newClient(queryConf);
        queryClient.register(JacksonJsonProvider.class);
        
        ProfileExtensionServicesApi profileService = WebResourceFactory.newResource(ProfileExtensionServicesApi.class, queryClient.target(musicSuiteUrl));
       
		return profileService;
	}
	
	public DownloadedContentServicesApi getDownloadedContentService(ClientRequestFilter filter){

	    ClientConfig queryConf = constructClientConfig();	
		  
		Client queryClient = ClientBuilder.newClient(queryConf).register(filter);
        queryClient.register(JacksonJsonProvider.class);
        
        DownloadedContentServicesApi downloadedContentService = WebResourceFactory.newResource(DownloadedContentServicesApi.class, queryClient.target(musicSuiteUrl));
        
		return downloadedContentService;
	}
	
	public DownloadedContentServicesApi getDownloadedContentService(){
		ClientConfig queryConf = constructClientConfig();	
		  
		Client queryClient = ClientBuilder.newClient(queryConf);
        queryClient.register(JacksonJsonProvider.class);
        
        DownloadedContentServicesApi downloadedContentService = WebResourceFactory.newResource(DownloadedContentServicesApi.class, queryClient.target(musicSuiteUrl));
        
		return downloadedContentService;
	}
	
	public DownloadedBundleServicesApi getDownloadedBundleService(ClientRequestFilter filter){
		ClientConfig queryConf = constructClientConfig();		
		  
		Client queryClient = ClientBuilder.newClient(queryConf).register(filter);
        queryClient.register(JacksonJsonProvider.class);
        
        DownloadedBundleServicesApi downloadedBundleService = WebResourceFactory.newResource(DownloadedBundleServicesApi.class, queryClient.target(musicSuiteUrl));
        
		return downloadedBundleService;
	}
	
	public DownloadedBundleServicesApi getDownloadedBundleService(){
		ClientConfig queryConf = constructClientConfig();		
		  
		Client queryClient = ClientBuilder.newClient(queryConf);
        queryClient.register(JacksonJsonProvider.class);
        
        DownloadedBundleServicesApi downloadedBundleService = WebResourceFactory.newResource(DownloadedBundleServicesApi.class, queryClient.target(musicSuiteUrl));
        
		return downloadedBundleService;
	}
	
}
