package com.unified.music.api.responsebuilder.greeting;

import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.utils.resolver.FileNameResolver;
import com.unified.music.api.utils.resolver.FileUrlResolver;
import com.unified.music.core.dao.mapper.PriceMapper;
import com.unified.music.entities.greeting.Greeting;
import com.unified.music.entities.price.Price;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.io.File;

@Component
public class GreetingResponseBuilder {
	
	private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    FileUrlResolver fileUrlResolver;
    
    @Autowired
    PriceMapper priceMapper;

    public Greeting build(String serviceCode, Greeting greeting) throws Exception {

        if(greeting != null){
            if(greeting.getFile() != null){
                if(new File(FileNameResolver.resolveFileName(greeting.getFile())).exists()){
                	greeting.setUrl(MusicSuiteConstants.CONTENT_ASSETS_PERM_PATH + greeting.getFile());
                }
            }
            
            if (greeting.getRenewalPrice().getId() != null) {
            	Price renewalPrice = priceMapper.getById(greeting.getRenewalPrice().getId());
            	if (renewalPrice != null) {
            		greeting.setRenewalPrice(renewalPrice);
            	}
            }
            
            if (greeting.getDownloadPrice().getId() != null) {
            	Price downloadPrice = priceMapper.getById(greeting.getDownloadPrice().getId());
            	if (downloadPrice != null) {
            		greeting.setDownloadPrice(downloadPrice);
            	}
            }
            
            if (greeting.getApprovalStatus() == Greeting.ApprovalStatus.APPROVED) {
            	greeting.setRejectedReason(null);
            }
        }

        return greeting;
    }
}
