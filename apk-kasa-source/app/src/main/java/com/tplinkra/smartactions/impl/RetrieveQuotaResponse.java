package com.tplinkra.smartactions.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.smartactions.model.AccountQuota;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveQuotaResponse extends Response {
    private AccountQuota accountQuota;

    public AccountQuota getAccountQuota() {
        return this.accountQuota;
    }

    public void setAccountQuota(AccountQuota accountQuota) {
        this.accountQuota = accountQuota;
    }
}
