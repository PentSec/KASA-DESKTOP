package net.jpountz.util;

import java.lang.reflect.Field;
import java.nio.ByteOrder;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes8.dex */
public enum UnsafeUtils {
    ;

    private static final long BYTE_ARRAY_OFFSET;
    private static final int BYTE_ARRAY_SCALE;
    private static final long INT_ARRAY_OFFSET;
    private static final int INT_ARRAY_SCALE;
    private static final long SHORT_ARRAY_OFFSET;
    private static final int SHORT_ARRAY_SCALE;
    private static final Unsafe UNSAFE;

    static {
        try {
            Field declaredField = Unsafe.class.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            Unsafe unsafe = (Unsafe) declaredField.get(null);
            UNSAFE = unsafe;
            BYTE_ARRAY_OFFSET = unsafe.arrayBaseOffset(byte[].class);
            BYTE_ARRAY_SCALE = unsafe.arrayIndexScale(byte[].class);
            INT_ARRAY_OFFSET = unsafe.arrayBaseOffset(int[].class);
            INT_ARRAY_SCALE = unsafe.arrayIndexScale(int[].class);
            SHORT_ARRAY_OFFSET = unsafe.arrayBaseOffset(short[].class);
            SHORT_ARRAY_SCALE = unsafe.arrayIndexScale(short[].class);
        } catch (IllegalAccessException unused) {
            throw new ExceptionInInitializerError("Cannot access Unsafe");
        } catch (NoSuchFieldException unused2) {
            throw new ExceptionInInitializerError("Cannot access Unsafe");
        } catch (SecurityException unused3) {
            throw new ExceptionInInitializerError("Cannot access Unsafe");
        }
    }

    public static void checkLength(int i11) {
        SafeUtils.checkLength(i11);
    }

    public static void checkRange(byte[] bArr, int i11) {
        SafeUtils.checkRange(bArr, i11);
    }

    public static byte readByte(byte[] bArr, int i11) {
        return UNSAFE.getByte(bArr, BYTE_ARRAY_OFFSET + ((long) (BYTE_ARRAY_SCALE * i11)));
    }

    public static int readInt(byte[] bArr, int i11) {
        return UNSAFE.getInt(bArr, BYTE_ARRAY_OFFSET + ((long) i11));
    }

    public static int readIntLE(byte[] bArr, int i11) {
        int i12 = readInt(bArr, i11);
        return Utils.NATIVE_BYTE_ORDER == ByteOrder.BIG_ENDIAN ? Integer.reverseBytes(i12) : i12;
    }

    public static long readLong(byte[] bArr, int i11) {
        return UNSAFE.getLong(bArr, BYTE_ARRAY_OFFSET + ((long) i11));
    }

    public static long readLongLE(byte[] bArr, int i11) {
        long j11 = readLong(bArr, i11);
        return Utils.NATIVE_BYTE_ORDER == ByteOrder.BIG_ENDIAN ? Long.reverseBytes(j11) : j11;
    }

    public static short readShort(byte[] bArr, int i11) {
        return UNSAFE.getShort(bArr, BYTE_ARRAY_OFFSET + ((long) i11));
    }

    public static int readShortLE(byte[] bArr, int i11) {
        short sReverseBytes = readShort(bArr, i11);
        if (Utils.NATIVE_BYTE_ORDER == ByteOrder.BIG_ENDIAN) {
            sReverseBytes = Short.reverseBytes(sReverseBytes);
        }
        return sReverseBytes & 65535;
    }

    public static void writeByte(byte[] bArr, int i11, byte b11) {
        UNSAFE.putByte(bArr, BYTE_ARRAY_OFFSET + ((long) (BYTE_ARRAY_SCALE * i11)), b11);
    }

    public static void writeInt(byte[] bArr, int i11, int i12) {
        UNSAFE.putInt(bArr, BYTE_ARRAY_OFFSET + ((long) i11), i12);
    }

    public static void writeLong(byte[] bArr, int i11, long j11) {
        UNSAFE.putLong(bArr, BYTE_ARRAY_OFFSET + ((long) i11), j11);
    }

    public static void writeShort(byte[] bArr, int i11, short s11) {
        UNSAFE.putShort(bArr, BYTE_ARRAY_OFFSET + ((long) i11), s11);
    }

    public static void writeShortLE(byte[] bArr, int i11, int i12) {
        writeByte(bArr, i11, (byte) i12);
        writeByte(bArr, i11 + 1, (byte) (i12 >>> 8));
    }

    public static void checkRange(byte[] bArr, int i11, int i12) {
        SafeUtils.checkRange(bArr, i11, i12);
    }

    public static int readInt(int[] iArr, int i11) {
        return UNSAFE.getInt(iArr, INT_ARRAY_OFFSET + ((long) (INT_ARRAY_SCALE * i11)));
    }

    public static int readShort(short[] sArr, int i11) {
        return UNSAFE.getShort(sArr, SHORT_ARRAY_OFFSET + ((long) (SHORT_ARRAY_SCALE * i11))) & 65535;
    }

    public static void writeByte(byte[] bArr, int i11, int i12) {
        writeByte(bArr, i11, (byte) i12);
    }

    public static void writeInt(int[] iArr, int i11, int i12) {
        UNSAFE.putInt(iArr, INT_ARRAY_OFFSET + ((long) (INT_ARRAY_SCALE * i11)), i12);
    }

    public static void writeShort(short[] sArr, int i11, int i12) {
        UNSAFE.putShort(sArr, SHORT_ARRAY_OFFSET + ((long) (SHORT_ARRAY_SCALE * i11)), (short) i12);
    }
}
