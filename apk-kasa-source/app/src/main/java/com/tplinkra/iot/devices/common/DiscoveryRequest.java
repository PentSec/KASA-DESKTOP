package com.tplinkra.iot.devices.common;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.discovery.DiscoveryType;

/* JADX INFO: loaded from: classes7.dex */
public class DiscoveryRequest extends Request {
    private String appServerUrl;
    private DiscoveryType discoveryType;
    private Integer timeout;

    public String getAppServerUrl() {
        return this.appServerUrl;
    }

    public DiscoveryType getDiscoveryType() {
        return this.discoveryType;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractSmartDevice.discover;
    }

    public Integer getTimeout() {
        return this.timeout;
    }

    public void setAppServerUrl(String str) {
        this.appServerUrl = str;
    }

    public void setDiscoveryType(DiscoveryType discoveryType) {
        this.discoveryType = discoveryType;
    }

    public void setTimeout(Integer num) {
        this.timeout = num;
    }
}
