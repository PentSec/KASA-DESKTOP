package com.tplinkra.kasacare.v3.client;

import com.tplinkra.iot.config.EndpointConfig;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iotclient.AbstractIOTCloudClient;
import com.tplinkra.kasacare.v3.KasaCareV3RequestFactory;

/* JADX INFO: loaded from: classes7.dex */
public class KasaCareV3Client extends AbstractIOTCloudClient {
    public KasaCareV3Client(MessageBroker messageBroker, EndpointConfig endpointConfig) {
        super(messageBroker, endpointConfig);
        RequestFactory.d(new KasaCareV3RequestFactory());
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return "kasacare-v3";
    }

    @Override // com.tplinkra.iotclient.AbstractIOTCloudClient
    protected String getUrl() {
        return "/v1/kasacare-v3";
    }
}
