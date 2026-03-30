package com.tplink.libtpp2prelay.bean.request.cloudrelay;

import com.tplinkra.db.android.model.lightingeffects.LocalDBAbstractLightingEffect;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class RequestRelayBean {

    @c("extra_data")
    private RequestRelayExtraData extraData;

    @c("local_req_url")
    private String localRequestUrl;

    @c("protocol")
    private int protocol;

    @c("relay_port")
    private int relayPort;

    @c("relay_req_url")
    private String relayRequestUrl;

    @c("relay_server")
    private String relayServer;

    @c("relays_port")
    private int relaysPort;

    @c("stream_type")
    private int streamType;

    @c("token")
    private String token;

    @c(LocalDBAbstractLightingEffect.VERSION)
    private String version;

    public RequestRelayExtraData getExtraData() {
        return this.extraData;
    }

    public String getLocalRequestUrl() {
        return this.localRequestUrl;
    }

    public int getProtocol() {
        return this.protocol;
    }

    public int getRelayPort() {
        return this.relayPort;
    }

    public String getRelayRequestUrl() {
        return this.relayRequestUrl;
    }

    public String getRelayServer() {
        return this.relayServer;
    }

    public int getRelaysPort() {
        return this.relaysPort;
    }

    public int getStreamType() {
        return this.streamType;
    }

    public String getToken() {
        return this.token;
    }

    public String getVersion() {
        return this.version;
    }

    public void setExtraData(RequestRelayExtraData extraData) {
        this.extraData = extraData;
    }

    public void setLocalRequestUrl(String localRequestUrl) {
        this.localRequestUrl = localRequestUrl;
    }

    public void setProtocol(int protocol) {
        this.protocol = protocol;
    }

    public void setRelayPort(int relayPort) {
        this.relayPort = relayPort;
    }

    public void setRelayRequestUrl(String relayRequestUrl) {
        this.relayRequestUrl = relayRequestUrl;
    }

    public void setRelayServer(String relayServer) {
        this.relayServer = relayServer;
    }

    public void setRelaysPort(int relaysPort) {
        this.relaysPort = relaysPort;
    }

    public void setStreamType(int streamType) {
        this.streamType = streamType;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public void setVersion(String version) {
        this.version = version;
    }
}
