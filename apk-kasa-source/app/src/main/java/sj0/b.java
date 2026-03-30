package sj0;

import ai0.g;
import ai0.k;
import androidx.databinding.library.baseAdapters.BR;
import dj0.c;
import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.Signature;
import java.security.spec.PSSParameterSpec;
import java.util.HashMap;
import java.util.Map;
import ji0.p;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.isara.IsaraObjectIdentifiers;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.m;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.t0;
import org.bouncycastle.util.d;

/* JADX INFO: loaded from: classes8.dex */
class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f89084b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f89085c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map f89086d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map f89087e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Map f89088f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f89089a;

    static {
        HashMap map = new HashMap();
        f89084b = map;
        HashMap map2 = new HashMap();
        f89085c = map2;
        HashMap map3 = new HashMap();
        f89086d = map3;
        HashMap map4 = new HashMap();
        f89087e = map4;
        HashMap map5 = new HashMap();
        f89088f = map5;
        map.put(qh0.a.f87161d, "Ed25519");
        map.put(qh0.a.f87162e, "Ed448");
        map.put(new m("1.2.840.113549.1.1.5"), "SHA1WITHRSA");
        map.put(g.N, "SHA224WITHRSA");
        map.put(g.G, "SHA256WITHRSA");
        map.put(g.J, "SHA384WITHRSA");
        map.put(g.K, "SHA512WITHRSA");
        map.put(ph0.a.f86562n, "GOST3411WITHGOST3410");
        map.put(ph0.a.f86563o, "GOST3411WITHECGOST3410");
        map.put(bi0.a.f1296i, "GOST3411-2012-256WITHECGOST3410-2012-256");
        map.put(bi0.a.f1297j, "GOST3411-2012-512WITHECGOST3410-2012-512");
        map.put(mh0.a.f82892d, "SHA1WITHPLAIN-ECDSA");
        map.put(mh0.a.f82893e, "SHA224WITHPLAIN-ECDSA");
        map.put(mh0.a.f82894f, "SHA256WITHPLAIN-ECDSA");
        map.put(mh0.a.f82895g, "SHA384WITHPLAIN-ECDSA");
        map.put(mh0.a.f82896h, "SHA512WITHPLAIN-ECDSA");
        map.put(mh0.a.f82897i, "RIPEMD160WITHPLAIN-ECDSA");
        map.put(org.bouncycastle.asn1.eac.a.f84898s, "SHA1WITHCVC-ECDSA");
        map.put(org.bouncycastle.asn1.eac.a.f84899t, "SHA224WITHCVC-ECDSA");
        map.put(org.bouncycastle.asn1.eac.a.f84900u, "SHA256WITHCVC-ECDSA");
        map.put(org.bouncycastle.asn1.eac.a.f84901v, "SHA384WITHCVC-ECDSA");
        map.put(org.bouncycastle.asn1.eac.a.f84902w, "SHA512WITHCVC-ECDSA");
        map.put(IsaraObjectIdentifiers.id_alg_xmss, "XMSS");
        map.put(IsaraObjectIdentifiers.id_alg_xmssmt, "XMSSMT");
        map.put(new m("1.2.840.113549.1.1.4"), "MD5WITHRSA");
        map.put(new m("1.2.840.113549.1.1.2"), "MD2WITHRSA");
        map.put(new m("1.2.840.10040.4.3"), "SHA1WITHDSA");
        map.put(p.T2, "SHA1WITHECDSA");
        map.put(p.Y2, "SHA224WITHECDSA");
        map.put(p.Z2, "SHA256WITHECDSA");
        map.put(p.f80143a3, "SHA384WITHECDSA");
        map.put(p.f80145b3, "SHA512WITHECDSA");
        map.put(zh0.b.f93872k, "SHA1WITHRSA");
        map.put(zh0.b.f93871j, "SHA1WITHDSA");
        map.put(wh0.b.T, "SHA224WITHDSA");
        map.put(wh0.b.U, "SHA256WITHDSA");
        map.put(zh0.b.f93870i, "SHA1");
        map.put(wh0.b.f92133f, "SHA224");
        map.put(wh0.b.f92127c, "SHA256");
        map.put(wh0.b.f92129d, "SHA384");
        map.put(wh0.b.f92131e, "SHA512");
        map.put(di0.b.f74749c, "RIPEMD128");
        map.put(di0.b.f74748b, "RIPEMD160");
        map.put(di0.b.f74750d, "RIPEMD256");
        map2.put(g.f543j, "RSA/ECB/PKCS1Padding");
        map2.put(ph0.a.f86561m, "ECGOST3410");
        m mVar = g.E2;
        map3.put(mVar, "DESEDEWrap");
        map3.put(g.F2, "RC2Wrap");
        m mVar2 = wh0.b.f92155x;
        map3.put(mVar2, "AESWrap");
        m mVar3 = wh0.b.F;
        map3.put(mVar3, "AESWrap");
        m mVar4 = wh0.b.N;
        map3.put(mVar4, "AESWrap");
        m mVar5 = xh0.a.f92755d;
        map3.put(mVar5, "CamelliaWrap");
        m mVar6 = xh0.a.f92756e;
        map3.put(mVar6, "CamelliaWrap");
        m mVar7 = xh0.a.f92757f;
        map3.put(mVar7, "CamelliaWrap");
        m mVar8 = uh0.a.f90829d;
        map3.put(mVar8, "SEEDWrap");
        m mVar9 = g.f542i0;
        map3.put(mVar9, "DESede");
        map5.put(mVar, d.b(BR.speedTagValue));
        map5.put(mVar2, d.b(128));
        map5.put(mVar3, d.b(BR.speedTagValue));
        map5.put(mVar4, d.b(256));
        map5.put(mVar5, d.b(128));
        map5.put(mVar6, d.b(BR.speedTagValue));
        map5.put(mVar7, d.b(256));
        map5.put(mVar8, d.b(128));
        map5.put(mVar9, d.b(BR.speedTagValue));
        map4.put(wh0.b.f92150s, "AES");
        map4.put(wh0.b.f92152u, "AES");
        map4.put(wh0.b.C, "AES");
        map4.put(wh0.b.K, "AES");
        map4.put(mVar9, "DESede");
        map4.put(g.f544j0, "RC2");
    }

    b(c cVar) {
        this.f89089a = cVar;
    }

    private static String c(m mVar) {
        String strA = dj0.d.a(mVar);
        int iIndexOf = strA.indexOf(45);
        if (iIndexOf <= 0 || strA.startsWith("SHA3")) {
            return strA;
        }
        return strA.substring(0, iIndexOf) + strA.substring(iIndexOf + 1);
    }

    private static String d(ii0.a aVar) {
        ASN1Encodable aSN1EncodableJ = aVar.j();
        if (aSN1EncodableJ == null || t0.f84956a.equals(aSN1EncodableJ) || !aVar.g().equals((ASN1Primitive) g.F)) {
            Map map = f89084b;
            boolean zContainsKey = map.containsKey(aVar.g());
            m mVarG = aVar.g();
            return zContainsKey ? (String) map.get(mVarG) : mVarG.r();
        }
        return c(k.h(aSN1EncodableJ).g().g()) + "WITHRSAANDMGF1";
    }

    private boolean e(q qVar) throws GeneralSecurityException {
        if (qVar == null || qVar.size() == 0) {
            return false;
        }
        k kVarH = k.h(qVar);
        if (kVarH.i().g().equals((ASN1Primitive) g.D) && kVarH.g().equals(ii0.a.h(kVarH.i().j()))) {
            return kVarH.j().intValue() != a(kVarH.g()).getDigestLength();
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.security.MessageDigest] */
    MessageDigest a(ii0.a aVar) throws GeneralSecurityException {
        c cVar;
        String strA;
        try {
            if (aVar.g().equals((ASN1Primitive) wh0.b.id_shake256_len)) {
                cVar = this.f89089a;
                strA = "SHAKE256-" + j.n(aVar.j()).q();
            } else {
                cVar = this.f89089a;
                strA = dj0.d.a(aVar.g());
            }
            aVar = cVar.createMessageDigest(strA);
            return aVar;
        } catch (NoSuchAlgorithmException e11) {
            Map map = f89084b;
            if (map.get(aVar.g()) == null) {
                throw e11;
            }
            return this.f89089a.createMessageDigest((String) map.get(aVar.g()));
        }
    }

    Signature b(ii0.a aVar) throws GeneralSecurityException {
        Signature signatureC;
        try {
            signatureC = this.f89089a.c(d(aVar));
        } catch (NoSuchAlgorithmException e11) {
            Map map = f89084b;
            if (map.get(aVar.g()) == null) {
                throw e11;
            }
            signatureC = this.f89089a.c((String) map.get(aVar.g()));
        }
        if (aVar.g().equals((ASN1Primitive) g.F)) {
            q qVarN = q.n(aVar.j());
            if (e(qVarN)) {
                try {
                    AlgorithmParameters algorithmParametersA = this.f89089a.a("PSS");
                    algorithmParametersA.init(qVarN.e());
                    signatureC.setParameter(algorithmParametersA.getParameterSpec(PSSParameterSpec.class));
                } catch (IOException e12) {
                    throw new GeneralSecurityException("unable to process PSS parameters: " + e12.getMessage());
                }
            }
        }
        return signatureC;
    }
}
