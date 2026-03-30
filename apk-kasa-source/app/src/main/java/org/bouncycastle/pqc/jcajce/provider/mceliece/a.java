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
import uj0.e;

/* JADX INFO: loaded from: classes8.dex */
public class a extends KeyFactorySpi implements bj0.b {
    @Override // bj0.b
    public PrivateKey a(h hVar) throws IOException {
        uj0.a aVarJ = uj0.a.j(hVar.l().c());
        return new BCMcElieceCCA2PrivateKey(new wj0.b(aVarJ.l(), aVarJ.k(), aVarJ.h(), aVarJ.i(), aVarJ.m(), null));
    }

    @Override // bj0.b
    public PublicKey b(w wVar) throws IOException {
        uj0.b bVarI = uj0.b.i(wVar.k());
        return new BCMcElieceCCA2PublicKey(new wj0.c(bVarI.j(), bVarI.k(), bVarI.h(), c.b(bVarI.g()).b()));
    }

    @Override // java.security.KeyFactorySpi
    protected PrivateKey engineGeneratePrivate(KeySpec keySpec) throws InvalidKeySpecException {
        if (!(keySpec instanceof PKCS8EncodedKeySpec)) {
            throw new InvalidKeySpecException("Unsupported key specification: " + keySpec.getClass() + ".");
        }
        try {
            h hVarH = h.h(ASN1Primitive.j(((PKCS8EncodedKeySpec) keySpec).getEncoded()));
            try {
                if (!e.f90868n.equals(hVarH.i().g())) {
                    throw new InvalidKeySpecException("Unable to recognise OID in McEliece public key");
                }
                uj0.a aVarJ = uj0.a.j(hVarH.l());
                return new BCMcElieceCCA2PrivateKey(new wj0.b(aVarJ.l(), aVarJ.k(), aVarJ.h(), aVarJ.i(), aVarJ.m(), c.b(aVarJ.g()).b()));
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
                if (!e.f90868n.equals(wVarI.g().g())) {
                    throw new InvalidKeySpecException("Unable to recognise OID in McEliece private key");
                }
                uj0.b bVarI = uj0.b.i(wVarI.k());
                return new BCMcElieceCCA2PublicKey(new wj0.c(bVarI.j(), bVarI.k(), bVarI.h(), c.b(bVarI.g()).b()));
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
