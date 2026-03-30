package com.tplinkra.iot.config;

import org.simpleframework.xml.Element;

/* JADX INFO: loaded from: classes7.dex */
public class Network {

    @Element(name = "HTTPConfig", required = false)
    private HTTPConfig httpConfig;

    @Element(name = "TCPConfig", required = false)
    private TCPConfig tcpConfig;

    @Element(name = "TDPConfig", required = false)
    private TDPConfig tdpConfig;

    @Element(name = "UDPConfig", required = false)
    private UDPConfig udpConfig;

    public HTTPConfig getHttpConfig() {
        return this.httpConfig;
    }

    public TCPConfig getTCPConfig() {
        return this.tcpConfig;
    }

    public TDPConfig getTDPConfig() {
        return this.tdpConfig;
    }

    public UDPConfig getUDPConfig() {
        return this.udpConfig;
    }

    public void setHttpConfig(HTTPConfig hTTPConfig) {
        this.httpConfig = hTTPConfig;
    }

    public void setTCPConfig(TCPConfig tCPConfig) {
        this.tcpConfig = tCPConfig;
    }

    public void setTDPConfig(TDPConfig tDPConfig) {
        this.tdpConfig = tDPConfig;
    }

    public void setUDPConfig(UDPConfig uDPConfig) {
        this.udpConfig = uDPConfig;
    }
}
