package com.unified.music.api.model;

//API level response code
//note: consider removing this class, replace with dynamic error code and dynamic message approach for exception cases
public enum ApiResponseCode {

    //Classifier
    //1000 - 1999 database error

    //NONE(-1, "Response code not initialized", ApiResponseStatus.NONE),
    SUCCESS(0, "", ApiResponseStatus.SUCCESS);
    //FAILED_INTERNAL(100, "Generic failure.", ApiResponseStatus.FAILED),
    //FAILED_INSUFFICIENT_PARAM(101, "Failed due to insufficient parameters.", ApiResponseStatus.FAILED),
    //FAILED_INVALID_PARAM(102, "Failed due to invalid parameters.", ApiResponseStatus.FAILED),
    //ERROR_DATABASE(10001, "Generic database error.", ApiResponseStatus.ERROR),
    //ERROR_GENERIC(99999, "Generic error", ApiResponseStatus.ERROR);

    ApiResponseCode(int value, String message, ApiResponseStatus responseStatus){
        this.value = value;
        this.message = message;
        this.responseStatus = responseStatus;
    }

    private int value;
    private String message;
    private ApiResponseStatus responseStatus;

    public int getValue() {
        return value;
    }

    public String getMessage() {
        return message;
    }

    public ApiResponseStatus getResponseStatus() {
        return responseStatus;
    }
}
