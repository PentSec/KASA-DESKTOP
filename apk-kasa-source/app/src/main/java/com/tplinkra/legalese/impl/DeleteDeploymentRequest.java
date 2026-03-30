package com.tplinkra.legalese.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class DeleteDeploymentRequest extends Request {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f73241id;

    public Long getId() {
        return this.f73241id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "deleteDeployment";
    }

    public void setId(Long l11) {
        this.f73241id = l11;
    }
}
