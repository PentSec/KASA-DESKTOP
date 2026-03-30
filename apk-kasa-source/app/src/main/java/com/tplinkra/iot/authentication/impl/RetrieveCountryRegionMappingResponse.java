package com.tplinkra.iot.authentication.impl;

import com.tplinkra.iot.authentication.model.CountryRegionMapping;
import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveCountryRegionMappingResponse extends Response {
    private CountryRegionMapping countryRegionMapping;

    public CountryRegionMapping getCountryRegionMapping() {
        return this.countryRegionMapping;
    }

    public void setCountryRegionMapping(CountryRegionMapping countryRegionMapping) {
        this.countryRegionMapping = countryRegionMapping;
    }
}
