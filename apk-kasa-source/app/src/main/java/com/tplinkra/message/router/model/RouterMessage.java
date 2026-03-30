package com.tplinkra.message.router.model;

import com.tplinkra.iot.IOTContext;

/* JADX INFO: loaded from: classes7.dex */
public abstract class RouterMessage {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f73305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f73306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f73307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f73308d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private IOTContext f73309e;

    public String getId() {
        return this.f73305a;
    }

    public IOTContext getIotContext() {
        return this.f73309e;
    }

    public String getSourceRegion() {
        return this.f73307c;
    }

    public String getTargetRegion() {
        return this.f73308d;
    }

    public String getType() {
        return this.f73306b;
    }

    public void setId(String str) {
        this.f73305a = str;
    }

    public void setIotContext(IOTContext iOTContext) {
        this.f73309e = iOTContext;
    }

    public void setSourceRegion(String str) {
        this.f73307c = str;
    }

    public void setTargetRegion(String str) {
        this.f73308d = str;
    }

    public void setType(String str) {
        this.f73306b = str;
    }
}
