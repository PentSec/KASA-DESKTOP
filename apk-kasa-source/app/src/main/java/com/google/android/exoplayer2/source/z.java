package com.google.android.exoplayer2.source;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.k;
import com.google.android.exoplayer2.u1;
import com.google.android.exoplayer2.upstream.a;
import com.google.android.exoplayer2.upstream.b;
import com.google.android.exoplayer2.x0;
import java.util.Collections;

/* JADX INFO: compiled from: SingleSampleMediaSource.java */
/* JADX INFO: loaded from: classes.dex */
public final class z extends com.google.android.exoplayer2.source.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.b f5825g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a.InterfaceC0085a f5826h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Format f5827i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f5828j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.i f5829k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f5830l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final u1 f5831m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final x0 f5832n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private s3.r f5833o;

    /* JADX INFO: compiled from: SingleSampleMediaSource.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a.InterfaceC0085a f5834a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private com.google.android.exoplayer2.upstream.i f5835b = new com.google.android.exoplayer2.upstream.g();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f5836c = true;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        private Object f5837d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @Nullable
        private String f5838e;

        public b(a.InterfaceC0085a dataSourceFactory) {
            this.f5834a = (a.InterfaceC0085a) com.google.android.exoplayer2.util.a.e(dataSourceFactory);
        }

        public z a(x0.h subtitle, long durationUs) {
            return new z(this.f5838e, subtitle, this.f5834a, durationUs, this.f5835b, this.f5836c, this.f5837d);
        }

        public b b(@Nullable com.google.android.exoplayer2.upstream.i loadErrorHandlingPolicy) {
            if (loadErrorHandlingPolicy == null) {
                loadErrorHandlingPolicy = new com.google.android.exoplayer2.upstream.g();
            }
            this.f5835b = loadErrorHandlingPolicy;
            return this;
        }
    }

    @Override // com.google.android.exoplayer2.source.k
    public x0 c() {
        return this.f5832n;
    }

    @Override // com.google.android.exoplayer2.source.k
    public void h(j mediaPeriod) {
        ((y) mediaPeriod).m();
    }

    @Override // com.google.android.exoplayer2.source.k
    public j j(k.a id2, s3.b allocator, long startPositionUs) {
        return new y(this.f5825g, this.f5826h, this.f5833o, this.f5827i, this.f5828j, this.f5829k, t(id2), this.f5830l);
    }

    @Override // com.google.android.exoplayer2.source.a
    protected void x(@Nullable s3.r mediaTransferListener) {
        this.f5833o = mediaTransferListener;
        y(this.f5831m);
    }

    private z(@Nullable String trackId, x0.h subtitle, a.InterfaceC0085a dataSourceFactory, long durationUs, com.google.android.exoplayer2.upstream.i loadErrorHandlingPolicy, boolean treatLoadErrorsAsEndOfStream, @Nullable Object tag) {
        this.f5826h = dataSourceFactory;
        this.f5828j = durationUs;
        this.f5829k = loadErrorHandlingPolicy;
        this.f5830l = treatLoadErrorsAsEndOfStream;
        x0 x0VarA = new x0.c().m(Uri.EMPTY).h(subtitle.f6914a.toString()).k(Collections.singletonList(subtitle)).l(tag).a();
        this.f5832n = x0VarA;
        this.f5827i = new Format.b().S(trackId).e0(subtitle.f6915b).V(subtitle.f6916c).g0(subtitle.f6917d).c0(subtitle.f6918e).U(subtitle.f6919f).E();
        this.f5825g = new b.C0086b().i(subtitle.f6914a).b(1).a();
        this.f5831m = new d3.t(durationUs, true, false, false, null, x0VarA);
    }

    @Override // com.google.android.exoplayer2.source.k
    public void d() {
    }

    @Override // com.google.android.exoplayer2.source.a
    protected void z() {
    }
}
