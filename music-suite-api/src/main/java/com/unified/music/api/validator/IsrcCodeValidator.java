package com.unified.music.api.validator;

import com.unified.music.api.constants.MusicSuiteConstants;

public class IsrcCodeValidator {

    public static boolean isValidIsrcCode(String isrcCode){

        if(isrcCode == null || isrcCode.isEmpty()){
            return false;
        }
        else {
            return isrcCode.matches(MusicSuiteConstants.ISRC_CODE_REGEX);
        }
    }
}
