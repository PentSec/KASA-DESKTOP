package io.netty.handler.codec.socks;

/* JADX INFO: loaded from: classes7.dex */
public enum SocksAddressType {
    IPv4((byte) 1),
    DOMAIN((byte) 3),
    IPv6((byte) 4),
    UNKNOWN((byte) -1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte f78744b;

    SocksAddressType(byte b11) {
        this.f78744b = b11;
    }

    @Deprecated
    public static SocksAddressType fromByte(byte b11) {
        return valueOf(b11);
    }

    public byte byteValue() {
        return this.f78744b;
    }

    public static SocksAddressType valueOf(byte b11) {
        for (SocksAddressType socksAddressType : values()) {
            if (socksAddressType.f78744b == b11) {
                return socksAddressType;
            }
        }
        return UNKNOWN;
    }
}
