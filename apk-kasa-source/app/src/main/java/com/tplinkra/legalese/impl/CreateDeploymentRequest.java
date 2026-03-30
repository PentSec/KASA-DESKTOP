package com.tplinkra.legalese.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.legalese.model.Deployment;

/* JADX INFO: loaded from: classes7.dex */
public class CreateDeploymentRequest extends Request {
    private Deployment deployment;

    public Deployment getDeployment() {
        return this.deployment;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "createDeployment";
    }

    public void setDeployment(Deployment deployment) {
        this.deployment = deployment;
    }
}
