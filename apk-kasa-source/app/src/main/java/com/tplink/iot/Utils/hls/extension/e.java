package com.tplink.iot.Utils.hls.extension;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.google.android.exoplayer2.source.hls.playlist.d;
import com.google.android.exoplayer2.source.hls.q;
import com.google.android.exoplayer2.upstream.b;
import com.google.android.exoplayer2.util.d0;
import com.google.android.exoplayer2.util.o0;
import com.google.android.exoplayer2.util.q0;
import com.google.android.exoplayer2.util.s0;
import com.google.common.collect.ImmutableList;
import com.tplink.iot.Utils.hls.extension.c;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: ExoHlsMediaChunk.java */
/* JADX INFO: loaded from: classes3.dex */
final class e extends f3.d {
    private static final AtomicInteger L = new AtomicInteger();
    private final boolean A;
    private final boolean B;
    private com.google.android.exoplayer2.source.hls.j C;
    private l D;
    private int E;
    private boolean F;
    private volatile boolean G;
    private boolean H;
    private ImmutableList<Integer> I;
    private boolean J;
    private boolean K;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f23308k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f23309l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Uri f23310m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f23311n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f23312o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private final com.google.android.exoplayer2.upstream.a f23313p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private final com.google.android.exoplayer2.upstream.b f23314q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private final com.google.android.exoplayer2.source.hls.j f23315r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f23316s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final boolean f23317t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final o0 f23318u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final com.google.android.exoplayer2.source.hls.g f23319v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private final List<Format> f23320w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private final DrmInitData f23321x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final z2.b f23322y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final d0 f23323z;

    private e(com.google.android.exoplayer2.source.hls.g gVar, com.google.android.exoplayer2.upstream.a aVar, com.google.android.exoplayer2.upstream.b bVar, Format format, boolean z11, @Nullable com.google.android.exoplayer2.upstream.a aVar2, @Nullable com.google.android.exoplayer2.upstream.b bVar2, boolean z12, Uri uri, @Nullable List<Format> list, int i11, @Nullable Object obj, long j11, long j12, long j13, int i12, boolean z13, int i13, boolean z14, boolean z15, o0 o0Var, @Nullable DrmInitData drmInitData, @Nullable com.google.android.exoplayer2.source.hls.j jVar, z2.b bVar3, d0 d0Var, boolean z16) {
        super(aVar, bVar, format, i11, obj, j11, j12, j13);
        this.A = z11;
        this.f23312o = i12;
        this.K = z13;
        this.f23309l = i13;
        this.f23314q = bVar2;
        this.f23313p = aVar2;
        this.F = bVar2 != null;
        this.B = z12;
        this.f23310m = uri;
        this.f23316s = z15;
        this.f23318u = o0Var;
        this.f23317t = z14;
        this.f23319v = gVar;
        this.f23320w = list;
        this.f23321x = drmInitData;
        this.f23315r = jVar;
        this.f23322y = bVar3;
        this.f23323z = d0Var;
        this.f23311n = z16;
        this.I = ImmutableList.of();
        this.f23308k = L.getAndIncrement();
    }

    private static com.google.android.exoplayer2.upstream.a h(com.google.android.exoplayer2.upstream.a aVar, @Nullable byte[] bArr, @Nullable byte[] bArr2, int i11) {
        if (bArr == null) {
            return aVar;
        }
        com.google.android.exoplayer2.util.a.e(bArr2);
        return i11 == -128 ? new b(aVar, bArr, bArr2) : new a(aVar, bArr, bArr2);
    }

