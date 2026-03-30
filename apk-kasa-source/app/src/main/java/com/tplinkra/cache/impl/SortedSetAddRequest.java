package com.tplinkra.cache.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes4.dex */
public class SortedSetAddRequest extends Request {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Double f72159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f72160c;

    public String getKey() {
        return this.f72158a;
    }

    public String getMember() {
        return this.f72160c;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "sortedSetAdd";
    }

    public Double getScore() {
        return this.f72159b;
    }

    public void setKey(String str) {
        this.f72158a = str;
    }

    public void setMember(String str) {
        this.f72160c = str;
    }

    public void setScore(Double d11) {
        this.f72159b = d11;
    }
}
