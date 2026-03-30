package com.tplink.iot.musicphonerhythm.bean;

import io.netty.handler.codec.rtsp.RtspHeaders;
import z3.c;

/* JADX INFO: loaded from: classes4.dex */
public class MusicRhythmCryptoResult {

    /* JADX INFO: renamed from: iv, reason: collision with root package name */
    @c("iv")
    private String f46729iv;

    @c("key")
    private String key;

    @c(RtspHeaders.Values.PORT)
    private int port;

    @c(RtspHeaders.Values.TIMEOUT)
    private int timeout;

    public MusicRhythmCryptoResult() {
        this.key = null;
        this.f46729iv = null;
    }

    public String getIv() {
        return this.f46729iv;
    }

    public String getKey() {
        return this.key;
    }

    public int getPort() {
        return this.port;
    }

    public int getTimeout() {
        return this.timeout;
    }

    public void setIv(String str) {
        this.f46729iv = str;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setPort(int i11) {
        this.port = i11;
    }

    public void setTimeout(int i11) {
        this.timeout = i11;
    }

    public MusicRhythmCryptoResult(String str, String str2, int i11, int i12) {
        this.key = str;
        this.f46729iv = str2;
        this.timeout = i11;
        this.port = i12;
    }
}
