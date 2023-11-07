package com.unified.music.api.utils.helper;

import com.unified.music.api.model.ApiResponse;
import com.unified.music.entities.ActionCode;
import com.unified.music.entities.usertransactionaudit.UserTransactionAudit;

/**
 * Reuse {@code UserTransactionAudit} common operations to reduce code length
 * 
 * @see {@link com.unified.music.entities.usertransactionaudit.UserTransactionAudit}
 * @author ym_low
 *
 */
public class UserTransactionAuditHelper {
	
	private UserTransactionAuditHelper() {
	}
	
	/**
	 * Initializes {@code UserTransactionAudit}. Mainly used to reduce cluttered code.
	 * @param msisdn
	 * @param actionCode
	 * @param actionItemId
	 * @return initialized {@code UserTransactionAudit}
	 */
	public static UserTransactionAudit init(long msisdn, ActionCode actionCode, String actionItemId) {
		UserTransactionAudit audit = new UserTransactionAudit();
        audit.setPriceId(-1);
        audit.setPriceAmount(0);
        audit.setServiceId(0);
        audit.setServicePackageId(-1);
        audit.setCpId(-1);
        audit.setMusicLabelId(-1);
        audit.setProfileMsisdn(msisdn);
        audit.setActionCode(actionCode.getCode());
        audit.setActionItemId(actionItemId);
        return audit;
	}
	
	/**
	 * Set result code and result description. Mainly used to reduce cluttered code.
	 * @param audit
	 * @param response
	 * @return operated {@code UserTransactionAudit}
	 */
	public static void setResult(UserTransactionAudit audit, ApiResponse<?> response) {
		audit.setResultCode( response.getCode() );
        audit.setResultDescription( 
        		(response.getMessage() == null || response.getMessage().isEmpty()) ? response.getStatus(): response.getMessage());
	}
}
