package com.tplinkra.kasadevicecapability;

import com.tplinkra.iot.Base;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.kasadevicecapability.impl.ListKasaDevicesRequest;
import com.tplinkra.kasadevicecapability.impl.ListKasaDevicesResponse;
import com.tplinkra.network.response.ResponseHandler;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractKasaDeviceCapability extends Base implements KasaDeviceCapability {
    public IOTResponse<ListKasaDevicesResponse> d(IOTRequest<ListKasaDevicesRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return "kasa-device-capability";
    }

    @Override // com.tplinkra.iot.Base
    public void invoke(IOTRequest iOTRequest, ResponseHandler responseHandler) {
        notSupported(iOTRequest, responseHandler);
    }

    @Override // com.tplinkra.iot.Base
    public IOTResponse invoke(IOTRequest iOTRequest) {
        String method = iOTRequest.getMethod();
        method.hashCode();
        if (method.equals("listKasaDevices")) {
            return d(iOTRequest);
        }
        return null;
    }
}
