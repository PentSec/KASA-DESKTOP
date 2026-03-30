package com.tplinkra.cache.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes4.dex */
public class DeleteRequest extends Request {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72140b;

    public String getKey() {
        return this.f72139a;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "delete";
    }

    public String getValue() {
        return this.f72140b;
    }

    public void setKey(String str) {
        this.f72139a = str;
    }

    public void setValue(String str) {
        this.f72140b = str;
    }
}
