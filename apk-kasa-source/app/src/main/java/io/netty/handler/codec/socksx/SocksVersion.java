package io.netty.handler.codec.socksx;

/* JADX INFO: loaded from: classes7.dex */
public enum SocksVersion {
    SOCKS4a((byte) 4),
    SOCKS5((byte) 5),
    UNKNOWN((byte) -1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte f78751b;

    SocksVersion(byte b11) {
        this.f78751b = b11;
    }

    public byte byteValue() {
        return this.f78751b;
    }

    public static SocksVersion valueOf(byte b11) {
        SocksVersion socksVersion = SOCKS4a;
        if (b11 == socksVersion.byteValue()) {
            return socksVersion;
        }
        SocksVersion socksVersion2 = SOCKS5;
        return b11 == socksVersion2.byteValue() ? socksVersion2 : UNKNOWN;
    }
}
