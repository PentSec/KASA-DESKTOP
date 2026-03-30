package com.tplink.iot.musicphonerhythm.bean;

import com.tplink.libtapoiotnetwork.bean.common.params.DeviceInfoParams;
import io.netty.handler.codec.rtsp.RtspHeaders;
import z3.c;

/* JADX INFO: loaded from: classes4.dex */
public class MusicRhythmModerRemoteParams extends DeviceInfoParams {

    @c(RtspHeaders.Values.MODE)
    private String mode;

    public MusicRhythmModerRemoteParams(String str) {
        this.mode = str;
    }

    public String getMode() {
        return this.mode;
    }

    public void setMode(String str) {
        this.mode = str;
    }
}
