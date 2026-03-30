package com.tplink.iot.dailysummary.network.bean.common;

/* JADX INFO: loaded from: classes4.dex */
public class SummaryConfig {
    public static final String STRATEGE_BASIC = "basic";
    public static final String STRATEGE_SMART = "smart";
    private boolean auto;
    private String deviceId;
    private boolean notify;
    private String strategy;
    private String timezone;

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getStrategy() {
        return this.strategy;
    }

    public String getTimezone() {
        return this.timezone;
    }

    public boolean isAuto() {
        return this.auto;
    }

    public boolean isNotify() {
        return this.notify;
    }

    public void setAuto(boolean z11) {
        this.auto = z11;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setNotify(boolean z11) {
        this.notify = z11;
    }

    public void setStrategy(String str) {
        this.strategy = str;
    }

    public void setTimezone(String str) {
        this.timezone = str;
    }

    public String toString() {
        return "SummaryConfig{auto=" + this.auto + ", strategy='" + this.strategy + "', deviceId='" + this.deviceId + "', timezone='" + this.timezone + "', notify=" + this.notify + '}';
    }
}
