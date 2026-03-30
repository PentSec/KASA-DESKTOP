package net.jpountz.lz4;

import java.nio.ByteBuffer;
import net.jpountz.util.ByteBufferUtils;
import net.jpountz.util.SafeUtils;

/* JADX INFO: loaded from: classes8.dex */
final class LZ4JNICompressor extends LZ4Compressor {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final LZ4Compressor INSTANCE = new LZ4JNICompressor();
    private static LZ4Compressor SAFE_INSTANCE;

    LZ4JNICompressor() {
    }

    @Override // net.jpountz.lz4.LZ4Compressor
    public int compress(byte[] bArr, int i11, int i12, byte[] bArr2, int i13, int i14) {
        SafeUtils.checkRange(bArr, i11, i12);
        SafeUtils.checkRange(bArr2, i13, i14);
        int iLZ4_compress_limitedOutput = LZ4JNI.LZ4_compress_limitedOutput(bArr, null, i11, i12, bArr2, null, i13, i14);
        if (iLZ4_compress_limitedOutput > 0) {
            return iLZ4_compress_limitedOutput;
        }
        throw new LZ4Exception("maxDestLen is too small");
    }

    @Override // net.jpountz.lz4.LZ4Compressor
    public int compress(ByteBuffer byteBuffer, int i11, int i12, ByteBuffer byteBuffer2, int i13, int i14) {
        ByteBuffer byteBuffer3;
        int iArrayOffset;
        byte[] bArrArray;
        ByteBuffer byteBuffer4;
        int iArrayOffset2;
        byte[] bArrArray2;
        ByteBufferUtils.checkNotReadOnly(byteBuffer2);
        ByteBufferUtils.checkRange(byteBuffer, i11, i12);
        ByteBufferUtils.checkRange(byteBuffer2, i13, i14);
        if ((!byteBuffer.hasArray() && !byteBuffer.isDirect()) || (!byteBuffer2.hasArray() && !byteBuffer2.isDirect())) {
            LZ4Compressor lZ4CompressorFastCompressor = SAFE_INSTANCE;
            if (lZ4CompressorFastCompressor == null) {
                lZ4CompressorFastCompressor = LZ4Factory.safeInstance().fastCompressor();
                SAFE_INSTANCE = lZ4CompressorFastCompressor;
            }
            return lZ4CompressorFastCompressor.compress(byteBuffer, i11, i12, byteBuffer2, i13, i14);
        }
        if (byteBuffer.hasArray()) {
            bArrArray = byteBuffer.array();
            byteBuffer3 = null;
            iArrayOffset = byteBuffer.arrayOffset() + i11;
        } else {
            byteBuffer3 = byteBuffer;
            iArrayOffset = i11;
            bArrArray = null;
        }
        if (byteBuffer2.hasArray()) {
            bArrArray2 = byteBuffer2.array();
            byteBuffer4 = null;
            iArrayOffset2 = i13 + byteBuffer2.arrayOffset();
        } else {
            byteBuffer4 = byteBuffer2;
            iArrayOffset2 = i13;
            bArrArray2 = null;
        }
        int iLZ4_compress_limitedOutput = LZ4JNI.LZ4_compress_limitedOutput(bArrArray, byteBuffer3, iArrayOffset, i12, bArrArray2, byteBuffer4, iArrayOffset2, i14);
        if (iLZ4_compress_limitedOutput > 0) {
            return iLZ4_compress_limitedOutput;
        }
        throw new LZ4Exception("maxDestLen is too small");
    }
}
