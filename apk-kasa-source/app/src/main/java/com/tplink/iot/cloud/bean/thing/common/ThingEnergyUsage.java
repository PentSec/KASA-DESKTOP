package com.tplink.iot.cloud.bean.thing.common;

import java.util.List;
import z3.c;

/* JADX INFO: loaded from: classes4.dex */
public class ThingEnergyUsage {

    @c("current_power")
    private int currentPower;

    @c("local_time")
    private String localTime;

    @c("month_energy")
    private int monthEnergy;

    @c("month_runtime")
    private int monthRuntime;
    private List<Integer> past1y;
    private List<Integer> past24h;
    private List<Integer> past30d;

    @c("past7_runtime")
    private int past7Runtime;
    private List<List<Integer>> past7d;

    @c("today_energy")
    private int todayEnergy;

    @c("today_runtime")
    private int todayRuntime;

    public int getCurrentPower() {
        return this.currentPower;
    }

    public String getLocalTime() {
        return this.localTime;
    }

    public int getMonthEnergy() {
        return this.monthEnergy;
    }

    public int getMonthRuntime() {
        return this.monthRuntime;
    }

    public List<Integer> getPast1y() {
        return this.past1y;
    }

    public List<Integer> getPast24h() {
        return this.past24h;
    }

    public List<Integer> getPast30d() {
        return this.past30d;
    }

    public int getPast7Runtime() {
        return this.past7Runtime;
    }

    public List<List<Integer>> getPast7d() {
        return this.past7d;
    }

    public int getTodayEnergy() {
        return this.todayEnergy;
    }

    public int getTodayRuntime() {
        return this.todayRuntime;
    }

    public void setCurrentPower(int i11) {
        this.currentPower = i11;
    }

    public void setLocalTime(String str) {
        this.localTime = str;
    }

    public void setMonthEnergy(int i11) {
        this.monthEnergy = i11;
    }

    public void setMonthRuntime(int i11) {
        this.monthRuntime = i11;
    }

    public void setPast1y(List<Integer> list) {
        this.past1y = list;
    }

    public void setPast24h(List<Integer> list) {
        this.past24h = list;
    }

    public void setPast30d(List<Integer> list) {
        this.past30d = list;
    }

    public void setPast7Runtime(int i11) {
        this.past7Runtime = i11;
    }

    public void setPast7d(List<List<Integer>> list) {
        this.past7d = list;
    }

    public void setTodayEnergy(int i11) {
        this.todayEnergy = i11;
    }

    public void setTodayRuntime(int i11) {
        this.todayRuntime = i11;
    }
}
