package com.unified.music.batch.task.uploadcontent;

import java.util.Optional;

import com.unified.music.batch.constants.ResponseCodes;
import com.unified.music.batch.model.Result;

/**
 * Resulting object as one entry in output file.
 * @author ym_low
 *
 */
public class UploadContentResult extends Result{

	private String actionCode;
	private String itemId;
	private long resultCode;
	private long newId;
	private String resultDesc;

	public UploadContentResult(String actionCode, String itemId, long resultCode, long newId) {
		super();
		this.actionCode = actionCode;
		this.itemId = itemId;
		this.resultCode = resultCode;
		this.newId = newId;
		setResultDescFromResultCode();
	}

	public String getActionCode() {
		return actionCode;
	}

	public void setActionCode(String actionCode) {
		this.actionCode = actionCode;
	}

	public String getItemId() {
		return itemId;
	}

	public void setItemId(String itemId) {
		this.itemId = itemId;
	}

	public long getResultCode() {
		return resultCode;
	}

	public void setResultCode(long resultCode) {
		this.resultCode = resultCode;
		setResultDescFromResultCode();
	}

	public long getNewId() {
		return newId;
	}

	public void setNewId(long newId) {
		this.newId = newId;
	}
	
	public String getResultDesc() {
		return resultDesc;
	}

	public void setResultDesc(String resultDesc) {
		this.resultDesc = resultDesc;
	}

	private void setResultDescFromResultCode() {
		Optional<ResponseCodes> responseCode = ResponseCodes.getEnumFromCode((int)this.resultCode);
		if(responseCode.isPresent()) {
			this.resultDesc = responseCode.get().toString();
		} else {
			this.resultDesc = "UNKNOWN ERROR CODE";
		}
	}

	@Override
	public String toString() {
		return "UploadContentResult [actionCode=" + actionCode + ", itemId=" + itemId + ", resultCode=" + resultCode
				+ ", newId=" + newId + ", resultDesc=" + resultDesc + "]";
	}
	
}
