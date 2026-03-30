package zi0;

import hj0.d;
import hj0.h;
import java.math.BigInteger;
import java.security.spec.ECField;
import java.security.spec.ECFieldF2m;
import java.security.spec.ECFieldFp;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import ji0.j;
import org.bouncycastle.asn1.m;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import vi0.n;

/* JADX INFO: loaded from: classes8.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map f93877a = new HashMap();

    static {
        Enumeration enumerationJ = ni0.a.j();
        while (enumerationJ.hasMoreElements()) {
            String str = (String) enumerationJ.nextElement();
            j jVarB = ji0.e.b(str);
            if (jVarB != null) {
                f93877a.put(jVarB.g(), ni0.a.g(str).g());
            }
        }
        hj0.d dVarG = ni0.a.g("Curve25519").g();
        f93877a.put(new d.f(dVarG.s().b(), dVarG.o().t(), dVarG.p().t(), dVarG.w(), dVarG.q()), dVarG);
    }

    public static hj0.d a(EllipticCurve ellipticCurve) {
        ECField field = ellipticCurve.getField();
        BigInteger a11 = ellipticCurve.getA();
        BigInteger b11 = ellipticCurve.getB();
        if (field instanceof ECFieldFp) {
            d.f fVar = new d.f(((ECFieldFp) field).getP(), a11, b11);
            return f93877a.containsKey(fVar) ? (hj0.d) f93877a.get(fVar) : fVar;
        }
        ECFieldF2m eCFieldF2m = (ECFieldF2m) field;
        int m11 = eCFieldF2m.getM();
        int[] iArrB = c.b(eCFieldF2m.getMidTermsOfReductionPolynomial());
        return new d.e(m11, iArrB[0], iArrB[1], iArrB[2], a11, b11);
    }

    public static EllipticCurve b(hj0.d dVar, byte[] bArr) {
        return new EllipticCurve(c(dVar.s()), dVar.o().t(), dVar.p().t(), null);
    }

    public static ECField c(oj0.a aVar) {
        if (hj0.b.j(aVar)) {
            return new ECFieldFp(aVar.b());
        }
        oj0.e eVarC = ((oj0.f) aVar).c();
        int[] iArrA = eVarC.a();
        return new ECFieldF2m(eVarC.b(), org.bouncycastle.util.a.F(org.bouncycastle.util.a.t(iArrA, 1, iArrA.length - 1)));
    }

    public static h d(hj0.d dVar, ECPoint eCPoint, boolean z11) {
        return dVar.g(eCPoint.getAffineX(), eCPoint.getAffineY());
    }

    public static h e(ECParameterSpec eCParameterSpec, ECPoint eCPoint, boolean z11) {
        return d(a(eCParameterSpec.getCurve()), eCPoint, z11);
    }

    public static ECPoint f(h hVar) {
        h hVarA = hVar.A();
        return new ECPoint(hVarA.f().t(), hVarA.g().t());
    }

    public static gj0.d g(ECParameterSpec eCParameterSpec, boolean z11) {
        hj0.d dVarA = a(eCParameterSpec.getCurve());
        return eCParameterSpec instanceof gj0.c ? new gj0.b(((gj0.c) eCParameterSpec).a(), dVarA, d(dVarA, eCParameterSpec.getGenerator(), z11), eCParameterSpec.getOrder(), BigInteger.valueOf(eCParameterSpec.getCofactor()), eCParameterSpec.getCurve().getSeed()) : new gj0.d(dVarA, d(dVarA, eCParameterSpec.getGenerator(), z11), eCParameterSpec.getOrder(), BigInteger.valueOf(eCParameterSpec.getCofactor()), eCParameterSpec.getCurve().getSeed());
    }

    public static ECParameterSpec h(EllipticCurve ellipticCurve, gj0.d dVar) {
        return dVar instanceof gj0.b ? new gj0.c(((gj0.b) dVar).f(), ellipticCurve, f(dVar.b()), dVar.d(), dVar.c()) : new ECParameterSpec(ellipticCurve, f(dVar.b()), dVar.d(), dVar.c().intValue());
    }

    public static ECParameterSpec i(ji0.h hVar, hj0.d dVar) {
        if (!hVar.j()) {
            if (hVar.i()) {
                return null;
            }
            j jVarJ = j.j(hVar.h());
            EllipticCurve ellipticCurveB = b(dVar, jVarJ.l());
            return jVarJ.i() != null ? new ECParameterSpec(ellipticCurveB, f(jVarJ.h()), jVarJ.k(), jVarJ.i().intValue()) : new ECParameterSpec(ellipticCurveB, f(jVarJ.h()), jVarJ.k(), 1);
        }
        m mVar = (m) hVar.h();
        j jVarG = c.g(mVar);
        if (jVarG == null) {
            Map mapC = BouncyCastleProvider.CONFIGURATION.c();
            if (!mapC.isEmpty()) {
                jVarG = (j) mapC.get(mVar);
            }
        }
        return new gj0.c(c.d(mVar), b(dVar, jVarG.l()), f(jVarG.h()), jVarG.k(), jVarG.i());
    }

    public static ECParameterSpec j(j jVar) {
        return new ECParameterSpec(b(jVar.g(), null), f(jVar.h()), jVar.k(), jVar.i().intValue());
    }

    public static hj0.d k(aj0.b bVar, ji0.h hVar) {
        Set setB = bVar.b();
        if (!hVar.j()) {
            if (hVar.i()) {
                return bVar.a().a();
            }
            if (setB.isEmpty()) {
                return j.j(hVar.h()).g();
            }
            throw new IllegalStateException("encoded parameters not acceptable");
        }
        m mVarS = m.s(hVar.h());
        if (!setB.isEmpty() && !setB.contains(mVarS)) {
            throw new IllegalStateException("named curve not acceptable");
        }
        j jVarG = c.g(mVarS);
        if (jVarG == null) {
            jVarG = (j) bVar.c().get(mVarS);
        }
        return jVarG.g();
    }

    public static n l(aj0.b bVar, ECParameterSpec eCParameterSpec) {
        if (eCParameterSpec != null) {
            return c.e(bVar, g(eCParameterSpec, false));
        }
        gj0.d dVarA = bVar.a();
        return new n(dVarA.a(), dVarA.b(), dVarA.d(), dVarA.c(), dVarA.e());
    }
}
