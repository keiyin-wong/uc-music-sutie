package com.unified.music.api.beanparam.recursiveschedule;

import io.swagger.annotations.ApiParam;
import lombok.ToString;

import javax.ws.rs.DefaultValue;
import javax.ws.rs.FormParam;

@ToString
public class RecursiveSchedulePartBeanParam {

    @ApiParam(required = true, value = "1 - Monday, up to 7 - Sunday")
    @FormParam("dayOfWeek")
    private Integer dayOfWeek;

    @ApiParam(required = false, value = "Start time in format of hh:mm, ie. '20:30' for 8:30pm")
    @FormParam("startTime") @DefaultValue("00:00")
    private String startTime;

    @ApiParam(required = false, value = "End time in format of hh:mm, ie. '20:30' for 8:30pm")
    @FormParam("endTime") @DefaultValue("23:59")
    private String endTime;

	public Integer getDayOfWeek() {
		return dayOfWeek;
	}

	public String getStartTime() {
		return startTime;
	}

	public String getEndTime() {
		return endTime;
	}

	public void setDayOfWeek(Integer dayOfWeek) {
		this.dayOfWeek = dayOfWeek;
	}

	public void setStartTime(String startTime) {
		this.startTime = startTime;
	}

	public void setEndTime(String endTime) {
		this.endTime = endTime;
	}

}
