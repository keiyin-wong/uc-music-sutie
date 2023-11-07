package com.unified.music.api.exception;

import java.util.HashMap;
import java.util.Map;

public class ApiException extends Exception {

    public enum Metadata {

        FILE_NAME("[fileName]"),
        MSISDN("[msisdn]"),
        TRANSACTION_ID("[transactionId]"),
        ID("[id]"),
        PARENT_ID("[parentId]"),
        RELATED_ID("[relatedId]"),
        NAME("[name]"),
        CODE("[code]"),
        WIDTH("[width]"),
        HEIGHT("[height]"),
        START_DATE("[startDate]"),
        END_DATE("[endDate]"),
        START_HOUR("[startHour]"),
        END_HOUR("[endHour]"),
        START_MINUTE("[startMinute]"),
        END_MINUTE("[endMinute]"),
        START_RANGE("[startRange]"),
        END_RANGE("[endRange]"),
        START_TIME("[startTime]"),
        END_TIME("[endTime]"),
        VALUE("[value]"),
        VALID_VALUES("[validValues]"),
        VALID_FORMAT("[validFormat]"),
        DATE("[date]"),
        ENTITY_NAME("[entityName]"),
        RELATED_ENTITIES("[relatedEntities]");


        private String placeholder;

        Metadata(String placeholder){
            this.placeholder = placeholder;
        }

        public String getPlaceholder() {
            return placeholder;
        }
    }

    private Map<Metadata, String> metadataMap = new HashMap<>();

    public ApiException(){
        super();
    }

    public ApiException(String message){
        super(message);
    }

    public ApiException set(Metadata key, Object value){
        this.metadataMap.put(key, String.valueOf(value));
        return this;
    }

    public Map<Metadata, String> getMetadata(){
        return this.metadataMap;
    }


}
