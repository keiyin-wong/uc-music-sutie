package com.unified.music.api.validator;

import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.fail.MsisdnInvalidException;

public class MsisdnValidator {

    public static void validateMsisdn(Long msisdn) throws Exception {

        if(msisdn == null || !Long.toString(msisdn).matches(MusicSuiteConstants.MSISDN_REGEX)){
            throw new MsisdnInvalidException()
                    .set(ApiException.Metadata.MSISDN, msisdn);
        }

    }

}
