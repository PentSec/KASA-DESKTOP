package com.tplinkra.iot.authentication.impl;

import com.tplinkra.iot.authentication.model.LinkedAccount;
import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class CreateLinkedAccountResponse extends Response {
    private LinkedAccount linkedAccount;

    public LinkedAccount getLinkedAccount() {
        return this.linkedAccount;
    }

    public void setLinkedAccount(LinkedAccount linkedAccount) {
        this.linkedAccount = linkedAccount;
    }
}
