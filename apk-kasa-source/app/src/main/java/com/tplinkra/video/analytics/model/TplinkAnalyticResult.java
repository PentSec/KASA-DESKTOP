package com.tplinkra.video.analytics.model;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class TplinkAnalyticResult {
    private List<TplinkAnalyticsResultObject> objects;
    private String timestamp;
    private Double videotime;

    public List<TplinkAnalyticsResultObject> getObjects() {
        return this.objects;
    }

    public String getTimestamp() {
        return this.timestamp;
    }

    public Double getVideotime() {
        return this.videotime;
    }

    public void setObjects(List<TplinkAnalyticsResultObject> list) {
        this.objects = list;
    }

    public void setTimestamp(String str) {
        this.timestamp = str;
    }

    public void setVideotime(Double d11) {
        this.videotime = d11;
    }
}
