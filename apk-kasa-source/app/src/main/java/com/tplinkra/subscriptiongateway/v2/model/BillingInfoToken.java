package com.tplinkra.subscriptiongateway.v2.model;

import com.tplinkra.common.money.Currency;

/* JADX INFO: loaded from: classes7.dex */
public class BillingInfoToken {
    private Long accountId;
    private Currency currency;
    private String tokenId;

    public Long getAccountId() {
        return this.accountId;
    }

    public Currency getCurrency() {
        return this.currency;
    }

    public String getTokenId() {
        return this.tokenId;
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }

    public void setCurrency(Currency currency) {
        this.currency = currency;
    }

    public void setTokenId(String str) {
        this.tokenId = str;
    }
}
