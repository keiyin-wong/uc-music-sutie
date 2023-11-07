package com.unified.music.api.model;

//NOTE: based on response status from:
//https://labs.omniti.com/labs/jsend
public enum ApiResponseStatus {

    SUCCESS("success"),
    FAILED("failed"),
    ERROR("error");

    ApiResponseStatus(String value){
        this.value = value;
    }

    private String value;

    public String getValue() {
        return value;
    }
}
