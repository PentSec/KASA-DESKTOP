package com.tplinkra.iot.events.data;

import com.tplinkra.iot.authentication.model.Integration;

/* JADX INFO: loaded from: classes7.dex */
public class AccountEventData extends EventData {
    private Integration integration;

    public Integration getIntegration() {
        return this.integration;
    }

    public void setIntegration(Integration integration) {
        this.integration = integration;
    }
}
