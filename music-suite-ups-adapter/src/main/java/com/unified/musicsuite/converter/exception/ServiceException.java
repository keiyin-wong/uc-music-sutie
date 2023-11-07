package com.unified.musicsuite.converter.exception;

import com.unified.musicsuite.converter.common.ResultMapping;

/**
 * @author jack_ooi
 */
public class ServiceException extends Exception {

	private static final long serialVersionUID = 2921046680719156116L;
	
	private final ResultMapping resultMapping;
    private final String externalResultCode;

    public ServiceException(ResultMapping resultMapping, String externalResultCode) {
    	super(resultMapping.getDescription());
        this.resultMapping = resultMapping;
        this.externalResultCode = externalResultCode;
    }

    public ServiceException(String message, ResultMapping resultMapping, String externalResultCode) {
        super(message);
        this.resultMapping = resultMapping;
        this.externalResultCode = externalResultCode;
    }

    public ServiceException(String message, Throwable cause, ResultMapping resultMapping, String externalResultCode) {
        super(message, cause);
        this.resultMapping = resultMapping;
        this.externalResultCode = externalResultCode;
    }

    public ServiceException(Throwable cause, ResultMapping resultMapping, String externalResultCode) {
        super(cause);
        this.resultMapping = resultMapping;
        this.externalResultCode = externalResultCode;
    }

    public ServiceException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace, ResultMapping resultMapping, String externalResultCode) {
        super(message, cause, enableSuppression, writableStackTrace);
        this.resultMapping = resultMapping;
        this.externalResultCode = externalResultCode;
    }

    public ResultMapping getResultMapping() {
        return resultMapping;
    }

    public String getExternalResultCode() {
        return externalResultCode;
    }
}
