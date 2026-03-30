package r0;

import androidx.annotation.NonNull;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: MarkEnforcingInputStream.java */
/* JADX INFO: loaded from: classes.dex */
public class g extends FilterInputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f87425a;

    public g(@NonNull InputStream inputStream) {
        super(inputStream);
        this.f87425a = Integer.MIN_VALUE;
    }

    private long a(long j11) {
        int i11 = this.f87425a;
        if (i11 == 0) {
            return -1L;
        }
        return (i11 == Integer.MIN_VALUE || j11 <= ((long) i11)) ? j11 : i11;
    }

    private void b(long j11) {
        int i11 = this.f87425a;
        if (i11 == Integer.MIN_VALUE || j11 == -1) {
            return;
        }
        this.f87425a = (int) (((long) i11) - j11);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() throws IOException {
        int i11 = this.f87425a;
        return i11 == Integer.MIN_VALUE ? super.available() : Math.min(i11, super.available());
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i11) {
        super.mark(i11);
        this.f87425a = i11;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        if (a(1L) == -1) {
            return -1;
        }
        int i11 = super.read();
        b(1L);
        return i11;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() throws IOException {
        super.reset();
        this.f87425a = Integer.MIN_VALUE;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j11) throws IOException {
        long jA = a(j11);
        if (jA == -1) {
            return 0L;
        }
        long jSkip = super.skip(jA);
        b(jSkip);
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(@NonNull byte[] bArr, int i11, int i12) throws IOException {
        int iA = (int) a(i12);
        if (iA == -1) {
            return -1;
        }
        int i13 = super.read(bArr, i11, iA);
        b(i13);
        return i13;
    }
}
