package com.unified.music.api.validator;

public class TimeRangeValidator {

    private static int combineHourMinute(int hour, int minute){
        return (hour * 60) + minute;
    }

    public static boolean isValidTimeRange(int startHour, int startMinute, int endHour, int endMinute){

        int startHourMinute = TimeRangeValidator.combineHourMinute(startHour, startMinute);
        int endHourMinute = TimeRangeValidator.combineHourMinute(endHour, endMinute);

        return endHourMinute > startHourMinute;
    }

    public static boolean isNewTimeRangeWithinExistingTimeRange(int existingStartHour, int existingStartMinute,
                                                                int existingEndHour, int existingEndMinute, int newStartHour, int newStartMinute,
                                                                int newEndHour, int newEndMinute){

        int existingStartHourMinute = TimeRangeValidator.combineHourMinute(existingStartHour, existingStartMinute);
        int existingEndHourMinute = TimeRangeValidator.combineHourMinute(existingEndHour, existingEndMinute);
        int newStartHourMinute = TimeRangeValidator.combineHourMinute(newStartHour, newStartMinute);
        int newEndHourMinute = TimeRangeValidator.combineHourMinute(newEndHour, newEndMinute);

        return (newStartHourMinute < existingEndHourMinute)
                && (newEndHourMinute > existingStartHourMinute);
    }


    public static boolean isTimeWithinTimeRange(int hour, int minute, int startHour, int startMinute,
                                                int endHour, int endMinute){

        int hourMinute = TimeRangeValidator.combineHourMinute(hour, minute);
        int startHourMinute = TimeRangeValidator.combineHourMinute(startHour, startMinute);
        int endHourMinute = TimeRangeValidator.combineHourMinute(endHour, endMinute);

        return (hourMinute >= startHourMinute) && (hourMinute <= endHourMinute);

    }


}
