package s3;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: TeeDataSource.java */
/* JADX INFO: loaded from: classes.dex */
public final class q implements com.google.android.exoplayer2.upstream.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.a f88677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f88678b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f88679c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f88680d;

    public q(com.google.android.exoplayer2.upstream.a upstream, h dataSink) {
        this.f88677a = (com.google.android.exoplayer2.upstream.a) com.google.android.exoplayer2.util.a.e(upstream);
        this.f88678b = (h) com.google.android.exoplayer2.util.a.e(dataSink);
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public long a(com.google.android.exoplayer2.upstream.b dataSpec) throws IOException {
        long jA = this.f88677a.a(dataSpec);
        this.f88680d = jA;
        if (jA == 0) {
            return 0L;
        }
        if (dataSpec.f6419h == -1 && jA != -1) {
            dataSpec = dataSpec.f(0L, jA);
        }
        this.f88679c = true;
        this.f88678b.a(dataSpec);
        return this.f88680d;
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public Map<String, List<String>> b() {
        return this.f88677a.b();
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public void close() throws IOException {
        try {
            this.f88677a.close();
        } finally {
            if (this.f88679c) {
                this.f88679c = false;
                this.f88678b.close();
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public void f(r transferListener) {
        com.google.android.exoplayer2.util.a.e(transferListener);
        this.f88677a.f(transferListener);
    }

    @Override // com.google.android.exoplayer2.upstream.a
    @Nullable
    public Uri getUri() {
        return this.f88677a.getUri();
    }

    @Override // s3.f
    public int read(byte[] buffer, int offset, int length) throws IOException {
        if (this.f88680d == 0) {
            return -1;
        }
        int i11 = this.f88677a.read(buffer, offset, length);
        if (i11 > 0) {
            this.f88678b.write(buffer, offset, i11);
            long j11 = this.f88680d;
            if (j11 != -1) {
                this.f88680d = j11 - ((long) i11);
            }
        }
        return i11;
    }
}
