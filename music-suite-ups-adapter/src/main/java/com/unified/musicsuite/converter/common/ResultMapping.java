package com.unified.musicsuite.converter.common;

import com.unified.ups.common.ResultCode;

/**
 * @author jack_ooi
 */
public enum ResultMapping {

    SUCCESS(ResultCode.GENERIC_SUCCESS, 0, null, "Success"),
    MSISDN_EXIST_SERVICE_SAME(ResultCode.GENERIC_SUCCESS, 2, null, "Service remain same"),
    MSISDN_NOT_EXIST(ResultCode.SER_MSISDN_NOT_EXIST, 1, null, "Msisdn not exist"),
    SERVICE_ERROR(ResultCode.SER_SERVICE_ERROR, null, null, "Service error"),
    GENERAL_ERROR(ResultCode.SER_ADAPTER_ERROR, null, null, "General error"),
    UNKNOWN_SUBACTION(ResultCode.SER_ADAPTER_ERROR, null, null, "Unknown sub action"),
    SERVICE_REQUEST_TIMEOUT(ResultCode.NET_NETWORK_TIMED_OUT, null, null, "Request to core engine timed out"),
    SERVICE_ACTION_NOT_PROVIDED(ResultCode.SER_ADAPTER_ERROR, null, null, "Expected service action parameter not found"),
    SERVICE_HANDLER_NOT_FOUND(ResultCode.SER_ADAPTER_ERROR, null, null, "Unable to retrieve service handler"),
    SUBSCRIPTION_HANDLER_NOT_FOUND(ResultCode.SER_ADAPTER_ERROR, null, null, "Unable to retrieve subscription handler"),
    SERVICE_TIMEOUT(ResultCode.SER_ADAPTER_ERROR, null, null, "Request to service timed out"),
    UNSUPPORTED_SERVICE_ACTION(ResultCode.SER_ADAPTER_ERROR, null, null, "Service action not supported"),
    NOT_A_SUBSCRIBER(ResultCode.PRO_FAILED_NOT_SUBSCRIBER, null, null, "Not a subscriber")
    ;

    private ResultCode inResultCode;
    private Integer exStatusCode;
    private Integer exErrorCode;
    private String description;

    ResultMapping(ResultCode inResultCode, Integer exStatusCode, Integer exErrorCode, String description) {
        this.inResultCode = inResultCode;
        this.exStatusCode = exStatusCode;
        this.exErrorCode = exErrorCode;
        this.description = description;
    }

    public ResultCode getInResultCode() {
        return inResultCode;
    }

    public Integer getExStatusCode() {
        return exStatusCode;
    }

    public Integer getExErrorCode() {
        return exErrorCode;
    }

    public String getDescription() {
        return description;
    }

    /**
     * get internal result code from external status code
     *
     * @param exStatusCode external status code
     * @return internal result code
     */
    public static ResultMapping getInResultCodeFromStatusCode(int exStatusCode) {

        ResultMapping[] mapping = values();
        for (ResultMapping resultMapping : mapping) {

            if (resultMapping.exStatusCode != null && resultMapping.exStatusCode == exStatusCode) {
                return resultMapping;
            }
        }

        return SERVICE_ERROR;
    }

    /**
     * get internal result code from external error code
     *
     * @param exErrorCode external error code
     * @return internal result code
     */
    public static ResultMapping getInResultCodeFromErrorCode(int exErrorCode) {

        ResultMapping[] mapping = values();
        for (ResultMapping resultMapping : mapping) {

            if (resultMapping.exErrorCode != null && resultMapping.exErrorCode == exErrorCode) {
                return resultMapping;
            }
        }

        return SERVICE_ERROR;
    }
}
