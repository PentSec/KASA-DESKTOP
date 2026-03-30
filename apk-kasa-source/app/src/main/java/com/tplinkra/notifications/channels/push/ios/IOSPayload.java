package com.tplinkra.notifications.channels.push.ios;

import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.iot.events.Message;
import com.tplinkra.iot.notifications.model.Notification;
import com.tplinkra.notifications.channels.push.IotEvent;
import z3.c;

/* JADX INFO: loaded from: classes7.dex */
public class IOSPayload {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private APS f73491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Notification f73492b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @c("KASAEvent")
    private String f73493c;

    public static class Builder {
    }

    public APS getAps() {
        return this.f73491a;
    }

    public String getKasaEvent() {
        return this.f73493c;
    }

    public Notification getNotification() {
        return this.f73492b;
    }

    public void setAps(APS aps) {
        this.f73491a = aps;
    }

    public void setKasaEvent(String str) {
        this.f73493c = str;
    }

    public void setNotification(Notification notification) {
        this.f73492b = notification;
    }

    public void setKasaEvent(Message message) {
        setKasaEvent(JsonUtils.p(IotEvent.c(message)));
    }
}
