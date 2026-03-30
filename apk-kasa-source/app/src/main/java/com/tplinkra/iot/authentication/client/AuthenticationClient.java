package com.tplinkra.iot.authentication.client;

import com.tplinkra.iot.authentication.AuthenticationRequestFactory;
import com.tplinkra.iot.config.EndpointConfig;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iotclient.AbstractIOTCloudClient;

/* JADX INFO: loaded from: classes7.dex */
public class AuthenticationClient extends AbstractIOTCloudClient {
    public AuthenticationClient(MessageBroker messageBroker, EndpointConfig endpointConfig) {
        super(messageBroker, endpointConfig);
        RequestFactory.d(new AuthenticationRequestFactory());
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return "auth";
    }

    @Override // com.tplinkra.iotclient.AbstractIOTCloudClient
    protected String getUrl() {
        return "/v1/auth";
    }
}
