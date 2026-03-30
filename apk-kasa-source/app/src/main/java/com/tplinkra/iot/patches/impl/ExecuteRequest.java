package com.tplinkra.iot.patches.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class ExecuteRequest extends Request {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72936a;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "execute";
    }

    public String getPatch() {
        return this.f72936a;
    }

    public void setPatch(String str) {
        this.f72936a = str;
    }
}
