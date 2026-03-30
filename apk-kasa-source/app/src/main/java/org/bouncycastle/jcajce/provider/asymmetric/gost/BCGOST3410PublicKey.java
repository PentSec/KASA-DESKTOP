package org.bouncycastle.jcajce.provider.asymmetric.gost;

import gj0.k;
import gj0.m;
import gj0.n;
import ii0.w;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import org.bouncycastle.asn1.v0;
import org.bouncycastle.jce.interfaces.GOST3410PublicKey;
import vi0.f0;
import zi0.d;
import zi0.e;

/* JADX INFO: loaded from: classes8.dex */
public class BCGOST3410PublicKey implements GOST3410PublicKey {
    static final long serialVersionUID = -6251023343619275990L;
    private transient fj0.a gost3410Spec;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private BigInteger f85275y;

    BCGOST3410PublicKey(n nVar) {
        throw null;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        String str = (String) objectInputStream.readObject();
        if (str != null) {
            this.gost3410Spec = new k(str, (String) objectInputStream.readObject(), (String) objectInputStream.readObject());
            return;
        }
        this.gost3410Spec = new k(new m((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject()));
        objectInputStream.readObject();
        objectInputStream.readObject();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        Object objA;
        objectOutputStream.defaultWriteObject();
        if (this.gost3410Spec.b() != null) {
            objA = this.gost3410Spec.b();
        } else {
            objectOutputStream.writeObject(null);
            objectOutputStream.writeObject(this.gost3410Spec.a().b());
            objectOutputStream.writeObject(this.gost3410Spec.a().c());
            objA = this.gost3410Spec.a().a();
        }
        objectOutputStream.writeObject(objA);
        objectOutputStream.writeObject(this.gost3410Spec.d());
        objectOutputStream.writeObject(this.gost3410Spec.c());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BCGOST3410PublicKey)) {
            return false;
        }
        BCGOST3410PublicKey bCGOST3410PublicKey = (BCGOST3410PublicKey) obj;
        return this.f85275y.equals(bCGOST3410PublicKey.f85275y) && this.gost3410Spec.equals(bCGOST3410PublicKey.gost3410Spec);
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "GOST3410";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        byte[] byteArray = getY().toByteArray();
        byte[] bArr = new byte[byteArray[0] == 0 ? byteArray.length - 1 : byteArray.length];
        for (int i11 = 0; i11 != bArr.length; i11++) {
            bArr[i11] = byteArray[(byteArray.length - 1) - i11];
        }
        try {
            fj0.a aVar = this.gost3410Spec;
            return e.d(aVar instanceof k ? aVar.c() != null ? new w(new ii0.a(ph0.a.f86560l, new ph0.e(new org.bouncycastle.asn1.m(this.gost3410Spec.b()), new org.bouncycastle.asn1.m(this.gost3410Spec.d()), new org.bouncycastle.asn1.m(this.gost3410Spec.c()))), new v0(bArr)) : new w(new ii0.a(ph0.a.f86560l, new ph0.e(new org.bouncycastle.asn1.m(this.gost3410Spec.b()), new org.bouncycastle.asn1.m(this.gost3410Spec.d()))), new v0(bArr)) : new w(new ii0.a(ph0.a.f86560l), new v0(bArr)));
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    @Override // org.bouncycastle.jce.interfaces.GOST3410PublicKey
    public fj0.a getParameters() {
        return this.gost3410Spec;
    }

    @Override // org.bouncycastle.jce.interfaces.GOST3410PublicKey
    public BigInteger getY() {
        return this.f85275y;
    }

    public int hashCode() {
        return this.f85275y.hashCode() ^ this.gost3410Spec.hashCode();
    }

    public String toString() {
        try {
            return a.c("GOST3410", this.f85275y, ((f0) d.b(this)).b());
        } catch (InvalidKeyException e11) {
            throw new IllegalStateException(e11.getMessage());
        }
    }

    BCGOST3410PublicKey(w wVar) {
        ph0.e eVarI = ph0.e.i(wVar.g().j());
        try {
            byte[] bArrP = ((v0) wVar.k()).p();
            byte[] bArr = new byte[bArrP.length];
            for (int i11 = 0; i11 != bArrP.length; i11++) {
                bArr[i11] = bArrP[(bArrP.length - 1) - i11];
            }
            this.f85275y = new BigInteger(1, bArr);
            this.gost3410Spec = k.e(eVarI);
        } catch (IOException unused) {
            throw new IllegalArgumentException("invalid info structure in GOST3410 public key");
        }
    }

    BCGOST3410PublicKey(BigInteger bigInteger, k kVar) {
        this.f85275y = bigInteger;
        this.gost3410Spec = kVar;
    }

    BCGOST3410PublicKey(GOST3410PublicKey gOST3410PublicKey) {
        this.f85275y = gOST3410PublicKey.getY();
        this.gost3410Spec = gOST3410PublicKey.getParameters();
    }

    BCGOST3410PublicKey(f0 f0Var, k kVar) {
        this.f85275y = f0Var.c();
        this.gost3410Spec = kVar;
    }
}
