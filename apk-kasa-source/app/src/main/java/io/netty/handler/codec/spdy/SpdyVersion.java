package io.netty.handler.codec.spdy;

/* JADX INFO: loaded from: classes7.dex */
public enum SpdyVersion {
    SPDY_3_1(3, 1);

    private final int minorVersion;
    private final int version;

    SpdyVersion(int i11, int i12) {
        this.version = i11;
        this.minorVersion = i12;
    }

    int getMinorVersion() {
        return this.minorVersion;
    }

    int getVersion() {
        return this.version;
    }
}
