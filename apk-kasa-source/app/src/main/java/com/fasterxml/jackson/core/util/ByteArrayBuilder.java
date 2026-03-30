package com.fasterxml.jackson.core.util;

import java.io.OutputStream;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
public final class ByteArrayBuilder extends OutputStream {
    public static final byte[] NO_BYTES = new byte[0];
    private final BufferRecycler _bufferRecycler;
    private byte[] _currBlock;
    private int _currBlockPtr;
    private final LinkedList<byte[]> _pastBlocks;
    private int _pastLen;

    public ByteArrayBuilder() {
        this((BufferRecycler) null);
    }

    private void _allocMore() {
        int length = this._pastLen + this._currBlock.length;
        if (length < 0) {
            throw new IllegalStateException("Maximum Java array size (2GB) exceeded by `ByteArrayBuilder`");
        }
        this._pastLen = length;
        int iMax = Math.max(length >> 1, 1000);
        if (iMax > 262144) {
            iMax = 262144;
        }
        this._pastBlocks.add(this._currBlock);
        this._currBlock = new byte[iMax];
        this._currBlockPtr = 0;
    }

    public void append(int i11) {
        if (this._currBlockPtr >= this._currBlock.length) {
            _allocMore();
        }
        byte[] bArr = this._currBlock;
        int i12 = this._currBlockPtr;
        this._currBlockPtr = i12 + 1;
        bArr[i12] = (byte) i11;
    }

    public void appendThreeBytes(int i11) {
        int i12 = this._currBlockPtr;
        int i13 = i12 + 2;
        byte[] bArr = this._currBlock;
        if (i13 >= bArr.length) {
            append(i11 >> 16);
            append(i11 >> 8);
            append(i11);
        } else {
            int i14 = i12 + 1;
            bArr[i12] = (byte) (i11 >> 16);
            int i15 = i14 + 1;
            bArr[i14] = (byte) (i11 >> 8);
            this._currBlockPtr = i15 + 1;
            bArr[i15] = (byte) i11;
        }
    }

    public void appendTwoBytes(int i11) {
        int i12 = this._currBlockPtr;
        int i13 = i12 + 1;
        byte[] bArr = this._currBlock;
        if (i13 >= bArr.length) {
            append(i11 >> 8);
            append(i11);
        } else {
            int i14 = i12 + 1;
            bArr[i12] = (byte) (i11 >> 8);
            this._currBlockPtr = i14 + 1;
            bArr[i14] = (byte) i11;
        }
    }

    public byte[] completeAndCoalesce(int i11) {
        this._currBlockPtr = i11;
        return toByteArray();
    }

    public byte[] finishCurrentSegment() {
        _allocMore();
        return this._currBlock;
    }

    public byte[] getCurrentSegment() {
        return this._currBlock;
    }

    public int getCurrentSegmentLength() {
        return this._currBlockPtr;
    }

    public void release() {
        byte[] bArr;
        reset();
        BufferRecycler bufferRecycler = this._bufferRecycler;
        if (bufferRecycler == null || (bArr = this._currBlock) == null) {
            return;
        }
        bufferRecycler.releaseByteBuffer(2, bArr);
        this._currBlock = null;
    }

    public void reset() {
        this._pastLen = 0;
        this._currBlockPtr = 0;
        if (this._pastBlocks.isEmpty()) {
            return;
        }
        this._pastBlocks.clear();
    }

    public byte[] resetAndGetFirstSegment() {
        reset();
        return this._currBlock;
    }

    public void setCurrentSegmentLength(int i11) {
        this._currBlockPtr = i11;
    }

    public byte[] toByteArray() {
        int i11 = this._pastLen + this._currBlockPtr;
        if (i11 == 0) {
            return NO_BYTES;
        }
        byte[] bArr = new byte[i11];
        int i12 = 0;
        for (byte[] bArr2 : this._pastBlocks) {
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i12, length);
            i12 += length;
        }
        System.arraycopy(this._currBlock, 0, bArr, i12, this._currBlockPtr);
        int i13 = i12 + this._currBlockPtr;
        if (i13 == i11) {
            if (!this._pastBlocks.isEmpty()) {
                reset();
            }
            return bArr;
        }
        throw new RuntimeException("Internal error: total len assumed to be " + i11 + ", copied " + i13 + " bytes");
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    public ByteArrayBuilder(BufferRecycler bufferRecycler) {
        this(bufferRecycler, 500);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i11, int i12) {
        while (true) {
            int iMin = Math.min(this._currBlock.length - this._currBlockPtr, i12);
            if (iMin > 0) {
                System.arraycopy(bArr, i11, this._currBlock, this._currBlockPtr, iMin);
                i11 += iMin;
                this._currBlockPtr += iMin;
                i12 -= iMin;
            }
            if (i12 <= 0) {
                return;
            } else {
                _allocMore();
            }
        }
    }

    public ByteArrayBuilder(int i11) {
        this(null, i11);
    }

    public ByteArrayBuilder(BufferRecycler bufferRecycler, int i11) {
        this._pastBlocks = new LinkedList<>();
        this._bufferRecycler = bufferRecycler;
        this._currBlock = bufferRecycler == null ? new byte[i11] : bufferRecycler.allocByteBuffer(2);
    }

    @Override // java.io.OutputStream
    public void write(int i11) {
        append(i11);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() {
    }
}
