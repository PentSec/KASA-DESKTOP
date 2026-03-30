package com.tplinkra.iot.config;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Root
public class ServerConfig {

    @Element(name = "DrainingTimeoutMs", required = false)
    private Long drainingTimeout;

    @Element(name = "IdleTimeoutMs", required = false)
    private Long idleTimeout;

    @Element(name = "MaxThreads", required = false)
    private Integer maxThreads;

    @Element(name = "MinThreads", required = false)
    private Integer minThreads;

    public Long getDrainingTimeout() {
        return this.drainingTimeout;
    }

    public Long getIdleTimeout() {
        return this.idleTimeout;
    }

    public Integer getMaxThreads() {
        return this.maxThreads;
    }

    public Integer getMinThreads() {
        return this.minThreads;
    }

    public void setDrainingTimeout(Long l11) {
        this.drainingTimeout = l11;
    }

    public void setIdleTimeout(Long l11) {
        this.idleTimeout = l11;
    }

    public void setMaxThreads(Integer num) {
        this.maxThreads = num;
    }

    public void setMinThreads(Integer num) {
        this.minThreads = num;
    }
}
