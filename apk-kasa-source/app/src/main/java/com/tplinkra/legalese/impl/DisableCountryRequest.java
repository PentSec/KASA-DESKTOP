package com.tplinkra.legalese.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class DisableCountryRequest extends Request {
    private String countryCode;

    public String getCountryCode() {
        return this.countryCode;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "disableCountry";
    }

    public void setCountryCode(String str) {
        this.countryCode = str;
    }
}
