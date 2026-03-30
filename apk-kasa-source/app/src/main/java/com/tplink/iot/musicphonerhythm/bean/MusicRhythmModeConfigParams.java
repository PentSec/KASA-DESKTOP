package com.tplink.iot.musicphonerhythm.bean;

import io.netty.handler.codec.rtsp.RtspHeaders;
import z3.c;

/* JADX INFO: loaded from: classes4.dex */
public class MusicRhythmModeConfigParams<T> {

    @c("config")
    private T config;

    @c(RtspHeaders.Values.MODE)
    private String mode;

    public MusicRhythmModeConfigParams(String str, T t11) {
        this.mode = str;
        this.config = t11;
    }

    public T getConfig() {
        return this.config;
    }

    public String getMode() {
        return this.mode;
    }

    public void setConfig(T t11) {
        this.config = t11;
    }

    public void setMode(String str) {
        this.mode = str;
    }
}
