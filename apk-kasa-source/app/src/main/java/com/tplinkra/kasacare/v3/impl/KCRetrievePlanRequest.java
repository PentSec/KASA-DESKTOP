package com.tplinkra.kasacare.v3.impl;

/* JADX INFO: loaded from: classes7.dex */
public class KCRetrievePlanRequest extends KCRequest {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f73109id;
    private Boolean includeOptionalFeatures;

    public String getId() {
        return this.f73109id;
    }

    public Boolean getIncludeOptionalFeatures() {
        return this.includeOptionalFeatures;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "retrievePlan";
    }

    public void setId(String str) {
        this.f73109id = str;
    }

    public void setIncludeOptionalFeatures(Boolean bool) {
        this.includeOptionalFeatures = bool;
    }
}
