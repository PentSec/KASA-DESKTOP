package io.netty.handler.codec.haproxy;

/* JADX INFO: loaded from: classes7.dex */
public enum HAProxyProtocolVersion {
    V1((byte) 16),
    V2((byte) 32);

    private static final byte VERSION_MASK = -16;
    private final byte byteValue;

    HAProxyProtocolVersion(byte b11) {
        this.byteValue = b11;
    }

    public byte byteValue() {
        return this.byteValue;
    }

    public static HAProxyProtocolVersion valueOf(byte b11) {
        int i11 = b11 & VERSION_MASK;
        byte b12 = (byte) i11;
        if (b12 == 16) {
            return V1;
        }
        if (b12 == 32) {
            return V2;
        }
        throw new IllegalArgumentException("unknown version: " + i11);
    }
}
