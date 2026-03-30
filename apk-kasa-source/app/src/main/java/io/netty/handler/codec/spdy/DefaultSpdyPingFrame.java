package io.netty.handler.codec.spdy;

import io.netty.util.internal.StringUtil;

/* JADX INFO: loaded from: classes7.dex */
public class DefaultSpdyPingFrame implements SpdyPingFrame {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private int f78752id;

    public DefaultSpdyPingFrame(int i11) {
        setId(i11);
    }

    @Override // io.netty.handler.codec.spdy.SpdyPingFrame
    public int id() {
        return this.f78752id;
    }

    @Override // io.netty.handler.codec.spdy.SpdyPingFrame
    public SpdyPingFrame setId(int i11) {
        this.f78752id = i11;
        return this;
    }

    public String toString() {
        return StringUtil.simpleClassName(this) + StringUtil.NEWLINE + "--> ID = " + id();
    }
}
