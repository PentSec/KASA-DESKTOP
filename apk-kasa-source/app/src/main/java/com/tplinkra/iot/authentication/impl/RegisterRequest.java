package com.tplinkra.iot.authentication.impl;

import com.tplinkra.iot.authentication.model.Client;
import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class RegisterRequest extends Request {
    private Client client;

    public Client getClient() {
        return this.client;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "register";
    }

    public void setClient(Client client) {
        this.client = client;
    }
}
