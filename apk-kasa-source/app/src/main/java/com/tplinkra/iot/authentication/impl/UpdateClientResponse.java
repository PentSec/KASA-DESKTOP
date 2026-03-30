package com.tplinkra.iot.authentication.impl;

import com.tplinkra.iot.authentication.model.Client;
import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class UpdateClientResponse extends Response {
    private Client client;

    public Client getClient() {
        return this.client;
    }

    public void setClient(Client client) {
        this.client = client;
    }
}
