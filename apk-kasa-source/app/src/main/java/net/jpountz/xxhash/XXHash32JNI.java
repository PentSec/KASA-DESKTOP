package net.jpountz.xxhash;

import java.nio.ByteBuffer;
import net.jpountz.util.ByteBufferUtils;
import net.jpountz.util.SafeUtils;

/* JADX INFO: loaded from: classes8.dex */
final class XXHash32JNI extends XXHash32 {
    public static final XXHash32 INSTANCE = new XXHash32JNI();
    private static XXHash32 SAFE_INSTANCE;

    XXHash32JNI() {
    }

    @Override // net.jpountz.xxhash.XXHash32
    public int hash(byte[] bArr, int i11, int i12, int i13) {
        SafeUtils.checkRange(bArr, i11, i12);
        return XXHashJNI.XXH32(bArr, i11, i12, i13);
    }

    @Override // net.jpountz.xxhash.XXHash32
    public int hash(ByteBuffer byteBuffer, int i11, int i12, int i13) {
        if (byteBuffer.isDirect()) {
            ByteBufferUtils.checkRange(byteBuffer, i11, i12);
            return XXHashJNI.XXH32BB(byteBuffer, i11, i12, i13);
        }
        if (byteBuffer.hasArray()) {
            return hash(byteBuffer.array(), i11 + byteBuffer.arrayOffset(), i12, i13);
        }
        XXHash32 xXHash32Hash32 = SAFE_INSTANCE;
        if (xXHash32Hash32 == null) {
            xXHash32Hash32 = XXHashFactory.safeInstance().hash32();
            SAFE_INSTANCE = xXHash32Hash32;
        }
        return xXHash32Hash32.hash(byteBuffer, i11, i12, i13);
    }
}
