package com.google.android.exoplayer2.upstream.cache;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.annotation.Nullable;
import androidx.core.location.LocationRequestCompat;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.util.g0;
import com.google.android.exoplayer2.util.s;
import com.google.android.exoplayer2.util.s0;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class CacheDataSink implements s3.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Cache f6444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f6445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f6446c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private com.google.android.exoplayer2.upstream.b f6447d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f6448e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private File f6449f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private OutputStream f6450g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f6451h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f6452i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private g0 f6453j;

    public static final class CacheDataSinkException extends Cache.CacheException {
        public CacheDataSinkException(IOException cause) {
            super(cause);
        }
    }

    public CacheDataSink(Cache cache, long fragmentSize) {
        this(cache, fragmentSize, 20480);
    }

    private void b() throws IOException {
        OutputStream outputStream = this.f6450g;
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.flush();
            s0.n(this.f6450g);
            this.f6450g = null;
            File file = (File) s0.j(this.f6449f);
            this.f6449f = null;
            this.f6444a.h(file, this.f6451h);
        } catch (Throwable th2) {
            s0.n(this.f6450g);
            this.f6450g = null;
            File file2 = (File) s0.j(this.f6449f);
            this.f6449f = null;
            file2.delete();
            throw th2;
        }
    }

    private void c(com.google.android.exoplayer2.upstream.b dataSpec) throws IOException {
        long j11 = dataSpec.f6419h;
        this.f6449f = this.f6444a.f((String) s0.j(dataSpec.f6420i), dataSpec.f6418g + this.f6452i, j11 != -1 ? Math.min(j11 - this.f6452i, this.f6448e) : -1L);
        FileOutputStream fileOutputStream = new FileOutputStream(this.f6449f);
        if (this.f6446c > 0) {
            g0 g0Var = this.f6453j;
            if (g0Var == null) {
                this.f6453j = new g0(fileOutputStream, this.f6446c);
            } else {
                g0Var.a(fileOutputStream);
            }
            this.f6450g = this.f6453j;
        } else {
            this.f6450g = fileOutputStream;
        }
        this.f6451h = 0L;
    }

    @Override // s3.h
    public void a(com.google.android.exoplayer2.upstream.b dataSpec) throws CacheDataSinkException {
        com.google.android.exoplayer2.util.a.e(dataSpec.f6420i);
        if (dataSpec.f6419h == -1 && dataSpec.d(2)) {
            this.f6447d = null;
            return;
        }
        this.f6447d = dataSpec;
        this.f6448e = dataSpec.d(4) ? this.f6445b : LocationRequestCompat.PASSIVE_INTERVAL;
        this.f6452i = 0L;
        try {
            c(dataSpec);
        } catch (IOException e11) {
            throw new CacheDataSinkException(e11);
        }
    }

    @Override // s3.h
    public void close() throws CacheDataSinkException {
        if (this.f6447d == null) {
            return;
        }
        try {
            b();
        } catch (IOException e11) {
            throw new CacheDataSinkException(e11);
        }
    }

    @Override // s3.h
    public void write(byte[] buffer, int offset, int length) throws CacheDataSinkException {
        com.google.android.exoplayer2.upstream.b bVar = this.f6447d;
        if (bVar == null) {
            return;
        }
        int i11 = 0;
        while (i11 < length) {
            try {
                if (this.f6451h == this.f6448e) {
                    b();
                    c(bVar);
                }
                int iMin = (int) Math.min(length - i11, this.f6448e - this.f6451h);
                ((OutputStream) s0.j(this.f6450g)).write(buffer, offset + i11, iMin);
                i11 += iMin;
                long j11 = iMin;
                this.f6451h += j11;
                this.f6452i += j11;
            } catch (IOException e11) {
                throw new CacheDataSinkException(e11);
            }
        }
    }

    public CacheDataSink(Cache cache, long fragmentSize, int bufferSize) {
        com.google.android.exoplayer2.util.a.h(fragmentSize > 0 || fragmentSize == -1, "fragmentSize must be positive or C.LENGTH_UNSET.");
        if (fragmentSize != -1 && fragmentSize < PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE) {
            s.h("CacheDataSink", "fragmentSize is below the minimum recommended value of 2097152. This may cause poor cache performance.");
        }
        this.f6444a = (Cache) com.google.android.exoplayer2.util.a.e(cache);
        this.f6445b = fragmentSize == -1 ? LocationRequestCompat.PASSIVE_INTERVAL : fragmentSize;
        this.f6446c = bufferSize;
    }
}
