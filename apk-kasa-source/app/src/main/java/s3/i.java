package s3;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: DataSourceInputStream.java */
/* JADX INFO: loaded from: classes.dex */
public final class i extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.a f88625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.b f88626b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f88630f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f88628d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f88629e = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f88627c = new byte[1];

    public i(com.google.android.exoplayer2.upstream.a dataSource, com.google.android.exoplayer2.upstream.b dataSpec) {
        this.f88625a = dataSource;
        this.f88626b = dataSpec;
    }

    private void a() throws IOException {
        if (this.f88628d) {
            return;
        }
        this.f88625a.a(this.f88626b);
        this.f88628d = true;
    }

    public void b() throws IOException {
        a();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f88629e) {
            return;
        }
        this.f88625a.close();
        this.f88629e = true;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (read(this.f88627c) == -1) {
            return -1;
        }
        return this.f88627c[0] & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] buffer) throws IOException {
        return read(buffer, 0, buffer.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] buffer, int offset, int length) throws IOException {
        com.google.android.exoplayer2.util.a.g(!this.f88629e);
        a();
        int i11 = this.f88625a.read(buffer, offset, length);
        if (i11 == -1) {
            return -1;
        }
        this.f88630f += (long) i11;
        return i11;
    }
}
