package com.tplinkra.devicegroups.client;

import com.tplinkra.devicegroups.DeviceGroupsRequestFactory;
import com.tplinkra.iot.config.EndpointConfig;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iotclient.AbstractIOTCloudClient;

/* JADX INFO: loaded from: classes7.dex */
public class DeviceGroupsClient extends AbstractIOTCloudClient {
    public DeviceGroupsClient(MessageBroker messageBroker, EndpointConfig endpointConfig) {
        super(messageBroker, endpointConfig);
        RequestFactory.d(new DeviceGroupsRequestFactory());
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return "device-groups";
    }

    @Override // com.tplinkra.iotclient.AbstractIOTCloudClient
    protected String getUrl() {
        return "/v1/device-groups";
    }
}
