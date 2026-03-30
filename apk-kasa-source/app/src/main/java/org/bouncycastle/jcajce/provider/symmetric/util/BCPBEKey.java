package org.bouncycastle.jcajce.provider.symmetric.util;

import java.security.spec.KeySpec;
import javax.crypto.interfaces.PBEKey;
import javax.crypto.spec.PBEKeySpec;
import org.bouncycastle.asn1.m;
import org.bouncycastle.crypto.e;
import org.bouncycastle.crypto.k;
import vi0.g0;
import vi0.h0;

/* JADX INFO: loaded from: classes8.dex */
public class BCPBEKey implements PBEKey {
    String algorithm;
    int digest;
    int ivSize;
    int keySize;
    m oid;
    e param;
    PBEKeySpec pbeKeySpec;
    boolean tryWrong = false;
    int type;

    public BCPBEKey(String str, KeySpec keySpec, e eVar) {
        this.algorithm = str;
        this.param = eVar;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return this.algorithm;
    }

    int getDigest() {
        return this.digest;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        e eVarB = this.param;
        if (eVarB == null) {
            int i11 = this.type;
            return i11 == 2 ? k.a(this.pbeKeySpec.getPassword()) : i11 == 5 ? k.c(this.pbeKeySpec.getPassword()) : k.b(this.pbeKeySpec.getPassword());
        }
        if (eVarB instanceof h0) {
            eVarB = ((h0) eVarB).b();
        }
        return ((g0) eVarB).a();
    }

    @Override // java.security.Key
    public String getFormat() {
        return "RAW";
    }

    @Override // javax.crypto.interfaces.PBEKey
    public int getIterationCount() {
        return this.pbeKeySpec.getIterationCount();
    }

    public int getIvSize() {
        return this.ivSize;
    }

    int getKeySize() {
        return this.keySize;
    }

    public m getOID() {
        return this.oid;
    }

    public e getParam() {
        return this.param;
    }

    @Override // javax.crypto.interfaces.PBEKey
    public char[] getPassword() {
        return this.pbeKeySpec.getPassword();
    }

    @Override // javax.crypto.interfaces.PBEKey
    public byte[] getSalt() {
        return this.pbeKeySpec.getSalt();
    }

    int getType() {
        return this.type;
    }

    public void setTryWrongPKCS12Zero(boolean z11) {
        this.tryWrong = z11;
    }

    boolean shouldTryWrongPKCS12() {
        return this.tryWrong;
    }

    public BCPBEKey(String str, m mVar, int i11, int i12, int i13, int i14, PBEKeySpec pBEKeySpec, e eVar) {
        this.algorithm = str;
        this.oid = mVar;
        this.type = i11;
        this.digest = i12;
        this.keySize = i13;
        this.ivSize = i14;
        this.pbeKeySpec = pBEKeySpec;
        this.param = eVar;
    }
}
