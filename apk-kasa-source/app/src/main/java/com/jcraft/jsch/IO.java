package com.jcraft.jsch;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes2.dex */
public class IO {

    /* JADX INFO: renamed from: in, reason: collision with root package name */
    InputStream f9680in;
    OutputStream out;
    OutputStream out_ext;
    private boolean in_dontclose = false;
    private boolean out_dontclose = false;
    private boolean out_ext_dontclose = false;

    public void close() {
        try {
            InputStream inputStream = this.f9680in;
            if (inputStream != null && !this.in_dontclose) {
                inputStream.close();
            }
            this.f9680in = null;
        } catch (Exception unused) {
        }
        out_close();
        try {
            OutputStream outputStream = this.out_ext;
            if (outputStream != null && !this.out_ext_dontclose) {
                outputStream.close();
            }
            this.out_ext = null;
        } catch (Exception unused2) {
        }
    }

    int getByte() throws IOException {
        return this.f9680in.read();
    }

    void out_close() {
        try {
            OutputStream outputStream = this.out;
            if (outputStream != null && !this.out_dontclose) {
                outputStream.close();
            }
            this.out = null;
        } catch (Exception unused) {
        }
    }

    public void put(Packet packet) throws IOException {
        OutputStream outputStream = this.out;
        Buffer buffer = packet.buffer;
        outputStream.write(buffer.buffer, 0, buffer.index);
        this.out.flush();
    }

    void put_ext(byte[] bArr, int i11, int i12) throws IOException {
        this.out_ext.write(bArr, i11, i12);
        this.out_ext.flush();
    }

    void setExtOutputStream(OutputStream outputStream) {
        this.out_ext = outputStream;
    }

    void setInputStream(InputStream inputStream) {
        this.f9680in = inputStream;
    }

    void setOutputStream(OutputStream outputStream) {
        this.out = outputStream;
    }

    void getByte(byte[] bArr) throws IOException {
        getByte(bArr, 0, bArr.length);
    }

    void setExtOutputStream(OutputStream outputStream, boolean z11) {
        this.out_ext_dontclose = z11;
        setExtOutputStream(outputStream);
    }

    void setInputStream(InputStream inputStream, boolean z11) {
        this.in_dontclose = z11;
        setInputStream(inputStream);
    }

    void setOutputStream(OutputStream outputStream, boolean z11) {
        this.out_dontclose = z11;
        setOutputStream(outputStream);
    }

    void getByte(byte[] bArr, int i11, int i12) throws IOException {
        do {
            int i13 = this.f9680in.read(bArr, i11, i12);
            if (i13 < 0) {
                throw new IOException("End of IO Stream Read");
            }
            i11 += i13;
            i12 -= i13;
        } while (i12 > 0);
    }

    void put(byte[] bArr, int i11, int i12) throws IOException {
        this.out.write(bArr, i11, i12);
        this.out.flush();
    }
}
