package com.tplink.iot.Utils.hls.extension;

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
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.google.android.exoplayer2.source.hls.playlist.c;
import com.google.android.exoplayer2.source.j;
import com.google.android.exoplayer2.source.l;
import com.google.android.exoplayer2.source.w;
import com.google.android.exoplayer2.upstream.i;
import com.google.android.exoplayer2.util.s0;
import com.google.common.primitives.Ints;
import com.tplink.iot.Utils.hls.extension.l;
import d3.s;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import s3.r;

/* JADX INFO: compiled from: ExoHlsMediaPeriod.java */
/* JADX INFO: loaded from: classes3.dex */
public final class f implements com.google.android.exoplayer2.source.j, l.b, HlsPlaylistTracker.b {
    private int H;
    private w I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.source.hls.g f23324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HlsPlaylistTracker f23325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.exoplayer2.source.hls.f f23326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private final r f23327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.android.exoplayer2.drm.r f23328e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final q.a f23329f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.i f23330g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final l.a f23331i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final s3.b f23332k;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final d3.d f23335q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f23336r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f23337s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final boolean f23338v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private j.a f23339w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f23340x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private TrackGroupArray f23341y;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final IdentityHashMap<s, Integer> f23333o = new IdentityHashMap<>();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final com.google.android.exoplayer2.source.hls.q f23334p = new com.google.android.exoplayer2.source.hls.q();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private l[] f23342z = new l[0];
    private l[] A = new l[0];
    private int[][] B = new int[0][];

    public f(com.google.android.exoplayer2.source.hls.g gVar, HlsPlaylistTracker hlsPlaylistTracker, com.google.android.exoplayer2.source.hls.f fVar, @Nullable r rVar, com.google.android.exoplayer2.drm.r rVar2, q.a aVar, com.google.android.exoplayer2.upstream.i iVar, l.a aVar2, s3.b bVar, d3.d dVar, boolean z11, int i11, boolean z12) {
        this.f23324a = gVar;
        this.f23325b = hlsPlaylistTracker;
        this.f23326c = fVar;
        this.f23327d = rVar;
        this.f23328e = rVar2;
        this.f23329f = aVar;
        this.f23330g = iVar;
        this.f23331i = aVar2;
        this.f23332k = bVar;
        this.f23335q = dVar;
        this.f23336r = z11;
        this.f23337s = i11;
        this.f23338v = z12;
        this.I = dVar.a(new w[0]);
    }

    private void p(long j11, List<c.a> list, List<l> list2, List<int[]> list3, Map<String, DrmInitData> map) {
        ArrayList arrayList = new ArrayList(list.size());
        ArrayList arrayList2 = new ArrayList(list.size());
        ArrayList arrayList3 = new ArrayList(list.size());
        HashSet hashSet = new HashSet();
        for (int i11 = 0; i11 < list.size(); i11++) {
            String str = list.get(i11).f5596d;
            if (hashSet.add(str)) {
                arrayList.clear();
                arrayList2.clear();
                arrayList3.clear();
                boolean z11 = true;
                for (int i12 = 0; i12 < list.size(); i12++) {
                    if (s0.c(str, list.get(i12).f5596d)) {
                        c.a aVar = list.get(i12);
                        arrayList3.add(Integer.valueOf(i12));
                        arrayList.add(aVar.f5593a);
                        arrayList2.add(aVar.f5594b);
                        z11 &= s0.G(aVar.f5594b.f4034k, 1) == 1;
                    }
                }
                l lVarW = w(1, (Uri[]) arrayList.toArray((Uri[]) s0.k(new Uri[0])), (Format[]) arrayList2.toArray(new Format[0]), null, Collections.emptyList(), map, j11);
                list3.add(Ints.l(arrayList3));
                list2.add(lVarW);
                if (this.f23336r && z11) {
                    lVarW.c0(new TrackGroup[]{new TrackGroup((Format[]) arrayList2.toArray(new Format[0]))}, 0, new int[0]);
                }
            }
        }
    }

