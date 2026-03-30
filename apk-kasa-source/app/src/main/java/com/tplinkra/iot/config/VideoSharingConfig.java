package com.tplinkra.iot.config;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Root
public class VideoSharingConfig {

    @Element(name = "DynamoDB", required = false)
    private AWSDynamoDBConfig dynamoDB;

    @Element(name = "Endpoint", required = false)
    private EndpointConfig endpoint;

    @Element(name = "SharedEndpoint", required = false)
    private String sharedEndpoint;

    @Element(name = "VideoSharingJwtProvider", required = false)
    private JwtAuthConfig videoSharingJwtProvider;

    public AWSDynamoDBConfig getDynamoDB() {
        return this.dynamoDB;
    }

    public EndpointConfig getEndpoint() {
        return this.endpoint;
    }

    public String getSharedEndpoint() {
        return this.sharedEndpoint;
    }

    public JwtAuthConfig getVideoSharingJwtProvider() {
        return this.videoSharingJwtProvider;
    }

    public void setDynamoDB(AWSDynamoDBConfig aWSDynamoDBConfig) {
        this.dynamoDB = aWSDynamoDBConfig;
    }

    public void setEndpoint(EndpointConfig endpointConfig) {
        this.endpoint = endpointConfig;
    }

    public void setSharedEndpoint(String str) {
        this.sharedEndpoint = str;
    }

    public void setVideoSharingJwtProvider(JwtAuthConfig jwtAuthConfig) {
        this.videoSharingJwtProvider = jwtAuthConfig;
    }
}
