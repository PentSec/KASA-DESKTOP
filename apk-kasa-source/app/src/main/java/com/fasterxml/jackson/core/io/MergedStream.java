package com.fasterxml.jackson.core.io;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class MergedStream extends InputStream {
    private byte[] _b;
    private final IOContext _ctxt;
    private final int _end;
    private final InputStream _in;
    private int _ptr;

    public MergedStream(IOContext iOContext, InputStream inputStream, byte[] bArr, int i11, int i12) {
        this._ctxt = iOContext;
        this._in = inputStream;
        this._b = bArr;
        this._ptr = i11;
        this._end = i12;
    }

    private void _free() {
        byte[] bArr = this._b;
        if (bArr != null) {
            this._b = null;
            IOContext iOContext = this._ctxt;
            if (iOContext != null) {
                iOContext.releaseReadIOBuffer(bArr);
            }
        }
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        return this._b != null ? this._end - this._ptr : this._in.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        _free();
        this._in.close();
    }

    @Override // java.io.InputStream
    public void mark(int i11) {
        if (this._b == null) {
            this._in.mark(i11);
        }
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this._b == null && this._in.markSupported();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        byte[] bArr = this._b;
        if (bArr == null) {
            return this._in.read();
        }
        int i11 = this._ptr;
        int i12 = i11 + 1;
        this._ptr = i12;
        int i13 = bArr[i11] & 255;
        if (i12 >= this._end) {
            _free();
        }
        return i13;
    }

    @Override // java.io.InputStream
    public void reset() throws IOException {
        if (this._b == null) {
            this._in.reset();
        }
    }

    @Override // java.io.InputStream
    public long skip(long j11) throws IOException {
        long j12;
        if (this._b != null) {
            int i11 = this._end;
            int i12 = this._ptr;
            long j13 = i11 - i12;
            if (j13 > j11) {
                this._ptr = i12 + ((int) j11);
                return j11;
            }
            _free();
            j12 = j13 + 0;
            j11 -= j13;
        } else {
            j12 = 0;
        }
        return j11 > 0 ? j12 + this._in.skip(j11) : j12;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        byte[] bArr2 = this._b;
        if (bArr2 != null) {
            int i13 = this._end;
            int i14 = this._ptr;
            int i15 = i13 - i14;
            if (i12 > i15) {
                i12 = i15;
            }
            System.arraycopy(bArr2, i14, bArr, i11, i12);
            int i16 = this._ptr + i12;
            this._ptr = i16;
            if (i16 >= this._end) {
                _free();
            }
            return i12;
        }
        return this._in.read(bArr, i11, i12);
    }
}
