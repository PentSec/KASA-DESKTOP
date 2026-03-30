package com.tplinkra.subscriptiongateway.v2.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.subscriptiongateway.v2.model.Rate;

/* JADX INFO: loaded from: classes7.dex */
public class RatesForLocationResponse extends Response {
    private Rate rate;

    public Rate getRate() {
        return this.rate;
    }

    public void setRate(Rate rate) {
        this.rate = rate;
    }
}
