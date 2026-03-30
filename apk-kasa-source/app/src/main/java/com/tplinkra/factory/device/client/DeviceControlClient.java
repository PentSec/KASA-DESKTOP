package com.tplinkra.factory.device.client;

import com.tplinkra.common.utils.Utils;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.config.EndpointConfig;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.exceptions.InvalidRequestException;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.iotclient.AbstractIOTCloudClient;
import com.tplinkra.iotclient.InvocationUrlBuilder;
import com.tplinkra.iotclient.IotCloudUtils;

/* JADX INFO: loaded from: classes7.dex */
public class DeviceControlClient extends AbstractIOTCloudClient {
    private static final String MODULE = "device-control";
    private EndpointConfig endpoint;

    public DeviceControlClient(MessageBroker messageBroker, EndpointConfig endpointConfig) {
        super(messageBroker, endpointConfig);
        this.endpoint = endpointConfig;
        DeviceFactory.initializeFactories();
    }

    private void setDefaultSource(IOTRequest iOTRequest, String str) {
        if (Utils.k0(iOTRequest.getSource()) || Utils.h0(str)) {
            return;
        }
        iOTRequest.setSource(str);
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return MODULE;
    }

    @Override // com.tplinkra.iotclient.AbstractIOTCloudClient
    protected String getUrl() {
        throw new InvalidRequestException("Not Supported");
    }

    @Override // com.tplinkra.iotclient.AbstractIOTCloudClient, com.tplinkra.iot.Base
    public IOTResponse invoke(IOTRequest iOTRequest) {
        String module = iOTRequest.getModule();
        if (Utils.h0(module)) {
            module = DeviceFactory.getModule(IOTUtils.t(iOTRequest));
        }
        if (Utils.h0(module)) {
            module = ((AbstractSmartDevice) DeviceFactory.resolve(iOTRequest, IOTUtils.t(iOTRequest))).getModule();
        }
        iOTRequest.setModule(module);
        String str = this.endpoint.getEndpoint() + "/v1/iot/device_control";
        String strP = IOTUtils.p(iOTRequest);
        if (this.endpoint.getBasicAuthentication() != null) {
            strP = this.endpoint.getBasicAuthentication().getUsername();
        }
        String strH = IOTUtils.h(iOTRequest);
        InvocationUrlBuilder invocationUrlBuilderF = new InvocationUrlBuilder().g(str).d(strP).a(strH).i(IOTUtils.E(iOTRequest)).f(iOTRequest.getRequestId());
        if (getSkipAuthorization() != null) {
            invocationUrlBuilderF.h(String.valueOf(getSkipAuthorization()));
        }
        String strC = invocationUrlBuilderF.c();
        setDefaultSource(iOTRequest, strP);
        return IotCloudUtils.b(strC, iOTRequest);
    }

    @Override // com.tplinkra.iotclient.AbstractIOTCloudClient
    public boolean skipModuleInRequest() {
        return true;
    }
}
