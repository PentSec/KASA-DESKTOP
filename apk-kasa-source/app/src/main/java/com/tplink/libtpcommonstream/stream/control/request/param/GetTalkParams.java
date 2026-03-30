package com.tplink.libtpcommonstream.stream.control.request.param;

import io.netty.handler.codec.rtsp.RtspHeaders;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class GetTalkParams {
    private String deviceId;

    @c(RtspHeaders.Values.MODE)
    private String mode;
    private String playerId;

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getMode() {
        return this.mode;
    }

    public String getPlayerId() {
        return this.playerId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }

    public void setPlayerId(String playerId) {
        this.playerId = playerId;
    }
}
