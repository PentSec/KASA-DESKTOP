package xi0;

import hj0.d;
import ii0.e0;
import ii0.w;
import java.io.IOException;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;
import ji0.p;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.v0;
import vi0.b0;
import vi0.j0;
import vi0.m0;
import vi0.o0;
import vi0.r;
import vi0.t;
import vi0.v;
import vi0.x;
import vi0.z;

/* JADX INFO: loaded from: classes8.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map f92773a;

    private static class b extends m {
        private b() {
            super();
        }

        @Override // xi0.c.m
        vi0.b a(w wVar, Object obj) throws IOException {
            ai0.e eVarH = ai0.e.h(wVar.g().j());
            org.bouncycastle.asn1.j jVar = (org.bouncycastle.asn1.j) wVar.k();
            BigInteger bigIntegerI = eVarH.i();
            return new vi0.g(jVar.q(), new vi0.e(eVarH.j(), eVarH.g(), null, bigIntegerI == null ? 0 : bigIntegerI.intValue()));
        }
    }

    /* JADX INFO: renamed from: xi0.c$c, reason: collision with other inner class name */
    private static class C0799c extends m {
        private C0799c() {
            super();
        }

        @Override // xi0.c.m
        vi0.b a(w wVar, Object obj) throws IOException {
            BigInteger bigIntegerH = ji0.b.g(wVar.k()).h();
            ji0.d dVarH = ji0.d.h(wVar.g().j());
            BigInteger bigIntegerK = dVarH.k();
            BigInteger bigIntegerG = dVarH.g();
            BigInteger bigIntegerL = dVarH.l();
            BigInteger bigIntegerI = dVarH.i() != null ? dVarH.i() : null;
            ji0.f fVarM = dVarH.m();
            return new vi0.g(bigIntegerH, new vi0.e(bigIntegerK, bigIntegerG, bigIntegerL, bigIntegerI, fVarM != null ? new vi0.h(fVarM.i(), fVarM.h().intValue()) : null));
        }
    }

    private static class d extends m {
        private d() {
            super();
        }

        @Override // xi0.c.m
        vi0.b a(w wVar, Object obj) throws IOException {
            vi0.j jVar;
            org.bouncycastle.asn1.j jVar2 = (org.bouncycastle.asn1.j) wVar.k();
            ASN1Encodable aSN1EncodableJ = wVar.g().j();
            if (aSN1EncodableJ != null) {
                ii0.j jVarH = ii0.j.h(aSN1EncodableJ.c());
                jVar = new vi0.j(jVarH.i(), jVarH.j(), jVarH.g());
            } else {
                jVar = null;
            }
            return new vi0.l(jVar2.q(), jVar);
        }
    }

    private static class e extends m {
        private e() {
            super();
        }

        private void b(byte[] bArr) {
            for (int i11 = 0; i11 < bArr.length / 2; i11++) {
                byte b11 = bArr[i11];
                bArr[i11] = bArr[(bArr.length - 1) - i11];
                bArr[(bArr.length - 1) - i11] = b11;
            }
        }

        @Override // xi0.c.m
        vi0.b a(w wVar, Object obj) throws IOException {
            vi0.n nVar;
            try {
                byte[] bArrP = ((org.bouncycastle.asn1.n) ASN1Primitive.j(wVar.j().p())).p();
                org.bouncycastle.asn1.m mVarG = wVar.g().g();
                org.bouncycastle.asn1.m mVar = ei0.f.f75232b;
                if (mVarG.equals(mVar)) {
                    b(bArrP);
                }
                ei0.d dVarJ = ei0.d.j(wVar.g().j());
                if (dVarJ.l()) {
                    nVar = ei0.c.a(dVarJ.k());
                } else {
                    ei0.b bVarI = dVarJ.i();
                    byte[] bArrH = bVarI.h();
                    if (wVar.g().g().equals(mVar)) {
                        b(bArrH);
                    }
                    ei0.a aVarI = bVarI.i();
                    d.e eVar = new d.e(aVarI.k(), aVarI.h(), aVarI.i(), aVarI.j(), bVarI.g(), new BigInteger(1, bArrH));
                    byte[] bArrJ = bVarI.j();
                    if (wVar.g().g().equals(mVar)) {
                        b(bArrJ);
                    }
                    nVar = new vi0.n(eVar, ei0.e.a(eVar, bArrJ), bVarI.l());
                }
                return new t(ei0.e.a(nVar.a(), bArrP), nVar);
            } catch (IOException unused) {
                throw new IllegalArgumentException("error recovering public key");
            }
        }
    }

    private static class f extends m {
        private f() {
            super();
        }

        @Override // xi0.c.m
        vi0.b a(w wVar, Object obj) {
            vi0.n nVar;
            byte b11;
            ji0.h hVarG = ji0.h.g(wVar.g().j());
            if (hVarG.j()) {
                org.bouncycastle.asn1.m mVar = (org.bouncycastle.asn1.m) hVarG.h();
                ji0.j jVarH = ni0.a.h(mVar);
                if (jVarH == null) {
                    jVarH = ji0.e.c(mVar);
                }
                nVar = new r(mVar, jVarH.g(), jVarH.h(), jVarH.k(), jVarH.i(), jVarH.l());
            } else if (hVarG.i()) {
                nVar = (vi0.n) obj;
            } else {
                ji0.j jVarJ = ji0.j.j(hVarG.h());
                nVar = new vi0.n(jVarJ.g(), jVarJ.h(), jVarJ.k(), jVarJ.i(), jVarJ.l());
            }
            byte[] bArrP = wVar.j().p();
            org.bouncycastle.asn1.n v0Var = new v0(bArrP);
            if (bArrP[0] == 4 && bArrP[1] == bArrP.length - 2 && (((b11 = bArrP[2]) == 2 || b11 == 3) && new ji0.o().a(nVar.a()) >= bArrP.length - 3)) {
                try {
                    v0Var = (org.bouncycastle.asn1.n) ASN1Primitive.j(bArrP);
                } catch (IOException unused) {
                    throw new IllegalArgumentException("error recovering public key");
                }
            }
            return new t(new ji0.l(nVar.a(), v0Var).g(), nVar);
        }
    }

    private static class g extends m {
        private g() {
            super();
        }

        @Override // xi0.c.m
        vi0.b a(w wVar, Object obj) {
            return new v(c.d(wVar, obj, 32), 0);
        }
    }

    private static class h extends m {
        private h() {
            super();
        }

        @Override // xi0.c.m
        vi0.b a(w wVar, Object obj) {
            return new x(c.d(wVar, obj, 57), 0);
        }
    }

    private static class i extends m {
        private i() {
            super();
        }

        @Override // xi0.c.m
        vi0.b a(w wVar, Object obj) throws IOException {
            zh0.a aVarH = zh0.a.h(wVar.g().j());
            return new b0(((org.bouncycastle.asn1.j) wVar.k()).q(), new z(aVarH.i(), aVarH.g()));
        }
    }

    private static class j extends m {
        private j() {
            super();
        }

        @Override // xi0.c.m
        vi0.b a(w wVar, Object obj) {
            try {
                byte[] bArrP = ((org.bouncycastle.asn1.n) ASN1Primitive.j(wVar.j().p())).p();
                byte[] bArr = new byte[65];
                bArr[0] = 4;
                for (int i11 = 1; i11 <= 32; i11++) {
                    bArr[i11] = bArrP[32 - i11];
                    bArr[i11 + 32] = bArrP[64 - i11];
                }
                ph0.e eVarI = ph0.e.i(wVar.g().j());
                vi0.o oVar = new vi0.o(new r(eVarI.j(), ph0.b.b(eVarI.j())), eVarI.j(), eVarI.g(), eVarI.h());
                return new t(oVar.a().k(bArr), oVar);
            } catch (IOException unused) {
                throw new IllegalArgumentException("error recovering public key");
            }
        }
    }

    private static class k extends m {
        private k() {
            super();
        }

        @Override // xi0.c.m
        vi0.b a(w wVar, Object obj) {
            org.bouncycastle.asn1.m mVarG = wVar.g().g();
            try {
                byte[] bArrP = ((org.bouncycastle.asn1.n) ASN1Primitive.j(wVar.j().p())).p();
                int i11 = mVarG.equals(bi0.a.f1295h) ? 64 : 32;
                int i12 = i11 * 2;
                byte[] bArr = new byte[i12 + 1];
                bArr[0] = 4;
                for (int i13 = 1; i13 <= i11; i13++) {
                    bArr[i13] = bArrP[i11 - i13];
                    bArr[i13 + i11] = bArrP[i12 - i13];
                }
                ph0.e eVarI = ph0.e.i(wVar.g().j());
                vi0.o oVar = new vi0.o(new r(eVarI.j(), ph0.b.b(eVarI.j())), eVarI.j(), eVarI.g(), eVarI.h());
                return new t(oVar.a().k(bArr), oVar);
            } catch (IOException unused) {
                throw new IllegalArgumentException("error recovering public key");
            }
        }
    }

    private static class l extends m {
        private l() {
            super();
        }

        @Override // xi0.c.m
        vi0.b a(w wVar, Object obj) throws IOException {
            ai0.j jVarG = ai0.j.g(wVar.k());
            return new j0(false, jVarG.h(), jVarG.i());
        }
    }

    private static abstract class m {
        private m() {
        }

        abstract vi0.b a(w wVar, Object obj) throws IOException;
    }

    private static class n extends m {
        private n() {
            super();
        }

        @Override // xi0.c.m
        vi0.b a(w wVar, Object obj) {
            return new m0(c.d(wVar, obj, 32), 0);
        }
    }

    private static class o extends m {
        private o() {
            super();
        }

        @Override // xi0.c.m
        vi0.b a(w wVar, Object obj) {
            return new o0(c.d(wVar, obj, 56), 0);
        }
    }

    static {
        HashMap map = new HashMap();
        f92773a = map;
        map.put(ai0.g.f543j, new l());
        f92773a.put(ai0.g.F, new l());
        f92773a.put(e0.f78461m, new l());
        f92773a.put(p.P3, new C0799c());
        f92773a.put(ai0.g.T, new b());
        f92773a.put(p.I3, new d());
        f92773a.put(zh0.b.f93871j, new d());
        f92773a.put(zh0.b.f93873l, new i());
        f92773a.put(p.W2, new f());
        f92773a.put(ph0.a.f86561m, new j());
        f92773a.put(bi0.a.f1294g, new k());
        f92773a.put(bi0.a.f1295h, new k());
        f92773a.put(ei0.f.f75233c, new e());
        f92773a.put(ei0.f.f75232b, new e());
        f92773a.put(qh0.a.f87159b, new n());
        f92773a.put(qh0.a.f87160c, new o());
        f92773a.put(qh0.a.f87161d, new g());
        f92773a.put(qh0.a.f87162e, new h());
    }

    public static vi0.b b(w wVar) throws IOException {
        return c(wVar, null);
    }

    public static vi0.b c(w wVar, Object obj) throws IOException {
        ii0.a aVarG = wVar.g();
        m mVar = (m) f92773a.get(aVarG.g());
        if (mVar != null) {
            return mVar.a(wVar, obj);
        }
        throw new IOException("algorithm identifier in public key not recognised: " + aVarG.g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte[] d(w wVar, Object obj, int i11) {
        byte[] bArrQ = wVar.j().q();
        if (i11 == bArrQ.length) {
            return bArrQ;
        }
        throw new RuntimeException("public key encoding has incorrect length");
    }
}
