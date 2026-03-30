package com.tplinkra.featureregistry.client;

import com.tplinkra.featureregistry.FeatureRegistryRequestFactory;
import com.tplinkra.iot.config.EndpointConfig;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iotclient.AbstractIOTCloudClient;

/* JADX INFO: loaded from: classes7.dex */
public class FeatureRegistryClient extends AbstractIOTCloudClient {
    public FeatureRegistryClient(MessageBroker messageBroker, EndpointConfig endpointConfig) {
        super(messageBroker, endpointConfig);
        RequestFactory.d(new FeatureRegistryRequestFactory());
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return "feature-registry";
    }

    @Override // com.tplinkra.iotclient.AbstractIOTCloudClient
    protected String getUrl() {
        return "/v1/feature-registry";
    }
}
