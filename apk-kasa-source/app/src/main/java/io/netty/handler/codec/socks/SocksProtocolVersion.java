package io.netty.handler.codec.socks;

/* JADX INFO: loaded from: classes7.dex */
public enum SocksProtocolVersion {
    SOCKS4a((byte) 4),
    SOCKS5((byte) 5),
    UNKNOWN((byte) -1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte f78749b;

    SocksProtocolVersion(byte b11) {
        this.f78749b = b11;
    }

    @Deprecated
    public static SocksProtocolVersion fromByte(byte b11) {
        return valueOf(b11);
    }

    public byte byteValue() {
        return this.f78749b;
    }

    public static SocksProtocolVersion valueOf(byte b11) {
        for (SocksProtocolVersion socksProtocolVersion : values()) {
            if (socksProtocolVersion.f78749b == b11) {
                return socksProtocolVersion;
            }
        }
        return UNKNOWN;
    }
}
