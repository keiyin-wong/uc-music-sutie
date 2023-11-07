package com.unified.music.api.validator;

import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.fail.CodeNotExistedException;
import com.unified.music.entities.service.Service;

import java.util.Arrays;
import java.util.List;

public class ServiceBatchValidator {

    public static void validateCodes(String serviceCodes){

        List<String> serviceCodeStringList = Arrays.asList(serviceCodes.split(","));

        serviceCodeStringList.stream().forEach((String strServiceCode) -> {

            try {

                //note: might want to consider to better way to check multiple id at one time
                //rather than going back and forth to check each db
                Service service = MusicSuiteConstants.SERVICE_MAP.get(strServiceCode);

                if(service == null){
                    throw new CodeNotExistedException()
                            .set(ApiException.Metadata.ENTITY_NAME, Service.class.getSimpleName())
                            .set(ApiException.Metadata.CODE, strServiceCode);
                }

            }
            catch(Exception e){
                throw new RuntimeException(e);
            }
        });

    }

}
