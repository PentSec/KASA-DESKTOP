package io.netty.handler.codec.socks;

/* JADX INFO: loaded from: classes7.dex */
public enum SocksSubnegotiationVersion {
    AUTH_PASSWORD((byte) 1),
    UNKNOWN((byte) -1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte f78750b;

    SocksSubnegotiationVersion(byte b11) {
        this.f78750b = b11;
    }

    @Deprecated
    public static SocksSubnegotiationVersion fromByte(byte b11) {
        return valueOf(b11);
    }

    public byte byteValue() {
        return this.f78750b;
    }

    public static SocksSubnegotiationVersion valueOf(byte b11) {
        for (SocksSubnegotiationVersion socksSubnegotiationVersion : values()) {
            if (socksSubnegotiationVersion.f78750b == b11) {
                return socksSubnegotiationVersion;
            }
        }
        return UNKNOWN;
    }
}
