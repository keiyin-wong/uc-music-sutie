package com.unified.music.api.validator;

import com.unified.music.api.constants.MusicSuiteConstants;

public class KeypadValidator {

    public static boolean isValidKeypad(String keypad){

        if(keypad == null || keypad.isEmpty()){
            return false;
        }
        else {
            return keypad.matches(MusicSuiteConstants.KEYPAD_REGEX);
        }

    }

}
