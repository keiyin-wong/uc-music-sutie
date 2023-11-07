package com.unified.music.entities;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import com.unified.music.entities.usertransactionaudit.UserTransactionAudit;


public enum ActionCode {
	
	SUBSCRIBE(1, "Subscribe"), 
	TERMINATE(2, "Terminate"), 
	SUSPEND(3, "Suspend"), 
	UNSUSPEND(4, "Unsuspend"),
	TERMINATE_ALL(5, "Terminate All"), 
	RECYCLE_MSISDN(6, "Recycle MSISDN"),
	SWITCH_SUBTYPE(7, "Switch subscription type"),
	USER_ENABLE(8, "User triggered service enable"),
	USER_DISABLE(9, "User triggered service disable"),
	SWITCH_MSISDN(10, "Switch to new MSISDN"),
	
	COLLECTION_ENABLE(21, "Enable collection item"),
	COLLECTION_DISABLE(22, "Disable collection item"),
	
	DOWNLOAD_CONTENT_POSTPONED_ATTEMPT(31, "Download content postponed attempt"), 
	DOWNLOAD_BUNDLE_POSTPONED_ATTEMPT(32, "Download bundle postponed attempt"), 
	
	DOWNLOAD_CONTENT_ATTEMPT(41, "Download content attempt"), 
	DOWNLOAD_BUNDLE_ATTEMPT(42, "Download bundle attempt"), 
	
	DOWNLOAD_CONTENT(51, "Download content"), 
	REMOVE_CONTENT(52, "Remove content"), 
	DOWNLOAD_BUNDLE(53, "Download bundle"), 
	REMOVE_BUNDLE(54, "Remove bundle"), 
	ACTIVATE_CONTENT(55, "Activate/Enable content"), 
	DEACTIVATE_CONTENT(56, "Deactivate/Disable content"), 
	ACTIVATE_BUNDLE(57, "Activate/Enable bundle"), 
	DEACTIVATE_BUNDLE(58, "Deactivate/Disable bundle"), 
	
	RENEW_CONTENT_ATTEMPT(61, "Renew content attempt"),
	RENEW_CONTENT_BUNDLE_ATTEMPT(62, "Renew content bundle attempt"),
	
	RENEW_CONTENT(71, "Renew content"), 
	RENEW_CONTENT_BUNDLE(72, "Renew content bundle"),
	REMINDER_RENEW_CONTENT(73, "Reminder for renew content"),
	REMINDER_RENEW_CONTENT_BUNDLE(74, "Reminder for renew content bundle"),
	RENEW_SUBSCRIPTION(75, "Renew subscription"),

	FORCE_TERMINATE_CONTENT(81, "Force terminate content"),
	FORCE_TERMINATE_BUNDLE(82, "Force terminate bundle"),
	FORCE_TERMINATE_PROFILE_EXTENSION(83, "Force terminate profile extension"),
	
	REPLACE_CONTENT_SYSTEM(91, "System trigger replace content"){		
		@Override
		public void unmarshallToRemarks(UserTransactionAudit audit){
			super.unmarshallToRemarks(audit);
			
			if(audit.getNewArtistName() != null && !audit.getNewArtistName().isEmpty()){
	    		audit.setRemark2(audit.getNewArtistName());
	    	} 
		}
	},
	REPLACE_CONTENT_USER(92, "User trigger replace content"),
	REPLACE_CONTENT_IN_BUNDLE_SYSTEM(93, "System trigger replace content in bundle"),
	REPLACE_CONTENT_IN_BUNDLE_USER(94, "User trigger replace content in bundle"),
	
