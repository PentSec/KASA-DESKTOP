package com.tplinkra.iot.config.webrtc;

import io.netty.handler.codec.rtsp.RtspHeaders;
import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Root
public class ServiceAddressConfig {

    @Element(name = "ExternalIP", required = false)
    private String externalIP;

    @Element(name = "InternalIP", required = false)
    private String internalIP;

    @Element(name = RtspHeaders.Values.PORT, required = false)
    private Integer port;

    public String getExternalIP() {
        return this.externalIP;
    }

    public String getInternalIP() {
        return this.internalIP;
    }

    public Integer getPort() {
        return this.port;
    }

    public void setExternalIP(String str) {
        this.externalIP = str;
    }

    public void setInternalIP(String str) {
        this.internalIP = str;
    }

    public void setPort(Integer num) {
        this.port = num;
    }
}
