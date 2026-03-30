package com.tplinkra.subscriptiongateway.v3.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.subscriptiongateway.v3.model.SGWTaxRate;

/* JADX INFO: loaded from: classes7.dex */
public class SGWRatesForLocationResponse extends Response {
    private SGWTaxRate rate;

    public SGWTaxRate getRate() {
        return this.rate;
    }

    public void setRate(SGWTaxRate sGWTaxRate) {
        this.rate = sGWTaxRate;
    }
}
