package com.unified.music.api.validator;

import java.util.Date;

public class DateRangeValidator {

    public static boolean isValidDateRange(Date startDate, Date endDate){

        if(startDate == null || endDate == null){
            return false;
        }

        return endDate.after(startDate);
    }

    public static boolean isNewDateRangeWithinExistingDateRange(Date existingStartDate, Date existingEndDate, Date newStartDate, Date newEndDate){

        if(existingStartDate == null || existingEndDate == null || newStartDate == null || newEndDate == null){
            return false;
        }

        return (newStartDate.before(existingEndDate)) && (newEndDate.after(existingStartDate));
    }

    public static boolean isDateWithinDateRange(Date date, Date startDate, Date endDate){

        if(date == null || startDate == null || endDate == null){
            return false;
        }

        return (!date.before(startDate)) && (!date.after(endDate));
    }

}
