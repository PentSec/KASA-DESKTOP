package com.tplinkra.iot.devices;

import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.common.DiscoveryRequest;
import com.tplinkra.iot.devices.common.DiscoveryResponse;

/* JADX INFO: loaded from: classes7.dex */
public interface Discoverable {
    IOTResponse<DiscoveryResponse> discover(IOTRequest<DiscoveryRequest> iOTRequest);

    DeviceContext getDeviceContext(String str);
}
