package com.tplink.iot.cloud.bean.cloudvideo.params;

import java.util.List;
import z3.c;

/* JADX INFO: loaded from: classes4.dex */
public class CloudVideoShareParam {

    @c("events")
    private List<CloudVideoEvent> events;

    @c("expireTtlSeconds")
    private Long expireTtlSeconds;

    @c("password")
    private String password;

    public CloudVideoShareParam() {
    }

    public List<CloudVideoEvent> getEvents() {
        return this.events;
    }

    public Long getExpireTtlSeconds() {
        return this.expireTtlSeconds;
    }

    public String getPassword() {
        return this.password;
    }

    public void setEvents(List<CloudVideoEvent> list) {
        this.events = list;
    }

    public void setExpireTtlSeconds(Long l11) {
        this.expireTtlSeconds = l11;
    }

    public void setPassword(String str) {
        this.password = str;
    }

    public CloudVideoShareParam(List<CloudVideoEvent> list, String str, Long l11) {
        this.events = list;
        this.password = str;
        this.expireTtlSeconds = l11;
    }
}
