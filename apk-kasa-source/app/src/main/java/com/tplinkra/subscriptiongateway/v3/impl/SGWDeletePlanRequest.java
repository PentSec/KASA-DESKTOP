package com.tplinkra.subscriptiongateway.v3.impl;

/* JADX INFO: loaded from: classes7.dex */
public class SGWDeletePlanRequest extends SGWRequest {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f73626id;

    public String getId() {
        return this.f73626id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "deletePlan";
    }

    public void setId(String str) {
        this.f73626id = str;
    }
}
