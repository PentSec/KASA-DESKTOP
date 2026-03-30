package com.google.android.exoplayer2.source;

import android.content.Context;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.hls.HlsMediaSource;
import com.google.android.exoplayer2.source.s;
import com.google.android.exoplayer2.source.z;
import com.google.android.exoplayer2.upstream.a;
import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.x0;
import java.util.List;

/* JADX INFO: compiled from: DefaultMediaSourceFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class e implements d3.q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a.InterfaceC0085a f5331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseArray<d3.q> f5332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int[] f5333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private com.google.android.exoplayer2.upstream.i f5334d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f5335e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f5336f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f5337g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f5338h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f5339i;

    public e(Context context) {
        this(new com.google.android.exoplayer2.upstream.d(context));
    }

    private static SparseArray<d3.q> b(a.InterfaceC0085a dataSourceFactory, k2.m extractorsFactory) {
        SparseArray<d3.q> sparseArray = new SparseArray<>();
        try {
            sparseArray.put(0, (d3.q) Class.forName("com.google.android.exoplayer2.source.dash.DashMediaSource$Factory").asSubclass(d3.q.class).getConstructor(a.InterfaceC0085a.class).newInstance(dataSourceFactory));
        } catch (Exception unused) {
        }
        try {
            sparseArray.put(1, (d3.q) Class.forName("com.google.android.exoplayer2.source.smoothstreaming.SsMediaSource$Factory").asSubclass(d3.q.class).getConstructor(a.InterfaceC0085a.class).newInstance(dataSourceFactory));
        } catch (Exception unused2) {
        }
        try {
            sparseArray.put(2, (d3.q) HlsMediaSource.Factory.class.asSubclass(d3.q.class).getConstructor(a.InterfaceC0085a.class).newInstance(dataSourceFactory));
        } catch (Exception unused3) {
        }
        try {
            sparseArray.put(3, (d3.q) Class.forName("com.google.android.exoplayer2.source.rtsp.RtspMediaSource$Factory").asSubclass(d3.q.class).getConstructor(new Class[0]).newInstance(new Object[0]));
        } catch (Exception unused4) {
        }
        sparseArray.put(4, new s.b(dataSourceFactory, extractorsFactory));
        return sparseArray;
    }

    private static k c(x0 mediaItem, k mediaSource) {
        x0.d dVar = mediaItem.f6856e;
        long j11 = dVar.f6886a;
        if (j11 == 0 && dVar.f6887b == Long.MIN_VALUE && !dVar.f6889d) {
            return mediaSource;
        }
        long jD = com.google.android.exoplayer2.i.d(j11);
        long jD2 = com.google.android.exoplayer2.i.d(mediaItem.f6856e.f6887b);
        x0.d dVar2 = mediaItem.f6856e;
        return new ClippingMediaSource(mediaSource, jD, jD2, !dVar2.f6890e, dVar2.f6888c, dVar2.f6889d);
    }

    private k d(x0 mediaItem, k mediaSource) {
        com.google.android.exoplayer2.util.a.e(mediaItem.f6853b);
        if (mediaItem.f6853b.f6909d == null) {
            return mediaSource;
        }
        com.google.android.exoplayer2.util.s.h("DefaultMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
        return mediaSource;
    }

    @Override // d3.q
    public k a(x0 mediaItem) {
        com.google.android.exoplayer2.util.a.e(mediaItem.f6853b);
        x0.g gVar = mediaItem.f6853b;
        int iJ0 = s0.j0(gVar.f6906a, gVar.f6907b);
        d3.q qVar = this.f5332b.get(iJ0);
        StringBuilder sb2 = new StringBuilder(68);
        sb2.append("No suitable media source factory found for content type: ");
        sb2.append(iJ0);
        com.google.android.exoplayer2.util.a.f(qVar, sb2.toString());
        x0.f fVar = mediaItem.f6854c;
        if ((fVar.f6901a == -9223372036854775807L && this.f5335e != -9223372036854775807L) || ((fVar.f6904d == -3.4028235E38f && this.f5338h != -3.4028235E38f) || ((fVar.f6905e == -3.4028235E38f && this.f5339i != -3.4028235E38f) || ((fVar.f6902b == -9223372036854775807L && this.f5336f != -9223372036854775807L) || (fVar.f6903c == -9223372036854775807L && this.f5337g != -9223372036854775807L))))) {
            x0.c cVarA = mediaItem.a();
            long j11 = mediaItem.f6854c.f6901a;
            if (j11 == -9223372036854775807L) {
                j11 = this.f5335e;
            }
            x0.c cVarG = cVarA.g(j11);
            float f11 = mediaItem.f6854c.f6904d;
            if (f11 == -3.4028235E38f) {
                f11 = this.f5338h;
            }
            x0.c cVarF = cVarG.f(f11);
            float f12 = mediaItem.f6854c.f6905e;
            if (f12 == -3.4028235E38f) {
                f12 = this.f5339i;
            }
            x0.c cVarD = cVarF.d(f12);
            long j12 = mediaItem.f6854c.f6902b;
            if (j12 == -9223372036854775807L) {
                j12 = this.f5336f;
            }
            x0.c cVarE = cVarD.e(j12);
            long j13 = mediaItem.f6854c.f6903c;
            if (j13 == -9223372036854775807L) {
                j13 = this.f5337g;
            }
            mediaItem = cVarE.c(j13).a();
        }
        k kVarA = qVar.a(mediaItem);
        List<x0.h> list = ((x0.g) s0.j(mediaItem.f6853b)).f6912g;
        if (!list.isEmpty()) {
            k[] kVarArr = new k[list.size() + 1];
            int i11 = 0;
            kVarArr[0] = kVarA;
            z.b bVarB = new z.b(this.f5331a).b(this.f5334d);
            while (i11 < list.size()) {
                int i12 = i11 + 1;
                kVarArr[i12] = bVarB.a(list.get(i11), -9223372036854775807L);
                i11 = i12;
            }
            kVarA = new MergingMediaSource(kVarArr);
        }
        return d(mediaItem, c(mediaItem, kVarA));
    }

    public e(Context context, k2.m extractorsFactory) {
        this(new com.google.android.exoplayer2.upstream.d(context), extractorsFactory);
    }

    public e(a.InterfaceC0085a dataSourceFactory) {
        this(dataSourceFactory, new k2.f());
    }

    public e(a.InterfaceC0085a dataSourceFactory, k2.m extractorsFactory) {
        this.f5331a = dataSourceFactory;
        SparseArray<d3.q> sparseArrayB = b(dataSourceFactory, extractorsFactory);
        this.f5332b = sparseArrayB;
        this.f5333c = new int[sparseArrayB.size()];
        for (int i11 = 0; i11 < this.f5332b.size(); i11++) {
            this.f5333c[i11] = this.f5332b.keyAt(i11);
        }
        this.f5335e = -9223372036854775807L;
        this.f5336f = -9223372036854775807L;
        this.f5337g = -9223372036854775807L;
        this.f5338h = -3.4028235E38f;
        this.f5339i = -3.4028235E38f;
    }
}
