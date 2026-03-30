package org.bouncycastle.pqc.jcajce.provider.rainbow;

import ai0.h;
import fk0.b;
import java.io.IOException;
import java.security.PrivateKey;
import java.util.Arrays;
import org.bouncycastle.asn1.t0;
import uj0.e;
import uj0.g;
import zj0.a;
import zj0.d;

/* JADX INFO: loaded from: classes8.dex */
public class BCRainbowPrivateKey implements PrivateKey {
    private static final long serialVersionUID = 1;
    private short[][] A1inv;
    private short[][] A2inv;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private short[] f85471b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private short[] f85472b2;
    private a[] layers;

    /* JADX INFO: renamed from: vi, reason: collision with root package name */
    private int[] f85473vi;

    public BCRainbowPrivateKey(b bVar) {
        this(bVar.c(), bVar.a(), bVar.d(), bVar.b(), bVar.f(), bVar.e());
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof BCRainbowPrivateKey)) {
            return false;
        }
        BCRainbowPrivateKey bCRainbowPrivateKey = (BCRainbowPrivateKey) obj;
        boolean zEquals = ((((ak0.a.j(this.A1inv, bCRainbowPrivateKey.getInvA1())) && ak0.a.j(this.A2inv, bCRainbowPrivateKey.getInvA2())) && ak0.a.i(this.f85471b1, bCRainbowPrivateKey.getB1())) && ak0.a.i(this.f85472b2, bCRainbowPrivateKey.getB2())) && Arrays.equals(this.f85473vi, bCRainbowPrivateKey.getVi());
        if (this.layers.length != bCRainbowPrivateKey.getLayers().length) {
            return false;
        }
        for (int length = this.layers.length - 1; length >= 0; length--) {
            zEquals &= this.layers[length].equals(bCRainbowPrivateKey.getLayers()[length]);
        }
        return zEquals;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "Rainbow";
    }

    public short[] getB1() {
        return this.f85471b1;
    }

    public short[] getB2() {
        return this.f85472b2;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return new h(new ii0.a(e.f90853a, t0.f84956a), new g(this.A1inv, this.f85471b1, this.A2inv, this.f85472b2, this.f85473vi, this.layers)).e();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public short[][] getInvA1() {
        return this.A1inv;
    }

    public short[][] getInvA2() {
        return this.A2inv;
    }

    public a[] getLayers() {
        return this.layers;
    }

    public int[] getVi() {
        return this.f85473vi;
    }

    public int hashCode() {
        int length = (((((((((this.layers.length * 37) + org.bouncycastle.util.a.C(this.A1inv)) * 37) + org.bouncycastle.util.a.B(this.f85471b1)) * 37) + org.bouncycastle.util.a.C(this.A2inv)) * 37) + org.bouncycastle.util.a.B(this.f85472b2)) * 37) + org.bouncycastle.util.a.y(this.f85473vi);
        for (int length2 = this.layers.length - 1; length2 >= 0; length2--) {
            length = (length * 37) + this.layers[length2].hashCode();
        }
        return length;
    }

    public BCRainbowPrivateKey(d dVar) {
        throw null;
    }

    public BCRainbowPrivateKey(short[][] sArr, short[] sArr2, short[][] sArr3, short[] sArr4, int[] iArr, a[] aVarArr) {
        this.A1inv = sArr;
        this.f85471b1 = sArr2;
        this.A2inv = sArr3;
        this.f85472b2 = sArr4;
        this.f85473vi = iArr;
        this.layers = aVarArr;
    }
}
