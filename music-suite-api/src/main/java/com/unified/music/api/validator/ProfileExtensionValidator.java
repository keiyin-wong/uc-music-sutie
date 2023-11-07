package com.unified.music.api.validator;

import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.fail.MsisdnInvalidException;
import com.unified.music.entities.profileextension.ProfileExtension;
import com.unified.music.entities.service.Service;
import com.unified.music.profile.dao.mapper.ProfileExtensionMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ProfileExtensionValidator {

    @Autowired
    ProfileValidator profileValidator;

    @Autowired
    ProfileExtensionMapper profileExtensionMapper;

    //may consider to check based on msisdn regex or country code also
    public void validateProfileExtension(long msisdn, Service service) throws Exception {

    	// FIXME: no idea what is this for
        // profileValidator.validateProfile(msisdn);

        ProfileExtension profileExtension = profileExtensionMapper.getByProfileMsisdnAndServiceId(msisdn, service.getId());

        if(profileExtension == null){
            throw new MsisdnInvalidException()
                    .set(ApiException.Metadata.MSISDN, msisdn);
        }
        else {

            /*
            if(!profileExtension.isEnabled()){
                throw new ProfileExtensionDisabledException(msisdn, service.getCode());
            }
            */
        }

    }

}
