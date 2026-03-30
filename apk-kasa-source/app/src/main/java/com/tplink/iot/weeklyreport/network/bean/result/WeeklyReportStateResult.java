package com.tplink.iot.weeklyreport.network.bean.result;

import z3.c;

/* JADX INFO: loaded from: classes5.dex */
public class WeeklyReportStateResult {

    @c("agreeStatus")
    private int agreeStatus;

    @c("featureEnabled")
    private boolean featureEnable;

    @c("isCanary")
    private int isCanary;

    @c("isTapoCareActive")
    private int isTapoCareActive;

    public int getAgreeStatus() {
        return this.agreeStatus;
    }

    public int getIsCanary() {
        return this.isCanary;
    }

    public int getIsTapoCareActive() {
        return this.isTapoCareActive;
    }

    public boolean isFeatureEnable() {
        return this.featureEnable;
    }

    public void setAgreeStatus(int i11) {
        this.agreeStatus = i11;
    }

    public void setFeatureEnable(boolean z11) {
        this.featureEnable = z11;
    }

    public void setIsCanary(int i11) {
        this.isCanary = i11;
    }

    public void setIsTapoCareActive(int i11) {
        this.isTapoCareActive = i11;
    }

    public String toString() {
        return "WeeklyReportStateResult{isCanary=" + this.isCanary + ", isTapoCareActive=" + this.isTapoCareActive + ", featureEnable=" + this.featureEnable + ", agreeStatus=" + this.agreeStatus + '}';
    }
}
