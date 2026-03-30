package com.tplinkra.kasacare.kasasmart.client;

import com.tplinkra.iot.config.EndpointConfig;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iotclient.AbstractIOTCloudClient;
import com.tplinkra.kasacare.kasasmart.KasaCareSmartRequestFactory;

/* JADX INFO: loaded from: classes7.dex */
public class KasaCareSmartClient extends AbstractIOTCloudClient {
    public KasaCareSmartClient(MessageBroker messageBroker, EndpointConfig endpointConfig) {
        super(messageBroker, endpointConfig);
        RequestFactory.d(new KasaCareSmartRequestFactory());
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return "kasasmart/kasacare-v3";
    }

    @Override // com.tplinkra.iotclient.AbstractIOTCloudClient
    protected String getUrl() {
        return "/v1/kasasmart/kasacare-v3";
    }
}
