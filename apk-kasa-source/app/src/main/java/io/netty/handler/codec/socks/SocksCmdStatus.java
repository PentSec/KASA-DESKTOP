package io.netty.handler.codec.socks;

/* JADX INFO: loaded from: classes7.dex */
public enum SocksCmdStatus {
    SUCCESS((byte) 0),
    FAILURE((byte) 1),
    FORBIDDEN((byte) 2),
    NETWORK_UNREACHABLE((byte) 3),
    HOST_UNREACHABLE((byte) 4),
    REFUSED((byte) 5),
    TTL_EXPIRED((byte) 6),
    COMMAND_NOT_SUPPORTED((byte) 7),
    ADDRESS_NOT_SUPPORTED((byte) 8),
    UNASSIGNED((byte) -1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte f78747b;

    SocksCmdStatus(byte b11) {
        this.f78747b = b11;
    }

    @Deprecated
    public static SocksCmdStatus fromByte(byte b11) {
        return valueOf(b11);
    }

    public byte byteValue() {
        return this.f78747b;
    }

    public static SocksCmdStatus valueOf(byte b11) {
        for (SocksCmdStatus socksCmdStatus : values()) {
            if (socksCmdStatus.f78747b == b11) {
                return socksCmdStatus;
            }
        }
        return UNASSIGNED;
    }
}
