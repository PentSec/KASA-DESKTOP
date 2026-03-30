package net.jpountz.lz4;

import java.nio.ByteBuffer;
import net.jpountz.util.Native;

/* JADX INFO: loaded from: classes8.dex */
enum LZ4JNI {
    ;

    static {
        Native.load();
        init();
    }

    static native int LZ4_compressBound(int i11);

    static native int LZ4_compressHC(byte[] bArr, ByteBuffer byteBuffer, int i11, int i12, byte[] bArr2, ByteBuffer byteBuffer2, int i13, int i14, int i15);

    static native int LZ4_compress_limitedOutput(byte[] bArr, ByteBuffer byteBuffer, int i11, int i12, byte[] bArr2, ByteBuffer byteBuffer2, int i13, int i14);

    static native int LZ4_decompress_fast(byte[] bArr, ByteBuffer byteBuffer, int i11, byte[] bArr2, ByteBuffer byteBuffer2, int i12, int i13);

    static native int LZ4_decompress_safe(byte[] bArr, ByteBuffer byteBuffer, int i11, int i12, byte[] bArr2, ByteBuffer byteBuffer2, int i13, int i14);

    static native void init();
}
