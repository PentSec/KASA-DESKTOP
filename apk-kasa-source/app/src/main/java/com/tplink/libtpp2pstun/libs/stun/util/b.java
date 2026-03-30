package com.tplink.libtpp2pstun.libs.stun.util;

/* JADX INFO: compiled from: Utility.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {
    public static final long a(byte[] value) throws UtilityException {
        if (value.length < 4) {
            throw new UtilityException("Byte array too short!");
        }
        return (((long) (value[0] & 255)) << 24) + ((long) ((value[1] & 255) << 16)) + ((long) ((value[2] & 255) << 8)) + ((long) (value[3] & 255));
    }

    public static final byte b(int value) throws UtilityException {
        if (value <= Math.pow(2.0d, 15.0d) && value >= 0) {
            return (byte) (value & 255);
        }
        throw new UtilityException("Integer value " + value + " is larger than 2^15");
    }

    public static final byte[] c(int value) throws UtilityException {
        byte[] bArr = new byte[2];
        if (value <= Math.pow(2.0d, 31.0d) && value >= 0) {
            bArr[0] = (byte) ((value >>> 8) & 255);
            bArr[1] = (byte) (value & 255);
            return bArr;
        }
        throw new UtilityException("Integer value " + value + " is larger than 2^31");
    }

    public static final int d(byte value) throws UtilityException {
        return value & 255;
    }

    public static final int e(byte[] value) throws UtilityException {
        if (value.length < 2) {
            throw new UtilityException("Byte array too short!");
        }
        return ((value[0] & 255) << 8) + (value[1] & 255);
    }
}
