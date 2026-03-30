package com.tplinkra.iot.devices.siren;

import com.tplinkra.iot.devices.SmartDeviceRequestFactory;
import com.tplinkra.iot.devices.siren.impl.GetSirenConfigRequest;
import com.tplinkra.iot.devices.siren.impl.GetSirenConfigResponse;
import com.tplinkra.iot.devices.siren.impl.GetSirenStateRequest;
import com.tplinkra.iot.devices.siren.impl.GetSirenStateResponse;
import com.tplinkra.iot.devices.siren.impl.SetSirenConfigRequest;
import com.tplinkra.iot.devices.siren.impl.SetSirenConfigResponse;
import com.tplinkra.iot.devices.siren.impl.SetSirenStateRequest;
import com.tplinkra.iot.devices.siren.impl.SetSirenStateResponse;

/* JADX INFO: loaded from: classes7.dex */
public class SirenRequestFactory extends SmartDeviceRequestFactory {
    public SirenRequestFactory() {
        super(AbstractSiren.MODULE);
    }

    @Override // com.tplinkra.iot.devices.SmartDeviceRequestFactory, com.tplinkra.iot.AbstractRequestFactory
    protected void initialize() {
        super.initialize();
        this.requestClzMap.put(AbstractSiren.getSirenState, GetSirenStateRequest.class);
        this.responseClzMap.put(AbstractSiren.getSirenState, GetSirenStateResponse.class);
        this.requestClzMap.put(AbstractSiren.setSirenState, SetSirenStateRequest.class);
        this.responseClzMap.put(AbstractSiren.setSirenState, SetSirenStateResponse.class);
        this.requestClzMap.put(AbstractSiren.getSirenConfig, GetSirenConfigRequest.class);
        this.responseClzMap.put(AbstractSiren.getSirenConfig, GetSirenConfigResponse.class);
        this.requestClzMap.put(AbstractSiren.setSirenConfig, SetSirenConfigRequest.class);
        this.responseClzMap.put(AbstractSiren.setSirenConfig, SetSirenConfigResponse.class);
    }

    public SirenRequestFactory(String str) {
        super(str);
    }
}
