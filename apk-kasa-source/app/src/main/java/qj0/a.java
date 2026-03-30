package qj0;

import ai0.g;
import ai0.h;
import dj0.b;
import dj0.c;
import ii0.w;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.HashMap;
import java.util.Map;
import ji0.p;
import org.bouncycastle.asn1.m;
import org.bouncycastle.openssl.PEMException;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f87181b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f87182a = new b();

    static {
        HashMap map = new HashMap();
        f87181b = map;
        map.put(p.W2, "ECDSA");
        map.put(g.f543j, "RSA");
        map.put(p.I3, "DSA");
    }

    private KeyFactory a(ii0.a aVar) throws NoSuchAlgorithmException, NoSuchProviderException {
        m mVarG = aVar.g();
        String strR = (String) f87181b.get(mVarG);
        if (strR == null) {
            strR = mVarG.r();
        }
        try {
            return this.f87182a.d(strR);
        } catch (NoSuchAlgorithmException e11) {
            if (strR.equals("ECDSA")) {
                return this.f87182a.d("EC");
            }
            throw e11;
        }
    }

    public KeyPair b(org.bouncycastle.openssl.c cVar) throws PEMException {
        try {
            KeyFactory keyFactoryA = a(cVar.a().i());
            return new KeyPair(keyFactoryA.generatePublic(new X509EncodedKeySpec(cVar.b().e())), keyFactoryA.generatePrivate(new PKCS8EncodedKeySpec(cVar.a().e())));
        } catch (Exception e11) {
            throw new PEMException("unable to convert key pair: " + e11.getMessage(), e11);
        }
    }

    public PrivateKey c(h hVar) throws PEMException {
        try {
            return a(hVar.i()).generatePrivate(new PKCS8EncodedKeySpec(hVar.e()));
        } catch (Exception e11) {
            throw new PEMException("unable to convert key pair: " + e11.getMessage(), e11);
        }
    }

    public PublicKey d(w wVar) throws PEMException {
        try {
            return a(wVar.g()).generatePublic(new X509EncodedKeySpec(wVar.e()));
        } catch (Exception e11) {
            throw new PEMException("unable to convert key pair: " + e11.getMessage(), e11);
        }
    }
}
