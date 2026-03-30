package net.jpountz.xxhash;

import java.nio.ByteBuffer;
import net.jpountz.util.ByteBufferUtils;
import net.jpountz.util.SafeUtils;

/* JADX INFO: loaded from: classes8.dex */
final class XXHash64JNI extends XXHash64 {
    public static final XXHash64 INSTANCE = new XXHash64JNI();
    private static XXHash64 SAFE_INSTANCE;

    XXHash64JNI() {
    }

    @Override // net.jpountz.xxhash.XXHash64
    public long hash(byte[] bArr, int i11, int i12, long j11) {
        SafeUtils.checkRange(bArr, i11, i12);
        return XXHashJNI.XXH64(bArr, i11, i12, j11);
    }

    @Override // net.jpountz.xxhash.XXHash64
    public long hash(ByteBuffer byteBuffer, int i11, int i12, long j11) {
        if (byteBuffer.isDirect()) {
            ByteBufferUtils.checkRange(byteBuffer, i11, i12);
            return XXHashJNI.XXH64BB(byteBuffer, i11, i12, j11);
        }
        if (byteBuffer.hasArray()) {
            return hash(byteBuffer.array(), i11 + byteBuffer.arrayOffset(), i12, j11);
        }
        XXHash64 xXHash64Hash64 = SAFE_INSTANCE;
        if (xXHash64Hash64 == null) {
            xXHash64Hash64 = XXHashFactory.safeInstance().hash64();
            SAFE_INSTANCE = xXHash64Hash64;
        }
        return xXHash64Hash64.hash(byteBuffer, i11, i12, j11);
    }
}
