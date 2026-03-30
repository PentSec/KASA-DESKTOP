package com.tplinkra.kasacare.v3.impl;

/* JADX INFO: loaded from: classes7.dex */
public class KCDeletePlanRequest extends KCRequest {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f73108id;

    public String getId() {
        return this.f73108id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "deletePlan";
    }

    public void setId(String str) {
        this.f73108id = str;
    }
}
