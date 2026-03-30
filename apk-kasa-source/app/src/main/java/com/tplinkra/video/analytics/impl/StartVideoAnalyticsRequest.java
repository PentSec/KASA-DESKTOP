package com.tplinkra.video.analytics.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class StartVideoAnalyticsRequest extends Request {
    private Long accountId;
    private String deviceId;
    private String eventId;
    private String streamUrl;

    public Long getAccountId() {
        return this.accountId;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getEventId() {
        return this.eventId;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "startVideoAnalytics";
    }

    public String getStreamUrl() {
        return this.streamUrl;
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setEventId(String str) {
        this.eventId = str;
    }

    public void setStreamUrl(String str) {
        this.streamUrl = str;
    }
}