	SET_DEFAULT_PLAYMODE(101, "Set default playmode"){		
		@Override
		public void unmarshallToRemarks(UserTransactionAudit audit){
			super.unmarshallToRemarks(audit);
			
			if(audit.getCollectionId() > 0){
	    		audit.setRemark3("" + audit.getCollectionId());
	    	} 
			if(audit.getGreetingId() > 0){
	    		audit.setRemark5("" + audit.getGreetingId());
	    	} 
		}
	},
	SET_CALLER_LIST(102, "Set caller list"){		
		@Override
		public void unmarshallToRemarks(UserTransactionAudit audit){
			super.unmarshallToRemarks(audit);
			
			if(audit.getCollectionId() > 0){
	    		audit.setRemark3("" + audit.getCollectionId());
	    	} 
			if(audit.getGreetingId() > 0){
	    		audit.setRemark5("" + audit.getGreetingId());
	    	} 
		}
	},
	REMOVE_CALLER_LIST(103, "Remove caller list"),
	
	ENABLE_SCHEDULE(105, "Enable schedule"),
	SET_SCHEDULE(106, "Set schedule"){		
		@Override
		public void unmarshallToRemarks(UserTransactionAudit audit){
			super.unmarshallToRemarks(audit);
			
			if(audit.getCollectionId() > 0){
	    		audit.setRemark3("" + audit.getCollectionId());
	    	} 
			if(audit.getGreetingId() > 0){
	    		audit.setRemark5("" + audit.getGreetingId());
	    	} 
		}
	},
	UPDATE_SCHEDULE(107, "Update schedule"),
	DELETE_SCHEDULE(108, "Delete schedule"),
	DISABLE_SCHEDULE(109, "Disable schedule"),
	
	SET_RECURSIVE_SCHEDULE(110, "Set recursive schedule"){		
		@Override
		public void unmarshallToRemarks(UserTransactionAudit audit){
			super.unmarshallToRemarks(audit);
			
			if(audit.getCollectionId() > 0){
	    		audit.setRemark3("" + audit.getCollectionId());
	    	} 
			if(audit.getGreetingId() > 0){
	    		audit.setRemark5("" + audit.getGreetingId());
	    	} 
		}
	},
	UPDATE_RECURSIVE_SCHEDULE(111, "Update recursive schedule"),
	DELETE_RECURSIVE_SCHEDULE(112, "Delete recursive schedule"),
	
	
	SET_PREFIX_PLAYBACK(115, "Set MSISDN prefix playback"),
	UPDATE_PREFIX_PLAYBACK(116, "Update MSISDN prefix playback"),
	DELETE_PREFIX_PLAYBACK(117, "Delete MSISDN prefix playback"),
	ENABLE_PREFIX_PLAYBACK(118, "Enable MSISDN prefix playback"),
	DISABLE_PREFIX_PLAYBACK(119, "Disable MSISDN prefix playback"),
		
	GIFT_INSERTION_ATTEMPT(120, "Send gift attempt"){
		@Override
		public void unmarshallToRemarks(UserTransactionAudit audit){
			super.unmarshallToRemarks(audit);
			if(audit.getGifteeMsisdn() > 0){
	    		audit.setRemark2(String.valueOf(audit.getGifteeMsisdn()));
	    	}
		}
	},
	GIFT_INSERTION(121, "Send gift to gift receiver"){
		@Override
		public void unmarshallToRemarks(UserTransactionAudit audit){
			super.unmarshallToRemarks(audit);
			if(audit.getGifteeMsisdn() > 0){
	    		audit.setRemark2(String.valueOf(audit.getGifteeMsisdn()));
	    	}
		}
	},
	RECEIVE_GIFT_ATTEMPT(122, "Received gift attempt from sender"){
		@Override
		public void unmarshallToRemarks(UserTransactionAudit audit){
			super.unmarshallToRemarks(audit);
			if(audit.getGifteeMsisdn() > 0){
	    		audit.setRemark2(String.valueOf(audit.getGifteeMsisdn()));
	    	}
			if(audit.getGifterMsisdn() > 0){
	    		audit.setRemark6(String.valueOf(audit.getGifterMsisdn()));
	    	}
		}
	},
	RECEIVE_GIFT(123, "Received gift from sender"){
		@Override
		public void unmarshallToRemarks(UserTransactionAudit audit){
			super.unmarshallToRemarks(audit);
			if(audit.getGifteeMsisdn() > 0){
	    		audit.setRemark2(String.valueOf(audit.getGifteeMsisdn()));
	    	}
			if(audit.getGifterMsisdn() > 0){
	    		audit.setRemark6(String.valueOf(audit.getGifterMsisdn()));
	    	}
		}
	},
	
