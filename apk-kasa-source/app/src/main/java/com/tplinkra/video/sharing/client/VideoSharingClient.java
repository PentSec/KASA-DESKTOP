package com.tplinkra.video.sharing.client;

import com.tplinkra.iot.config.EndpointConfig;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iotclient.AbstractIOTCloudClient;
import com.tplinkra.video.sharing.VideoSharingRequestFactory;

/* JADX INFO: loaded from: classes7.dex */
public class VideoSharingClient extends AbstractIOTCloudClient {
    public VideoSharingClient(MessageBroker messageBroker, EndpointConfig endpointConfig) {
        super(messageBroker, endpointConfig);
        RequestFactory.d(new VideoSharingRequestFactory());
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return "video-sharing";
    }

    @Override // com.tplinkra.iotclient.AbstractIOTCloudClient
    protected String getUrl() {
        return "/v1/iot/video-sharing";
    }
}
