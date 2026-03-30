package com.tplink.iot.cloud.bean.thing.params;

/* JADX INFO: loaded from: classes4.dex */
public class ThingHistoryDataReportParams {
    private String emailAddress;
    private Long endTimestamp;
    private Integer interval;
    private String lang;
    private Long startTimestamp;

    public ThingHistoryDataReportParams() {
    }

    public String getEmailAddress() {
        return this.emailAddress;
    }

    public Long getEndTimestamp() {
        return this.endTimestamp;
    }

    public Integer getInterval() {
        return this.interval;
    }

    public String getLang() {
        return this.lang;
    }

    public Long getStartTimestamp() {
        return this.startTimestamp;
    }

    public void setEmailAddress(String str) {
        this.emailAddress = str;
    }

    public void setEndTimestamp(Long l11) {
        this.endTimestamp = l11;
    }

    public void setInterval(Integer num) {
        this.interval = num;
    }

    public void setLang(String str) {
        this.lang = str;
    }

    public void setStartTimestamp(Long l11) {
        this.startTimestamp = l11;
    }

    public ThingHistoryDataReportParams(String str, String str2) {
        this.emailAddress = str;
        this.lang = str2;
    }

    public ThingHistoryDataReportParams(String str, String str2, long j11, long j12, int i11) {
        this.emailAddress = str;
        this.lang = str2;
        this.startTimestamp = Long.valueOf(j11);
        this.endTimestamp = Long.valueOf(j12);
        this.interval = Integer.valueOf(i11);
    }
}
