package ja0;

import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheRequest;

/* JADX INFO: compiled from: PacketUtil.java */
/* JADX INFO: loaded from: classes6.dex */
public class c {
    public static long a(byte[] data, int start) {
        return (data[start + 3] & 255) | ((data[start] & 255) << 24) | ((data[start + 1] & 255) << 16) | ((data[start + 2] & 255) << 8);
    }

    public static int b(byte[] data, int start) {
        return data[start + 1] & 255;
    }

    public static byte[] c(long value) {
        return new byte[]{(byte) (value >> 24), (byte) (value >> 16), (byte) (value >> 8), (byte) value};
    }

    public static byte[] d(int type) {
        return new byte[]{DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE, (byte) type, 0, 0};
    }

    public static byte[] e(boolean highest, long value) {
        return new byte[]{(byte) (highest ? (value >> 24) | 128 : (value >> 24) & 127), (byte) (value >> 16), (byte) (value >> 8), (byte) value};
    }
}
