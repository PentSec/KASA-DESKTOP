package com.tplinkra.camera.client;

import com.tplinkra.camera.RelayStorageRequestFactory;
import com.tplinkra.iot.config.EndpointConfig;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iotclient.AbstractIOTCloudClient;

/* JADX INFO: loaded from: classes5.dex */
public class RelayStorageClient extends AbstractIOTCloudClient {
    public static final String MODULE = "relay-storage";
    private static final String URL = "/v1/ipc/recording";

    public RelayStorageClient(MessageBroker messageBroker, EndpointConfig endpointConfig) {
        super(messageBroker, endpointConfig);
        RequestFactory.d(new RelayStorageRequestFactory());
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return MODULE;
    }

    @Override // com.tplinkra.iotclient.AbstractIOTCloudClient
    protected String getUrl() {
        return URL;
    }
}
