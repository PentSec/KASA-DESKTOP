package com.tplinkra.legalese.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.legalese.model.Deployment;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveDeploymentResponse extends Response {
    private Deployment deployment;

    public Deployment getDeployment() {
        return this.deployment;
    }

    public void setDeployment(Deployment deployment) {
        this.deployment = deployment;
    }
}
