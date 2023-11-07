package com.unified.music.api.constants;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import javax.annotation.PostConstruct;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.fail.CodeNotExistedException;
import com.unified.music.api.repository.CoreRepository;
import com.unified.music.entities.channel.Channel;
import com.unified.music.entities.service.Service;

@Component
public class MusicSuiteConstants {

    private Logger logger = LoggerFactory.getLogger(this.getClass());
    
    @Autowired
    private CoreRepository coreServices;

    public static String CHANNEL_CODE;
    public static boolean EXCEPTION_DETAIL_ENABLED;

    public static final String REFERENCE_ID = "referenceId";

    public static final String SERVICE_CODE = "serviceCode";
    public static final String MSISDN = "msisdn";
    public static final String ID = "id";

    public static Channel DEFAULT_CHANNEL;

    public static Map<String, Service> SERVICE_MAP;

    public static int DEFAULT_SERVICE_PACKAGE_ID_FOR_COPY_RBT = 1;
    
    @Value("${channel.code}")
    public void setChannelCode(String channelCode){
        CHANNEL_CODE = channelCode;
    }

    @Value("${exception.detail.enabled:true}")
    public void setExceptionDetailEnabled(boolean exceptionDetailEnabled){
        EXCEPTION_DETAIL_ENABLED = exceptionDetailEnabled;
    }

    @Value("${music-suite.copy.service.package.id:1}")
    public void setDefultServicePackageIdForCopy(int defaultServicePackageId){
    	DEFAULT_SERVICE_PACKAGE_ID_FOR_COPY_RBT = defaultServicePackageId;
    }

    @PostConstruct
    public void init() throws Exception {

        DEFAULT_CHANNEL = coreServices.channelMapper.getByCode(CHANNEL_CODE);

        if(DEFAULT_CHANNEL == null){
            throw new CodeNotExistedException()
                    .set(ApiException.Metadata.ENTITY_NAME, Channel.class.getSimpleName())
                    .set(ApiException.Metadata.CODE, CHANNEL_CODE);
        }

        logger.info("Default channel: {}", DEFAULT_CHANNEL);
        
        List<Service> serviceList = coreServices.serviceMapper.getAll(null, null);

        SERVICE_MAP = serviceList.stream().collect(Collectors.toMap(Service::getCode, Function.identity()));

        logger.info("Service map: {}", SERVICE_MAP);


    }
    


}
