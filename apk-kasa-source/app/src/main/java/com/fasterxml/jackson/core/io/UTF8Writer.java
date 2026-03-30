package com.fasterxml.jackson.core.io;

import androidx.databinding.library.baseAdapters.BR;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Writer;

/* JADX INFO: loaded from: classes.dex */
public final class UTF8Writer extends Writer {
    private final IOContext _context;
    private OutputStream _out;
    private byte[] _outBuffer;
    private final int _outBufferEnd;
    private int _outPtr = 0;
    private int _surrogate;

    public UTF8Writer(IOContext iOContext, OutputStream outputStream) {
        this._context = iOContext;
        this._out = outputStream;
        this._outBuffer = iOContext.allocWriteEncodingBuffer();
        this._outBufferEnd = r1.length - 4;
    }

    protected static void illegalSurrogate(int i11) throws IOException {
        throw new IOException(illegalSurrogateDesc(i11));
    }

    protected static String illegalSurrogateDesc(int i11) {
        if (i11 > 1114111) {
            return "Illegal character point (0x" + Integer.toHexString(i11) + ") to output; max is 0x10FFFF as per RFC 4627";
        }
        if (i11 < 55296) {
            return "Illegal character point (0x" + Integer.toHexString(i11) + ") to output";
        }
        if (i11 <= 56319) {
            return "Unmatched first part of surrogate pair (0x" + Integer.toHexString(i11) + ")";
        }
        return "Unmatched second part of surrogate pair (0x" + Integer.toHexString(i11) + ")";
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        OutputStream outputStream = this._out;
        if (outputStream != null) {
            int i11 = this._outPtr;
            if (i11 > 0) {
                outputStream.write(this._outBuffer, 0, i11);
                this._outPtr = 0;
            }
            OutputStream outputStream2 = this._out;
            this._out = null;
            byte[] bArr = this._outBuffer;
            if (bArr != null) {
                this._outBuffer = null;
                this._context.releaseWriteEncodingBuffer(bArr);
            }
            outputStream2.close();
            int i12 = this._surrogate;
            this._surrogate = 0;
            if (i12 > 0) {
                illegalSurrogate(i12);
            }
        }
    }

    protected int convertSurrogate(int i11) throws IOException {
        int i12 = this._surrogate;
        this._surrogate = 0;
        if (i11 >= 56320 && i11 <= 57343) {
            return ((i12 - 55296) << 10) + 65536 + (i11 - 56320);
        }
        throw new IOException("Broken surrogate pair: first char 0x" + Integer.toHexString(i12) + ", second 0x" + Integer.toHexString(i11) + "; illegal combination");
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() throws IOException {
        OutputStream outputStream = this._out;
        if (outputStream != null) {
            int i11 = this._outPtr;
            if (i11 > 0) {
                outputStream.write(this._outBuffer, 0, i11);
                this._outPtr = 0;
            }
            this._out.flush();
        }
    }

    @Override // java.io.Writer
    public void write(char[] cArr) throws IOException {
        write(cArr, 0, cArr.length);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(char c11) throws IOException {
        write(c11);
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0025, code lost:
    
        continue;
     */
    @Override // java.io.Writer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void write(char[] r8, int r9, int r10) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 228
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.io.UTF8Writer.write(char[], int, int):void");
    }

    @Override // java.io.Writer
    public void write(int i11) throws IOException {
        int i12;
        if (this._surrogate > 0) {
            i11 = convertSurrogate(i11);
        } else if (i11 >= 55296 && i11 <= 57343) {
            if (i11 > 56319) {
                illegalSurrogate(i11);
            }
            this._surrogate = i11;
            return;
        }
        int i13 = this._outPtr;
        if (i13 >= this._outBufferEnd) {
            this._out.write(this._outBuffer, 0, i13);
            this._outPtr = 0;
        }
        if (i11 < 128) {
            byte[] bArr = this._outBuffer;
            int i14 = this._outPtr;
            this._outPtr = i14 + 1;
            bArr[i14] = (byte) i11;
            return;
        }
        int i15 = this._outPtr;
        if (i11 < 2048) {
            byte[] bArr2 = this._outBuffer;
            int i16 = i15 + 1;
            bArr2[i15] = (byte) ((i11 >> 6) | BR.speedTagValue);
            i12 = i16 + 1;
            bArr2[i16] = (byte) ((i11 & 63) | 128);
        } else if (i11 <= 65535) {
            byte[] bArr3 = this._outBuffer;
            int i17 = i15 + 1;
            bArr3[i15] = (byte) ((i11 >> 12) | BR.visible);
            int i18 = i17 + 1;
            bArr3[i17] = (byte) (((i11 >> 6) & 63) | 128);
            bArr3[i18] = (byte) ((i11 & 63) | 128);
            i12 = i18 + 1;
        } else {
            if (i11 > 1114111) {
                illegalSurrogate(i11);
            }
            byte[] bArr4 = this._outBuffer;
            int i19 = i15 + 1;
            bArr4[i15] = (byte) ((i11 >> 18) | 240);
            int i21 = i19 + 1;
            bArr4[i19] = (byte) (((i11 >> 12) & 63) | 128);
            int i22 = i21 + 1;
            bArr4[i21] = (byte) (((i11 >> 6) & 63) | 128);
            i12 = i22 + 1;
            bArr4[i22] = (byte) ((i11 & 63) | 128);
        }
        this._outPtr = i12;
    }

    @Override // java.io.Writer
    public void write(String str) throws IOException {
        write(str, 0, str.length());
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0029, code lost:
    
        continue;
     */
    @Override // java.io.Writer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void write(java.lang.String r8, int r9, int r10) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 238
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.io.UTF8Writer.write(java.lang.String, int, int):void");
    }
}
