package com.tplinkra.camera.client;

import com.tplinkra.camera.CameraServerRequestFactory;
import com.tplinkra.iot.config.EndpointConfig;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iotclient.AbstractIOTCloudClient;

/* JADX INFO: loaded from: classes5.dex */
public class CameraClient extends AbstractIOTCloudClient {
    public CameraClient(MessageBroker messageBroker, EndpointConfig endpointConfig) {
        super(messageBroker, endpointConfig);
        RequestFactory.d(new CameraServerRequestFactory());
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return "camera-server";
    }

    @Override // com.tplinkra.iotclient.AbstractIOTCloudClient
    protected String getUrl() {
        return "/v1/iot/ipc/";
    }
}
