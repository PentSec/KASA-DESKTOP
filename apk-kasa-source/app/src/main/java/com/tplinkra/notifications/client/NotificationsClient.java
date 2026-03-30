package com.tplinkra.notifications.client;

import com.tplinkra.iot.config.EndpointConfig;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iotclient.AbstractIOTCloudClient;
import com.tplinkra.notifications.NotificationsRequestFactory;

/* JADX INFO: loaded from: classes7.dex */
public class NotificationsClient extends AbstractIOTCloudClient {
    public NotificationsClient(MessageBroker messageBroker, EndpointConfig endpointConfig) {
        super(messageBroker, endpointConfig);
        RequestFactory.d(new NotificationsRequestFactory());
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return "notifications";
    }

    @Override // com.tplinkra.iotclient.AbstractIOTCloudClient
    protected String getUrl() {
        return "/v1/notifications";
    }
}