    public static e i(com.google.android.exoplayer2.source.hls.g gVar, com.google.android.exoplayer2.upstream.a aVar, Format format, long j11, com.google.android.exoplayer2.source.hls.playlist.d dVar, c.e eVar, Uri uri, @Nullable List<Format> list, int i11, @Nullable Object obj, boolean z11, q qVar, @Nullable e eVar2, @Nullable byte[] bArr, @Nullable byte[] bArr2, boolean z12) {
        com.google.android.exoplayer2.upstream.a aVar2;
        com.google.android.exoplayer2.upstream.b bVar;
        com.google.android.exoplayer2.upstream.a aVarH;
        com.google.android.exoplayer2.upstream.b bVar2;
        boolean z13;
        z2.b bVar3;
        d0 d0Var;
        com.google.android.exoplayer2.source.hls.j jVar;
        d.e eVar3 = eVar.f23302a;
        com.google.android.exoplayer2.upstream.b bVarA = new b.C0086b().i(q0.d(dVar.f76318a, eVar3.f5629a)).h(eVar3.f5637k).g(eVar3.f5638o).b(eVar.f23305d ? 8 : 0).a();
        boolean z14 = bArr != null;
        byte[] bArrK = z14 ? k((String) com.google.android.exoplayer2.util.a.e(eVar3.f5636i)) : null;
        int i12 = dVar.f5611l;
        com.google.android.exoplayer2.upstream.a aVarH2 = h(aVar, bArr, bArrK, i12);
        d.C0081d c0081d = eVar3.f5630b;
        if (c0081d != null) {
            boolean z15 = bArr2 != null;
            byte[] bArrK2 = z15 ? k((String) com.google.android.exoplayer2.util.a.e(c0081d.f5636i)) : null;
            aVar2 = aVarH2;
            bVar = bVarA;
            bVar2 = new com.google.android.exoplayer2.upstream.b(q0.d(dVar.f76318a, c0081d.f5629a), c0081d.f5637k, c0081d.f5638o);
            aVarH = h(aVar, bArr2, bArrK2, i12);
            z13 = z15;
        } else {
            aVar2 = aVarH2;
            bVar = bVarA;
            aVarH = null;
            bVar2 = null;
            z13 = false;
        }
        long j12 = j11 + eVar3.f5633e;
        long j13 = j12 + eVar3.f5631c;
        int i13 = dVar.f5609j + eVar3.f5632d;
        if (eVar2 != null) {
            com.google.android.exoplayer2.upstream.b bVar4 = eVar2.f23314q;
            boolean z16 = bVar2 == bVar4 || (bVar2 != null && bVar4 != null && bVar2.f6412a.equals(bVar4.f6412a) && bVar2.f6418g == eVar2.f23314q.f6418g);
            boolean z17 = uri.equals(eVar2.f23310m) && eVar2.H;
            bVar3 = eVar2.f23322y;
            d0Var = eVar2.f23323z;
            jVar = (z16 && z17 && !eVar2.J && eVar2.f23309l == i13) ? eVar2.C : null;
        } else {
            bVar3 = new z2.b();
            d0Var = new d0(10);
            jVar = null;
        }
        return new e(gVar, aVar2, bVar, format, z14, aVarH, bVar2, z13, uri, list, i11, obj, j12, j13, eVar.f23303b, eVar.f23304c, !eVar.f23305d, i13, eVar3.f5639p, z11, qVar.a(i13), eVar3.f5634f, jVar, bVar3, d0Var, z12);
    }

    private void j(com.google.android.exoplayer2.upstream.a aVar, com.google.android.exoplayer2.upstream.b bVar, boolean z11) throws IOException {
        com.google.android.exoplayer2.upstream.b bVarE;
        long position;
        long j11;
        if (z11) {
            z = this.E != 0;
            bVarE = bVar;
        } else {
            bVarE = bVar.e(this.E);
        }
        try {
            k2.e eVarU = u(aVar, bVarE);
            if (z) {
                eVarU.l(this.E);
            }
            while (!this.G && this.C.a(eVarU)) {
                try {
                    try {
                    } catch (EOFException e11) {
                        if ((this.f75635d.f4030e & 16384) == 0) {
                            throw e11;
                        }
                        this.C.c();
                        position = eVarU.getPosition();
                        j11 = bVar.f6418g;
                    }
                } catch (Throwable th2) {
                    this.E = (int) (eVarU.getPosition() - bVar.f6418g);
                    throw th2;
                }
            }
            position = eVarU.getPosition();
            j11 = bVar.f6418g;
            this.E = (int) (position - j11);
        } finally {
            s0.m(aVar);
        }
    }

