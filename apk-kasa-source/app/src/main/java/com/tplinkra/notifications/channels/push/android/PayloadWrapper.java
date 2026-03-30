package com.tplinkra.notifications.channels.push.android;

import com.google.gson.j;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.notifications.model.Notification;
import com.tplinkra.notifications.channels.push.IotEvent;
import z3.c;

/* JADX INFO: loaded from: classes7.dex */
public class PayloadWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Notification f73476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @c("KASAEvent")
    private String f73477b;

    public String getKasaEvent() {
        return this.f73477b;
    }

    public Notification getNotification() {
        return this.f73476a;
    }

    public void setKasaEvent(String str) {
        this.f73477b = str;
    }

    public void setNotification(Notification notification) {
        this.f73476a = notification;
    }

    public void setKasaEvent(IotEvent<j> iotEvent) {
        this.f73477b = Utils.A0(iotEvent);
    }
}
