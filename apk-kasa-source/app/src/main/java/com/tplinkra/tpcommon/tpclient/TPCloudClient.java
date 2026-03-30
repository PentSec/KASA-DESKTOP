package com.tplinkra.tpcommon.tpclient;

import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.tplink.appserver.AppServer;
import com.tplinkra.tplink.appserver.AppServerFactory;
import com.tplinkra.tplink.appserver.impl.PassthroughRequest;
import com.tplinkra.tplink.appserver.impl.PassthroughResponse;

/* JADX INFO: loaded from: classes7.dex */
public class TPCloudClient extends AbstractTPClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AppServer f73665a;

    public TPCloudClient(IOTRequest iOTRequest, Object obj) {
        super(iOTRequest, obj);
        this.f73665a = AppServerFactory.getInstance();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tplinkra.iot.device.DeviceClient
    public TPDeviceResponse send() {
        try {
            DeviceContext deviceContextA = IOTUtils.A(this.iotRequest);
            if (deviceContextA == null) {
                deviceContextA = IOTUtils.t(this.iotRequest);
            }
            PassthroughRequest passthroughRequest = new PassthroughRequest();
            passthroughRequest.setDeviceId(deviceContextA.getDeviceId());
            passthroughRequest.setRequestData(Utils.A0(this.request));
            passthroughRequest.setAppServerUrl(deviceContextA.getAppServerUrl());
            IOTResponse<PassthroughResponse> iOTResponseC = this.f73665a.c(this.iotRequest.cloneUsingBuilder().withAccountToken(IOTUtils.h(this.iotRequest)).withRequest(passthroughRequest).withRequestId(this.iotRequest.getRequestId()).build());
            if (iOTResponseC.getStatus() != IOTResponseStatus.SUCCESS) {
                return new TPDeviceResponse(iOTResponseC, null, null);
            }
            PassthroughResponse data = iOTResponseC.getData();
            return new TPDeviceResponse(iOTResponseC, null, data == null ? "" : data.getResponseData());
        } catch (Exception e11) {
            return new TPDeviceResponse(null, e11, null);
        }
    }
}
