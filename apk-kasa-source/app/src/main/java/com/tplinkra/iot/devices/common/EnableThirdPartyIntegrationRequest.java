package com.tplinkra.iot.devices.common;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.networks.ExternalNetwork;

/* JADX INFO: loaded from: classes7.dex */
public class EnableThirdPartyIntegrationRequest extends Request {
    private ExternalNetwork network;
    private String ticket;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractSmartDevice.enableThirdPartyIntegration;
    }

    public ExternalNetwork getNetwork() {
        return this.network;
    }

    public String getTicket() {
        return this.ticket;
    }

    public void setNetwork(ExternalNetwork externalNetwork) {
        this.network = externalNetwork;
    }

    public void setTicket(String str) {
        this.ticket = str;
    }
}
