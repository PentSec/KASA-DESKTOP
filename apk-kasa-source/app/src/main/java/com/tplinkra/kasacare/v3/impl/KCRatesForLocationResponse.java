package com.tplinkra.kasacare.v3.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.kasacare.v3.model.KCTaxRate;

/* JADX INFO: loaded from: classes7.dex */
public class KCRatesForLocationResponse extends Response {
    private KCTaxRate taxRate;

    public KCTaxRate getTaxRate() {
        return this.taxRate;
    }

    public void setTaxRate(KCTaxRate kCTaxRate) {
        this.taxRate = kCTaxRate;
    }
}
