package org.bouncycastle.pqc.jcajce.provider.mceliece;

import ai0.h;
import gk0.i;
import java.io.IOException;
import java.security.PrivateKey;
import org.bouncycastle.crypto.e;
import wj0.f;

/* JADX INFO: loaded from: classes8.dex */
public class BCMcEliecePrivateKey implements e, PrivateKey {
    private static final long serialVersionUID = 1;
    private f params;

    public BCMcEliecePrivateKey(f fVar) {
        this.params = fVar;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BCMcEliecePrivateKey)) {
            return false;
        }
        BCMcEliecePrivateKey bCMcEliecePrivateKey = (BCMcEliecePrivateKey) obj;
        return getN() == bCMcEliecePrivateKey.getN() && getK() == bCMcEliecePrivateKey.getK() && getField().equals(bCMcEliecePrivateKey.getField()) && getGoppaPoly().equals(bCMcEliecePrivateKey.getGoppaPoly()) && getSInv().equals(bCMcEliecePrivateKey.getSInv()) && getP1().equals(bCMcEliecePrivateKey.getP1()) && getP2().equals(bCMcEliecePrivateKey.getP2());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "McEliece";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return new h(new ii0.a(uj0.e.f90867m), new uj0.c(this.params.f(), this.params.e(), this.params.b(), this.params.c(), this.params.g(), this.params.h(), this.params.j())).e();
        } catch (IOException unused) {
            return null;
        }
    }

    public gk0.b getField() {
        return this.params.b();
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public i getGoppaPoly() {
        return this.params.c();
    }

    public gk0.a getH() {
        return this.params.d();
    }

    public int getK() {
        return this.params.e();
    }

    vi0.b getKeyParams() {
        return this.params;
    }

    public int getN() {
        return this.params.f();
    }

    public gk0.h getP1() {
        return this.params.g();
    }

    public gk0.h getP2() {
        return this.params.h();
    }

    public i[] getQInv() {
        return this.params.i();
    }

    public gk0.a getSInv() {
        return this.params.j();
    }

    public int hashCode() {
        return (((((((((((this.params.e() * 37) + this.params.f()) * 37) + this.params.b().hashCode()) * 37) + this.params.c().hashCode()) * 37) + this.params.g().hashCode()) * 37) + this.params.h().hashCode()) * 37) + this.params.j().hashCode();
    }
}
