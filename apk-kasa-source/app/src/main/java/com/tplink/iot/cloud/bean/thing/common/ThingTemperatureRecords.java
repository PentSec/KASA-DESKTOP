package com.tplink.iot.cloud.bean.thing.common;

import java.util.List;
import z3.c;

/* JADX INFO: loaded from: classes4.dex */
public class ThingTemperatureRecords {

    @c("current_temp")
    private float currentTemp;

    @c("local_time")
    private long localTime;
    private List<Integer> today;

    @c("today_status")
    private List<Integer> todayStatus;
    private List<Integer> yesterday;

    @c("yesterday_status")
    private List<Integer> yesterdayStatus;

    public float getCurrentTemp() {
        return this.currentTemp;
    }

    public long getLocalTime() {
        return this.localTime;
    }

    public List<Integer> getToday() {
        return this.today;
    }

    public List<Integer> getTodayStatus() {
        return this.todayStatus;
    }

    public List<Integer> getYesterday() {
        return this.yesterday;
    }

    public List<Integer> getYesterdayStatus() {
        return this.yesterdayStatus;
    }

    public void setCurrentTemp(float f11) {
        this.currentTemp = f11;
    }

    public void setLocalTime(long j11) {
        this.localTime = j11;
    }

    public void setToday(List<Integer> list) {
        this.today = list;
    }

    public void setTodayStatus(List<Integer> list) {
        this.todayStatus = list;
    }

    public void setYesterday(List<Integer> list) {
        this.yesterday = list;
    }

    public void setYesterdayStatus(List<Integer> list) {
        this.yesterdayStatus = list;
    }
}