    private static byte[] k(String str) {
        if (com.google.common.base.a.e(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    private static boolean o(c.e eVar, com.google.android.exoplayer2.source.hls.playlist.d dVar) {
        d.e eVar2 = eVar.f23302a;
        return eVar2 instanceof d.b ? ((d.b) eVar2).f5622q || (eVar.f23304c == 0 && dVar.f76320c) : dVar.f76320c;
    }

    private void r() throws IOException {
        try {
            this.f23318u.h(this.f23316s, this.f75638g);
            j(this.f75640i, this.f75633b, this.A);
        } catch (InterruptedException unused) {
            throw new InterruptedIOException();
        }
    }

    private void s() throws IOException {
        if (this.F) {
            com.google.android.exoplayer2.util.a.e(this.f23313p);
            com.google.android.exoplayer2.util.a.e(this.f23314q);
            j(this.f23313p, this.f23314q, this.B);
            this.E = 0;
            this.F = false;
        }
    }

    private long t(k2.i iVar) throws IOException {
        iVar.i();
        try {
            this.f23323z.L(10);
            iVar.g(this.f23323z.d(), 0, 10);
        } catch (EOFException unused) {
        }
        if (this.f23323z.G() != 4801587) {
            return -9223372036854775807L;
        }
        this.f23323z.Q(3);
        int iC = this.f23323z.C();
        int i11 = iC + 10;
        if (i11 > this.f23323z.b()) {
            byte[] bArrD = this.f23323z.d();
            this.f23323z.L(i11);
            System.arraycopy(bArrD, 0, this.f23323z.d(), 0, 10);
        }
        iVar.g(this.f23323z.d(), 10, iC);
        Metadata metadataE = this.f23322y.e(this.f23323z.d(), iC);
        if (metadataE == null) {
            return -9223372036854775807L;
        }
        int iD = metadataE.d();
        for (int i12 = 0; i12 < iD; i12++) {
            Metadata.Entry entryC = metadataE.c(i12);
            if (entryC instanceof PrivFrame) {
                PrivFrame privFrame = (PrivFrame) entryC;
                if ("com.apple.streaming.transportStreamTimestamp".equals(privFrame.f4952b)) {
                    System.arraycopy(privFrame.f4953c, 0, this.f23323z.d(), 0, 8);
                    this.f23323z.P(0);
                    this.f23323z.O(8);
                    return this.f23323z.w() & 8589934591L;
                }
            }
        }
        return -9223372036854775807L;
    }

    private k2.e u(com.google.android.exoplayer2.upstream.a aVar, com.google.android.exoplayer2.upstream.b bVar) throws IOException {
        k2.e eVar = new k2.e(aVar, bVar.f6418g, aVar.a(bVar));
        if (this.C == null) {
            long jT = t(eVar);
            eVar.i();
            com.google.android.exoplayer2.source.hls.j jVar = this.f23315r;
            com.google.android.exoplayer2.source.hls.j jVarF = jVar != null ? jVar.f() : this.f23319v.a(bVar.f6412a, this.f75635d, this.f23320w, this.f23318u, aVar.b(), eVar);
            this.C = jVarF;
            if (jVarF.e()) {
                this.D.m0(jT != -9223372036854775807L ? this.f23318u.b(jT) : this.f75638g);
            } else {
                this.D.m0(0L);
            }
            this.D.Y();
            this.C.b(this.D);
        }
        this.D.j0(this.f23321x);
        return eVar;
    }

    public static boolean w(@Nullable e eVar, Uri uri, com.google.android.exoplayer2.source.hls.playlist.d dVar, c.e eVar2, long j11) {
        if (eVar == null) {
            return false;
        }
        if (uri.equals(eVar.f23310m) && eVar.H) {
            return false;
        }
        return !o(eVar2, dVar) || j11 + eVar2.f23302a.f5633e < eVar.f75639h;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public void a() throws IOException {
        com.google.android.exoplayer2.source.hls.j jVar;
        com.google.android.exoplayer2.util.a.e(this.D);
        if (this.C == null && (jVar = this.f23315r) != null && jVar.d()) {
            this.C = this.f23315r;
            this.F = false;
        }
        s();
        if (this.G) {
            return;
        }
        if (!this.f23317t) {
            r();
        }
        this.H = !this.G;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public void c() {
        this.G = true;
    }

    public int l(int i11) {
        com.google.android.exoplayer2.util.a.g(!this.f23311n);
        if (i11 >= this.I.size()) {
            return 0;
        }
        return this.I.get(i11).intValue();
    }

    public void m(l lVar, ImmutableList<Integer> immutableList) {
        this.D = lVar;
        this.I = immutableList;
    }

    public void n() {
        this.J = true;
    }

    public boolean p() {
        return this.H;
    }

    public boolean q() {
        return this.K;
    }

    public void v() {
        this.K = true;
    }
}
