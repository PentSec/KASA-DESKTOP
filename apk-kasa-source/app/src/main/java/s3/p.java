package s3;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: StatsDataSource.java */
/* JADX INFO: loaded from: classes.dex */
public final class p implements com.google.android.exoplayer2.upstream.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.a f88673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f88674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Uri f88675c = Uri.EMPTY;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<String, List<String>> f88676d = Collections.emptyMap();

    public p(com.google.android.exoplayer2.upstream.a dataSource) {
        this.f88673a = (com.google.android.exoplayer2.upstream.a) com.google.android.exoplayer2.util.a.e(dataSource);
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public long a(com.google.android.exoplayer2.upstream.b dataSpec) throws IOException {
        this.f88675c = dataSpec.f6412a;
        this.f88676d = Collections.emptyMap();
        long jA = this.f88673a.a(dataSpec);
        this.f88675c = (Uri) com.google.android.exoplayer2.util.a.e(getUri());
        this.f88676d = b();
        return jA;
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public Map<String, List<String>> b() {
        return this.f88673a.b();
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public void close() throws IOException {
        this.f88673a.close();
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public void f(r transferListener) {
        com.google.android.exoplayer2.util.a.e(transferListener);
        this.f88673a.f(transferListener);
    }

    @Override // com.google.android.exoplayer2.upstream.a
    @Nullable
    public Uri getUri() {
        return this.f88673a.getUri();
    }

    public long n() {
        return this.f88674b;
    }

    public Uri o() {
        return this.f88675c;
    }

    public Map<String, List<String>> p() {
        return this.f88676d;
    }

    public void q() {
        this.f88674b = 0L;
    }

    @Override // s3.f
    public int read(byte[] buffer, int offset, int length) throws IOException {
        int i11 = this.f88673a.read(buffer, offset, length);
        if (i11 != -1) {
            this.f88674b += (long) i11;
        }
        return i11;
    }
}
