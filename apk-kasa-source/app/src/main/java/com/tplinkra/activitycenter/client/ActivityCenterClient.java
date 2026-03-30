package com.tplinkra.activitycenter.client;

import com.tplinkra.activitycenter.ActivityCenterRequestFactory;
import com.tplinkra.iot.config.EndpointConfig;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iotclient.AbstractIOTCloudClient;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityCenterClient extends AbstractIOTCloudClient {
    public ActivityCenterClient(MessageBroker messageBroker, EndpointConfig endpointConfig) {
        super(messageBroker, endpointConfig);
        RequestFactory.d(new ActivityCenterRequestFactory());
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return "activitycenter";
    }

    @Override // com.tplinkra.iotclient.AbstractIOTCloudClient
    protected String getUrl() {
        return "/v1/activities";
    }
}
