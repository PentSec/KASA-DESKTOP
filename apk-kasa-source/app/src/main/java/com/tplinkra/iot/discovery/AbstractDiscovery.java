package com.tplinkra.iot.discovery;

import com.tplinkra.iot.Base;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.discovery.impl.ClearDeviceCacheRequest;
import com.tplinkra.iot.discovery.impl.ClearDeviceCacheResponse;
import com.tplinkra.iot.discovery.impl.CreateDeviceRequest;
import com.tplinkra.iot.discovery.impl.CreateDeviceResponse;
import com.tplinkra.iot.discovery.impl.DeleteDeviceRequest;
import com.tplinkra.iot.discovery.impl.DeleteDeviceResponse;
import com.tplinkra.iot.discovery.impl.IsDiscoveryRunningRequest;
import com.tplinkra.iot.discovery.impl.IsDiscoveryRunningResponse;
import com.tplinkra.iot.discovery.impl.ListDiscoveredDevicesRequest;
import com.tplinkra.iot.discovery.impl.ListDiscoveredDevicesResponse;
import com.tplinkra.iot.discovery.impl.RetrieveDeviceRequest;
import com.tplinkra.iot.discovery.impl.RetrieveDeviceResponse;
import com.tplinkra.iot.discovery.impl.StartDiscoveryRequest;
import com.tplinkra.iot.discovery.impl.StartDiscoveryResponse;
import com.tplinkra.iot.discovery.impl.StopDiscoveryRequest;
import com.tplinkra.iot.discovery.impl.StopDiscoveryResponse;
import com.tplinkra.iot.discovery.impl.UpdateDeviceRequest;
import com.tplinkra.iot.discovery.impl.UpdateDeviceResponse;
import com.tplinkra.network.response.ResponseHandler;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractDiscovery extends Base implements Discovery {
    public IOTResponse<CreateDeviceResponse> createDevice(IOTRequest<CreateDeviceRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ClearDeviceCacheResponse> d(IOTRequest<ClearDeviceCacheRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<DeleteDeviceResponse> deleteDevice(IOTRequest<DeleteDeviceRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<IsDiscoveryRunningResponse> e(IOTRequest<IsDiscoveryRunningRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ListDiscoveredDevicesResponse> f(IOTRequest<ListDiscoveredDevicesRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<StopDiscoveryResponse> g(IOTRequest<StopDiscoveryRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return "discovery";
    }

    @Override // com.tplinkra.iot.Base
    public void invoke(IOTRequest iOTRequest, ResponseHandler responseHandler) {
        notSupported(iOTRequest, responseHandler);
    }

    public IOTResponse<RetrieveDeviceResponse> retrieveDevice(IOTRequest<RetrieveDeviceRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<StartDiscoveryResponse> startDiscovery(IOTRequest<StartDiscoveryRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<UpdateDeviceResponse> updateDevice(IOTRequest<UpdateDeviceRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.Base
    public IOTResponse invoke(IOTRequest iOTRequest) {
        String method = iOTRequest.getMethod();
        method.hashCode();
        switch (method) {
            case "stopDiscovery":
                return g(iOTRequest);
            case "isDiscoveryRunning":
                return e(iOTRequest);
            case "updateDevice":
                return updateDevice(iOTRequest);
            case "deleteDevice":
                return deleteDevice(iOTRequest);
            case "listDiscoveredDevices":
                return f(iOTRequest);
            case "startDiscovery":
                return startDiscovery(iOTRequest);
            case "clearDeviceCache":
                return d(iOTRequest);
            case "createDevice":
                return createDevice(iOTRequest);
            case "retrieveDevice":
                return retrieveDevice(iOTRequest);
            default:
                return null;
        }
    }
}
