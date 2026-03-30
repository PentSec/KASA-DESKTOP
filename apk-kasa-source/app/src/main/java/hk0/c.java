package hk0;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes8.dex */
public class c extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private OutputStream f77452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private OutputStream f77453b;

    public c(OutputStream outputStream, OutputStream outputStream2) {
        this.f77452a = outputStream;
        this.f77453b = outputStream2;
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f77452a.close();
        this.f77453b.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.f77452a.flush();
        this.f77453b.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i11) throws IOException {
        this.f77452a.write(i11);
        this.f77453b.write(i11);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        this.f77452a.write(bArr);
        this.f77453b.write(bArr);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i11, int i12) throws IOException {
        this.f77452a.write(bArr, i11, i12);
        this.f77453b.write(bArr, i11, i12);
    }
}
