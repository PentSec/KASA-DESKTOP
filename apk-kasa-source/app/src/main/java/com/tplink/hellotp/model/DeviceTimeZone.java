package com.tplink.hellotp.model;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceTimeZone {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f21627a = 5;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f21628b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f21629c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f21630d = -1;

    public int getDes_offset() {
        return this.f21630d;
    }

    public int getIndex() {
        return this.f21627a;
    }

    public String getOffsetStr() {
        return this.f21629c;
    }

    public String getZoneStr() {
        return this.f21628b;
    }

    public void setDes_offset(int i11) {
        this.f21630d = i11;
    }

    public void setIndex(int i11) {
        this.f21627a = i11;
    }

    public void setOffsetStr(String str) {
        this.f21629c = str;
    }

    public void setZoneStr(String str) {
        this.f21628b = str;
    }
}
