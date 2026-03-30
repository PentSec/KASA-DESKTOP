package org.bouncycastle.jcajce.provider.asymmetric.dstu;

import aj0.b;
import ei0.a;
import ei0.c;
import ei0.d;
import ei0.e;
import gj0.f;
import hj0.d;
import ii0.w;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.EllipticCurve;
import ji0.h;
import ji0.j;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.l0;
import org.bouncycastle.asn1.m;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.v0;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import vi0.n;
import vi0.t;

/* JADX INFO: loaded from: classes8.dex */
public class BCDSTU4145PublicKey implements ECPublicKey, org.bouncycastle.jce.interfaces.ECPublicKey {
    static final long serialVersionUID = 7026240464295649314L;
    private String algorithm;
    private transient d dstuParams;
    private transient t ecPublicKey;
    private transient ECParameterSpec ecSpec;
    private boolean withCompression;

    public BCDSTU4145PublicKey(f fVar, b bVar) {
        this.algorithm = "DSTU4145";
        throw null;
    }

    private ECParameterSpec createSpec(EllipticCurve ellipticCurve, n nVar) {
        return new ECParameterSpec(ellipticCurve, zi0.b.f(nVar.b()), nVar.e(), nVar.c().intValue());
    }

    private void populateFromPubKeyInfo(w wVar) {
        gj0.d dVar;
        j jVarJ;
        l0 l0VarJ = wVar.j();
        this.algorithm = "DSTU4145";
        try {
            byte[] bArrP = ((org.bouncycastle.asn1.n) ASN1Primitive.j(l0VarJ.p())).p();
            m mVarG = wVar.g().g();
            m mVar = ei0.f.f75232b;
            if (mVarG.equals(mVar)) {
                reverseBytes(bArrP);
            }
            q qVarN = q.n(wVar.g().j());
            if (qVarN.q(0) instanceof org.bouncycastle.asn1.j) {
                jVarJ = j.j(qVarN);
                dVar = new gj0.d(jVarJ.g(), jVarJ.h(), jVarJ.k(), jVarJ.i(), jVarJ.l());
            } else {
                d dVarJ = d.j(qVarN);
                this.dstuParams = dVarJ;
                if (dVarJ.l()) {
                    m mVarK = this.dstuParams.k();
                    n nVarA = c.a(mVarK);
                    dVar = new gj0.b(mVarK.r(), nVarA.a(), nVarA.b(), nVarA.e(), nVarA.c(), nVarA.f());
                } else {
                    ei0.b bVarI = this.dstuParams.i();
                    byte[] bArrH = bVarI.h();
                    if (wVar.g().g().equals(mVar)) {
                        reverseBytes(bArrH);
                    }
                    a aVarI = bVarI.i();
                    d.e eVar = new d.e(aVarI.k(), aVarI.h(), aVarI.i(), aVarI.j(), bVarI.g(), new BigInteger(1, bArrH));
                    byte[] bArrJ = bVarI.j();
                    if (wVar.g().g().equals(mVar)) {
                        reverseBytes(bArrJ);
                    }
                    dVar = new gj0.d(eVar, e.a(eVar, bArrJ), bVarI.l());
                }
                jVarJ = null;
            }
            hj0.d dVarA = dVar.a();
            EllipticCurve ellipticCurveB = zi0.b.b(dVarA, dVar.e());
            ei0.d dVar2 = this.dstuParams;
            this.ecSpec = dVar2 != null ? dVar2.l() ? new gj0.c(this.dstuParams.k().r(), ellipticCurveB, zi0.b.f(dVar.b()), dVar.d(), dVar.c()) : new ECParameterSpec(ellipticCurveB, zi0.b.f(dVar.b()), dVar.d(), dVar.c().intValue()) : zi0.b.j(jVarJ);
            this.ecPublicKey = new t(e.a(dVarA, bArrP), zi0.b.l(null, this.ecSpec));
        } catch (IOException unused) {
            throw new IllegalArgumentException("error recovering public key");
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        populateFromPubKeyInfo(w.i(ASN1Primitive.j((byte[]) objectInputStream.readObject())));
    }

    private void reverseBytes(byte[] bArr) {
        for (int i11 = 0; i11 < bArr.length / 2; i11++) {
            byte b11 = bArr[i11];
            bArr[i11] = bArr[(bArr.length - 1) - i11];
            bArr[(bArr.length - 1) - i11] = b11;
        }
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
        return eCParameterSpec != null ? zi0.b.g(eCParameterSpec, this.withCompression) : BouncyCastleProvider.CONFIGURATION.a();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BCDSTU4145PublicKey)) {
            return false;
        }
        BCDSTU4145PublicKey bCDSTU4145PublicKey = (BCDSTU4145PublicKey) obj;
        return this.ecPublicKey.c().e(bCDSTU4145PublicKey.ecPublicKey.c()) && engineGetSpec().equals(bCDSTU4145PublicKey.engineGetSpec());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return this.algorithm;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        ASN1Encodable hVar = this.dstuParams;
        if (hVar == null) {
            ECParameterSpec eCParameterSpec = this.ecSpec;
            if (eCParameterSpec instanceof gj0.c) {
                hVar = new ei0.d(new m(((gj0.c) this.ecSpec).a()));
            } else {
                hj0.d dVarA = zi0.b.a(eCParameterSpec.getCurve());
                hVar = new h(new j(dVarA, zi0.b.d(dVarA, this.ecSpec.getGenerator(), this.withCompression), this.ecSpec.getOrder(), BigInteger.valueOf(this.ecSpec.getCofactor()), this.ecSpec.getCurve().getSeed()));
            }
        }
        try {
            return zi0.e.d(new w(new ii0.a(ei0.f.f75233c, hVar), new v0(e.b(this.ecPublicKey.c()))));
        } catch (IOException unused) {
            return null;
        }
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

