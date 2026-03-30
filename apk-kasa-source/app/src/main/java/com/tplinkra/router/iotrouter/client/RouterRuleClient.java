package com.tplinkra.router.iotrouter.client;

import com.tplinkra.iot.config.EndpointConfig;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iotclient.AbstractIOTCloudClient;
import com.tplinkra.router.iotrouter.rules.RouterRulesRequestFactory;

/* JADX INFO: loaded from: classes7.dex */
public class RouterRuleClient extends AbstractIOTCloudClient {
    public RouterRuleClient(MessageBroker messageBroker, EndpointConfig endpointConfig) {
        super(messageBroker, endpointConfig);
        RequestFactory.d(new RouterRulesRequestFactory());
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return "router/rules";
    }

    @Override // com.tplinkra.iotclient.AbstractIOTCloudClient
    protected String getUrl() {
        return "/v1/iot/rules/app/router/";
    }
}
