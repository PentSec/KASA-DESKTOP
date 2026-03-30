package org.bouncycastle.pqc.jcajce.provider.rainbow;

import ak0.a;
import java.security.PublicKey;
import org.bouncycastle.asn1.t0;
import uj0.e;
import uj0.h;
import zj0.c;

/* JADX INFO: loaded from: classes8.dex */
public class BCRainbowPublicKey implements PublicKey {
    private static final long serialVersionUID = 1;
    private short[][] coeffquadratic;
    private short[] coeffscalar;
    private short[][] coeffsingular;
    private int docLength;
    private c rainbowParams;

    public BCRainbowPublicKey(int i11, short[][] sArr, short[][] sArr2, short[] sArr3) {
        this.docLength = i11;
        this.coeffquadratic = sArr;
        this.coeffsingular = sArr2;
        this.coeffscalar = sArr3;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof BCRainbowPublicKey)) {
            return false;
        }
        BCRainbowPublicKey bCRainbowPublicKey = (BCRainbowPublicKey) obj;
        return this.docLength == bCRainbowPublicKey.getDocLength() && a.j(this.coeffquadratic, bCRainbowPublicKey.getCoeffQuadratic()) && a.j(this.coeffsingular, bCRainbowPublicKey.getCoeffSingular()) && a.i(this.coeffscalar, bCRainbowPublicKey.getCoeffScalar());
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "Rainbow";
    }

    public short[][] getCoeffQuadratic() {
        return this.coeffquadratic;
    }

    public short[] getCoeffScalar() {
        return org.bouncycastle.util.a.k(this.coeffscalar);
    }

    public short[][] getCoeffSingular() {
        short[][] sArr = new short[this.coeffsingular.length][];
        int i11 = 0;
        while (true) {
            short[][] sArr2 = this.coeffsingular;
            if (i11 == sArr2.length) {
                return sArr;
            }
            sArr[i11] = org.bouncycastle.util.a.k(sArr2[i11]);
            i11++;
        }
    }

    public int getDocLength() {
        return this.docLength;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        return ek0.a.a(new ii0.a(e.f90853a, t0.f84956a), new h(this.docLength, this.coeffquadratic, this.coeffsingular, this.coeffscalar));
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        return (((((this.docLength * 37) + org.bouncycastle.util.a.C(this.coeffquadratic)) * 37) + org.bouncycastle.util.a.C(this.coeffsingular)) * 37) + org.bouncycastle.util.a.B(this.coeffscalar);
    }

    public BCRainbowPublicKey(fk0.c cVar) {
        this(cVar.d(), cVar.a(), cVar.c(), cVar.b());
    }

    public BCRainbowPublicKey(zj0.e eVar) {
        throw null;
    }
}
