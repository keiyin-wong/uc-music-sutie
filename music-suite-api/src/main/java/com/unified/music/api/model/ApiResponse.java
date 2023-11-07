package com.unified.music.api.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.unified.music.entities.usertransactionaudit.UserTransactionAudit;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.ToString;

@ApiModel(description="A generic response for API.")
@ToString
public class ApiResponse<T> {

	@ApiModelProperty(value = "A unique reference id for this response.", required = true)
	private String referenceId = null;
	@ApiModelProperty(value="Status of the request, possible value is \"success\" - All went well, and (usually) some data was returned., \"fail\" - There was a problem with the data submitted, or some pre-condition of the API call wasn't satisfied. \"error\" - An error occurred in processing the request, i.e. an exception was thrown. Message property will normally have description for the error.", required = true)
	private String status = ApiResponseStatus.SUCCESS.getValue();
	@ApiModelProperty(value="A meaningful, end-user-readable or log-worthy message, explaining what went wrong.", required = false)
	private String message = "";
	@ApiModelProperty(value="A numeric code corresponding to the error, if applicable", required = false)
	private int code = 0;
	@ApiModelProperty(value="Acts as the wrapper for any data returned by the API call. If the call returns no data, data should be set to null.")
	private T data;
	@ApiModelProperty(value="Underlying error for debugging purpose")
	private String underlyingError;
	
	
	public ApiResponse() {
		super();
	}

	public void setReferenceId(String referenceId){
	    this.referenceId = referenceId;
    }

    public String getReferenceId(){
	    return referenceId;
    }

	public void setApiResponseStatus(ApiResponseStatus apiResponseStatus){
	    this.status = apiResponseStatus.getValue();
    }

	public String getStatus(){
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public int getCode(){
		return code;
	}

	public void setCode(int code) {
		this.code = code;
	}

	public String getMessage(){
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public T getData() {
		return data;
	}

	public void setData(T data) {
		this.data = data;
	}

	public String getUnderlyingError() {
		return underlyingError;
	}

	public void setUnderlyingError(String underlyingError) {
		this.underlyingError = underlyingError;
	}

	
	
}
