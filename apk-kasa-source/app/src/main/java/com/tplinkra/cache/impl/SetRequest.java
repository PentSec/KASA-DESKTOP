package com.tplinkra.cache.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes4.dex */
public class SetRequest extends Request {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72153b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f72154c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f72155d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Integer f72156e;

    public Integer getExpirationSec() {
        return this.f72156e;
    }

    public String getKey() {
        return this.f72152a;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "set";
    }

    public String getValue() {
        return this.f72153b;
    }

    public void setExpirationSec(Integer num) {
        this.f72156e = num;
    }

    public void setKey(String str) {
        this.f72152a = str;
    }

    public void setSetIfExist(boolean z11) {
        this.f72154c = z11;
    }

    public void setSetIfNotExist(boolean z11) {
        this.f72155d = z11;
    }

    public void setValue(String str) {
        this.f72153b = str;
    }
}
