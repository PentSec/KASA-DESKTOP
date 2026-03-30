package com.tplinkra.smartactions.client;

import com.tplinkra.iot.config.EndpointConfig;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iotclient.AbstractIOTCloudClient;
import com.tplinkra.smartactions.AbstractSmartActions;
import com.tplinkra.smartactions.SmartActionsRequestFactory;

/* JADX INFO: loaded from: classes7.dex */
public class SmartActionsClient extends AbstractIOTCloudClient {
    public SmartActionsClient(MessageBroker messageBroker, EndpointConfig endpointConfig) {
        super(messageBroker, endpointConfig);
        RequestFactory.d(new SmartActionsRequestFactory());
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return AbstractSmartActions.MODULE;
    }

    @Override // com.tplinkra.iotclient.AbstractIOTCloudClient
    protected String getUrl() {
        return "/v1/smart-actions";
    }
}
