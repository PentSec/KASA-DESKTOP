package com.tplinkra.iotclient;

import com.tplinkra.iot.config.EndpointConfig;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.AbstractMessageBroker;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iot.messagebroker.MessageBrokerRequestFactory;

/* JADX INFO: loaded from: classes7.dex */
public class MessageBrokerClient extends AbstractIOTCloudClient {
    public MessageBrokerClient(MessageBroker messageBroker, EndpointConfig endpointConfig) {
        super(messageBroker, endpointConfig);
        RequestFactory.d(new MessageBrokerRequestFactory());
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return AbstractMessageBroker.MODULE;
    }

    @Override // com.tplinkra.iotclient.AbstractIOTCloudClient
    protected String getUrl() {
        return "/v1/events/";
    }
}