	SUBMIT_GREETING(130, "Submit greeting"){
		@Override
		public void unmarshallToRemarks(UserTransactionAudit audit){
			super.unmarshallToRemarks(audit);
			
			audit.setRemark2(Optional.ofNullable(audit.getUsername()).orElse(null));
		}
	},
	APPROVE_GREETING(131, "Approved greeting"){
		@Override
		public void unmarshallToRemarks(UserTransactionAudit audit){
			super.unmarshallToRemarks(audit);
			audit.setRemark2(Optional.ofNullable(audit.getUsername()).orElse(null));
		}
	},
	REJECT_GREETING(132, "Reject greeting"){
		@Override
		public void unmarshallToRemarks(UserTransactionAudit audit){
			super.unmarshallToRemarks(audit);
			audit.setRemark2(Optional.ofNullable(audit.getUsername()).orElse(null));
		}
	},
	PROVISION_GREETING(133, "Provision greeting (after approval)"){
		@Override
		public void unmarshallToRemarks(UserTransactionAudit audit){
			super.unmarshallToRemarks(audit);
			audit.setRemark2(Optional.ofNullable(audit.getUsername()).orElse(null));
		}
	},
	ENABLE_GREETING(134, "Enable greeting"){
		@Override
		public void unmarshallToRemarks(UserTransactionAudit audit){
			super.unmarshallToRemarks(audit);
			audit.setRemark2(Optional.ofNullable(audit.getUsername()).orElse(null));
		}
	},
	DISABLE_GREETING(135, "Disable greeting"){
		@Override
		public void unmarshallToRemarks(UserTransactionAudit audit){
			super.unmarshallToRemarks(audit);
			audit.setRemark2(Optional.ofNullable(audit.getUsername()).orElse(null));
		}
	},		
	RENEW_GREETING_ATTEMPT(136, "Renew greeting attempt"){
		@Override
		public void unmarshallToRemarks(UserTransactionAudit audit){
			super.unmarshallToRemarks(audit);
			audit.setRemark2(Optional.ofNullable(audit.getUsername()).orElse(null));
		}
	},
	RENEW_GREETING(137, "Renew greeting"){
		@Override
		public void unmarshallToRemarks(UserTransactionAudit audit){
			super.unmarshallToRemarks(audit);
			audit.setRemark2(Optional.ofNullable(audit.getUsername()).orElse(null));
		}
	},
	ACTIVATE_GREETING(138, "Activate greeting"){
		@Override
		public void unmarshallToRemarks(UserTransactionAudit audit){
			super.unmarshallToRemarks(audit);
			audit.setRemark2(Optional.ofNullable(audit.getUsername()).orElse(null));
		}
	},
	DEACTIVATE_GREETING(139, "Deactivate greeting"){
		@Override
		public void unmarshallToRemarks(UserTransactionAudit audit){
			super.unmarshallToRemarks(audit);
			audit.setRemark2(Optional.ofNullable(audit.getUsername()).orElse(null));
		}
	},
	REMOVE_GREETING(140, "Remove greeting"){
		@Override
		public void unmarshallToRemarks(UserTransactionAudit audit){
			super.unmarshallToRemarks(audit);
			audit.setRemark2(Optional.ofNullable(audit.getUsername()).orElse(null));
		}
	},
	SET_DEFAULT_GREETING(141, "Set greeting as default"){
		@Override
		public void unmarshallToRemarks(UserTransactionAudit audit){
			super.unmarshallToRemarks(audit);
			audit.setRemark2(Optional.ofNullable(audit.getUsername()).orElse(null));
		}
	},
	UNSET_DEFAULT_GREETING(142, "Remove greeting as default"){
		@Override
		public void unmarshallToRemarks(UserTransactionAudit audit){
			super.unmarshallToRemarks(audit);
			audit.setRemark2(Optional.ofNullable(audit.getUsername()).orElse(null));
		}
	},
	FORCE_TERMINATE_GREETING(143, "Force terminate greeting"){
		@Override
		public void unmarshallToRemarks(UserTransactionAudit audit){
			super.unmarshallToRemarks(audit);
			audit.setRemark2(Optional.ofNullable(audit.getUsername()).orElse(null));
		}
	},
	REMINDER_RENEW_GREETING(144, "Reminder for renew greeting"){
		@Override
		public void unmarshallToRemarks(UserTransactionAudit audit){
			super.unmarshallToRemarks(audit);
			audit.setRemark2(Optional.ofNullable(audit.getUsername()).orElse(null));
		}
	},
	
