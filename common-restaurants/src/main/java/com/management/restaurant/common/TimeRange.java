package com.management.restaurant.common;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;

public class TimeRange {
    private int dayOfWeek; // 1 for Sunday, 2 for Monday, ..., 7 for Saturday
    private int openingTime;
    private int closingTime;

    public TimeRange() {
    }

    public TimeRange(int dayOfWeek, int openingHour, int openingMinute, int closingHour, int closingMinute) {
        this(dayOfWeek, openingHour * 100 + openingMinute, closingHour * 100 + closingMinute);
    }

    public TimeRange(int dayOfWeek, int openingTime, int closingTime) {
        this.dayOfWeek = dayOfWeek;
        this.openingTime = openingTime;
        this.closingTime = closingTime;
    }

    // Getters and Setters
    public int getDayOfWeek() {
        return dayOfWeek;
    }
    public void setDayOfWeek(int dayOfWeek) {
        this.dayOfWeek = dayOfWeek;
    }
    public int getOpeningTime() {
        return openingTime;
    }
    public void setOpeningTime(int openingTime) {
        this.openingTime = openingTime;
    }
    public int getClosingTime() {
        return closingTime;
    }
    public void setClosingTime(int closingTime) {
        this.closingTime = closingTime;
    }
    @Override
    public boolean equals(Object other) {
        return EqualsBuilder.reflectionEquals(this, other);
    }   
    @Override
    public int hashCode() {
        return HashCodeBuilder.reflectionHashCode(this);
    }
}
