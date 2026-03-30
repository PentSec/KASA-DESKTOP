package com.tplink.tdp.bean;

import com.tplink.tdp.tlv.adapter.IPAdapter;
import ge0.a;
import ge0.c;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseTDPDevice {

    /* JADX INFO: renamed from: ip, reason: collision with root package name */
    @a(IPAdapter.class)
    @c(1)
    protected String f71902ip;

    @c(2)
    protected String mac;

    public String getIp() {
        return this.f71902ip;
    }

    public String getMac() {
        return this.mac;
    }

    public void setIp(String str) {
        this.f71902ip = str;
    }

    public void setMac(String str) {
        this.mac = str;
    }
}
