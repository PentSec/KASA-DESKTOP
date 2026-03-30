package ji0;

/* JADX INFO: loaded from: classes8.dex */
public class e {
    private static j a(vi0.n nVar) {
        if (nVar == null) {
            return null;
        }
        return new j(nVar.a(), nVar.b(), nVar.e(), nVar.c(), nVar.f());
    }

    public static j b(String str) {
        j jVarB = g.b(str);
        if (jVarB == null) {
            jVarB = ci0.c.h(str);
        }
        if (jVarB == null) {
            jVarB = wh0.a.b(str);
        }
        if (jVarB == null) {
            jVarB = di0.a.d(str);
        }
        if (jVarB == null) {
            jVarB = kh0.a.f(str);
        }
        if (jVarB == null) {
            jVarB = a(ph0.b.a(str));
        }
        return jVarB == null ? rh0.a.f(str) : jVarB;
    }

    public static j c(org.bouncycastle.asn1.m mVar) {
        j jVarC = g.c(mVar);
        if (jVarC == null) {
            jVarC = ci0.c.i(mVar);
        }
        if (jVarC == null) {
            jVarC = di0.a.e(mVar);
        }
        if (jVarC == null) {
            jVarC = kh0.a.g(mVar);
        }
        if (jVarC == null) {
            jVarC = a(ph0.b.b(mVar));
        }
        return jVarC == null ? rh0.a.g(mVar) : jVarC;
    }

    public static String d(org.bouncycastle.asn1.m mVar) {
        String strD = g.d(mVar);
        if (strD == null) {
            strD = ci0.c.j(mVar);
        }
        if (strD == null) {
            strD = wh0.a.d(mVar);
        }
        if (strD == null) {
            strD = di0.a.f(mVar);
        }
        if (strD == null) {
            strD = kh0.a.h(mVar);
        }
        if (strD == null) {
            strD = ph0.b.c(mVar);
        }
        if (strD == null) {
            strD = rh0.a.h(mVar);
        }
        return strD == null ? ni0.a.i(mVar) : strD;
    }

    public static org.bouncycastle.asn1.m e(String str) {
        org.bouncycastle.asn1.m mVarE = g.e(str);
        if (mVarE == null) {
            mVarE = ci0.c.k(str);
        }
        if (mVarE == null) {
            mVarE = wh0.a.e(str);
        }
        if (mVarE == null) {
            mVarE = di0.a.g(str);
        }
        if (mVarE == null) {
            mVarE = kh0.a.i(str);
        }
        if (mVarE == null) {
            mVarE = ph0.b.d(str);
        }
        return mVarE == null ? rh0.a.i(str) : mVarE;
    }
}
