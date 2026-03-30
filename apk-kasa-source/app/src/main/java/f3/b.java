package f3;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.upstream.Loader;
import d3.h;
import java.util.List;
import java.util.Map;
import s3.p;

/* JADX INFO: compiled from: Chunk.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class b implements Loader.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f75632a = h.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.android.exoplayer2.upstream.b f75633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f75634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Format f75635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f75636e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public final Object f75637f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f75638g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f75639h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final p f75640i;

    public b(com.google.android.exoplayer2.upstream.a dataSource, com.google.android.exoplayer2.upstream.b dataSpec, int type, Format trackFormat, int trackSelectionReason, @Nullable Object trackSelectionData, long startTimeUs, long endTimeUs) {
        this.f75640i = new p(dataSource);
        this.f75633b = (com.google.android.exoplayer2.upstream.b) com.google.android.exoplayer2.util.a.e(dataSpec);
        this.f75634c = type;
        this.f75635d = trackFormat;
        this.f75636e = trackSelectionReason;
        this.f75637f = trackSelectionData;
        this.f75638g = startTimeUs;
        this.f75639h = endTimeUs;
    }

    public final long b() {
        return this.f75640i.n();
    }

    public final long d() {
        return this.f75639h - this.f75638g;
    }

    public final Map<String, List<String>> e() {
        return this.f75640i.p();
    }

    public final Uri f() {
        return this.f75640i.o();
    }
}
