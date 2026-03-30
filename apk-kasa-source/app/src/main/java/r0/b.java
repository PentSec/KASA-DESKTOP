package r0;

import androidx.annotation.NonNull;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: ContentLengthInputStream.java */
/* JADX INFO: loaded from: classes.dex */
public final class b extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f87411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f87412b;

    private b(@NonNull InputStream inputStream, long j11) {
        super(inputStream);
        this.f87411a = j11;
    }

    private int a(int i11) throws IOException {
        if (i11 >= 0) {
            this.f87412b += i11;
        } else if (this.f87411a - ((long) this.f87412b) > 0) {
            throw new IOException("Failed to read all expected data, expected: " + this.f87411a + ", but read: " + this.f87412b);
        }
        return i11;
    }

    @NonNull
    public static InputStream b(@NonNull InputStream inputStream, long j11) {
        return new b(inputStream, j11);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int available() throws IOException {
        return (int) Math.max(this.f87411a - ((long) this.f87412b), ((FilterInputStream) this).in.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read() throws IOException {
        int i11;
        i11 = super.read();
        a(i11 >= 0 ? 1 : -1);
        return i11;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized int read(byte[] bArr, int i11, int i12) throws IOException {
        return a(super.read(bArr, i11, i12));
    }
}
