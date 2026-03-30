package org.bouncycastle.jcajce.provider.asymmetric.ec;

import aj0.b;
import gj0.f;
import hj0.d;
import ii0.w;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.EllipticCurve;
import ji0.h;
import ji0.l;
import ji0.o;
import ji0.p;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.v0;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import vi0.n;
import vi0.t;
import zi0.c;
import zi0.e;

/* JADX INFO: loaded from: classes8.dex */
public class BCECPublicKey implements ECPublicKey, org.bouncycastle.jce.interfaces.ECPublicKey {
    static final long serialVersionUID = 2422789860422731812L;
    private String algorithm;
    private transient b configuration;
    private transient t ecPublicKey;
    private transient ECParameterSpec ecSpec;
    private boolean withCompression;

    public BCECPublicKey(String str, f fVar, b bVar) {
        this.algorithm = str;
        throw null;
    }

    private ECParameterSpec createSpec(EllipticCurve ellipticCurve, n nVar) {
        return new ECParameterSpec(ellipticCurve, zi0.b.f(nVar.b()), nVar.e(), nVar.c().intValue());
    }

    private void populateFromPubKeyInfo(w wVar) {
        byte b11;
        h hVarG = h.g(wVar.g().j());
        d dVarK = zi0.b.k(this.configuration, hVarG);
        this.ecSpec = zi0.b.i(hVarG, dVarK);
        byte[] bArrP = wVar.j().p();
        org.bouncycastle.asn1.n v0Var = new v0(bArrP);
        if (bArrP[0] == 4 && bArrP[1] == bArrP.length - 2 && (((b11 = bArrP[2]) == 2 || b11 == 3) && new o().a(dVarK) >= bArrP.length - 3)) {
            try {
                v0Var = (org.bouncycastle.asn1.n) ASN1Primitive.j(bArrP);
            } catch (IOException unused) {
                throw new IllegalArgumentException("error recovering public key");
            }
        }
        this.ecPublicKey = new t(new l(dVarK, v0Var).g(), c.f(this.configuration, hVarG));
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        byte[] bArr = (byte[]) objectInputStream.readObject();
        this.configuration = BouncyCastleProvider.CONFIGURATION;
        populateFromPubKeyInfo(w.i(ASN1Primitive.j(bArr)));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    t engineGetKeyParameters() {
        return this.ecPublicKey;
    }

    gj0.d engineGetSpec() {
        ECParameterSpec eCParameterSpec = this.ecSpec;
        return eCParameterSpec != null ? zi0.b.g(eCParameterSpec, this.withCompression) : this.configuration.a();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BCECPublicKey)) {
            return false;
        }
        BCECPublicKey bCECPublicKey = (BCECPublicKey) obj;
        return this.ecPublicKey.c().e(bCECPublicKey.ecPublicKey.c()) && engineGetSpec().equals(bCECPublicKey.engineGetSpec());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return this.algorithm;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        return e.d(new w(new ii0.a(p.W2, a.a(this.ecSpec, this.withCompression)), org.bouncycastle.asn1.n.n(new l(this.ecPublicKey.c(), this.withCompression).c()).p()));
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    @Override // org.bouncycastle.jce.interfaces.ECPublicKey
    public gj0.d getParameters() {
        ECParameterSpec eCParameterSpec = this.ecSpec;
        if (eCParameterSpec == null) {
            return null;
        }
        return zi0.b.g(eCParameterSpec, this.withCompression);
    }

    @Override // java.security.interfaces.ECKey
    public ECParameterSpec getParams() {
        return this.ecSpec;
    }

    @Override // org.bouncycastle.jce.interfaces.ECPublicKey
    public hj0.h getQ() {
        hj0.h hVarC = this.ecPublicKey.c();
        return this.ecSpec == null ? hVarC.k() : hVarC;
    }

    @Override // java.security.interfaces.ECPublicKey
    public ECPoint getW() {
        return zi0.b.f(this.ecPublicKey.c());
    }

    public int hashCode() {
        return this.ecPublicKey.c().hashCode() ^ engineGetSpec().hashCode();
    }

    public void setPointFormat(String str) {
        this.withCompression = !"UNCOMPRESSED".equalsIgnoreCase(str);
    }

    public String toString() {
        return c.k("EC", this.ecPublicKey.c(), engineGetSpec());
    }

    BCECPublicKey(String str, w wVar, b bVar) {
        this.algorithm = str;
        this.configuration = bVar;
        populateFromPubKeyInfo(wVar);
    }

    public BCECPublicKey(String str, ECPublicKeySpec eCPublicKeySpec, b bVar) {
        this.algorithm = str;
        ECParameterSpec params = eCPublicKeySpec.getParams();
        this.ecSpec = params;
        this.ecPublicKey = new t(zi0.b.e(params, eCPublicKeySpec.getW(), false), zi0.b.l(bVar, eCPublicKeySpec.getParams()));
        this.configuration = bVar;
    }

    public BCECPublicKey(String str, BCECPublicKey bCECPublicKey) {
        this.algorithm = str;
        this.ecPublicKey = bCECPublicKey.ecPublicKey;
        this.ecSpec = bCECPublicKey.ecSpec;
        this.withCompression = bCECPublicKey.withCompression;
        this.configuration = bCECPublicKey.configuration;
    }

    public BCECPublicKey(String str, t tVar, b bVar) {
        this.algorithm = str;
        this.ecPublicKey = tVar;
        this.ecSpec = null;
        this.configuration = bVar;
    }

    public BCECPublicKey(String str, t tVar, gj0.d dVar, b bVar) {
        this.algorithm = "EC";
        n nVarB = tVar.b();
        this.algorithm = str;
        this.ecSpec = dVar == null ? createSpec(zi0.b.b(nVarB.a(), nVarB.f()), nVarB) : zi0.b.h(zi0.b.b(dVar.a(), dVar.e()), dVar);
        this.ecPublicKey = tVar;
        this.configuration = bVar;
    }

    public BCECPublicKey(String str, t tVar, ECParameterSpec eCParameterSpec, b bVar) {
        this.algorithm = "EC";
        n nVarB = tVar.b();
        this.algorithm = str;
        this.ecPublicKey = tVar;
        if (eCParameterSpec == null) {
            this.ecSpec = createSpec(zi0.b.b(nVarB.a(), nVarB.f()), nVarB);
        } else {
            this.ecSpec = eCParameterSpec;
        }
        this.configuration = bVar;
    }

    public BCECPublicKey(ECPublicKey eCPublicKey, b bVar) {
        this.algorithm = "EC";
        this.algorithm = eCPublicKey.getAlgorithm();
        ECParameterSpec params = eCPublicKey.getParams();
        this.ecSpec = params;
        this.ecPublicKey = new t(zi0.b.e(params, eCPublicKey.getW(), false), zi0.b.l(bVar, eCPublicKey.getParams()));
    }
}
