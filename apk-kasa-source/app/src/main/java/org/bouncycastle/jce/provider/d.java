package org.bouncycastle.jce.provider;

import ai0.g;
import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.PSSParameterSpec;
import ji0.p;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.k;
import org.bouncycastle.asn1.m;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.t0;

/* JADX INFO: loaded from: classes8.dex */
class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final k f85332a = t0.f84956a;

    private static String a(m mVar) {
        return g.f562o0.equals(mVar) ? "MD5" : zh0.b.f93870i.equals(mVar) ? "SHA1" : wh0.b.f92133f.equals(mVar) ? "SHA224" : wh0.b.f92127c.equals(mVar) ? "SHA256" : wh0.b.f92129d.equals(mVar) ? "SHA384" : wh0.b.f92131e.equals(mVar) ? "SHA512" : di0.b.f74749c.equals(mVar) ? "RIPEMD128" : di0.b.f74748b.equals(mVar) ? "RIPEMD160" : di0.b.f74750d.equals(mVar) ? "RIPEMD256" : ph0.a.f86550b.equals(mVar) ? "GOST3411" : mVar.r();
    }

    static String b(ii0.a aVar) {
        ASN1Encodable aSN1EncodableJ = aVar.j();
        if (aSN1EncodableJ != null && !f85332a.equals(aSN1EncodableJ)) {
            if (aVar.g().equals(g.F)) {
                return a(ai0.k.h(aSN1EncodableJ).g().g()) + "withRSAandMGF1";
            }
            if (aVar.g().equals(p.X2)) {
                return a(m.s(q.n(aSN1EncodableJ).q(0))) + "withECDSA";
            }
        }
        return aVar.g().r();
    }

    static void c(Signature signature, ASN1Encodable aSN1Encodable) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        if (aSN1Encodable == null || f85332a.equals(aSN1Encodable)) {
            return;
        }
        AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance(signature.getAlgorithm(), signature.getProvider());
        try {
            algorithmParameters.init(aSN1Encodable.c().e());
            if (signature.getAlgorithm().endsWith("MGF1")) {
                try {
                    signature.setParameter(algorithmParameters.getParameterSpec(PSSParameterSpec.class));
                } catch (GeneralSecurityException e11) {
                    throw new SignatureException("Exception extracting parameters: " + e11.getMessage());
                }
            }
        } catch (IOException e12) {
            throw new SignatureException("IOException decoding parameters: " + e12.getMessage());
        }
    }
}
