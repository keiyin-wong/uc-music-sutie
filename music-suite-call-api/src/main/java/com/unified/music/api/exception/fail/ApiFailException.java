package com.unified.music.api.exception.fail;

import com.unified.music.api.exception.ApiException;

public class ApiFailException extends ApiException {

    public ApiFailException(){
        super();
    }

    public ApiFailException(String message){
        super(message);
    }

}
