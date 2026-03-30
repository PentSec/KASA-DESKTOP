package com.tplinkra.iot.common.utils;

import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class HealthCheckResponse extends Response {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Integer f72748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72749b;

    public String getDescription() {
        return this.f72749b;
    }

    public Integer getStatus() {
        return this.f72748a;
    }

    public void setDescription(String str) {
        this.f72749b = str;
    }

    public void setStatus(Integer num) {
        this.f72748a = num;
    }
}
