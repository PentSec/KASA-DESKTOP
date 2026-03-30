package io.netty.handler.codec.socks;

/* JADX INFO: loaded from: classes7.dex */
public enum SocksCmdType {
    CONNECT((byte) 1),
    BIND((byte) 2),
    UDP((byte) 3),
    UNKNOWN((byte) -1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte f78748b;

    SocksCmdType(byte b11) {
        this.f78748b = b11;
    }

    @Deprecated
    public static SocksCmdType fromByte(byte b11) {
        return valueOf(b11);
    }

    public byte byteValue() {
        return this.f78748b;
    }

    public static SocksCmdType valueOf(byte b11) {
        for (SocksCmdType socksCmdType : values()) {
            if (socksCmdType.f78748b == b11) {
                return socksCmdType;
            }
        }
        return UNKNOWN;
    }
}
