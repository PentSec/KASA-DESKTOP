package com.tplinkra.tplink.appserver.client;

import com.tplinkra.iot.config.EndpointConfig;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iotclient.AbstractIOTCloudClient;
import com.tplinkra.tplink.appserver.AppServerRequestFactory;

/* JADX INFO: loaded from: classes7.dex */
public class AppServerClient extends AbstractIOTCloudClient {
    public AppServerClient(MessageBroker messageBroker, EndpointConfig endpointConfig) {
        super(messageBroker, endpointConfig);
        RequestFactory.d(new AppServerRequestFactory());
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return "tplink-appserver";
    }

    @Override // com.tplinkra.iotclient.AbstractIOTCloudClient
    protected String getUrl() {
        return "/v1/" + getModule();
    }
}
