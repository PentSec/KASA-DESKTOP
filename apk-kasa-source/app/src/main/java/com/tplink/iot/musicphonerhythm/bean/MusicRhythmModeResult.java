package com.tplink.iot.musicphonerhythm.bean;

import io.netty.handler.codec.rtsp.RtspHeaders;
import z3.c;

/* JADX INFO: loaded from: classes4.dex */
public class MusicRhythmModeResult {

    @c(RtspHeaders.Values.MODE)
    private String mode;

    public MusicRhythmModeResult(String str) {
        this.mode = str;
    }

    public String getMode() {
        return this.mode;
    }

    public void setMode(String str) {
        this.mode = str;
    }
}
