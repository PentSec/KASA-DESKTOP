package com.tplinkra.iot.config;

import org.simpleframework.xml.Element;

/* JADX INFO: loaded from: classes7.dex */
public class TDPConfig {

    @Element(name = "TDPSocketProvider")
    private String tdpSocketProvider;

    @Element(name = "Timeout")
    private Integer timeout;

    public String getTDPSocketProvider() {
        return this.tdpSocketProvider;
    }

    public Integer getTimeout() {
        return this.timeout;
    }

    public void setTDPSocketProvider(String str) {
        this.tdpSocketProvider = str;
    }

    public void setTimeout(Integer num) {
        this.timeout = num;
    }
}
