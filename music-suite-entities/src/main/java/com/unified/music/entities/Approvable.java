package com.unified.music.entities;

import java.util.HashMap;
import java.util.Map;
import org.apache.commons.lang3.StringUtils;
import io.swagger.annotations.ApiModelProperty;

public interface Approvable {

    enum ApprovalStatus {

    	INCOMPLETE(-1, "Incomplete"),
        PENDING(0, "Pending"),
        APPROVED(1, "Approved"),
        REJECTED(2, "Rejected"),
        REJECTED_AND_EDITED(3, "Rejected and edited"),
    	APPROVED_AND_EDITED(4, "Approved and edited"),
    	OUTDATED_DRAFT(5, "Outdated draft"),
    	REJECTED_AND_ARCHIVED(6, "Rejected and archive"),
    	APPROVED_AND_ARCHIVED(7,"Approved and archive");

        private int value;
        private String description;
        
        private static final Map<Integer, ApprovalStatus> codeToEnum = new HashMap<>();
        private static final Map<String, ApprovalStatus> nameToEnum = new HashMap<>();
        
        static {       	
        	for (ApprovalStatus status : ApprovalStatus.values()) {
				codeToEnum.put(status.getValue(), status);
				nameToEnum.put(status.toString(), status);
			}
        }

        ApprovalStatus(int value, String description){
            this.value = value;
            this.description = description;
        }

        public int getValue() {
            return value;
        }

        public String getDescription(){
            return description;
        }

        public static ApprovalStatus getEnumFromString(String strApprovalStatus){
        	
        	boolean isValue = StringUtils.isNumeric(strApprovalStatus);
        	
        	if(isValue) {
        		return getEnumByValue(Integer.parseInt(strApprovalStatus));
        	}else {
        		 ApprovalStatus actual = null;

                 if(strApprovalStatus != null){                
                         actual = nameToEnum.get(strApprovalStatus.trim().toUpperCase()) ;      		
                 }

                 return actual;
        	}         

        }
        
        public static ApprovalStatus getEnumByValue(int value){

            ApprovalStatus actual = null;
             
            actual = codeToEnum.get(value) ;      		
            
            return actual;

        }

    }

    public void setApprovalStatus(ApprovalStatus approvalStatus);

    @ApiModelProperty(required = true)
    public ApprovalStatus getApprovalStatus();

    @ApiModelProperty(required = true)
    public String getApprovalStatusDescription();

}
