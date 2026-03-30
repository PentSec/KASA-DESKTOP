package com.tplinkra.accountfeatures.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes4.dex */
public class RetrieveAccountFeaturesRequest extends Request {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72077a;

    public String getDeviceId() {
        return this.f72077a;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "retrieveAccountFeatures";
    }

    public void setDeviceId(String str) {
        this.f72077a = str;
    }
}
