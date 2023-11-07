package com.unified.music.api.exception.error;

import com.unified.music.api.exception.ApiException;

public class ApiErrorException extends ApiException {

    public ApiErrorException(){
        super();
    }

    public ApiErrorException(String message){
        super(message);
    }

}
