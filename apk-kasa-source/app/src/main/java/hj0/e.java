package hj0;

import java.math.BigInteger;
import java.util.Random;

/* JADX INFO: loaded from: classes8.dex */
public abstract class e implements hj0.c {

    public static abstract class a extends e {
        public int u() {
            int iF = f();
            e eVarA = this;
            e eVarO = eVarA;
            for (int i11 = 1; i11 < iF; i11++) {
                eVarO = eVarO.o();
                eVarA = eVarA.a(eVarO);
            }
            if (eVarA.i()) {
                return 0;
            }
            if (eVarA.h()) {
                return 1;
            }
            throw new IllegalStateException("Internal error in trace calculation");
        }
    }

    public static abstract class b extends e {
    }

    public static class c extends a {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f77387g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f77388h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int[] f77389i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        n f77390j;

        public c(int i11, int i12, int i13, int i14, BigInteger bigInteger) {
            if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > i11) {
                throw new IllegalArgumentException("x value invalid in F2m field element");
            }
            if (i13 == 0 && i14 == 0) {
                this.f77387g = 2;
                this.f77389i = new int[]{i12};
            } else {
                if (i13 >= i14) {
                    throw new IllegalArgumentException("k2 must be smaller than k3");
                }
                if (i13 <= 0) {
                    throw new IllegalArgumentException("k2 must be larger than 0");
                }
                this.f77387g = 3;
                this.f77389i = new int[]{i12, i13, i14};
            }
            this.f77388h = i11;
            this.f77390j = new n(bigInteger);
        }

        public static void v(e eVar, e eVar2) {
            if (!(eVar instanceof c) || !(eVar2 instanceof c)) {
                throw new IllegalArgumentException("Field elements are not both instances of ECFieldElement.F2m");
            }
            c cVar = (c) eVar;
            c cVar2 = (c) eVar2;
            if (cVar.f77387g != cVar2.f77387g) {
                throw new IllegalArgumentException("One of the F2m field elements has incorrect representation");
            }
            if (cVar.f77388h != cVar2.f77388h || !org.bouncycastle.util.a.e(cVar.f77389i, cVar2.f77389i)) {
                throw new IllegalArgumentException("Field elements are not elements of the same field F2m");
            }
        }

        @Override // hj0.e
        public e a(e eVar) {
            n nVar = (n) this.f77390j.clone();
            nVar.j(((c) eVar).f77390j, 0);
            return new c(this.f77388h, this.f77389i, nVar);
        }

        @Override // hj0.e
        public e b() {
            return new c(this.f77388h, this.f77389i, this.f77390j.g());
        }

        @Override // hj0.e
        public int c() {
            return this.f77390j.r();
        }

        @Override // hj0.e
        public e d(e eVar) {
            return j(eVar.g());
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f77388h == cVar.f77388h && this.f77387g == cVar.f77387g && org.bouncycastle.util.a.e(this.f77389i, cVar.f77389i) && this.f77390j.equals(cVar.f77390j);
        }

        @Override // hj0.e
        public int f() {
            return this.f77388h;
        }

        @Override // hj0.e
        public e g() {
            int i11 = this.f77388h;
            int[] iArr = this.f77389i;
            return new c(i11, iArr, this.f77390j.C(i11, iArr));
        }

        @Override // hj0.e
        public boolean h() {
            return this.f77390j.A();
        }

        public int hashCode() {
            return (this.f77390j.hashCode() ^ this.f77388h) ^ org.bouncycastle.util.a.y(this.f77389i);
        }

        @Override // hj0.e
        public boolean i() {
            return this.f77390j.B();
        }

        @Override // hj0.e
        public e j(e eVar) {
            int i11 = this.f77388h;
            int[] iArr = this.f77389i;
            return new c(i11, iArr, this.f77390j.D(((c) eVar).f77390j, i11, iArr));
        }

        @Override // hj0.e
        public e k(e eVar, e eVar2, e eVar3) {
            return l(eVar, eVar2, eVar3);
        }

