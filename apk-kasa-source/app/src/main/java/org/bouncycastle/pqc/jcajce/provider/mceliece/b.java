package org.bouncycastle.pqc.jcajce.provider.mceliece;

import ai0.h;
import ii0.w;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactorySpi;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import org.bouncycastle.asn1.ASN1Primitive;
import uj0.d;
import uj0.e;
import wj0.f;
import wj0.g;

/* JADX INFO: loaded from: classes8.dex */
public class b extends KeyFactorySpi implements bj0.b {
    @Override // bj0.b
    public PrivateKey a(h hVar) throws IOException {
        uj0.c cVarI = uj0.c.i(hVar.l().c());
        return new BCMcEliecePrivateKey(new f(cVarI.k(), cVarI.j(), cVarI.g(), cVarI.h(), cVarI.l(), cVarI.m(), cVarI.n()));
    }

    @Override // bj0.b
    public PublicKey b(w wVar) throws IOException {
        d dVarH = d.h(wVar.k());
        return new BCMcEliecePublicKey(new g(dVarH.i(), dVarH.j(), dVarH.g()));
    }

    @Override // java.security.KeyFactorySpi
    protected PrivateKey engineGeneratePrivate(KeySpec keySpec) throws InvalidKeySpecException {
        if (!(keySpec instanceof PKCS8EncodedKeySpec)) {
            throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
        }
        try {
            h hVarH = h.h(ASN1Primitive.j(((PKCS8EncodedKeySpec) keySpec).getEncoded()));
            try {
                if (!e.f90867m.equals(hVarH.i().g())) {
                    throw new InvalidKeySpecException("Unable to recognise OID in McEliece private key");
                }
                uj0.c cVarI = uj0.c.i(hVarH.l());
                return new BCMcEliecePrivateKey(new f(cVarI.k(), cVarI.j(), cVarI.g(), cVarI.h(), cVarI.l(), cVarI.m(), cVarI.n()));
            } catch (IOException unused) {
                throw new InvalidKeySpecException("Unable to decode PKCS8EncodedKeySpec.");
            }
        } catch (IOException e11) {
            throw new InvalidKeySpecException("Unable to decode PKCS8EncodedKeySpec: " + e11);
        }
    }

    @Override // java.security.KeyFactorySpi
    protected PublicKey engineGeneratePublic(KeySpec keySpec) throws InvalidKeySpecException {
        if (!(keySpec instanceof X509EncodedKeySpec)) {
            throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
        }
        try {
            w wVarI = w.i(ASN1Primitive.j(((X509EncodedKeySpec) keySpec).getEncoded()));
            try {
                if (!e.f90867m.equals(wVarI.g().g())) {
                    throw new InvalidKeySpecException("Unable to recognise OID in McEliece public key");
                }
                d dVarH = d.h(wVarI.k());
                return new BCMcEliecePublicKey(new g(dVarH.i(), dVarH.j(), dVarH.g()));
            } catch (IOException e11) {
                throw new InvalidKeySpecException("Unable to decode X509EncodedKeySpec: " + e11.getMessage());
            }
        } catch (IOException e12) {
            throw new InvalidKeySpecException(e12.toString());
        }
    }

    @Override // java.security.KeyFactorySpi
    protected KeySpec engineGetKeySpec(Key key, Class cls) throws InvalidKeySpecException {
        return null;
    }

    @Override // java.security.KeyFactorySpi
    protected Key engineTranslateKey(Key key) throws InvalidKeyException {
        return null;
    }
}
