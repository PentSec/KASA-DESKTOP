package com.tplinkra.iot.devices.common;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.networks.ExternalNetwork;

/* JADX INFO: loaded from: classes7.dex */
public class DisableThirdPartyIntegrationRequest extends Request {
    private ExternalNetwork network;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractSmartDevice.disableThirdPartyIntegration;
    }

    public ExternalNetwork getNetwork() {
        return this.network;
    }

    public void setNetwork(ExternalNetwork externalNetwork) {
        this.network = externalNetwork;
    }
}
