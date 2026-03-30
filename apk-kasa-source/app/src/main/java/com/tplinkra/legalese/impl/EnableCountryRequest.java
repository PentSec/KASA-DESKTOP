package com.tplinkra.legalese.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class EnableCountryRequest extends Request {
    private String countryCode;

    public String getCountryCode() {
        return this.countryCode;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "enableCountry";
    }

    public void setCountryCode(String str) {
        this.countryCode = str;
    }
}
