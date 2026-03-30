package com.tplink.libbasenetwork.bean;

import java.io.Serializable;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class KasaUDPDevice implements Serializable {

    @c("deviceId")
    protected String deviceId;

    @c("mac")
    protected String mac;

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getMac() {
        return this.mac;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setMac(String str) {
        this.mac = str;
    }
}
