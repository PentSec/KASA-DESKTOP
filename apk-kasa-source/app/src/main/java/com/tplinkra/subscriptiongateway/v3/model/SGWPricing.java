package com.tplinkra.subscriptiongateway.v3.model;

import com.tplinkra.common.money.Currency;

/* JADX INFO: loaded from: classes7.dex */
public class SGWPricing {
    private Double amount;
    private Currency currency;
    private Double discount;
    private Double setupFee;
    private Double unitAmount;

    public Double getAmount() {
        return this.amount;
    }

    public Currency getCurrency() {
        return this.currency;
    }

    public Double getDiscount() {
        return this.discount;
    }

    public Double getSetupFee() {
        return this.setupFee;
    }

    public Double getUnitAmount() {
        return this.unitAmount;
    }

    public void setAmount(Double d11) {
        this.amount = d11;
    }

    public void setCurrency(Currency currency) {
        this.currency = currency;
    }

    public void setDiscount(Double d11) {
        this.discount = d11;
    }

    public void setSetupFee(Double d11) {
        this.setupFee = d11;
    }

    public void setUnitAmount(Double d11) {
        this.unitAmount = d11;
    }
}