        @Override // hj0.e
        public e l(e eVar, e eVar2, e eVar3) {
            n nVar = this.f77390j;
            n nVar2 = ((c) eVar).f77390j;
            n nVar3 = ((c) eVar2).f77390j;
            n nVar4 = ((c) eVar3).f77390j;
            n nVarG = nVar.G(nVar2, this.f77388h, this.f77389i);
            n nVarG2 = nVar3.G(nVar4, this.f77388h, this.f77389i);
            if (nVarG == nVar || nVarG == nVar2) {
                nVarG = (n) nVarG.clone();
            }
            nVarG.j(nVarG2, 0);
            nVarG.J(this.f77388h, this.f77389i);
            return new c(this.f77388h, this.f77389i, nVarG);
        }

        @Override // hj0.e
        public e n() {
            return (this.f77390j.B() || this.f77390j.A()) ? this : q(this.f77388h - 1);
        }

        @Override // hj0.e
        public e o() {
            int i11 = this.f77388h;
            int[] iArr = this.f77389i;
            return new c(i11, iArr, this.f77390j.E(i11, iArr));
        }

        @Override // hj0.e
        public e p(e eVar, e eVar2) {
            n nVar = this.f77390j;
            n nVar2 = ((c) eVar).f77390j;
            n nVar3 = ((c) eVar2).f77390j;
            n nVarU = nVar.U(this.f77388h, this.f77389i);
            n nVarG = nVar2.G(nVar3, this.f77388h, this.f77389i);
            if (nVarU == nVar) {
                nVarU = (n) nVarU.clone();
            }
            nVarU.j(nVarG, 0);
            nVarU.J(this.f77388h, this.f77389i);
            return new c(this.f77388h, this.f77389i, nVarU);
        }

        @Override // hj0.e
        public e q(int i11) {
            if (i11 < 1) {
                return this;
            }
            int i12 = this.f77388h;
            int[] iArr = this.f77389i;
            return new c(i12, iArr, this.f77390j.F(i11, i12, iArr));
        }

        @Override // hj0.e
        public e r(e eVar) {
            return a(eVar);
        }

        @Override // hj0.e
        public boolean s() {
            return this.f77390j.Y();
        }

        @Override // hj0.e
        public BigInteger t() {
            return this.f77390j.Z();
        }

        c(int i11, int[] iArr, n nVar) {
            this.f77388h = i11;
            this.f77387g = iArr.length == 1 ? 2 : 3;
            this.f77389i = iArr;
            this.f77390j = nVar;
        }

