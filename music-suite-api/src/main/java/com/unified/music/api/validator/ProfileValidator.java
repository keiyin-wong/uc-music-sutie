package com.unified.music.api.validator;

import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.fail.MsisdnInvalidException;
import com.unified.music.profile.dao.mapper.ProfileMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ProfileValidator {

    @Autowired
    ProfileMapper profileMapper;

    //may consider to check based on msisdn regex or country code also
    public void validateProfile(long msisdn) throws Exception {

        MsisdnValidator.validateMsisdn(msisdn);

        // FIXME no idea what is this for
        if(profileMapper.getByMsisdn(msisdn) == null){
            throw new MsisdnInvalidException()
                    .set(ApiException.Metadata.MSISDN, msisdn);
        }

    }

}
