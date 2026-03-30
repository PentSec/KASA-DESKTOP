package com.tplinkra.iot.devices.common;

import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class GetTimeResponse extends Response {
    Integer day;
    Integer hour;
    Integer minutes;
    Integer month;
    Integer seconds;
    Integer year;

    public Integer getDay() {
        return this.day;
    }

    public Integer getHour() {
        return this.hour;
    }

    public Integer getMinutes() {
        return this.minutes;
    }

    public Integer getMonth() {
        return this.month;
    }

    public Integer getSeconds() {
        return this.seconds;
    }

    public Integer getYear() {
        return this.year;
    }

    public void setDay(Integer num) {
        this.day = num;
    }

    public void setHour(Integer num) {
        this.hour = num;
    }

    public void setMinutes(Integer num) {
        this.minutes = num;
    }

    public void setMonth(Integer num) {
        this.month = num;
    }

    public void setSeconds(Integer num) {
        this.seconds = num;
    }

    public void setYear(Integer num) {
        this.year = num;
    }
}
