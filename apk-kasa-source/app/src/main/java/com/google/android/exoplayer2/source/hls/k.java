package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.q;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.q1;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.hls.p;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.google.android.exoplayer2.source.hls.playlist.c;
import com.google.android.exoplayer2.source.j;
import com.google.android.exoplayer2.source.l;
import com.google.android.exoplayer2.source.w;
import com.google.android.exoplayer2.upstream.i;
import com.google.android.exoplayer2.util.s0;
import com.google.common.primitives.Ints;
import d3.s;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: HlsMediaPeriod.java */
/* JADX INFO: loaded from: classes.dex */
public final class k implements com.google.android.exoplayer2.source.j, p.b, HlsPlaylistTracker.b {
    private int H;
    private w I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f5453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HlsPlaylistTracker f5454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f5455c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private final s3.r f5456d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.exoplayer2.drm.r f5457e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final q.a f5458f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.i f5459g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final l.a f5460i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final s3.b f5461k;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final d3.d f5464q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f5465r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f5466s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final boolean f5467v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private j.a f5468w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f5469x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private TrackGroupArray f5470y;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final IdentityHashMap<s, Integer> f5462o = new IdentityHashMap<>();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final q f5463p = new q();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private p[] f5471z = new p[0];
    private p[] A = new p[0];
    private int[][] B = new int[0][];

    public k(g extractorFactory, HlsPlaylistTracker playlistTracker, f dataSourceFactory, @Nullable s3.r mediaTransferListener, com.google.android.exoplayer2.drm.r drmSessionManager, q.a drmEventDispatcher, com.google.android.exoplayer2.upstream.i loadErrorHandlingPolicy, l.a eventDispatcher, s3.b allocator, d3.d compositeSequenceableLoaderFactory, boolean allowChunklessPreparation, int metadataType, boolean useSessionKeys) {
        this.f5453a = extractorFactory;
        this.f5454b = playlistTracker;
        this.f5455c = dataSourceFactory;
        this.f5456d = mediaTransferListener;
        this.f5457e = drmSessionManager;
        this.f5458f = drmEventDispatcher;
        this.f5459g = loadErrorHandlingPolicy;
        this.f5460i = eventDispatcher;
        this.f5461k = allocator;
        this.f5464q = compositeSequenceableLoaderFactory;
        this.f5465r = allowChunklessPreparation;
        this.f5466s = metadataType;
        this.f5467v = useSessionKeys;
        this.I = compositeSequenceableLoaderFactory.a(new w[0]);
    }

    private void p(long positionUs, List<c.a> audioRenditions, List<p> sampleStreamWrappers, List<int[]> manifestUrlsIndicesPerWrapper, Map<String, DrmInitData> overridingDrmInitData) {
        ArrayList arrayList = new ArrayList(audioRenditions.size());
        ArrayList arrayList2 = new ArrayList(audioRenditions.size());
        ArrayList arrayList3 = new ArrayList(audioRenditions.size());
        HashSet hashSet = new HashSet();
        for (int i11 = 0; i11 < audioRenditions.size(); i11++) {
            String str = audioRenditions.get(i11).f5596d;
            if (hashSet.add(str)) {
                arrayList.clear();
                arrayList2.clear();
                arrayList3.clear();
                boolean z11 = true;
                for (int i12 = 0; i12 < audioRenditions.size(); i12++) {
                    if (s0.c(str, audioRenditions.get(i12).f5596d)) {
                        c.a aVar = audioRenditions.get(i12);
                        arrayList3.add(Integer.valueOf(i12));
                        arrayList.add(aVar.f5593a);
                        arrayList2.add(aVar.f5594b);
                        z11 &= s0.G(aVar.f5594b.f4034k, 1) == 1;
                    }
                }
                p pVarW = w(1, (Uri[]) arrayList.toArray((Uri[]) s0.k(new Uri[0])), (Format[]) arrayList2.toArray(new Format[0]), null, Collections.emptyList(), overridingDrmInitData, positionUs);
                manifestUrlsIndicesPerWrapper.add(Ints.l(arrayList3));
                sampleStreamWrappers.add(pVarW);
                if (this.f5465r && z11) {
                    pVarW.c0(new TrackGroup[]{new TrackGroup((Format[]) arrayList2.toArray(new Format[0]))}, 0, new int[0]);
                }
            }
        }
    }

