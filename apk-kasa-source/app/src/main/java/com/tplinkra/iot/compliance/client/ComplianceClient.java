package com.tplinkra.iot.compliance.client;

import com.tplinkra.iot.compliance.AbstractCompliance;
import com.tplinkra.iot.compliance.ComplianceRequestFactory;
import com.tplinkra.iot.config.EndpointConfig;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iotclient.AbstractIOTCloudClient;

/* JADX INFO: loaded from: classes7.dex */
public class ComplianceClient extends AbstractIOTCloudClient {
    public ComplianceClient(MessageBroker messageBroker, EndpointConfig endpointConfig) {
        super(messageBroker, endpointConfig);
        RequestFactory.d(new ComplianceRequestFactory());
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return AbstractCompliance.MODULE;
    }

    @Override // com.tplinkra.iotclient.AbstractIOTCloudClient
    protected String getUrl() {
        return "/v1/compliance";
    }
}
