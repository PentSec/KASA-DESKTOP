package com.tplinkra.kasacare.v2.client;

import com.tplinkra.iot.config.EndpointConfig;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iotclient.AbstractIOTCloudClient;
import com.tplinkra.kasacare.v2.KasaCareRequestFactory;

/* JADX INFO: loaded from: classes7.dex */
public class KasaCareClient extends AbstractIOTCloudClient {
    public KasaCareClient(MessageBroker messageBroker, EndpointConfig endpointConfig) {
        super(messageBroker, endpointConfig);
        RequestFactory.d(new KasaCareRequestFactory());
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return "kasacare";
    }

    @Override // com.tplinkra.iotclient.AbstractIOTCloudClient
    protected String getUrl() {
        return "/v1/kasacare";
    }
}
