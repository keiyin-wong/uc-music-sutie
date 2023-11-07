package com.unified.music.api.validator;

import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.fail.IdNotExistedException;
import com.unified.music.entities.callerlist.CallerList;
import com.unified.music.profile.dao.mapper.CallerListMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class CallerListBatchValidator {

    @Autowired
    CallerListMapper callerListMapper;

    public void validateIds(long profileMsisdn, String callerListIds){

        List<String> callerListIdStringList = Arrays.asList(callerListIds.split(","));

        callerListIdStringList.stream().forEach((String strCallerListId) -> {

            try {

                long callerListId;

                try {
                    callerListId = Long.parseLong(strCallerListId);
                }
                catch(Exception e){
                    throw new IdNotExistedException()
                            .set(ApiException.Metadata.ENTITY_NAME, CallerList.class.getSimpleName())
                            .set(ApiException.Metadata.ID, strCallerListId);
                }

                //note: might want to consider to better way to check multiple id at one time
                //rather than going back and forth to check each db
                CallerList callerList = callerListMapper.getByProfileMsisdnAndId(profileMsisdn, callerListId);

                if(callerList == null){
                    throw new IdNotExistedException()
                            .set(ApiException.Metadata.ENTITY_NAME, CallerList.class.getSimpleName())
                            .set(ApiException.Metadata.ID, callerListId);
                }

            }
            catch(Exception e){
                throw new RuntimeException(e);
            }
        });

    }

}
