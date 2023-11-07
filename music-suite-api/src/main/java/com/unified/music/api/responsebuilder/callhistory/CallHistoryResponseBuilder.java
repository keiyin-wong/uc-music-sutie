package com.unified.music.api.responsebuilder.callhistory;

import com.unified.music.api.responsebuilder.collection.CollectionResponseBuilder;
import com.unified.music.core.dao.mapper.AdvertisementMapper;
import com.unified.music.entities.advertisement.Advertisement;
import com.unified.music.entities.callhistory.CallHistory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CallHistoryResponseBuilder {

    @Autowired
    AdvertisementMapper advertisementMapper;

    @Autowired
    CollectionResponseBuilder collectionResponseBuilder;

    public CallHistory build(CallHistory callHistory) throws Exception {

        if(callHistory != null){

            if(callHistory.getAdvertisementId() != null){

                Advertisement advertisement = advertisementMapper.getById(callHistory.getAdvertisementId());

                if(advertisement != null){
                    callHistory.setAdvertisement(advertisement);
                }

            }

            callHistory.setCollection(collectionResponseBuilder.build(callHistory.getCollection()));

        }

        return callHistory;

    }

}
