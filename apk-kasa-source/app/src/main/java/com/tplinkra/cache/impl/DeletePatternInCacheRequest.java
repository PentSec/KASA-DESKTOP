package com.tplinkra.cache.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes4.dex */
public class DeletePatternInCacheRequest extends Request {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f72136c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String[] f72137d;

    public String[] getArgs() {
        return this.f72137d;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "deletePatternInCache";
    }

    public String getPattern() {
        return this.f72134a;
    }

    public String getPatternId() {
        return this.f72136c;
    }

    public String getProvider() {
        return this.f72135b;
    }

    public void setArgs(String... strArr) {
        this.f72137d = strArr;
    }

    public void setPattern(String str) {
        this.f72134a = str;
    }

    public void setPatternId(String str) {
        this.f72136c = str;
    }

    public void setProvider(String str) {
        this.f72135b = str;
    }
}
