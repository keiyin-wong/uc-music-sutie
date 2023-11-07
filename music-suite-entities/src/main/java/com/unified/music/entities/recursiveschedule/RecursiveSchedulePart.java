package com.unified.music.entities.recursiveschedule;

import java.sql.Time;
import java.util.Calendar;

import io.swagger.annotations.ApiModel;
import lombok.ToString;

@ApiModel
@ToString
public class RecursiveSchedulePart {

    public static final int MIN_DAY_OF_WEEK = Calendar.SUNDAY;
    public static final int MAX_DAY_OF_WEEK = Calendar.SATURDAY;

    private long id;
    private int dayOfWeek;
    private Time startTime;
    private Time endTime;
	public long getId() {
		return id;
	}
	public int getDayOfWeek() {
		return dayOfWeek;
	}
	public Time getStartTime() {
		return startTime;
	}
	public Time getEndTime() {
		return endTime;
	}
	public void setId(long id) {
		this.id = id;
	}
	public void setDayOfWeek(int dayOfWeek) {
		this.dayOfWeek = dayOfWeek;
	}
	public void setStartTime(Time startTime) {
		this.startTime = startTime;
	}
	public void setEndTime(Time endTime) {
		this.endTime = endTime;
	}
}