        @Override // hj0.e
        public e m() {
            return this;
        }
    }

    public static class d extends b {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        BigInteger f77391g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        BigInteger f77392h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        BigInteger f77393i;

        d(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
            if (bigInteger3 == null || bigInteger3.signum() < 0 || bigInteger3.compareTo(bigInteger) >= 0) {
                throw new IllegalArgumentException("x value invalid in Fp field element");
            }
            this.f77391g = bigInteger;
            this.f77392h = bigInteger2;
            this.f77393i = bigInteger3;
        }

        static BigInteger u(BigInteger bigInteger) {
            int iBitLength = bigInteger.bitLength();
            if (iBitLength < 96 || bigInteger.shiftRight(iBitLength - 64).longValue() != -1) {
                return null;
            }
            return hj0.c.f77352b.shiftLeft(iBitLength).subtract(bigInteger);
        }

        private e v(e eVar) {
            if (eVar.o().equals(this)) {
                return eVar;
            }
            return null;
        }

        private BigInteger[] w(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
            int iBitLength = bigInteger3.bitLength();
            int lowestSetBit = bigInteger3.getLowestSetBit();
            BigInteger bigIntegerB = hj0.c.f77352b;
            BigInteger bigIntegerC = bigInteger;
            BigInteger bigIntegerB2 = bigIntegerB;
            BigInteger bigIntegerC2 = hj0.c.f77353c;
            BigInteger bigIntegerB3 = bigIntegerB2;
            for (int i11 = iBitLength - 1; i11 >= lowestSetBit + 1; i11--) {
                bigIntegerB = B(bigIntegerB, bigIntegerB3);
                if (bigInteger3.testBit(i11)) {
                    bigIntegerB3 = B(bigIntegerB, bigInteger2);
                    bigIntegerB2 = B(bigIntegerB2, bigIntegerC);
                    bigIntegerC2 = C(bigIntegerC.multiply(bigIntegerC2).subtract(bigInteger.multiply(bigIntegerB)));
                    bigIntegerC = C(bigIntegerC.multiply(bigIntegerC).subtract(bigIntegerB3.shiftLeft(1)));
                } else {
                    BigInteger bigIntegerC3 = C(bigIntegerB2.multiply(bigIntegerC2).subtract(bigIntegerB));
                    BigInteger bigIntegerC4 = C(bigIntegerC.multiply(bigIntegerC2).subtract(bigInteger.multiply(bigIntegerB)));
                    bigIntegerC2 = C(bigIntegerC2.multiply(bigIntegerC2).subtract(bigIntegerB.shiftLeft(1)));
                    bigIntegerC = bigIntegerC4;
                    bigIntegerB2 = bigIntegerC3;
                    bigIntegerB3 = bigIntegerB;
                }
            }
            BigInteger bigIntegerB4 = B(bigIntegerB, bigIntegerB3);
            BigInteger bigIntegerB5 = B(bigIntegerB4, bigInteger2);
            BigInteger bigIntegerC5 = C(bigIntegerB2.multiply(bigIntegerC2).subtract(bigIntegerB4));
            BigInteger bigIntegerC6 = C(bigIntegerC.multiply(bigIntegerC2).subtract(bigInteger.multiply(bigIntegerB4)));
            BigInteger bigIntegerB6 = B(bigIntegerB4, bigIntegerB5);
            for (int i12 = 1; i12 <= lowestSetBit; i12++) {
                bigIntegerC5 = B(bigIntegerC5, bigIntegerC6);
                bigIntegerC6 = C(bigIntegerC6.multiply(bigIntegerC6).subtract(bigIntegerB6.shiftLeft(1)));
                bigIntegerB6 = B(bigIntegerB6, bigIntegerB6);
            }
            return new BigInteger[]{bigIntegerC5, bigIntegerC6};
        }

        protected BigInteger A(BigInteger bigInteger) {
            int iF = f();
            int i11 = (iF + 31) >> 5;
            int[] iArrQ = pj0.m.q(iF, this.f77391g);
            int[] iArrQ2 = pj0.m.q(iF, bigInteger);
            int[] iArrL = pj0.m.l(i11);
            pj0.b.d(iArrQ, iArrQ2, iArrL);
            return pj0.m.R(i11, iArrL);
        }

        protected BigInteger B(BigInteger bigInteger, BigInteger bigInteger2) {
            return C(bigInteger.multiply(bigInteger2));
        }

        protected BigInteger C(BigInteger bigInteger) {
            if (this.f77392h == null) {
                return bigInteger.mod(this.f77391g);
            }
            boolean z11 = bigInteger.signum() < 0;
            if (z11) {
                bigInteger = bigInteger.abs();
            }
            int iBitLength = this.f77391g.bitLength();
            boolean zEquals = this.f77392h.equals(hj0.c.f77352b);
            while (bigInteger.bitLength() > iBitLength + 1) {
                BigInteger bigIntegerShiftRight = bigInteger.shiftRight(iBitLength);
                BigInteger bigIntegerSubtract = bigInteger.subtract(bigIntegerShiftRight.shiftLeft(iBitLength));
                if (!zEquals) {
                    bigIntegerShiftRight = bigIntegerShiftRight.multiply(this.f77392h);
                }
                bigInteger = bigIntegerShiftRight.add(bigIntegerSubtract);
            }
            while (bigInteger.compareTo(this.f77391g) >= 0) {
                bigInteger = bigInteger.subtract(this.f77391g);
            }
            return (!z11 || bigInteger.signum() == 0) ? bigInteger : this.f77391g.subtract(bigInteger);
        }

        protected BigInteger D(BigInteger bigInteger, BigInteger bigInteger2) {
            BigInteger bigIntegerSubtract = bigInteger.subtract(bigInteger2);
            return bigIntegerSubtract.signum() < 0 ? bigIntegerSubtract.add(this.f77391g) : bigIntegerSubtract;
        }

        @Override // hj0.e
        public e a(e eVar) {
            return new d(this.f77391g, this.f77392h, x(this.f77393i, eVar.t()));
        }

        @Override // hj0.e
        public e b() {
            BigInteger bigIntegerAdd = this.f77393i.add(hj0.c.f77352b);
            if (bigIntegerAdd.compareTo(this.f77391g) == 0) {
                bigIntegerAdd = hj0.c.f77351a;
            }
            return new d(this.f77391g, this.f77392h, bigIntegerAdd);
        }

        @Override // hj0.e
        public e d(e eVar) {
            return new d(this.f77391g, this.f77392h, B(this.f77393i, A(eVar.t())));
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.f77391g.equals(dVar.f77391g) && this.f77393i.equals(dVar.f77393i);
        }

        @Override // hj0.e
        public int f() {
            return this.f77391g.bitLength();
        }

        @Override // hj0.e
        public e g() {
            return new d(this.f77391g, this.f77392h, A(this.f77393i));
        }

        public int hashCode() {
            return this.f77391g.hashCode() ^ this.f77393i.hashCode();
        }

        @Override // hj0.e
        public e j(e eVar) {
            return new d(this.f77391g, this.f77392h, B(this.f77393i, eVar.t()));
        }

        @Override // hj0.e
        public e k(e eVar, e eVar2, e eVar3) {
            BigInteger bigInteger = this.f77393i;
            BigInteger bigIntegerT = eVar.t();
            BigInteger bigIntegerT2 = eVar2.t();
            BigInteger bigIntegerT3 = eVar3.t();
            return new d(this.f77391g, this.f77392h, C(bigInteger.multiply(bigIntegerT).subtract(bigIntegerT2.multiply(bigIntegerT3))));
        }

        @Override // hj0.e
        public e l(e eVar, e eVar2, e eVar3) {
            BigInteger bigInteger = this.f77393i;
            BigInteger bigIntegerT = eVar.t();
            BigInteger bigIntegerT2 = eVar2.t();
            BigInteger bigIntegerT3 = eVar3.t();
            return new d(this.f77391g, this.f77392h, C(bigInteger.multiply(bigIntegerT).add(bigIntegerT2.multiply(bigIntegerT3))));
        }

        @Override // hj0.e
        public e m() {
            if (this.f77393i.signum() == 0) {
                return this;
            }
            BigInteger bigInteger = this.f77391g;
            return new d(bigInteger, this.f77392h, bigInteger.subtract(this.f77393i));
        }

        @Override // hj0.e
        public e n() {
            if (i() || h()) {
                return this;
            }
            if (!this.f77391g.testBit(0)) {
                throw new RuntimeException("not done yet");
            }
            if (this.f77391g.testBit(1)) {
                BigInteger bigIntegerAdd = this.f77391g.shiftRight(2).add(hj0.c.f77352b);
                BigInteger bigInteger = this.f77391g;
                return v(new d(bigInteger, this.f77392h, this.f77393i.modPow(bigIntegerAdd, bigInteger)));
            }
            if (this.f77391g.testBit(2)) {
                BigInteger bigIntegerModPow = this.f77393i.modPow(this.f77391g.shiftRight(3), this.f77391g);
                BigInteger bigIntegerB = B(bigIntegerModPow, this.f77393i);
                if (B(bigIntegerB, bigIntegerModPow).equals(hj0.c.f77352b)) {
                    return v(new d(this.f77391g, this.f77392h, bigIntegerB));
                }
                return v(new d(this.f77391g, this.f77392h, B(bigIntegerB, hj0.c.f77353c.modPow(this.f77391g.shiftRight(2), this.f77391g))));
            }
            BigInteger bigIntegerShiftRight = this.f77391g.shiftRight(1);
            BigInteger bigIntegerModPow2 = this.f77393i.modPow(bigIntegerShiftRight, this.f77391g);
            BigInteger bigInteger2 = hj0.c.f77352b;
            if (!bigIntegerModPow2.equals(bigInteger2)) {
                return null;
            }
            BigInteger bigInteger3 = this.f77393i;
            BigInteger bigIntegerY = y(y(bigInteger3));
            BigInteger bigIntegerAdd2 = bigIntegerShiftRight.add(bigInteger2);
            BigInteger bigIntegerSubtract = this.f77391g.subtract(bigInteger2);
            Random random = new Random();
            while (true) {
                BigInteger bigInteger4 = new BigInteger(this.f77391g.bitLength(), random);
                if (bigInteger4.compareTo(this.f77391g) < 0 && C(bigInteger4.multiply(bigInteger4).subtract(bigIntegerY)).modPow(bigIntegerShiftRight, this.f77391g).equals(bigIntegerSubtract)) {
                    BigInteger[] bigIntegerArrW = w(bigInteger4, bigInteger3, bigIntegerAdd2);
                    BigInteger bigInteger5 = bigIntegerArrW[0];
                    BigInteger bigInteger6 = bigIntegerArrW[1];
                    if (B(bigInteger6, bigInteger6).equals(bigIntegerY)) {
                        return new d(this.f77391g, this.f77392h, z(bigInteger6));
                    }
                    if (!bigInteger5.equals(hj0.c.f77352b) && !bigInteger5.equals(bigIntegerSubtract)) {
                        return null;
                    }
                }
            }
        }

        @Override // hj0.e
        public e o() {
            BigInteger bigInteger = this.f77391g;
            BigInteger bigInteger2 = this.f77392h;
            BigInteger bigInteger3 = this.f77393i;
            return new d(bigInteger, bigInteger2, B(bigInteger3, bigInteger3));
        }

        @Override // hj0.e
        public e p(e eVar, e eVar2) {
            BigInteger bigInteger = this.f77393i;
            BigInteger bigIntegerT = eVar.t();
            BigInteger bigIntegerT2 = eVar2.t();
            return new d(this.f77391g, this.f77392h, C(bigInteger.multiply(bigInteger).add(bigIntegerT.multiply(bigIntegerT2))));
        }

        @Override // hj0.e
        public e r(e eVar) {
            return new d(this.f77391g, this.f77392h, D(this.f77393i, eVar.t()));
        }

        @Override // hj0.e
        public BigInteger t() {
            return this.f77393i;
        }

        protected BigInteger x(BigInteger bigInteger, BigInteger bigInteger2) {
            BigInteger bigIntegerAdd = bigInteger.add(bigInteger2);
            return bigIntegerAdd.compareTo(this.f77391g) >= 0 ? bigIntegerAdd.subtract(this.f77391g) : bigIntegerAdd;
        }

        protected BigInteger y(BigInteger bigInteger) {
            BigInteger bigIntegerShiftLeft = bigInteger.shiftLeft(1);
            return bigIntegerShiftLeft.compareTo(this.f77391g) >= 0 ? bigIntegerShiftLeft.subtract(this.f77391g) : bigIntegerShiftLeft;
        }

        protected BigInteger z(BigInteger bigInteger) {
            if (bigInteger.testBit(0)) {
                bigInteger = this.f77391g.subtract(bigInteger);
            }
            return bigInteger.shiftRight(1);
        }
    }

    public abstract e a(e eVar);

    public abstract e b();

    public int c() {
        return t().bitLength();
    }

    public abstract e d(e eVar);

    public byte[] e() {
        return org.bouncycastle.util.b.a((f() + 7) / 8, t());
    }

    public abstract int f();

    public abstract e g();

    public boolean h() {
        return c() == 1;
    }

    public boolean i() {
        return t().signum() == 0;
    }

    public abstract e j(e eVar);

    public e k(e eVar, e eVar2, e eVar3) {
        return j(eVar).r(eVar2.j(eVar3));
    }

    public e l(e eVar, e eVar2, e eVar3) {
        return j(eVar).a(eVar2.j(eVar3));
    }

    public abstract e m();

    public abstract e n();

    public abstract e o();

    public e p(e eVar, e eVar2) {
        return o().a(eVar.j(eVar2));
    }

    public e q(int i11) {
        e eVarO = this;
        for (int i12 = 0; i12 < i11; i12++) {
            eVarO = eVarO.o();
        }
        return eVarO;
    }

    public abstract e r(e eVar);

    public boolean s() {
        return t().testBit(0);
    }

    public abstract BigInteger t();

    public String toString() {
        return t().toString(16);
    }
}
