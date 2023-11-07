package com.unified.music.api.utils;

import com.unified.music.api.constants.MusicSuiteConstants;
import com.unified.music.api.exception.ApiException;
import com.unified.music.api.exception.fail.DateInvalidFormatException;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.lang3.time.FastDateFormat;
import org.springframework.beans.factory.annotation.Value;

public class DateConverter {

    private static Date convertStringToDate(String str, FastDateFormat sdf) throws ApiException {

        if(str == null){
            throw new DateInvalidFormatException()
                    .set(ApiException.Metadata.VALUE, str)
                    .set(ApiException.Metadata.VALID_FORMAT, sdf.getPattern());
        }
        else {

            Date parsed = null;

            try {
                parsed = sdf.parse(str);
            } catch(Exception e){
                throw new DateInvalidFormatException()
                        .set(ApiException.Metadata.VALUE, str)
                        .set(ApiException.Metadata.VALID_FORMAT, sdf.getPattern());
            }
            return parsed;

        }

    }

    public static Date convertStringToDateWithDateFormat(String date) throws ApiException {
        return DateConverter.convertStringToDate(date, MusicSuiteConstants.DATE_FORMAT);
    }

    public static Date convertStringToDateWithDatetimeFormat(String datetime) throws ApiException {
        return DateConverter.convertStringToDate(datetime, MusicSuiteConstants.DATETIME_FORMAT);
    }


    public static Date convertStringToDateWithTimestampFormat(String timestamp) throws ApiException {
        return DateConverter.convertStringToDate(timestamp, MusicSuiteConstants.TIMESTAMP_FORMAT);
    }

    public static Date convertStringToDateWithTimeFormat(String time) throws ApiException {
        return DateConverter.convertStringToDate(time, MusicSuiteConstants.TIME_FORMAT);
    }
    
    public static Date convertStringToDateWithUpsDateTimeFormat(String datetime) throws ApiException {
    	return DateConverter.convertStringToDate(datetime, MusicSuiteConstants.UPS_JSON_DATETIME_FORMAT);
    }


    private static String convertDateToString(Date date, FastDateFormat sdf) {
        return sdf.format(date);
    }

    public static String convertDateToStringWithDateFormat(Date date) {
        return DateConverter.convertDateToString(date, MusicSuiteConstants.DATE_FORMAT);
    }

    public static String convertDateToStringWithDatetimeFormat(Date datetime) {
        return DateConverter.convertDateToString(datetime, MusicSuiteConstants.DATETIME_FORMAT);
    }


    public static String convertDateToStringWithTimestampFormat(Date timestamp) {
        return DateConverter.convertDateToString(timestamp, MusicSuiteConstants.TIMESTAMP_FORMAT);
    }

    public static String convertDateToStringWithTimeFormat(Date time) {
        return DateConverter.convertDateToString(time, MusicSuiteConstants.TIME_FORMAT);
    }
    
    public static String convertDateToStringWithUpsDateTimeFormat(Date datetime) {
    	return DateConverter.convertDateToString(datetime, MusicSuiteConstants.UPS_JSON_DATETIME_FORMAT);
    }

}
