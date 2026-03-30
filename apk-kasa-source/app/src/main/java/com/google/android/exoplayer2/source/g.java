package com.google.android.exoplayer2.source;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.d0;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: IcyDataSource.java */
/* JADX INFO: loaded from: classes.dex */
final class g implements com.google.android.exoplayer2.upstream.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.a f5341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f5342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f5343c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f5344d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f5345e;

    /* JADX INFO: compiled from: IcyDataSource.java */
    public interface a {
        void b(d0 metadata);
    }

    public g(com.google.android.exoplayer2.upstream.a upstream, int metadataIntervalBytes, a listener) {
        com.google.android.exoplayer2.util.a.a(metadataIntervalBytes > 0);
        this.f5341a = upstream;
        this.f5342b = metadataIntervalBytes;
        this.f5343c = listener;
        this.f5344d = new byte[1];
        this.f5345e = metadataIntervalBytes;
    }

    private boolean n() throws IOException {
        if (this.f5341a.read(this.f5344d, 0, 1) == -1) {
            return false;
        }
        int i11 = (this.f5344d[0] & 255) << 4;
        if (i11 == 0) {
            return true;
        }
        byte[] bArr = new byte[i11];
        int i12 = i11;
        int i13 = 0;
        while (i12 > 0) {
            int i14 = this.f5341a.read(bArr, i13, i12);
            if (i14 == -1) {
                return false;
            }
            i13 += i14;
            i12 -= i14;
        }
        while (i11 > 0 && bArr[i11 - 1] == 0) {
            i11--;
        }
        if (i11 > 0) {
            this.f5343c.b(new d0(bArr, i11));
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public long a(com.google.android.exoplayer2.upstream.b dataSpec) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public Map<String, List<String>> b() {
        return this.f5341a.b();
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public void close() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public void f(s3.r transferListener) {
        com.google.android.exoplayer2.util.a.e(transferListener);
        this.f5341a.f(transferListener);
    }

    @Override // com.google.android.exoplayer2.upstream.a
    @Nullable
    public Uri getUri() {
        return this.f5341a.getUri();
    }

    @Override // s3.f
    public int read(byte[] buffer, int offset, int length) throws IOException {
        if (this.f5345e == 0) {
            if (!n()) {
                return -1;
            }
            this.f5345e = this.f5342b;
        }
        int i11 = this.f5341a.read(buffer, offset, Math.min(this.f5345e, length));
        if (i11 != -1) {
            this.f5345e -= i11;
        }
        return i11;
    }
}
