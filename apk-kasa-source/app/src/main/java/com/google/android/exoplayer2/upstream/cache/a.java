package com.google.android.exoplayer2.upstream.cache;

import android.net.Uri;
import androidx.annotation.Nullable;
import androidx.core.location.LocationRequestCompat;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import com.google.android.exoplayer2.util.s0;
import java.io.File;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import s3.o;
import s3.q;
import s3.r;

/* JADX INFO: compiled from: CacheDataSource.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements com.google.android.exoplayer2.upstream.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Cache f6454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.a f6455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private final com.google.android.exoplayer2.upstream.a f6456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.a f6457d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final t3.b f6458e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f6459f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f6460g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f6461h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private Uri f6462i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    private com.google.android.exoplayer2.upstream.b f6463j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private com.google.android.exoplayer2.upstream.b f6464k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    private com.google.android.exoplayer2.upstream.a f6465l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f6466m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f6467n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f6468o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private t3.c f6469p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f6470q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f6471r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f6472s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f6473t;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.upstream.cache.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CacheDataSource.java */
    public interface InterfaceC0087a {
    }

    public a(Cache cache, @Nullable com.google.android.exoplayer2.upstream.a upstreamDataSource, com.google.android.exoplayer2.upstream.a cacheReadDataSource, @Nullable s3.h cacheWriteDataSink, int flags, @Nullable InterfaceC0087a eventListener) {
        this(cache, upstreamDataSource, cacheReadDataSource, cacheWriteDataSink, flags, eventListener, null);
    }

    private void n() throws IOException {
        com.google.android.exoplayer2.upstream.a aVar = this.f6465l;
        if (aVar == null) {
            return;
        }
        try {
            aVar.close();
        } finally {
            this.f6464k = null;
            this.f6465l = null;
            t3.c cVar = this.f6469p;
            if (cVar != null) {
                this.f6454a.c(cVar);
                this.f6469p = null;
            }
        }
    }

    private static Uri o(Cache cache, String key, Uri defaultUri) {
        Uri uriC = t3.d.c(cache.a(key));
        return uriC != null ? uriC : defaultUri;
    }

    private void p(Throwable exception) {
        if (r() || (exception instanceof Cache.CacheException)) {
            this.f6470q = true;
        }
    }

    private boolean q() {
        return this.f6465l == this.f6457d;
    }

    private boolean r() {
        return this.f6465l == this.f6455b;
    }

    private boolean s() {
        return !r();
    }

    private boolean t() {
        return this.f6465l == this.f6456c;
    }

    private void w(com.google.android.exoplayer2.upstream.b requestDataSpec, boolean checkCache) throws IOException {
        t3.c cVarD;
        long jMin;
        com.google.android.exoplayer2.upstream.b bVarA;
        com.google.android.exoplayer2.upstream.a aVar;
        String str = (String) s0.j(requestDataSpec.f6420i);
        if (this.f6471r) {
            cVarD = null;
        } else if (this.f6459f) {
            try {
                cVarD = this.f6454a.d(str, this.f6467n, this.f6468o);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException();
            }
        } else {
            cVarD = this.f6454a.g(str, this.f6467n, this.f6468o);
        }
        if (cVarD == null) {
            aVar = this.f6457d;
            bVarA = requestDataSpec.a().h(this.f6467n).g(this.f6468o).a();
        } else if (cVarD.f89882d) {
            Uri uriFromFile = Uri.fromFile((File) s0.j(cVarD.f89883e));
            long j11 = cVarD.f89880b;
            long j12 = this.f6467n - j11;
            long jMin2 = cVarD.f89881c - j12;
            long j13 = this.f6468o;
            if (j13 != -1) {
                jMin2 = Math.min(jMin2, j13);
            }
            bVarA = requestDataSpec.a().i(uriFromFile).k(j11).h(j12).g(jMin2).a();
            aVar = this.f6455b;
        } else {
            if (cVarD.c()) {
                jMin = this.f6468o;
            } else {
                jMin = cVarD.f89881c;
                long j14 = this.f6468o;
                if (j14 != -1) {
                    jMin = Math.min(jMin, j14);
                }
            }
            bVarA = requestDataSpec.a().h(this.f6467n).g(jMin).a();
            aVar = this.f6456c;
            if (aVar == null) {
                aVar = this.f6457d;
                this.f6454a.c(cVarD);
                cVarD = null;
            }
        }
        this.f6473t = (this.f6471r || aVar != this.f6457d) ? LocationRequestCompat.PASSIVE_INTERVAL : this.f6467n + 102400;
        if (checkCache) {
            com.google.android.exoplayer2.util.a.g(q());
            if (aVar == this.f6457d) {
                return;
            }
            try {
                n();
            } finally {
            }
        }
        if (cVarD != null && cVarD.b()) {
            this.f6469p = cVarD;
        }
        this.f6465l = aVar;
        this.f6464k = bVarA;
        this.f6466m = 0L;
        long jA = aVar.a(bVarA);
        t3.e eVar = new t3.e();
        if (bVarA.f6419h == -1 && jA != -1) {
            this.f6468o = jA;
            t3.e.g(eVar, this.f6467n + jA);
        }
        if (s()) {
            Uri uri = aVar.getUri();
            this.f6462i = uri;
            t3.e.h(eVar, requestDataSpec.f6412a.equals(uri) ^ true ? this.f6462i : null);
        }
        if (t()) {
            this.f6454a.b(str, eVar);
        }
    }

    private void x(String key) throws IOException {
        this.f6468o = 0L;
        if (t()) {
            t3.e eVar = new t3.e();
            t3.e.g(eVar, this.f6467n);
            this.f6454a.b(key, eVar);
        }
    }

    private int y(com.google.android.exoplayer2.upstream.b dataSpec) {
        if (this.f6460g && this.f6470q) {
            return 0;
        }
        return (this.f6461h && dataSpec.f6419h == -1) ? 1 : -1;
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public long a(com.google.android.exoplayer2.upstream.b dataSpec) throws IOException {
        try {
            String strA = this.f6458e.a(dataSpec);
            com.google.android.exoplayer2.upstream.b bVarA = dataSpec.a().f(strA).a();
            this.f6463j = bVarA;
            this.f6462i = o(this.f6454a, strA, bVarA.f6412a);
            this.f6467n = dataSpec.f6418g;
            int iY = y(dataSpec);
            boolean z11 = iY != -1;
            this.f6471r = z11;
            if (z11) {
                v(iY);
            }
            if (this.f6471r) {
                this.f6468o = -1L;
            } else {
                long jD = t3.d.d(this.f6454a.a(strA));
                this.f6468o = jD;
                if (jD != -1) {
                    long j11 = jD - dataSpec.f6418g;
                    this.f6468o = j11;
                    if (j11 < 0) {
                        throw new DataSourceException(2008);
                    }
                }
            }
            long jMin = dataSpec.f6419h;
            if (jMin != -1) {
                long j12 = this.f6468o;
                if (j12 != -1) {
                    jMin = Math.min(j12, jMin);
                }
                this.f6468o = jMin;
            }
            long j13 = this.f6468o;
            if (j13 > 0 || j13 == -1) {
                w(bVarA, false);
            }
            long j14 = dataSpec.f6419h;
            return j14 != -1 ? j14 : this.f6468o;
        } catch (Throwable th2) {
            p(th2);
            throw th2;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public Map<String, List<String>> b() {
        return s() ? this.f6457d.b() : Collections.emptyMap();
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public void close() throws IOException {
        this.f6463j = null;
        this.f6462i = null;
        this.f6467n = 0L;
        u();
        try {
            n();
        } catch (Throwable th2) {
            p(th2);
            throw th2;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.a
    public void f(r transferListener) {
        com.google.android.exoplayer2.util.a.e(transferListener);
        this.f6455b.f(transferListener);
        this.f6457d.f(transferListener);
    }

    @Override // com.google.android.exoplayer2.upstream.a
    @Nullable
    public Uri getUri() {
        return this.f6462i;
    }

    @Override // s3.f
    public int read(byte[] buffer, int offset, int length) throws IOException {
        int i11;
        com.google.android.exoplayer2.upstream.b bVar = (com.google.android.exoplayer2.upstream.b) com.google.android.exoplayer2.util.a.e(this.f6463j);
        com.google.android.exoplayer2.upstream.b bVar2 = (com.google.android.exoplayer2.upstream.b) com.google.android.exoplayer2.util.a.e(this.f6464k);
        if (length == 0) {
            return 0;
        }
        if (this.f6468o == 0) {
            return -1;
        }
        try {
            if (this.f6467n >= this.f6473t) {
                w(bVar, true);
            }
            int i12 = ((com.google.android.exoplayer2.upstream.a) com.google.android.exoplayer2.util.a.e(this.f6465l)).read(buffer, offset, length);
            if (i12 != -1) {
                if (r()) {
                    this.f6472s += (long) i12;
                }
                long j11 = i12;
                this.f6467n += j11;
                this.f6466m += j11;
                long j12 = this.f6468o;
                if (j12 != -1) {
                    this.f6468o = j12 - j11;
                }
                return i12;
            }
            if (s()) {
                long j13 = bVar2.f6419h;
                if (j13 != -1) {
                    i11 = i12;
                    if (this.f6466m < j13) {
                    }
                } else {
                    i11 = i12;
                }
                x((String) s0.j(bVar.f6420i));
                return i11;
            }
            i11 = i12;
            long j14 = this.f6468o;
            if (j14 <= 0 && j14 != -1) {
                return i11;
            }
            n();
            w(bVar, false);
            return read(buffer, offset, length);
        } catch (Throwable th2) {
            p(th2);
            throw th2;
        }
    }

    public a(Cache cache, @Nullable com.google.android.exoplayer2.upstream.a upstreamDataSource, com.google.android.exoplayer2.upstream.a cacheReadDataSource, @Nullable s3.h cacheWriteDataSink, int flags, @Nullable InterfaceC0087a eventListener, @Nullable t3.b cacheKeyFactory) {
        this(cache, upstreamDataSource, cacheReadDataSource, cacheWriteDataSink, cacheKeyFactory, flags, null, 0, eventListener);
    }

    private a(Cache cache, @Nullable com.google.android.exoplayer2.upstream.a upstreamDataSource, com.google.android.exoplayer2.upstream.a cacheReadDataSource, @Nullable s3.h cacheWriteDataSink, @Nullable t3.b cacheKeyFactory, int flags, @Nullable PriorityTaskManager upstreamPriorityTaskManager, int upstreamPriority, @Nullable InterfaceC0087a eventListener) {
        this.f6454a = cache;
        this.f6455b = cacheReadDataSource;
        this.f6458e = cacheKeyFactory == null ? t3.b.f89878a : cacheKeyFactory;
        this.f6459f = (flags & 1) != 0;
        this.f6460g = (flags & 2) != 0;
        this.f6461h = (flags & 4) != 0;
        if (upstreamDataSource != null) {
            upstreamDataSource = upstreamPriorityTaskManager != null ? new o(upstreamDataSource, upstreamPriorityTaskManager, upstreamPriority) : upstreamDataSource;
            this.f6457d = upstreamDataSource;
            this.f6456c = cacheWriteDataSink != null ? new q(upstreamDataSource, cacheWriteDataSink) : null;
        } else {
            this.f6457d = com.google.android.exoplayer2.upstream.h.f6551a;
            this.f6456c = null;
        }
    }

    private void u() {
    }

    private void v(int reason) {
    }
}
