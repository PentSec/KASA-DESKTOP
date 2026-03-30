package net.jpountz.xxhash;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes8.dex */
public abstract class XXHash32 {
    public final int hash(ByteBuffer byteBuffer, int i11) {
        int iHash = hash(byteBuffer, byteBuffer.position(), byteBuffer.remaining(), i11);
        byteBuffer.position(byteBuffer.limit());
        return iHash;
    }

    public abstract int hash(ByteBuffer byteBuffer, int i11, int i12, int i13);

    public abstract int hash(byte[] bArr, int i11, int i12, int i13);

    public String toString() {
        return getClass().getSimpleName();
    }
}
