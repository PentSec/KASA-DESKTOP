package xi0;

import ai0.g;
import ai0.h;
import ai0.i;
import java.io.IOException;
import java.math.BigInteger;
import java.util.HashSet;
import java.util.Set;
import ji0.p;
import org.bouncycastle.asn1.m;
import org.bouncycastle.asn1.s;
import org.bouncycastle.asn1.t0;
import org.bouncycastle.asn1.v0;
import ph0.e;
import vi0.j;
import vi0.j0;
import vi0.k;
import vi0.k0;
import vi0.l0;
import vi0.n;
import vi0.n0;
import vi0.o;
import vi0.r;
import vi0.u;
import vi0.w;

/* JADX INFO: loaded from: classes8.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Set f92772a;

    static {
        HashSet hashSet = new HashSet(5);
        f92772a = hashSet;
        hashSet.add(ph0.a.f86572x);
        f92772a.add(ph0.a.f86573y);
        f92772a.add(ph0.a.f86574z);
        f92772a.add(ph0.a.A);
        f92772a.add(ph0.a.B);
    }

    public static h a(vi0.b bVar, s sVar) throws IOException {
        int iBitLength;
        ji0.h hVar;
        BigInteger bigIntegerE;
        m mVar;
        if (bVar instanceof j0) {
            k0 k0Var = (k0) bVar;
            return new h(new ii0.a(g.f543j, t0.f84956a), new i(k0Var.c(), k0Var.h(), k0Var.b(), k0Var.g(), k0Var.i(), k0Var.e(), k0Var.f(), k0Var.j()), sVar);
        }
        if (bVar instanceof k) {
            k kVar = (k) bVar;
            j jVarB = kVar.b();
            return new h(new ii0.a(p.I3, new ii0.j(jVarB.b(), jVarB.c(), jVarB.a())), new org.bouncycastle.asn1.j(kVar.c()), sVar);
        }
        if (!(bVar instanceof vi0.s)) {
            if (bVar instanceof n0) {
                n0 n0Var = (n0) bVar;
                return new h(new ii0.a(qh0.a.f87160c), new v0(n0Var.c()), sVar, n0Var.b().c());
            }
            if (bVar instanceof l0) {
                l0 l0Var = (l0) bVar;
                return new h(new ii0.a(qh0.a.f87159b), new v0(l0Var.c()), sVar, l0Var.b().c());
            }
            if (bVar instanceof w) {
                w wVar = (w) bVar;
                return new h(new ii0.a(qh0.a.f87162e), new v0(wVar.c()), sVar, wVar.b().c());
            }
            if (!(bVar instanceof u)) {
                throw new IOException("key parameters not recognized");
            }
            u uVar = (u) bVar;
            return new h(new ii0.a(qh0.a.f87161d), new v0(uVar.c()), sVar, uVar.b().c());
        }
        vi0.s sVar2 = (vi0.s) bVar;
        n nVarB = sVar2.b();
        if (nVarB == null) {
            hVar = new ji0.h((org.bouncycastle.asn1.k) t0.f84956a);
            bigIntegerE = sVar2.c();
        } else {
            if (nVarB instanceof o) {
                o oVar = (o) nVarB;
                e eVar = new e(oVar.k(), oVar.i(), oVar.j());
                if (f92772a.contains(eVar.j())) {
                    mVar = ph0.a.f86561m;
                } else {
                    boolean z11 = sVar2.c().bitLength() > 256;
                    m mVar2 = z11 ? bi0.a.f1295h : bi0.a.f1294g;
                    i = z11 ? 64 : 32;
                    mVar = mVar2;
                }
                byte[] bArr = new byte[i];
                b(bArr, i, 0, sVar2.c());
                return new h(new ii0.a(mVar, eVar), new v0(bArr));
            }
            if (!(nVarB instanceof r)) {
                ji0.h hVar2 = new ji0.h(new ji0.j(nVarB.a(), nVarB.b(), nVarB.e(), nVarB.c(), nVarB.f()));
                iBitLength = nVarB.e().bitLength();
                hVar = hVar2;
                return new h(new ii0.a(p.W2, hVar), new ci0.a(iBitLength, sVar2.c(), new org.bouncycastle.asn1.l0(nVarB.b().y(sVar2.c()).l(false)), hVar), sVar);
            }
            hVar = new ji0.h(((r) nVarB).h());
            bigIntegerE = nVarB.e();
        }
        iBitLength = bigIntegerE.bitLength();
        return new h(new ii0.a(p.W2, hVar), new ci0.a(iBitLength, sVar2.c(), new org.bouncycastle.asn1.l0(nVarB.b().y(sVar2.c()).l(false)), hVar), sVar);
    }

    private static void b(byte[] bArr, int i11, int i12, BigInteger bigInteger) {
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray.length < i11) {
            byte[] bArr2 = new byte[i11];
            System.arraycopy(byteArray, 0, bArr2, i11 - byteArray.length, byteArray.length);
            byteArray = bArr2;
        }
        for (int i13 = 0; i13 != i11; i13++) {
            bArr[i12 + i13] = byteArray[(byteArray.length - 1) - i13];
        }
    }
}