	SET_FEATURE_BLACKLIST(150, "Set feature blacklist"){
		@Override
		public void unmarshallToRemarks(UserTransactionAudit audit){
			super.unmarshallToRemarks(audit);
			
	    	audit.setRemark1(String.valueOf(audit.getFeatureId()));
	    	
		}
	},
	DELETE_FEATURE_BLACKLIST(151, "Delete feature blacklist"){
		@Override
		public void unmarshallToRemarks(UserTransactionAudit audit){
			super.unmarshallToRemarks(audit);
			
	    	audit.setRemark2(String.valueOf(audit.getFeatureId()));
	    	
		}
	},
	RESET_AND_REINSERT_FEATURE_BLACKLIST(152, "Reset and Reinsert Feature Blacklist"),
	
	SET_CALLER_GROUP_RESOURCE(160, "Set Caller Group Resource"){		
		@Override
		public void unmarshallToRemarks(UserTransactionAudit audit){
			super.unmarshallToRemarks(audit);
			
			if(audit.getCollectionId() > 0){
	    		audit.setRemark3("" + audit.getCollectionId());
	    	} 
			if(audit.getGreetingId() > 0){
	    		audit.setRemark5("" + audit.getGreetingId());
	    	} 
		}
	},
	UPDATE_CALLER_GROUP_RESOURCE(161, "Update Caller Group Resource"),
	ENABLE_CALLER_GROUP_RESOURCE(162, "Enable Caller Group Resource"),
	DISABLE_CALLER_GROUP_RESOURCE(163, "Disable Caller Group Resource"),
	DELETE_CALLER_GROUP_RESOURCE(164, "Delete Caller Group Resource"),
	
	REQUEST_TAC(170, "Request TAC"),

	CHANGE_PASSWORD(200, "Change password"),
	RESET_PASSWORD(201, "Reset password");
	
	private static final Map<Integer, ActionCode> codeToEnum = new HashMap<>();
	
	private int code;
    private String description;
    
    static{
    	for (ActionCode actionCode : ActionCode.values()) {
			codeToEnum.put(actionCode.code, actionCode);
		}
    }
    
    ActionCode(int code, String description){
    	this.code = code;
    	this.description = description;
    }

	public int getCode() {
		return code;
	}

	public String getDescription() {
		return description;
	}
    
    public void unmarshallToRemarks(UserTransactionAudit audit){
    	audit.setRemark1("" + audit.getRemark1BitFlags());
    	
    	Optional.ofNullable(audit.getArtistName()).filter(s -> !s.isEmpty()).ifPresent(audit::setRemark2);
    	Optional.ofNullable(audit.getCampaignId()).filter(s -> !s.isEmpty()).ifPresent(audit::setRemark3);
    	Optional.ofNullable(audit.getContentId()).filter(s -> !s.isEmpty()).ifPresent(audit::setRemark4);
    	Optional.ofNullable(audit.getInitialCampaignId()).filter(s -> !s.isEmpty()).ifPresent(audit::setRemark5);
    	audit.setRemark6(audit.getCopySourceMsisdn() > 0 ? String.valueOf(audit.getCopySourceMsisdn()) : null);
    }
    
    public void marshallFromRemarks(UserTransactionAudit audit){
    	// Dummy that do nothing
    }
    
    public static ActionCode getActionCode(int code){
    	return codeToEnum.get(code);
    }

}