    private void s(com.google.android.exoplayer2.source.hls.playlist.c cVar, long j11, List<l> list, List<int[]> list2, Map<String, DrmInitData> map) {
        boolean z11;
        boolean z12;
        int size = cVar.f5584e.size();
        int[] iArr = new int[size];
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < cVar.f5584e.size(); i13++) {
            Format format = cVar.f5584e.get(i13).f5598b;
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
        for (int i15 = 0; i15 < cVar.f5584e.size(); i15++) {
            if ((!z11 || iArr[i15] == 2) && (!z12 || iArr[i15] != 1)) {
                c.b bVar = cVar.f5584e.get(i15);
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
        l lVarW = w((z11 || iG2 <= 0) ? 0 : 1, uriArr, formatArr, cVar.f5589j, cVar.f5590k, map, j11);
        list.add(lVarW);
        list2.add(iArr2);
        if (this.f23336r && z13) {
            ArrayList arrayList = new ArrayList();
            if (iG > 0) {
                Format[] formatArr2 = new Format[size];
                for (int i16 = 0; i16 < size; i16++) {
                    formatArr2[i16] = z(formatArr[i16]);
                }
                arrayList.add(new TrackGroup(formatArr2));
                if (iG2 > 0 && (cVar.f5589j != null || cVar.f5586g.isEmpty())) {
                    arrayList.add(new TrackGroup(x(formatArr[0], cVar.f5589j, false)));
                }
                List<Format> list3 = cVar.f5590k;
                if (list3 != null) {
                    for (int i17 = 0; i17 < list3.size(); i17++) {
                        arrayList.add(new TrackGroup(list3.get(i17)));
                    }
                }
            } else {
                Format[] formatArr3 = new Format[size];
                for (int i18 = 0; i18 < size; i18++) {
                    formatArr3[i18] = x(formatArr[i18], cVar.f5589j, true);
                }
                arrayList.add(new TrackGroup(formatArr3));
            }
            TrackGroup trackGroup = new TrackGroup(new Format.b().S("ID3").e0("application/id3").E());
            arrayList.add(trackGroup);
            lVarW.c0((TrackGroup[]) arrayList.toArray(new TrackGroup[0]), 0, arrayList.indexOf(trackGroup));
        }
    }

    private void v(long j11) {
        com.google.android.exoplayer2.source.hls.playlist.c cVar = (com.google.android.exoplayer2.source.hls.playlist.c) com.google.android.exoplayer2.util.a.e(this.f23325b.c());
        Map<String, DrmInitData> mapY = this.f23338v ? y(cVar.f5592m) : Collections.emptyMap();
        boolean z11 = !cVar.f5584e.isEmpty();
        List<c.a> list = cVar.f5586g;
        List<c.a> list2 = cVar.f5587h;
        this.f23340x = 0;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (z11) {
            s(cVar, j11, arrayList, arrayList2, mapY);
        }
        p(j11, list, arrayList, arrayList2, mapY);
        this.H = arrayList.size();
        int i11 = 0;
        while (i11 < list2.size()) {
            c.a aVar = list2.get(i11);
            int i12 = i11;
            l lVarW = w(3, new Uri[]{aVar.f5593a}, new Format[]{aVar.f5594b}, null, Collections.emptyList(), mapY, j11);
            arrayList2.add(new int[]{i12});
            arrayList.add(lVarW);
            lVarW.c0(new TrackGroup[]{new TrackGroup(aVar.f5594b)}, 0, new int[0]);
            i11 = i12 + 1;
        }
        this.f23342z = (l[]) arrayList.toArray(new l[0]);
        this.B = (int[][]) arrayList2.toArray(new int[0][]);
        l[] lVarArr = this.f23342z;
        this.f23340x = lVarArr.length;
        lVarArr[0].l0(true);
        for (l lVar : this.f23342z) {
            lVar.B();
        }
        this.A = this.f23342z;
    }

    private l w(int i11, Uri[] uriArr, Format[] formatArr, @Nullable Format format, @Nullable List<Format> list, Map<String, DrmInitData> map, long j11) {
        return new l(i11, this, new c(this.f23324a, this.f23325b, uriArr, formatArr, this.f23326c, this.f23327d, this.f23334p, list), map, this.f23332k, j11, format, this.f23328e, this.f23329f, this.f23330g, this.f23331i, this.f23337s);
    }

    private static Format x(Format format, @Nullable Format format2, boolean z11) {
        String strH;
        Metadata metadata;
        int i11;
        String str;
        int i12;
        int i13;
        String str2;
        if (format2 != null) {
            strH = format2.f4034k;
            metadata = format2.f4035o;
            i12 = format2.M;
            i11 = format2.f4029d;
            i13 = format2.f4030e;
            str = format2.f4028c;
            str2 = format2.f4027b;
        } else {
            strH = s0.H(format.f4034k, 1);
            metadata = format.f4035o;
            if (z11) {
                i12 = format.M;
                i11 = format.f4029d;
                i13 = format.f4030e;
                str = format.f4028c;
                str2 = format.f4027b;
            } else {
                i11 = 0;
                str = null;
                i12 = -1;
                i13 = 0;
                str2 = null;
            }
        }
        return new Format.b().S(format.f4026a).U(str2).K(format.f4036p).e0(com.google.android.exoplayer2.util.w.g(strH)).I(strH).X(metadata).G(z11 ? format.f4031f : -1).Z(z11 ? format.f4032g : -1).H(i12).g0(i11).c0(i13).V(str).E();
    }

    private static Map<String, DrmInitData> y(List<DrmInitData> list) {
        ArrayList arrayList = new ArrayList(list);
        HashMap map = new HashMap();
        int i11 = 0;
        while (i11 < arrayList.size()) {
            DrmInitData drmInitDataF = list.get(i11);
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

    private static Format z(Format format) {
        String strH = s0.H(format.f4034k, 2);
        return new Format.b().S(format.f4026a).U(format.f4027b).K(format.f4036p).e0(com.google.android.exoplayer2.util.w.g(strH)).I(strH).X(format.f4035o).G(format.f4031f).Z(format.f4032g).j0(format.f4043x).Q(format.f4044y).P(format.f4045z).g0(format.f4029d).c0(format.f4030e).E();
    }

    @Override // com.google.android.exoplayer2.source.w.a
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public void m(l lVar) {
        this.f23339w.m(this);
    }

    public void B() {
        this.f23325b.a(this);
        for (l lVar : this.f23342z) {
            lVar.e0();
        }
        this.f23339w = null;
    }

    @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.source.w
    public boolean a() {
        return this.I.a();
    }

    @Override // com.tplink.iot.Utils.hls.extension.l.b
    public void b() {
        int i11 = this.f23340x - 1;
        this.f23340x = i11;
        if (i11 > 0) {
            return;
        }
        int i12 = 0;
        for (l lVar : this.f23342z) {
            i12 += lVar.n().f5269a;
        }
        TrackGroup[] trackGroupArr = new TrackGroup[i12];
        int i13 = 0;
        for (l lVar2 : this.f23342z) {
            int i14 = lVar2.n().f5269a;
            int i15 = 0;
            while (i15 < i14) {
                trackGroupArr[i13] = lVar2.n().a(i15);
                i15++;
                i13++;
            }
        }
        this.f23341y = new TrackGroupArray(trackGroupArr);
        this.f23339w.o(this);
    }

    @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.source.w
    public boolean c(long j11) {
        if (this.f23341y != null) {
            return this.I.c(j11);
        }
        for (l lVar : this.f23342z) {
            lVar.B();
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.source.w
    public long d() {
        return this.I.d();
    }

    @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.source.w
    public void e(long j11) {
        this.I.e(j11);
    }

    @Override // com.google.android.exoplayer2.source.j, com.google.android.exoplayer2.source.w
    public long f() {
        return this.I.f();
    }

    @Override // com.tplink.iot.Utils.hls.extension.l.b
    public void g(Uri uri) {
        this.f23325b.f(uri);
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.Utils.hls.extension.f.h(com.google.android.exoplayer2.trackselection.b[], boolean[], d3.s[], boolean[], long):long");
    }

    @Override // com.google.android.exoplayer2.source.j
    public long i(long j11) {
        l[] lVarArr = this.A;
        if (lVarArr.length > 0) {
            boolean zH0 = lVarArr[0].h0(j11, false);
            int i11 = 1;
            while (true) {
                l[] lVarArr2 = this.A;
                if (i11 >= lVarArr2.length) {
                    break;
                }
                lVarArr2[i11].h0(j11, zH0);
                i11++;
            }
            if (zH0) {
                this.f23334p.b();
            }
        }
        return j11;
    }

    @Override // com.google.android.exoplayer2.source.j
    public long j() {
        return -9223372036854775807L;
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.b
    public void k() {
        for (l lVar : this.f23342z) {
            lVar.a0();
        }
        this.f23339w.m(this);
    }

    @Override // com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker.b
    public boolean l(Uri uri, i.c cVar, boolean z11) {
        boolean Z = true;
        for (l lVar : this.f23342z) {
            Z &= lVar.Z(uri, cVar, z11);
        }
        this.f23339w.m(this);
        return Z;
    }

    @Override // com.google.android.exoplayer2.source.j
    public TrackGroupArray n() {
        return (TrackGroupArray) com.google.android.exoplayer2.util.a.e(this.f23341y);
    }

    @Override // com.google.android.exoplayer2.source.j
    public void r(j.a aVar, long j11) {
        this.f23339w = aVar;
        this.f23325b.g(this);
        v(j11);
    }

    @Override // com.google.android.exoplayer2.source.j
    public void t() throws IOException {
        for (l lVar : this.f23342z) {
            lVar.t();
        }
    }

    @Override // com.google.android.exoplayer2.source.j
    public void u(long j11, boolean z11) {
        for (l lVar : this.A) {
            lVar.u(j11, z11);
        }
    }

    @Override // com.google.android.exoplayer2.source.j
    public long q(long j11, q1 q1Var) {
        return j11;
    }
}
