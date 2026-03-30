package com.tplinkra.kasacare.v3.impl;

import com.tplinkra.kasacare.v3.model.KCPaymentProfile;

/* JADX INFO: loaded from: classes7.dex */
public class KCUpdateAccountRequest extends KCRequest {
    private KCPaymentProfile account;

    public KCPaymentProfile getAccount() {
        return this.account;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "updateAccount";
    }

    public void setAccount(KCPaymentProfile kCPaymentProfile) {
        this.account = kCPaymentProfile;
    }
}
