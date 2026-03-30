package com.tplinkra.legalese.client;

import com.tplinkra.iot.config.EndpointConfig;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iotclient.AbstractIOTCloudClient;
import com.tplinkra.legalese.LegaleseRequestFactory;

/* JADX INFO: loaded from: classes7.dex */
public class LegaleseClient extends AbstractIOTCloudClient {
    public LegaleseClient(MessageBroker messageBroker, EndpointConfig endpointConfig) {
        super(messageBroker, endpointConfig);
        RequestFactory.d(new LegaleseRequestFactory());
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return "legalese";
    }

    @Override // com.tplinkra.iotclient.AbstractIOTCloudClient
    protected String getUrl() {
        return "/v1/legalese";
    }
}