    private void s(com.google.android.exoplayer2.source.hls.playlist.c masterPlaylist, long positionUs, List<p> sampleStreamWrappers, List<int[]> manifestUrlIndicesPerWrapper, Map<String, DrmInitData> overridingDrmInitData) {
        boolean z11;
        boolean z12;
        int size = masterPlaylist.f5584e.size();
        int[] iArr = new int[size];
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < masterPlaylist.f5584e.size(); i13++) {
            Format format = masterPlaylist.f5584e.get(i13).f5598b;
            if (format.f4044y > 0 || s0.H(format.f4034k, 2) != null) {
                iArr[i13] = 2;
                i11++;
            } else if (s0.H(format.f4034k, 1) != null) {
                iArr[i13] = 1;
                i12++;
            } else {
                iArr[i13] = -1;
            }
        }
        if (i11 > 0) {
            size = i11;
            z11 = true;
            z12 = false;
        } else if (i12 < size) {
            size -= i12;
            z11 = false;
            z12 = true;
        } else {
            z11 = false;
            z12 = false;
        }
        Uri[] uriArr = new Uri[size];
        Format[] formatArr = new Format[size];
        int[] iArr2 = new int[size];
        int i14 = 0;
        for (int i15 = 0; i15 < masterPlaylist.f5584e.size(); i15++) {
            if ((!z11 || iArr[i15] == 2) && (!z12 || iArr[i15] != 1)) {
                c.b bVar = masterPlaylist.f5584e.get(i15);
                uriArr[i14] = bVar.f5597a;
                formatArr[i14] = bVar.f5598b;
                iArr2[i14] = i15;
                i14++;
            }
        }
        String str = formatArr[0].f4034k;
        int iG = s0.G(str, 2);
        int iG2 = s0.G(str, 1);
        boolean z13 = iG2 <= 1 && iG <= 1 && iG2 + iG > 0;
        p pVarW = w((z11 || iG2 <= 0) ? 0 : 1, uriArr, formatArr, masterPlaylist.f5589j, masterPlaylist.f5590k, overridingDrmInitData, positionUs);
        sampleStreamWrappers.add(pVarW);
        manifestUrlIndicesPerWrapper.add(iArr2);
        if (this.f5465r && z13) {
            ArrayList arrayList = new ArrayList();
            if (iG > 0) {
                Format[] formatArr2 = new Format[size];
                for (int i16 = 0; i16 < size; i16++) {
                    formatArr2[i16] = z(formatArr[i16]);
                }
                arrayList.add(new TrackGroup(formatArr2));
                if (iG2 > 0 && (masterPlaylist.f5589j != null || masterPlaylist.f5586g.isEmpty())) {
                    arrayList.add(new TrackGroup(x(formatArr[0], masterPlaylist.f5589j, false)));
                }
                List<Format> list = masterPlaylist.f5590k;
                if (list != null) {
                    for (int i17 = 0; i17 < list.size(); i17++) {
                        arrayList.add(new TrackGroup(list.get(i17)));
                    }
                }
            } else {
                Format[] formatArr3 = new Format[size];
                for (int i18 = 0; i18 < size; i18++) {
                    formatArr3[i18] = x(formatArr[i18], masterPlaylist.f5589j, true);
                }
                arrayList.add(new TrackGroup(formatArr3));
            }
            TrackGroup trackGroup = new TrackGroup(new Format.b().S("ID3").e0("application/id3").E());
            arrayList.add(trackGroup);
            pVarW.c0((TrackGroup[]) arrayList.toArray(new TrackGroup[0]), 0, arrayList.indexOf(trackGroup));
        }
    }

    private void v(long positionUs) {
        com.google.android.exoplayer2.source.hls.playlist.c cVar = (com.google.android.exoplayer2.source.hls.playlist.c) com.google.android.exoplayer2.util.a.e(this.f5454b.c());
        Map<String, DrmInitData> mapY = this.f5467v ? y(cVar.f5592m) : Collections.emptyMap();
        boolean z11 = !cVar.f5584e.isEmpty();
        List<c.a> list = cVar.f5586g;
        List<c.a> list2 = cVar.f5587h;
        this.f5469x = 0;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (z11) {
            s(cVar, positionUs, arrayList, arrayList2, mapY);
        }
        p(positionUs, list, arrayList, arrayList2, mapY);
        this.H = arrayList.size();
        int i11 = 0;
        while (i11 < list2.size()) {
            c.a aVar = list2.get(i11);
            int i12 = i11;
            p pVarW = w(3, new Uri[]{aVar.f5593a}, new Format[]{aVar.f5594b}, null, Collections.emptyList(), mapY, positionUs);
            arrayList2.add(new int[]{i12});
            arrayList.add(pVarW);
            pVarW.c0(new TrackGroup[]{new TrackGroup(aVar.f5594b)}, 0, new int[0]);
            i11 = i12 + 1;
        }
        this.f5471z = (p[]) arrayList.toArray(new p[0]);
        this.B = (int[][]) arrayList2.toArray(new int[0][]);
        p[] pVarArr = this.f5471z;
        this.f5469x = pVarArr.length;
        pVarArr[0].l0(true);
        for (p pVar : this.f5471z) {
            pVar.B();
        }
        this.A = this.f5471z;
    }

    private p w(int trackType, Uri[] playlistUrls, Format[] playlistFormats, @Nullable Format muxedAudioFormat, @Nullable List<Format> muxedCaptionFormats, Map<String, DrmInitData> overridingDrmInitData, long positionUs) {
        return new p(trackType, this, new e(this.f5453a, this.f5454b, playlistUrls, playlistFormats, this.f5455c, this.f5456d, this.f5463p, muxedCaptionFormats), overridingDrmInitData, this.f5461k, positionUs, muxedAudioFormat, this.f5457e, this.f5458f, this.f5459g, this.f5460i, this.f5466s);
    }

    private static Format x(Format variantFormat, @Nullable Format mediaTagFormat, boolean isPrimaryTrackInVariant) {
        String strH;
        Metadata metadata;
        int i11;
        String str;
        int i12;
        int i13;
        String str2;
        if (mediaTagFormat != null) {
            strH = mediaTagFormat.f4034k;
            metadata = mediaTagFormat.f4035o;
            i12 = mediaTagFormat.M;
            i11 = mediaTagFormat.f4029d;
            i13 = mediaTagFormat.f4030e;
            str = mediaTagFormat.f4028c;
            str2 = mediaTagFormat.f4027b;
        } else {
            strH = s0.H(variantFormat.f4034k, 1);
            metadata = variantFormat.f4035o;
            if (isPrimaryTrackInVariant) {
                i12 = variantFormat.M;
                i11 = variantFormat.f4029d;
                i13 = variantFormat.f4030e;
                str = variantFormat.f4028c;
                str2 = variantFormat.f4027b;
            } else {
                i11 = 0;
                str = null;
                i12 = -1;
                i13 = 0;
                str2 = null;
            }
        }
        return new Format.b().S(variantFormat.f4026a).U(str2).K(variantFormat.f4036p).e0(com.google.android.exoplayer2.util.w.g(strH)).I(strH).X(metadata).G(isPrimaryTrackInVariant ? variantFormat.f4031f : -1).Z(isPrimaryTrackInVariant ? variantFormat.f4032g : -1).H(i12).g0(i11).c0(i13).V(str).E();
    }

    private static Map<String, DrmInitData> y(List<DrmInitData> sessionKeyDrmInitData) {
        ArrayList arrayList = new ArrayList(sessionKeyDrmInitData);
        HashMap map = new HashMap();
        int i11 = 0;
        while (i11 < arrayList.size()) {
            DrmInitData drmInitDataF = sessionKeyDrmInitData.get(i11);
            String str = drmInitDataF.f4506c;
            i11++;
            int i12 = i11;
            while (i12 < arrayList.size()) {
                DrmInitData drmInitData = (DrmInitData) arrayList.get(i12);
                if (TextUtils.equals(drmInitData.f4506c, str)) {
                    drmInitDataF = drmInitDataF.f(drmInitData);
                    arrayList.remove(i12);
                } else {
                    i12++;
                }
            }
            map.put(str, drmInitDataF);
        }
        return map;
    }

    private static Format z(Format variantFormat) {
        String strH = s0.H(variantFormat.f4034k, 2);
        return new Format.b().S(variantFormat.f4026a).U(variantFormat.f4027b).K(variantFormat.f4036p).e0(com.google.android.exoplayer2.util.w.g(strH)).I(strH).X(variantFormat.f4035o).G(variantFormat.f4031f).Z(variantFormat.f4032g).j0(variantFormat.f4043x).Q(variantFormat.f4044y).P(variantFormat.f4045z).g0(variantFormat.f4029d).c0(variantFormat.f4030e).E();
    }

    @Override // com.google.android.exoplayer2.source.w.a
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public void m(p sampleStreamWrapper) {
        this.f5468w.m(this);
    }

    public void B() {
        this.f5454b.a(this);
        for (p pVar : this.f5471z) {
            pVar.e0();
        }
        this.f5468w = null;
    }

    @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.source.w
    public boolean a() {
        return this.I.a();
    }

    @Override // com.google.android.exoplayer2.source.hls.p.b
    public void b() {
        int i11 = this.f5469x - 1;
        this.f5469x = i11;
        if (i11 > 0) {
            return;
        }
        int i12 = 0;
        for (p pVar : this.f5471z) {
            i12 += pVar.n().f5269a;
        }
        TrackGroup[] trackGroupArr = new TrackGroup[i12];
        int i13 = 0;
        for (p pVar2 : this.f5471z) {
            int i14 = pVar2.n().f5269a;
            int i15 = 0;
            while (i15 < i14) {
                trackGroupArr[i13] = pVar2.n().a(i15);
                i15++;
                i13++;
            }
        }
        this.f5470y = new TrackGroupArray(trackGroupArr);
        this.f5468w.o(this);
    }

    @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.source.w
    public boolean c(long positionUs) {
        if (this.f5470y != null) {
            return this.I.c(positionUs);
        }
        for (p pVar : this.f5471z) {
            pVar.B();
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.source.w
    public long d() {
        return this.I.d();
    }

    @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.source.w
    public void e(long positionUs) {
        this.I.e(positionUs);
    }

    @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.source.w
    public long f() {
        return this.I.f();
    }

    @Override // com.google.android.exoplayer2.source.hls.p.b
    public void g(Uri url) {
        this.f5454b.f(url);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00df  */
    @Override // com.google.android.exoplayer2.source.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long h(com.google.android.exoplayer2.trackselection.b[] r22, boolean[] r23, d3.s[] r24, boolean[] r25, long r26) {
        /*
            Method dump skipped, instruction units count: 276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.hls.k.h(com.google.android.exoplayer2.trackselection.b[], boolean[], d3.s[], boolean[], long):long");
    }

    @Override // com.google.android.exoplayer2.source.j
    public long i(long positionUs) {
        p[] pVarArr = this.A;
        if (pVarArr.length > 0) {
            boolean zH0 = pVarArr[0].h0(positionUs, false);
            int i11 = 1;
            while (true) {
                p[] pVarArr2 = this.A;
                if (i11 >= pVarArr2.length) {
                    break;
                }
                pVarArr2[i11].h0(positionUs, zH0);
                i11++;
            }
            if (zH0) {
                this.f5463p.b();
            }
        }
        return positionUs;
    }

    @Override // com.google.android.exoplayer2.source.j
    public long j() {
        return -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.b
    public void k() {
        for (p pVar : this.f5471z) {
            pVar.a0();
        }
        this.f5468w.m(this);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.b
    public boolean l(Uri url, i.c loadErrorInfo, boolean forceRetry) {
        boolean Z = true;
        for (p pVar : this.f5471z) {
            Z &= pVar.Z(url, loadErrorInfo, forceRetry);
        }
        this.f5468w.m(this);
        return Z;
    }

    @Override // com.google.android.exoplayer2.source.j
    public TrackGroupArray n() {
        return (TrackGroupArray) com.google.android.exoplayer2.util.a.e(this.f5470y);
    }

    @Override // com.google.android.exoplayer2.source.j
    public void r(j.a callback, long positionUs) {
        this.f5468w = callback;
        this.f5454b.g(this);
        v(positionUs);
    }

    @Override // com.google.android.exoplayer2.source.j
    public void t() throws IOException {
        for (p pVar : this.f5471z) {
            pVar.t();
        }
    }

    @Override // com.google.android.exoplayer2.source.j
    public void u(long positionUs, boolean toKeyframe) {
        for (p pVar : this.A) {
            pVar.u(positionUs, toKeyframe);
        }
    }

    @Override // com.google.android.exoplayer2.source.j
    public long q(long positionUs, q1 seekParameters) {
        return positionUs;
    }
}
