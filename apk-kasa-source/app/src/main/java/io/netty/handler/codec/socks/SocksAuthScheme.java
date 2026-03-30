package io.netty.handler.codec.socks;

/* JADX INFO: loaded from: classes7.dex */
public enum SocksAuthScheme {
    NO_AUTH((byte) 0),
    AUTH_GSSAPI((byte) 1),
    AUTH_PASSWORD((byte) 2),
    UNKNOWN((byte) -1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte f78745b;

    SocksAuthScheme(byte b11) {
        this.f78745b = b11;
    }

    @Deprecated
    public static SocksAuthScheme fromByte(byte b11) {
        return valueOf(b11);
    }

    public byte byteValue() {
        return this.f78745b;
    }

    public static SocksAuthScheme valueOf(byte b11) {
        for (SocksAuthScheme socksAuthScheme : values()) {
            if (socksAuthScheme.f78745b == b11) {
                return socksAuthScheme;
            }
        }
        return UNKNOWN;
    }
}
