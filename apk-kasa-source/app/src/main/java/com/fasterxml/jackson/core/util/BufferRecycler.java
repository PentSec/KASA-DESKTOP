package com.fasterxml.jackson.core.util;

import com.google.android.exoplayer2.PlaybackException;

/* JADX INFO: loaded from: classes.dex */
public class BufferRecycler {
    private static final int[] BYTE_BUFFER_LENGTHS = {8000, 8000, PlaybackException.ERROR_CODE_IO_UNSPECIFIED, PlaybackException.ERROR_CODE_IO_UNSPECIFIED};
    private static final int[] CHAR_BUFFER_LENGTHS = {4000, 4000, 200, 200};
    protected final byte[][] _byteBuffers;
    protected final char[][] _charBuffers;

    public BufferRecycler() {
        this(4, 4);
    }

    public final byte[] allocByteBuffer(int i11) {
        return allocByteBuffer(i11, 0);
    }

    public final char[] allocCharBuffer(int i11) {
        return allocCharBuffer(i11, 0);
    }

    protected byte[] balloc(int i11) {
        return new byte[i11];
    }

    protected int byteBufferLength(int i11) {
        return BYTE_BUFFER_LENGTHS[i11];
    }

    protected char[] calloc(int i11) {
        return new char[i11];
    }

    protected int charBufferLength(int i11) {
        return CHAR_BUFFER_LENGTHS[i11];
    }

    public void releaseByteBuffer(int i11, byte[] bArr) {
        this._byteBuffers[i11] = bArr;
    }

    public void releaseCharBuffer(int i11, char[] cArr) {
        this._charBuffers[i11] = cArr;
    }

    protected BufferRecycler(int i11, int i12) {
        this._byteBuffers = new byte[i11][];
        this._charBuffers = new char[i12][];
    }

    public byte[] allocByteBuffer(int i11, int i12) {
        int iByteBufferLength = byteBufferLength(i11);
        if (i12 < iByteBufferLength) {
            i12 = iByteBufferLength;
        }
        byte[][] bArr = this._byteBuffers;
        byte[] bArr2 = bArr[i11];
        if (bArr2 == null || bArr2.length < i12) {
            return balloc(i12);
        }
        bArr[i11] = null;
        return bArr2;
    }

    public char[] allocCharBuffer(int i11, int i12) {
        int iCharBufferLength = charBufferLength(i11);
        if (i12 < iCharBufferLength) {
            i12 = iCharBufferLength;
        }
        char[][] cArr = this._charBuffers;
        char[] cArr2 = cArr[i11];
        if (cArr2 == null || cArr2.length < i12) {
            return calloc(i12);
        }
        cArr[i11] = null;
        return cArr2;
    }
}
