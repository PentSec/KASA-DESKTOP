package com.tplinkra.video.analytics.client;

import com.tplinkra.iot.config.EndpointConfig;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iotclient.AbstractIOTCloudClient;
import com.tplinkra.video.analytics.VideoAnalyticsRequestFactory;

/* JADX INFO: loaded from: classes7.dex */
public class VideoAnalyticsClient extends AbstractIOTCloudClient {
    public VideoAnalyticsClient(MessageBroker messageBroker, EndpointConfig endpointConfig) {
        super(messageBroker, endpointConfig);
        RequestFactory.d(new VideoAnalyticsRequestFactory());
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return "video-analytics";
    }

    @Override // com.tplinkra.iotclient.AbstractIOTCloudClient
    protected String getUrl() {
        return "/v1/video-analytics";
    }
}
