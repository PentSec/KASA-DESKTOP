package com.tplinkra.legalese.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveDeploymentRequest extends Request {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f73250id;

    public Long getId() {
        return this.f73250id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "retrieveDeployment";
    }

    public void setId(Long l11) {
        this.f73250id = l11;
    }
}
