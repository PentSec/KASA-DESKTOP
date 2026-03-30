package com.tplinkra.iot.authentication.impl;

import com.tplinkra.iot.authentication.model.IntegrationState;
import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveIntegrationStateResponse extends Response {
    private IntegrationState integrationState;

    public IntegrationState getIntegrationState() {
        return this.integrationState;
    }

    public void setIntegrationState(IntegrationState integrationState) {
        this.integrationState = integrationState;
    }
}