    public byte[] getSbox() {
        ei0.d dVar = this.dstuParams;
        return dVar != null ? dVar.g() : ei0.d.h();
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
        return zi0.c.k(this.algorithm, this.ecPublicKey.c(), engineGetSpec());
    }

    BCDSTU4145PublicKey(w wVar) {
        this.algorithm = "DSTU4145";
        populateFromPubKeyInfo(wVar);
    }

    public BCDSTU4145PublicKey(String str, t tVar) {
        this.algorithm = str;
        this.ecPublicKey = tVar;
        this.ecSpec = null;
    }

    public BCDSTU4145PublicKey(String str, t tVar, gj0.d dVar) {
        this.algorithm = "DSTU4145";
        n nVarB = tVar.b();
        this.algorithm = str;
        this.ecSpec = dVar == null ? createSpec(zi0.b.b(nVarB.a(), nVarB.f()), nVarB) : zi0.b.h(zi0.b.b(dVar.a(), dVar.e()), dVar);
        this.ecPublicKey = tVar;
    }

    public BCDSTU4145PublicKey(String str, t tVar, ECParameterSpec eCParameterSpec) {
        this.algorithm = "DSTU4145";
        n nVarB = tVar.b();
        this.algorithm = str;
        this.ecPublicKey = tVar;
        if (eCParameterSpec == null) {
            this.ecSpec = createSpec(zi0.b.b(nVarB.a(), nVarB.f()), nVarB);
        } else {
            this.ecSpec = eCParameterSpec;
        }
    }

    public BCDSTU4145PublicKey(ECPublicKeySpec eCPublicKeySpec) {
        this.algorithm = "DSTU4145";
        ECParameterSpec params = eCPublicKeySpec.getParams();
        this.ecSpec = params;
        this.ecPublicKey = new t(zi0.b.e(params, eCPublicKeySpec.getW(), false), zi0.b.l(null, this.ecSpec));
    }

    public BCDSTU4145PublicKey(BCDSTU4145PublicKey bCDSTU4145PublicKey) {
        this.algorithm = "DSTU4145";
        this.ecPublicKey = bCDSTU4145PublicKey.ecPublicKey;
        this.ecSpec = bCDSTU4145PublicKey.ecSpec;
        this.withCompression = bCDSTU4145PublicKey.withCompression;
        this.dstuParams = bCDSTU4145PublicKey.dstuParams;
    }
}
