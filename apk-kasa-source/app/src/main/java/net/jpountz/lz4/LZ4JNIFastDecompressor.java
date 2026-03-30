package net.jpountz.lz4;

import java.nio.ByteBuffer;
import net.jpountz.util.ByteBufferUtils;
import net.jpountz.util.SafeUtils;

/* JADX INFO: loaded from: classes8.dex */
final class LZ4JNIFastDecompressor extends LZ4FastDecompressor {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final LZ4JNIFastDecompressor INSTANCE = new LZ4JNIFastDecompressor();
    private static LZ4FastDecompressor SAFE_INSTANCE;

    LZ4JNIFastDecompressor() {
    }

    @Override // net.jpountz.lz4.LZ4FastDecompressor, net.jpountz.lz4.LZ4Decompressor
    public final int decompress(byte[] bArr, int i11, byte[] bArr2, int i12, int i13) {
        SafeUtils.checkRange(bArr, i11);
        SafeUtils.checkRange(bArr2, i12, i13);
        int iLZ4_decompress_fast = LZ4JNI.LZ4_decompress_fast(bArr, null, i11, bArr2, null, i12, i13);
        if (iLZ4_decompress_fast >= 0) {
            return iLZ4_decompress_fast;
        }
        throw new LZ4Exception("Error decoding offset " + (i11 - iLZ4_decompress_fast) + " of input buffer");
    }

    @Override // net.jpountz.lz4.LZ4FastDecompressor
    public int decompress(ByteBuffer byteBuffer, int i11, ByteBuffer byteBuffer2, int i12, int i13) {
        ByteBuffer byteBuffer3;
        byte[] bArr;
        ByteBuffer byteBuffer4;
        int iArrayOffset;
        byte[] bArrArray;
        ByteBufferUtils.checkNotReadOnly(byteBuffer2);
        ByteBufferUtils.checkRange(byteBuffer, i11);
        ByteBufferUtils.checkRange(byteBuffer2, i12, i13);
        if ((!byteBuffer.hasArray() && !byteBuffer.isDirect()) || (!byteBuffer2.hasArray() && !byteBuffer2.isDirect())) {
            LZ4FastDecompressor lZ4FastDecompressorFastDecompressor = SAFE_INSTANCE;
            if (lZ4FastDecompressorFastDecompressor == null) {
                lZ4FastDecompressorFastDecompressor = LZ4Factory.safeInstance().fastDecompressor();
                SAFE_INSTANCE = lZ4FastDecompressorFastDecompressor;
            }
            return lZ4FastDecompressorFastDecompressor.decompress(byteBuffer, i11, byteBuffer2, i12, i13);
        }
        if (byteBuffer.hasArray()) {
            byte[] bArrArray2 = byteBuffer.array();
            i11 += byteBuffer.arrayOffset();
            bArr = bArrArray2;
            byteBuffer3 = null;
        } else {
            byteBuffer3 = byteBuffer;
            bArr = null;
        }
        if (byteBuffer2.hasArray()) {
            bArrArray = byteBuffer2.array();
            iArrayOffset = i12 + byteBuffer2.arrayOffset();
            byteBuffer4 = null;
        } else {
            byteBuffer4 = byteBuffer2;
            iArrayOffset = i12;
            bArrArray = null;
        }
        int iLZ4_decompress_fast = LZ4JNI.LZ4_decompress_fast(bArr, byteBuffer3, i11, bArrArray, byteBuffer4, iArrayOffset, i13);
        if (iLZ4_decompress_fast >= 0) {
            return iLZ4_decompress_fast;
        }
        throw new LZ4Exception("Error decoding offset " + (i11 - iLZ4_decompress_fast) + " of input buffer");
    }
}
