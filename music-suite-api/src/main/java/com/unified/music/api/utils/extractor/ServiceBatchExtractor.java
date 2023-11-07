package com.unified.music.api.utils.extractor;

import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.entities.service.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ServiceBatchExtractor {

    public static List<Service> extractCodes(String serviceCodes){

        if(serviceCodes == null || serviceCodes.isEmpty()){
            return null;
        }
        else {

            return Arrays.stream(serviceCodes.split(",")).map(s -> s.trim()).distinct()
                    .map(serviceCodeString -> MusicSuiteConstants.SERVICE_MAP.get(serviceCodeString))
                    .collect(Collectors.toList());

        }

    }

    public static List<Service> extractIds(List<Integer> serviceIdList){

        if(serviceIdList == null || serviceIdList.isEmpty()){
            return null;
        }
        else {

            Map<Integer, Service> serviceIdMap = MusicSuiteConstants.SERVICE_MAP.values().stream()
                    .collect(Collectors.toMap(s -> s.getId(), s -> s));

            return serviceIdList.stream().distinct()
                    .map(serviceId -> serviceIdMap.get(serviceId))
                    .collect(Collectors.toList());

        }

    }

}
