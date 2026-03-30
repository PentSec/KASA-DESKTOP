package com.tplinkra.iot.device.client;

import com.tplinkra.iot.config.EndpointConfig;
import com.tplinkra.iot.device.DeviceRequestFactory;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iotclient.AbstractIOTCloudClient;

/* JADX INFO: loaded from: classes7.dex */
public class DeviceClient extends AbstractIOTCloudClient {
    public DeviceClient(MessageBroker messageBroker, EndpointConfig endpointConfig) {
        super(messageBroker, endpointConfig);
        RequestFactory.d(new DeviceRequestFactory());
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return "device";
    }

    @Override // com.tplinkra.iotclient.AbstractIOTCloudClient
    protected String getUrl() {
        return "/v1/iot/device";
    }
}
