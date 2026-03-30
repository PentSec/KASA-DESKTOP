package com.tplinkra.iot.authentication.impl;

import com.tplinkra.iot.authentication.model.Integration;
import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveIntegrationResponse extends Response {
    private Integration integration;

    public Integration getIntegration() {
        return this.integration;
    }

    public void setIntegration(Integration integration) {
        this.integration = integration;
    }
}
