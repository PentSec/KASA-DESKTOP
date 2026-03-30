package com.tplinkra.factory.device.client;

import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.config.EndpointConfig;
import com.tplinkra.iot.devices.dimmable.AbstractDimmable;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iotclient.AbstractIOTCloudClient;

/* JADX INFO: loaded from: classes7.dex */
public class DimmableDeviceClient extends AbstractIOTCloudClient {
    public DimmableDeviceClient(MessageBroker messageBroker, EndpointConfig endpointConfig) {
        super(messageBroker, endpointConfig);
        DeviceFactory.initializeFactories();
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return AbstractDimmable.MODULE;
    }

    @Override // com.tplinkra.iotclient.AbstractIOTCloudClient
    protected String getUrl() {
        return "/v1/iot/dimmable";
    }
}
