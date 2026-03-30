package com.tplinkra.iot.config;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Root
public class SmartActionsQuotaConfig {

    @Element(name = "MaxNoOfRules", required = false)
    private Integer maxNoOfRules;

    public Integer getMaxNoOfRules() {
        return this.maxNoOfRules;
    }

    public void setMaxNoOfRules(Integer num) {
        this.maxNoOfRules = num;
    }
}
