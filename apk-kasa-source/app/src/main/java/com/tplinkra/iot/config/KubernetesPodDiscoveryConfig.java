package com.tplinkra.iot.config;

import org.simpleframework.xml.Element;

/* JADX INFO: loaded from: classes7.dex */
public class KubernetesPodDiscoveryConfig {

    @Element(name = "InitialDelay", required = false)
    private Long initialDelay;

    @Element(name = "Period", required = false)
    private Long period;

    @Element(name = "ServiceName", required = false)
    private String serviceName;

    public Long getInitialDelay() {
        return this.initialDelay;
    }

    public Long getPeriod() {
        return this.period;
    }

    public String getServiceName() {
        return this.serviceName;
    }

    public void setInitialDelay(Long l11) {
        this.initialDelay = l11;
    }

    public void setPeriod(Long l11) {
        this.period = l11;
    }

    public void setServiceName(String str) {
        this.serviceName = str;
    }
}
