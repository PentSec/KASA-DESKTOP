package com.tplinkra.hub.kasa;

import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.hub.Hub;
import com.tplinkra.iot.devices.hub.impl.ControlDeviceRequest;
import com.tplinkra.iot.devices.hub.impl.ControlDeviceResponse;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.tpcommon.tpclient.AbstractTPClient;
import com.tplinkra.tpcommon.tpclient.TPDeviceResponse;

/* JADX INFO: loaded from: classes7.dex */
public class KasaHubClient extends AbstractTPClient {
    public KasaHubClient(IOTRequest iOTRequest, Object obj) {
        super(iOTRequest, obj);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tplinkra.iot.device.DeviceClient
    public TPDeviceResponse send() {
        try {
            DeviceContext deviceContextA = IOTUtils.A(this.iotRequest);
            if (deviceContextA == null) {
                deviceContextA = IOTUtils.t(this.iotRequest);
            }
            ControlDeviceRequest controlDeviceRequest = new ControlDeviceRequest();
            controlDeviceRequest.setRequestData(JsonUtils.q(this.request));
            IOTResponse<ControlDeviceResponse> iOTResponseControlDevice = ((Hub) DeviceFactory.resolve(deviceContextA)).controlDevice(this.iotRequest.cloneUsingBuilder().withRequest(controlDeviceRequest).withRequestId(this.iotRequest.getRequestId()).build());
            if (iOTResponseControlDevice.getStatus() != IOTResponseStatus.SUCCESS) {
                return new TPDeviceResponse(iOTResponseControlDevice, null, null);
            }
            ControlDeviceResponse data = iOTResponseControlDevice.getData();
            return new TPDeviceResponse(iOTResponseControlDevice, null, data == null ? "" : Utils.A0(data.getResponseData()));
        } catch (Exception e11) {
            return new TPDeviceResponse(null, e11, null);
        }
    }
}
