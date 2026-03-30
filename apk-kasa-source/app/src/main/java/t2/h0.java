package t2;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import androidx.databinding.library.baseAdapters.BR;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.o0;
import com.google.android.exoplayer2.util.s0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import k2.w;
import t2.i0;

/* JADX INFO: compiled from: TsExtractor.java */
/* JADX INFO: loaded from: classes.dex */
public final class h0 implements k2.h {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final k2.m f89585t = new k2.m() { // from class: t2.g0
        @Override // k2.m
        public final k2.h[] c() {
            return h0.w();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f89586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f89587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<o0> f89588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.d0 f89589d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final SparseIntArray f89590e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final i0.c f89591f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final SparseArray<i0> f89592g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final SparseBooleanArray f89593h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final SparseBooleanArray f89594i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final f0 f89595j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private e0 f89596k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private k2.j f89597l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f89598m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f89599n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f89600o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f89601p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private i0 f89602q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f89603r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f89604s;

    public h0() {
        this(0);
    }

    static /* synthetic */ int k(h0 h0Var) {
        int i11 = h0Var.f89598m;
        h0Var.f89598m = i11 + 1;
        return i11;
    }

    private boolean u(k2.i input) throws IOException {
        byte[] bArrD = this.f89589d.d();
        if (9400 - this.f89589d.e() < 188) {
            int iA = this.f89589d.a();
            if (iA > 0) {
                System.arraycopy(bArrD, this.f89589d.e(), bArrD, 0, iA);
            }
            this.f89589d.N(bArrD, iA);
        }
        while (this.f89589d.a() < 188) {
            int iF = this.f89589d.f();
            int i11 = input.read(bArrD, iF, 9400 - iF);
            if (i11 == -1) {
                return false;
            }
            this.f89589d.O(iF + i11);
        }
        return true;
    }

    private int v() throws ParserException {
        int iE = this.f89589d.e();
        int iF = this.f89589d.f();
        int iA = j0.a(this.f89589d.d(), iE, iF);
        this.f89589d.P(iA);
        int i11 = iA + BR.sortMode;
        if (i11 > iF) {
            int i12 = this.f89603r + (iA - iE);
            this.f89603r = i12;
            if (this.f89586a == 2 && i12 > 376) {
                throw ParserException.createForMalformedContainer("Cannot find sync byte. Most likely not a Transport Stream.", null);
            }
        } else {
            this.f89603r = 0;
        }
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ k2.h[] w() {
        return new k2.h[]{new h0()};
    }

    private void x(long inputLength) {
        if (this.f89600o) {
            return;
        }
        this.f89600o = true;
        if (this.f89595j.b() == -9223372036854775807L) {
            this.f89597l.g(new w.b(this.f89595j.b()));
            return;
        }
        e0 e0Var = new e0(this.f89595j.c(), this.f89595j.b(), inputLength, this.f89604s, this.f89587b);
        this.f89596k = e0Var;
        this.f89597l.g(e0Var.b());
    }

    private void y() {
        this.f89593h.clear();
        this.f89592g.clear();
        SparseArray<i0> sparseArrayA = this.f89591f.a();
        int size = sparseArrayA.size();
        for (int i11 = 0; i11 < size; i11++) {
            this.f89592g.put(sparseArrayA.keyAt(i11), sparseArrayA.valueAt(i11));
        }
        this.f89592g.put(0, new c0(new a()));
        this.f89602q = null;
    }

    private boolean z(int packetPid) {
        return this.f89586a == 2 || this.f89599n || !this.f89594i.get(packetPid, false);
    }

    @Override // k2.h
    public void a(long position, long timeUs) {
        e0 e0Var;
        com.google.android.exoplayer2.util.a.g(this.f89586a != 2);
        int size = this.f89588c.size();
        for (int i11 = 0; i11 < size; i11++) {
            o0 o0Var = this.f89588c.get(i11);
            boolean z11 = o0Var.e() == -9223372036854775807L;
            if (!z11) {
                long jC = o0Var.c();
                z11 = (jC == -9223372036854775807L || jC == 0 || jC == timeUs) ? false : true;
            }
            if (z11) {
                o0Var.g(timeUs);
            }
        }
        if (timeUs != 0 && (e0Var = this.f89596k) != null) {
            e0Var.h(timeUs);
        }
        this.f89589d.L(0);
        this.f89590e.clear();
        for (int i12 = 0; i12 < this.f89592g.size(); i12++) {
            this.f89592g.valueAt(i12).a();
        }
        this.f89603r = 0;
    }

    @Override // k2.h
    public void b(k2.j output) {
        this.f89597l = output;
    }

    @Override // k2.h
    public boolean c(k2.i input) throws IOException {
        boolean z11;
        byte[] bArrD = this.f89589d.d();
        input.g(bArrD, 0, 940);
        for (int i11 = 0; i11 < 188; i11++) {
            int i12 = 0;
            while (true) {
                if (i12 >= 5) {
                    z11 = true;
                    break;
                }
                if (bArrD[(i12 * BR.sortMode) + i11] != 71) {
                    z11 = false;
                    break;
                }
                i12++;
            }
            if (z11) {
                input.l(i11);
                return true;
            }
        }
        return false;
    }

    @Override // k2.h
    public int f(k2.i input, k2.v seekPosition) throws IOException {
        long length = input.getLength();
        if (this.f89599n) {
            if (((length == -1 || this.f89586a == 2) ? false : true) && !this.f89595j.d()) {
                return this.f89595j.e(input, seekPosition, this.f89604s);
            }
            x(length);
            if (this.f89601p) {
                this.f89601p = false;
                a(0L, 0L);
                if (input.getPosition() != 0) {
                    seekPosition.f80553a = 0L;
                    return 1;
                }
            }
            e0 e0Var = this.f89596k;
            if (e0Var != null && e0Var.d()) {
                return this.f89596k.c(input, seekPosition);
            }
        }
        if (!u(input)) {
            return -1;
        }
        int iV = v();
        int iF = this.f89589d.f();
        if (iV > iF) {
            return 0;
        }
        int iN = this.f89589d.n();
        if ((8388608 & iN) != 0) {
            this.f89589d.P(iV);
            return 0;
        }
        int i11 = ((4194304 & iN) != 0 ? 1 : 0) | 0;
        int i12 = (2096896 & iN) >> 8;
        boolean z11 = (iN & 32) != 0;
        i0 i0Var = (iN & 16) != 0 ? this.f89592g.get(i12) : null;
        if (i0Var == null) {
            this.f89589d.P(iV);
            return 0;
        }
        if (this.f89586a != 2) {
            int i13 = iN & 15;
            int i14 = this.f89590e.get(i12, i13 - 1);
            this.f89590e.put(i12, i13);
            if (i14 == i13) {
                this.f89589d.P(iV);
                return 0;
            }
            if (i13 != ((i14 + 1) & 15)) {
                i0Var.a();
            }
        }
        if (z11) {
            int iD = this.f89589d.D();
            i11 |= (this.f89589d.D() & 64) != 0 ? 2 : 0;
            this.f89589d.Q(iD - 1);
        }
        boolean z12 = this.f89599n;
        if (z(i12)) {
            this.f89589d.O(iV);
            i0Var.c(this.f89589d, i11);
            this.f89589d.O(iF);
        }
        if (this.f89586a != 2 && !z12 && this.f89599n && length != -1) {
            this.f89601p = true;
        }
        this.f89589d.P(iV);
        return 0;
    }

    public h0(int defaultTsPayloadReaderFlags) {
        this(1, defaultTsPayloadReaderFlags, 112800);
    }

    public h0(int mode, int defaultTsPayloadReaderFlags, int timestampSearchBytes) {
        this(mode, new o0(0L), new j(defaultTsPayloadReaderFlags), timestampSearchBytes);
    }

    public h0(int mode, o0 timestampAdjuster, i0.c payloadReaderFactory) {
        this(mode, timestampAdjuster, payloadReaderFactory, 112800);
    }

    public h0(int mode, o0 timestampAdjuster, i0.c payloadReaderFactory, int timestampSearchBytes) {
        this.f89591f = (i0.c) com.google.android.exoplayer2.util.a.e(payloadReaderFactory);
        this.f89587b = timestampSearchBytes;
        this.f89586a = mode;
        if (mode != 1 && mode != 2) {
            ArrayList arrayList = new ArrayList();
            this.f89588c = arrayList;
            arrayList.add(timestampAdjuster);
        } else {
            this.f89588c = Collections.singletonList(timestampAdjuster);
        }
        this.f89589d = new com.google.android.exoplayer2.util.d0(new byte[9400], 0);
        this.f89593h = new SparseBooleanArray();
        this.f89594i = new SparseBooleanArray();
        this.f89592g = new SparseArray<>();
        this.f89590e = new SparseIntArray();
        this.f89595j = new f0(timestampSearchBytes);
        this.f89604s = -1;
        y();
    }

    @Override // k2.h
    public void release() {
    }

    /* JADX INFO: compiled from: TsExtractor.java */
    private class a implements b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.android.exoplayer2.util.c0 f89605a = new com.google.android.exoplayer2.util.c0(new byte[4]);

        public a() {
        }

        @Override // t2.b0
        public void c(com.google.android.exoplayer2.util.d0 sectionData) {
            if (sectionData.D() == 0 && (sectionData.D() & 128) != 0) {
                sectionData.Q(6);
                int iA = sectionData.a() / 4;
                for (int i11 = 0; i11 < iA; i11++) {
                    sectionData.i(this.f89605a, 4);
                    int iH = this.f89605a.h(16);
                    this.f89605a.r(3);
                    if (iH == 0) {
                        this.f89605a.r(13);
                    } else {
                        int iH2 = this.f89605a.h(13);
                        if (h0.this.f89592g.get(iH2) == null) {
                            h0.this.f89592g.put(iH2, new c0(h0.this.new b(iH2)));
                            h0.k(h0.this);
                        }
                    }
                }
                if (h0.this.f89586a != 2) {
                    h0.this.f89592g.remove(0);
                }
            }
        }

        @Override // t2.b0
        public void b(o0 timestampAdjuster, k2.j extractorOutput, i0.d idGenerator) {
        }
    }

    /* JADX INFO: compiled from: TsExtractor.java */
    private class b implements b0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final com.google.android.exoplayer2.util.c0 f89607a = new com.google.android.exoplayer2.util.c0(new byte[5]);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SparseArray<i0> f89608b = new SparseArray<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final SparseIntArray f89609c = new SparseIntArray();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f89610d;

        public b(int pid) {
            this.f89610d = pid;
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x0043  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0055  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private t2.i0.b a(com.google.android.exoplayer2.util.d0 r13, int r14) {
            /*
                Method dump skipped, instruction units count: 206
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: t2.h0.b.a(com.google.android.exoplayer2.util.d0, int):t2.i0$b");
        }

        @Override // t2.b0
        public void c(com.google.android.exoplayer2.util.d0 sectionData) {
            o0 o0Var;
            if (sectionData.D() != 2) {
                return;
            }
            if (h0.this.f89586a == 1 || h0.this.f89586a == 2 || h0.this.f89598m == 1) {
                o0Var = (o0) h0.this.f89588c.get(0);
            } else {
                o0Var = new o0(((o0) h0.this.f89588c.get(0)).c());
                h0.this.f89588c.add(o0Var);
            }
            if ((sectionData.D() & 128) == 0) {
                return;
            }
            sectionData.Q(1);
            int iJ = sectionData.J();
            int i11 = 3;
            sectionData.Q(3);
            sectionData.i(this.f89607a, 2);
            this.f89607a.r(3);
            int i12 = 13;
            h0.this.f89604s = this.f89607a.h(13);
            sectionData.i(this.f89607a, 2);
            int i13 = 4;
            this.f89607a.r(4);
            sectionData.Q(this.f89607a.h(12));
            if (h0.this.f89586a == 2 && h0.this.f89602q == null) {
                i0.b bVar = new i0.b(21, null, null, s0.f6674f);
                h0 h0Var = h0.this;
                h0Var.f89602q = h0Var.f89591f.b(21, bVar);
                h0.this.f89602q.b(o0Var, h0.this.f89597l, new i0.d(iJ, 21, 8192));
            }
            this.f89608b.clear();
            this.f89609c.clear();
            int iA = sectionData.a();
            while (iA > 0) {
                sectionData.i(this.f89607a, 5);
                int iH = this.f89607a.h(8);
                this.f89607a.r(i11);
                int iH2 = this.f89607a.h(i12);
                this.f89607a.r(i13);
                int iH3 = this.f89607a.h(12);
                i0.b bVarA = a(sectionData, iH3);
                if (iH == 6 || iH == 5) {
                    iH = bVarA.f89637a;
                }
                iA -= iH3 + 5;
                int i14 = h0.this.f89586a == 2 ? iH : iH2;
                if (!h0.this.f89593h.get(i14)) {
                    i0 i0VarB = (h0.this.f89586a == 2 && iH == 21) ? h0.this.f89602q : h0.this.f89591f.b(iH, bVarA);
                    if (h0.this.f89586a != 2 || iH2 < this.f89609c.get(i14, 8192)) {
                        this.f89609c.put(i14, iH2);
                        this.f89608b.put(i14, i0VarB);
                    }
                }
                i11 = 3;
                i13 = 4;
                i12 = 13;
            }
            int size = this.f89609c.size();
            for (int i15 = 0; i15 < size; i15++) {
                int iKeyAt = this.f89609c.keyAt(i15);
                int iValueAt = this.f89609c.valueAt(i15);
                h0.this.f89593h.put(iKeyAt, true);
                h0.this.f89594i.put(iValueAt, true);
                i0 i0VarValueAt = this.f89608b.valueAt(i15);
                if (i0VarValueAt != null) {
                    if (i0VarValueAt != h0.this.f89602q) {
                        i0VarValueAt.b(o0Var, h0.this.f89597l, new i0.d(iJ, iKeyAt, 8192));
                    }
                    h0.this.f89592g.put(iValueAt, i0VarValueAt);
                }
            }
            if (h0.this.f89586a == 2) {
                if (h0.this.f89599n) {
                    return;
                }
                h0.this.f89597l.l();
                h0.this.f89598m = 0;
                h0.this.f89599n = true;
                return;
            }
            h0.this.f89592g.remove(this.f89610d);
            h0 h0Var2 = h0.this;
            h0Var2.f89598m = h0Var2.f89586a == 1 ? 0 : h0.this.f89598m - 1;
            if (h0.this.f89598m == 0) {
                h0.this.f89597l.l();
                h0.this.f89599n = true;
            }
        }

        @Override // t2.b0
        public void b(o0 timestampAdjuster, k2.j extractorOutput, i0.d idGenerator) {
        }
    }
}
