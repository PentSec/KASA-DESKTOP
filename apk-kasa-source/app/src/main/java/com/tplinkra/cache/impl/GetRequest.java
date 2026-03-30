package com.tplinkra.cache.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes4.dex */
public class GetRequest extends Request {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f72143b;

    public String getKey() {
        return this.f72142a;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "get";
    }

    public void setKey(String str) {
        this.f72142a = str;
    }

    public void setStringType(boolean z11) {
        this.f72143b = z11;
    }
}
