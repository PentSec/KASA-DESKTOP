package com.tplink.cloud.bean.webservice.params;

import com.google.gson.j;
import z3.c;

/* JADX INFO: loaded from: classes3.dex */
public class DataCollectEventBean {

    @c("ct")
    private long currentTime;

    @c("eid")
    private String eventId;

    @c("ep")
    private j eventParams;

    @c("pvi")
    private String pageViewId;

    @c("usi")
    private String userId;

    public long getCurrentTime() {
        return this.currentTime;
    }

    public String getEventId() {
        return this.eventId;
    }

    public j getEventParams() {
        return this.eventParams;
    }

    public String getPageViewId() {
        return this.pageViewId;
    }

    public String getUserId() {
        return this.userId;
    }

    public void setCurrentTime(long j11) {
        this.currentTime = j11;
    }

    public void setEventId(String str) {
        this.eventId = str;
    }

    public void setEventParams(j jVar) {
        this.eventParams = jVar;
    }

    public void setPageViewId(String str) {
        this.pageViewId = str;
    }

    public void setUserId(String str) {
        this.userId = str;
    }
}
