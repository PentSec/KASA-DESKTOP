package com.fasterxml.jackson.core.io;

import com.tplink.libtpmediastatistics.SSLClient;
import java.io.CharConversionException;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;

/* JADX INFO: loaded from: classes.dex */
public class UTF32Reader extends Reader {
    protected final boolean _bigEndian;
    protected byte[] _buffer;
    protected int _byteCount;
    protected int _charCount;
    protected final IOContext _context;
    protected InputStream _in;
    protected int _length;
    protected final boolean _managedBuffers;
    protected int _ptr;
    protected char _surrogate = 0;
    protected char[] _tmpBuf;

    public UTF32Reader(IOContext iOContext, InputStream inputStream, byte[] bArr, int i11, int i12, boolean z11) {
        this._context = iOContext;
        this._in = inputStream;
        this._buffer = bArr;
        this._ptr = i11;
        this._length = i12;
        this._bigEndian = z11;
        this._managedBuffers = inputStream != null;
    }

    private void freeBuffers() {
        byte[] bArr = this._buffer;
        if (bArr != null) {
            this._buffer = null;
            this._context.releaseReadIOBuffer(bArr);
        }
    }

    private boolean loadMore(int i11) throws IOException {
        int i12;
        this._byteCount += this._length - i11;
        if (i11 > 0) {
            int i13 = this._ptr;
            if (i13 > 0) {
                byte[] bArr = this._buffer;
                System.arraycopy(bArr, i13, bArr, 0, i11);
                this._ptr = 0;
            }
            this._length = i11;
        } else {
            this._ptr = 0;
            InputStream inputStream = this._in;
            int i14 = inputStream == null ? -1 : inputStream.read(this._buffer);
            if (i14 < 1) {
                this._length = 0;
                if (i14 < 0) {
                    if (this._managedBuffers) {
                        freeBuffers();
                    }
                    return false;
                }
                reportStrangeStream();
            }
            this._length = i14;
        }
        while (true) {
            int i15 = this._length;
            if (i15 >= 4) {
                return true;
            }
            InputStream inputStream2 = this._in;
            if (inputStream2 == null) {
                i12 = -1;
            } else {
                byte[] bArr2 = this._buffer;
                i12 = inputStream2.read(bArr2, i15, bArr2.length - i15);
            }
            if (i12 < 1) {
                if (i12 < 0) {
                    if (this._managedBuffers) {
                        freeBuffers();
                    }
                    reportUnexpectedEOF(this._length, 4);
                }
                reportStrangeStream();
            }
            this._length += i12;
        }
    }

    private void reportBounds(char[] cArr, int i11, int i12) throws IOException {
        throw new ArrayIndexOutOfBoundsException("read(buf," + i11 + SSLClient.COMMA + i12 + "), cbuf[" + cArr.length + "]");
    }

    private void reportInvalid(int i11, int i12, String str) throws IOException {
        int i13 = (this._byteCount + this._ptr) - 1;
        throw new CharConversionException("Invalid UTF-32 character 0x" + Integer.toHexString(i11) + str + " at char #" + (this._charCount + i12) + ", byte #" + i13 + ")");
    }

    private void reportStrangeStream() throws IOException {
        throw new IOException("Strange I/O stream, returned 0 bytes on read");
    }

    private void reportUnexpectedEOF(int i11, int i12) throws IOException {
        int i13 = this._byteCount + i11;
        throw new CharConversionException("Unexpected EOF in the middle of a 4-byte UTF-32 char: got " + i11 + ", needed " + i12 + ", at char #" + this._charCount + ", byte #" + i13 + ")");
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        InputStream inputStream = this._in;
        if (inputStream != null) {
            this._in = null;
            freeBuffers();
            inputStream.close();
        }
    }

    @Override // java.io.Reader
    public int read() throws IOException {
        if (this._tmpBuf == null) {
            this._tmpBuf = new char[1];
        }
        if (read(this._tmpBuf, 0, 1) < 1) {
            return -1;
        }
        return this._tmpBuf[0];
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00ce A[LOOP:0: B:24:0x003e->B:41:0x00ce, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00cc A[SYNTHETIC] */
    @Override // java.io.Reader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int read(char[] r11, int r12, int r13) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.io.UTF32Reader.read(char[], int, int):int");
    }
}
