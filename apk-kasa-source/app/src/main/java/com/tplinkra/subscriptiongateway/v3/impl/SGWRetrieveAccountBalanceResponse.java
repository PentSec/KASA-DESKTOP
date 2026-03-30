package com.tplinkra.subscriptiongateway.v3.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.subscriptiongateway.v3.model.SGWAccountBalance;

/* JADX INFO: loaded from: classes7.dex */
public class SGWRetrieveAccountBalanceResponse extends Response {
    private SGWAccountBalance accountBalance;

    public SGWAccountBalance getAccountBalance() {
        return this.accountBalance;
    }

    public void setAccountBalance(SGWAccountBalance sGWAccountBalance) {
        this.accountBalance = sGWAccountBalance;
    }
}
