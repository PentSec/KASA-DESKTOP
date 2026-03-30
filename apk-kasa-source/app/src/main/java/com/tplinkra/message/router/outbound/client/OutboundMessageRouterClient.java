package com.tplinkra.message.router.outbound.client;

import com.tplinkra.iot.config.EndpointConfig;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iotclient.AbstractIOTCloudClient;
import com.tplinkra.message.router.outbound.OutboundMessageRouterRequestFactory;

/* JADX INFO: loaded from: classes7.dex */
public class OutboundMessageRouterClient extends AbstractIOTCloudClient {
    public OutboundMessageRouterClient(MessageBroker messageBroker, EndpointConfig endpointConfig) {
        super(messageBroker, endpointConfig);
        RequestFactory.d(new OutboundMessageRouterRequestFactory());
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return "outbound-message-router";
    }

    @Override // com.tplinkra.iotclient.AbstractIOTCloudClient
    protected String getUrl() {
        return "/v1/outbound-message-router";
    }
}
