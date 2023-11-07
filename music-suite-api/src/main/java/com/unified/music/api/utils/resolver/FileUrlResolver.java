package com.unified.music.api.utils.resolver;

import com.unified.music.api.config.JerseyConfig;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.servlet.http.HttpServletRequest;

@Component
public class FileUrlResolver {

    @Autowired
    JerseyConfig jerseyConfig;

    @Autowired
    private HttpServletRequest httpServletRequest;
    
    @Value("${file.url.resolver.base}")
    private String fileUrlResolverBase;
    
    private Logger logger = LoggerFactory.getLogger(this.getClass());

    public String resolveUrl(String urlPortion){
    	
    	String completeUrl = "";
    	
    	if(fileUrlResolverBase != null && !fileUrlResolverBase.isEmpty()){
    		completeUrl = fileUrlResolverBase + urlPortion;
    	}else{
    		String path = jerseyConfig.getJerseyApplicationPath();
        	String originalRequestPath = httpServletRequest.getHeader("X-ORIGINAL-REQUEST-URI");
        	
        	if(originalRequestPath != null && !originalRequestPath.isEmpty()){
        		path = originalRequestPath + path;
        	}
        	
        	completeUrl = httpServletRequest.getScheme() + "://"
                    + httpServletRequest.getServerName() + ":" + httpServletRequest.getServerPort()                 
                    + path + urlPortion;
    	}   	

        return completeUrl;
    }

}
