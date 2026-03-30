package io.netty.handler.codec.socks;

/* JADX INFO: loaded from: classes7.dex */
public enum SocksAuthStatus {
    SUCCESS((byte) 0),
    FAILURE((byte) -1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte f78746b;

    SocksAuthStatus(byte b11) {
        this.f78746b = b11;
    }

    @Deprecated
    public static SocksAuthStatus fromByte(byte b11) {
        return valueOf(b11);
    }

    public byte byteValue() {
        return this.f78746b;
    }

    public static SocksAuthStatus valueOf(byte b11) {
        for (SocksAuthStatus socksAuthStatus : values()) {
            if (socksAuthStatus.f78746b == b11) {
                return socksAuthStatus;
            }
        }
        return FAILURE;
    }
}
