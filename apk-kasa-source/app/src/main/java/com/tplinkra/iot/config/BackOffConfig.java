package com.tplinkra.iot.config;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Root
public class BackOffConfig {

    @Element(name = "InitialInterval", required = false)
    private Long initialInterval;

    @Element(name = "MaxInterval", required = false)
    private Long maxInterval;

    @Element(name = "Multiplier", required = false)
    private Double multiplier;

    public Long getInitialInterval() {
        return this.initialInterval;
    }

    public Long getMaxInterval() {
        return this.maxInterval;
    }

    public Double getMultiplier() {
        return this.multiplier;
    }

    public void setInitialInterval(Long l11) {
        this.initialInterval = l11;
    }

    public void setMaxInterval(Long l11) {
        this.maxInterval = l11;
    }

    public void setMultiplier(Double d11) {
        this.multiplier = d11;
    }
}
