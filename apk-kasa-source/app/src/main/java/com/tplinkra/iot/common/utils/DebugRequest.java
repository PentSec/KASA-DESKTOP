package com.tplinkra.iot.common.utils;

import com.google.gson.j;
import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class DebugRequest extends Request {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private j f72746b;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "debug";
    }

    public j getParams() {
        return this.f72746b;
    }

    public String getService() {
        return this.f72745a;
    }

    public void setParams(j jVar) {
        this.f72746b = jVar;
    }

    public void setService(String str) {
        this.f72745a = str;
    }
}
