package hj0;

import hj0.e;
import hj0.h;
import java.math.BigInteger;
import java.util.Hashtable;
import java.util.Random;

/* JADX INFO: loaded from: classes8.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected oj0.a f77357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected hj0.e f77358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected hj0.e f77359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected BigInteger f77360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected BigInteger f77361e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected int f77362f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected lj0.a f77363g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected g f77364h = null;

    class a implements hj0.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f77365a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f77366b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ byte[] f77367c;

        a(int i11, int i12, byte[] bArr) {
            this.f77365a = i11;
            this.f77366b = i12;
            this.f77367c = bArr;
        }

        @Override // hj0.f
        public int a() {
            return this.f77365a;
        }

        @Override // hj0.f
        public h b(int i11) {
            int i12;
            int i13 = this.f77366b;
            byte[] bArr = new byte[i13];
            byte[] bArr2 = new byte[i13];
            int i14 = 0;
            for (int i15 = 0; i15 < this.f77365a; i15++) {
                int i16 = ((i15 ^ i11) - 1) >> 31;
                int i17 = 0;
                while (true) {
                    i12 = this.f77366b;
                    if (i17 < i12) {
                        byte b11 = bArr[i17];
                        byte[] bArr3 = this.f77367c;
                        bArr[i17] = (byte) (b11 ^ (bArr3[i14 + i17] & i16));
                        bArr2[i17] = (byte) ((bArr3[(i12 + i14) + i17] & i16) ^ bArr2[i17]);
                        i17++;
                    }
                }
                i14 += i12 * 2;
            }
            d dVar = d.this;
            return dVar.i(dVar.n(new BigInteger(1, bArr)), d.this.n(new BigInteger(1, bArr2)), false);
        }
    }

    public static abstract class b extends d {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private BigInteger[] f77369i;

        protected b(int i11, int i12, int i13, int i14) {
            super(E(i11, i12, i13, i14));
            this.f77369i = null;
        }

        private static oj0.a E(int i11, int i12, int i13, int i14) {
            if (i12 == 0) {
                throw new IllegalArgumentException("k1 must be > 0");
            }
            if (i13 == 0) {
                if (i14 == 0) {
                    return oj0.b.a(new int[]{0, i12, i11});
                }
                throw new IllegalArgumentException("k3 must be 0 if k2 == 0");
            }
            if (i13 <= i12) {
                throw new IllegalArgumentException("k2 must be > k1");
            }
            if (i14 > i13) {
                return oj0.b.a(new int[]{0, i12, i13, i14, i11});
            }
            throw new IllegalArgumentException("k3 must be > k2");
        }

        synchronized BigInteger[] F() {
            if (this.f77369i == null) {
                this.f77369i = s.f(this);
            }
            return this.f77369i;
        }

        public boolean G() {
            return this.f77360d != null && this.f77361e != null && this.f77359c.h() && (this.f77358b.i() || this.f77358b.h());
        }

        protected hj0.e H(hj0.e eVar) {
            hj0.e eVarA;
            if (eVar.i()) {
                return eVar;
            }
            hj0.e eVarN = n(hj0.c.f77351a);
            int iT = t();
            Random random = new Random();
            do {
                hj0.e eVarN2 = n(new BigInteger(iT, random));
                hj0.e eVarA2 = eVar;
                eVarA = eVarN;
                for (int i11 = 1; i11 < iT; i11++) {
                    hj0.e eVarO = eVarA2.o();
                    eVarA = eVarA.o().a(eVarO.j(eVarN2));
                    eVarA2 = eVarO.a(eVar);
                }
                if (!eVarA2.i()) {
                    return null;
                }
            } while (eVarA.o().a(eVarA).i());
            return eVarA;
        }

        @Override // hj0.d
        public h h(BigInteger bigInteger, BigInteger bigInteger2, boolean z11) {
            hj0.e eVarN = n(bigInteger);
            hj0.e eVarN2 = n(bigInteger2);
            int iR = r();
            if (iR == 5 || iR == 6) {
                if (!eVarN.i()) {
                    eVarN2 = eVarN2.d(eVarN).a(eVarN);
                } else if (!eVarN2.o().equals(p())) {
                    throw new IllegalArgumentException();
                }
            }
            return i(eVarN, eVarN2, z11);
        }

        @Override // hj0.d
        protected h l(int i11, BigInteger bigInteger) {
            hj0.e eVarA;
            hj0.e eVarN = n(bigInteger);
            if (eVarN.i()) {
                eVarA = p().n();
            } else {
                hj0.e eVarH = H(eVarN.o().g().j(p()).a(o()).a(eVarN));
                if (eVarH != null) {
                    if (eVarH.s() != (i11 == 1)) {
                        eVarH = eVarH.b();
                    }
                    int iR = r();
                    eVarA = (iR == 5 || iR == 6) ? eVarH.a(eVarN) : eVarH.j(eVarN);
                } else {
                    eVarA = null;
                }
            }
            if (eVarA != null) {
                return i(eVarN, eVarA, true);
            }
            throw new IllegalArgumentException("Invalid point compression");
        }
    }

    public static abstract class c extends d {
        protected c(BigInteger bigInteger) {
            super(oj0.b.b(bigInteger));
        }

        @Override // hj0.d
        protected h l(int i11, BigInteger bigInteger) {
            hj0.e eVarN = n(bigInteger);
            hj0.e eVarN2 = eVarN.o().a(this.f77358b).j(eVarN).a(this.f77359c).n();
            if (eVarN2 == null) {
                throw new IllegalArgumentException("Invalid point compression");
            }
            if (eVarN2.s() != (i11 == 1)) {
                eVarN2 = eVarN2.m();
            }
            return i(eVarN, eVarN2, true);
        }
    }

    /* JADX INFO: renamed from: hj0.d$d, reason: collision with other inner class name */
    public class C0514d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected int f77370a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected lj0.a f77371b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected g f77372c;

        C0514d(int i11, lj0.a aVar, g gVar) {
            this.f77370a = i11;
            this.f77371b = aVar;
            this.f77372c = gVar;
        }

        public d a() {
            if (!d.this.C(this.f77370a)) {
                throw new IllegalStateException("unsupported coordinate system");
            }
            d dVarC = d.this.c();
            if (dVarC == d.this) {
                throw new IllegalStateException("implementation returned current curve");
            }
            synchronized (dVarC) {
                dVarC.f77362f = this.f77370a;
                dVarC.f77363g = this.f77371b;
                dVarC.f77364h = this.f77372c;
            }
            return dVarC;
        }

        public C0514d b(lj0.a aVar) {
            this.f77371b = aVar;
            return this;
        }
    }

    public static class e extends b {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f77374j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private int f77375k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f77376l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f77377m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private h.d f77378n;

        class a implements hj0.f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f77379a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f77380b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ long[] f77381c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ int[] f77382d;

            a(int i11, int i12, long[] jArr, int[] iArr) {
                this.f77379a = i11;
                this.f77380b = i12;
                this.f77381c = jArr;
                this.f77382d = iArr;
            }

            @Override // hj0.f
            public int a() {
                return this.f77379a;
            }

            @Override // hj0.f
            public h b(int i11) {
                int i12;
                long[] jArrM = pj0.m.m(this.f77380b);
                long[] jArrM2 = pj0.m.m(this.f77380b);
                int i13 = 0;
                for (int i14 = 0; i14 < this.f77379a; i14++) {
                    long j11 = ((i14 ^ i11) - 1) >> 31;
                    int i15 = 0;
                    while (true) {
                        i12 = this.f77380b;
                        if (i15 < i12) {
                            long j12 = jArrM[i15];
                            long[] jArr = this.f77381c;
                            jArrM[i15] = j12 ^ (jArr[i13 + i15] & j11);
                            jArrM2[i15] = jArrM2[i15] ^ (jArr[(i12 + i13) + i15] & j11);
                            i15++;
                        }
                    }
                    i13 += i12 * 2;
                }
                e eVar = e.this;
                return eVar.i(new e.c(eVar.f77374j, this.f77382d, new n(jArrM)), new e.c(e.this.f77374j, this.f77382d, new n(jArrM2)), false);
            }
        }

        protected e(int i11, int i12, int i13, int i14, hj0.e eVar, hj0.e eVar2, BigInteger bigInteger, BigInteger bigInteger2) {
            super(i11, i12, i13, i14);
            this.f77374j = i11;
            this.f77375k = i12;
            this.f77376l = i13;
            this.f77377m = i14;
            this.f77360d = bigInteger;
            this.f77361e = bigInteger2;
            this.f77378n = new h.d(this, null, null, false);
            this.f77358b = eVar;
            this.f77359c = eVar2;
            this.f77362f = 6;
        }

        @Override // hj0.d
        public boolean C(int i11) {
            return i11 == 0 || i11 == 1 || i11 == 6;
        }

        public boolean J() {
            return this.f77376l == 0 && this.f77377m == 0;
        }

        @Override // hj0.d
        protected d c() {
            return new e(this.f77374j, this.f77375k, this.f77376l, this.f77377m, this.f77358b, this.f77359c, this.f77360d, this.f77361e);
        }

        @Override // hj0.d
        public hj0.f e(h[] hVarArr, int i11, int i12) {
            int i13 = (this.f77374j + 63) >>> 6;
            int[] iArr = J() ? new int[]{this.f77375k} : new int[]{this.f77375k, this.f77376l, this.f77377m};
            long[] jArr = new long[i12 * i13 * 2];
            int i14 = 0;
            for (int i15 = 0; i15 < i12; i15++) {
                h hVar = hVarArr[i11 + i15];
                ((e.c) hVar.n()).f77390j.o(jArr, i14);
                int i16 = i14 + i13;
                ((e.c) hVar.o()).f77390j.o(jArr, i16);
                i14 = i16 + i13;
            }
            return new a(i12, i13, jArr, iArr);
        }

        @Override // hj0.d
        protected g f() {
            return G() ? new x() : super.f();
        }

        @Override // hj0.d
        protected h i(hj0.e eVar, hj0.e eVar2, boolean z11) {
            return new h.d(this, eVar, eVar2, z11);
        }

        @Override // hj0.d
        protected h j(hj0.e eVar, hj0.e eVar2, hj0.e[] eVarArr, boolean z11) {
            return new h.d(this, eVar, eVar2, eVarArr, z11);
        }

        @Override // hj0.d
        public hj0.e n(BigInteger bigInteger) {
            return new e.c(this.f77374j, this.f77375k, this.f77376l, this.f77377m, bigInteger);
        }

        @Override // hj0.d
        public int t() {
            return this.f77374j;
        }

        @Override // hj0.d
        public h u() {
            return this.f77378n;
        }

        public e(int i11, int i12, int i13, int i14, BigInteger bigInteger, BigInteger bigInteger2) {
            this(i11, i12, i13, i14, bigInteger, bigInteger2, (BigInteger) null, (BigInteger) null);
        }

        public e(int i11, int i12, int i13, int i14, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
            super(i11, i12, i13, i14);
            this.f77374j = i11;
            this.f77375k = i12;
            this.f77376l = i13;
            this.f77377m = i14;
            this.f77360d = bigInteger3;
            this.f77361e = bigInteger4;
            this.f77378n = new h.d(this, null, null, false);
            this.f77358b = n(bigInteger);
            this.f77359c = n(bigInteger2);
            this.f77362f = 6;
        }

        public e(int i11, int i12, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
            this(i11, i12, 0, 0, bigInteger, bigInteger2, bigInteger3, bigInteger4);
        }
    }

    public static class f extends c {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        BigInteger f77384i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        BigInteger f77385j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        h.e f77386k;

        protected f(BigInteger bigInteger, BigInteger bigInteger2, hj0.e eVar, hj0.e eVar2, BigInteger bigInteger3, BigInteger bigInteger4) {
            super(bigInteger);
            this.f77384i = bigInteger;
            this.f77385j = bigInteger2;
            this.f77386k = new h.e(this, null, null, false);
            this.f77358b = eVar;
            this.f77359c = eVar2;
            this.f77360d = bigInteger3;
            this.f77361e = bigInteger4;
            this.f77362f = 4;
        }

        @Override // hj0.d
        public boolean C(int i11) {
            return i11 == 0 || i11 == 1 || i11 == 2 || i11 == 4;
        }

        @Override // hj0.d
        protected d c() {
            return new f(this.f77384i, this.f77385j, this.f77358b, this.f77359c, this.f77360d, this.f77361e);
        }

        @Override // hj0.d
        protected h i(hj0.e eVar, hj0.e eVar2, boolean z11) {
            return new h.e(this, eVar, eVar2, z11);
        }

        @Override // hj0.d
        protected h j(hj0.e eVar, hj0.e eVar2, hj0.e[] eVarArr, boolean z11) {
            return new h.e(this, eVar, eVar2, eVarArr, z11);
        }

        @Override // hj0.d
        public hj0.e n(BigInteger bigInteger) {
            return new e.d(this.f77384i, this.f77385j, bigInteger);
        }

        @Override // hj0.d
        public int t() {
            return this.f77384i.bitLength();
        }

        @Override // hj0.d
        public h u() {
            return this.f77386k;
        }

        @Override // hj0.d
        public h y(h hVar) {
            int iR;
            return (this == hVar.i() || r() != 2 || hVar.u() || !((iR = hVar.i().r()) == 2 || iR == 3 || iR == 4)) ? super.y(hVar) : new h.e(this, n(hVar.f77396b.t()), n(hVar.f77397c.t()), new hj0.e[]{n(hVar.f77398d[0].t())}, hVar.f77399e);
        }

        public f(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
            this(bigInteger, bigInteger2, bigInteger3, null, null);
        }

        public f(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, BigInteger bigInteger5) {
            super(bigInteger);
            this.f77384i = bigInteger;
            this.f77385j = e.d.u(bigInteger);
            this.f77386k = new h.e(this, null, null, false);
            this.f77358b = n(bigInteger2);
            this.f77359c = n(bigInteger3);
            this.f77360d = bigInteger4;
            this.f77361e = bigInteger5;
            this.f77362f = 4;
        }
    }

    protected d(oj0.a aVar) {
        this.f77357a = aVar;
    }

    public void A(h[] hVarArr, int i11, int i12, hj0.e eVar) {
        b(hVarArr, i11, i12);
        int iR = r();
        if (iR == 0 || iR == 5) {
            if (eVar != null) {
                throw new IllegalArgumentException("'iso' not valid for affine coordinates");
            }
            return;
        }
        hj0.e[] eVarArr = new hj0.e[i12];
        int[] iArr = new int[i12];
        int i13 = 0;
        for (int i14 = 0; i14 < i12; i14++) {
            int i15 = i11 + i14;
            h hVar = hVarArr[i15];
            if (hVar != null && (eVar != null || !hVar.v())) {
                eVarArr[i13] = hVar.s(0);
                iArr[i13] = i15;
                i13++;
            }
        }
        if (i13 == 0) {
            return;
        }
        hj0.b.k(eVarArr, 0, i13, eVar);
        for (int i16 = 0; i16 < i13; i16++) {
            int i17 = iArr[i16];
            hVarArr[i17] = hVarArr[i17].B(eVarArr[i16]);
        }
    }

    public p B(h hVar, String str, o oVar) {
        Hashtable hashtable;
        p pVarA;
        a(hVar);
        synchronized (hVar) {
            hashtable = hVar.f77400f;
            if (hashtable == null) {
                hashtable = new Hashtable(4);
                hVar.f77400f = hashtable;
            }
        }
        synchronized (hashtable) {
            p pVar = (p) hashtable.get(str);
            pVarA = oVar.a(pVar);
            if (pVarA != pVar) {
                hashtable.put(str, pVarA);
            }
        }
        return pVarA;
    }

    public boolean C(int i11) {
        return i11 == 0;
    }

    public h D(BigInteger bigInteger, BigInteger bigInteger2) {
        h hVarG = g(bigInteger, bigInteger2);
        if (hVarG.w()) {
            return hVarG;
        }
        throw new IllegalArgumentException("Invalid point coordinates");
    }

    protected void a(h hVar) {
        if (hVar == null || this != hVar.i()) {
            throw new IllegalArgumentException("'point' must be non-null and on this curve");
        }
    }

    protected void b(h[] hVarArr, int i11, int i12) {
        if (hVarArr == null) {
            throw new IllegalArgumentException("'points' cannot be null");
        }
        if (i11 < 0 || i12 < 0 || i11 > hVarArr.length - i12) {
            throw new IllegalArgumentException("invalid range specified for 'points'");
        }
        for (int i13 = 0; i13 < i12; i13++) {
            h hVar = hVarArr[i11 + i13];
            if (hVar != null && this != hVar.i()) {
                throw new IllegalArgumentException("'points' entries must be null or on this curve");
            }
        }
    }

    protected abstract d c();

    public synchronized C0514d d() {
        return new C0514d(this.f77362f, this.f77363g, this.f77364h);
    }

    public hj0.f e(h[] hVarArr, int i11, int i12) {
        int iT = (t() + 7) >>> 3;
        byte[] bArr = new byte[i12 * iT * 2];
        int i13 = 0;
        for (int i14 = 0; i14 < i12; i14++) {
            h hVar = hVarArr[i11 + i14];
            byte[] byteArray = hVar.n().t().toByteArray();
            byte[] byteArray2 = hVar.o().t().toByteArray();
            int i15 = 1;
            int i16 = byteArray.length > iT ? 1 : 0;
            int length = byteArray.length - i16;
            if (byteArray2.length <= iT) {
                i15 = 0;
            }
            int length2 = byteArray2.length - i15;
            int i17 = i13 + iT;
            System.arraycopy(byteArray, i16, bArr, i17 - length, length);
            i13 = i17 + iT;
            System.arraycopy(byteArray2, i15, bArr, i13 - length2, length2);
        }
        return new a(i12, iT, bArr);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof d) && m((d) obj));
    }

    protected g f() {
        lj0.a aVar = this.f77363g;
        return aVar instanceof lj0.b ? new m(this, (lj0.b) aVar) : new u();
    }

    public h g(BigInteger bigInteger, BigInteger bigInteger2) {
        return h(bigInteger, bigInteger2, false);
    }

    public h h(BigInteger bigInteger, BigInteger bigInteger2, boolean z11) {
        return i(n(bigInteger), n(bigInteger2), z11);
    }

    public int hashCode() {
        return (s().hashCode() ^ org.bouncycastle.util.d.a(o().t().hashCode(), 8)) ^ org.bouncycastle.util.d.a(p().t().hashCode(), 16);
    }

    protected abstract h i(hj0.e eVar, hj0.e eVar2, boolean z11);

    protected abstract h j(hj0.e eVar, hj0.e eVar2, hj0.e[] eVarArr, boolean z11);

    public h k(byte[] bArr) {
        h hVarU;
        int iT = (t() + 7) / 8;
        byte b11 = bArr[0];
        if (b11 != 0) {
            if (b11 == 2 || b11 == 3) {
                if (bArr.length != iT + 1) {
                    throw new IllegalArgumentException("Incorrect length for compressed encoding");
                }
                hVarU = l(b11 & 1, org.bouncycastle.util.b.f(bArr, 1, iT));
                if (!hVarU.t(true, true)) {
                    throw new IllegalArgumentException("Invalid point");
                }
            } else if (b11 != 4) {
                if (b11 != 6 && b11 != 7) {
                    throw new IllegalArgumentException("Invalid point encoding 0x" + Integer.toString(b11, 16));
                }
                if (bArr.length != (iT * 2) + 1) {
                    throw new IllegalArgumentException("Incorrect length for hybrid encoding");
                }
                BigInteger bigIntegerF = org.bouncycastle.util.b.f(bArr, 1, iT);
                BigInteger bigIntegerF2 = org.bouncycastle.util.b.f(bArr, iT + 1, iT);
                if (bigIntegerF2.testBit(0) != (b11 == 7)) {
                    throw new IllegalArgumentException("Inconsistent Y coordinate in hybrid encoding");
                }
                hVarU = D(bigIntegerF, bigIntegerF2);
            } else {
                if (bArr.length != (iT * 2) + 1) {
                    throw new IllegalArgumentException("Incorrect length for uncompressed encoding");
                }
                hVarU = D(org.bouncycastle.util.b.f(bArr, 1, iT), org.bouncycastle.util.b.f(bArr, iT + 1, iT));
            }
        } else {
            if (bArr.length != 1) {
                throw new IllegalArgumentException("Incorrect length for infinity encoding");
            }
            hVarU = u();
        }
        if (b11 == 0 || !hVarU.u()) {
            return hVarU;
        }
        throw new IllegalArgumentException("Invalid infinity encoding");
    }

    protected abstract h l(int i11, BigInteger bigInteger);

    public boolean m(d dVar) {
        return this == dVar || (dVar != null && s().equals(dVar.s()) && o().t().equals(dVar.o().t()) && p().t().equals(dVar.p().t()));
    }

    public abstract hj0.e n(BigInteger bigInteger);

    public hj0.e o() {
        return this.f77358b;
    }

    public hj0.e p() {
        return this.f77359c;
    }

    public BigInteger q() {
        return this.f77361e;
    }

    public int r() {
        return this.f77362f;
    }

    public oj0.a s() {
        return this.f77357a;
    }

    public abstract int t();

    public abstract h u();

    public synchronized g v() {
        if (this.f77364h == null) {
            this.f77364h = f();
        }
        return this.f77364h;
    }

    public BigInteger w() {
        return this.f77360d;
    }

    public p x(h hVar, String str) {
        Hashtable hashtable;
        p pVar;
        a(hVar);
        synchronized (hVar) {
            hashtable = hVar.f77400f;
        }
        if (hashtable == null) {
            return null;
        }
        synchronized (hashtable) {
            pVar = (p) hashtable.get(str);
        }
        return pVar;
    }

    public h y(h hVar) {
        if (this == hVar.i()) {
            return hVar;
        }
        if (hVar.u()) {
            return u();
        }
        h hVarA = hVar.A();
        return h(hVarA.q().t(), hVarA.r().t(), hVarA.f77399e);
    }

    public void z(h[] hVarArr) {
        A(hVarArr, 0, hVarArr.length, null);
    }
}
