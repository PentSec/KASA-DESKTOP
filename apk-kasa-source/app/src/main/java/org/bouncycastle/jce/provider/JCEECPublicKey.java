package org.bouncycastle.jce.provider;

import gj0.f;
import hj0.h;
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
import ji0.j;
import ji0.l;
import ji0.o;
import ji0.p;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.k;
import org.bouncycastle.asn1.l0;
import org.bouncycastle.asn1.m;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.t0;
import org.bouncycastle.asn1.v0;
import org.bouncycastle.util.i;
import ph0.e;
import vi0.n;
import vi0.t;

/* JADX INFO: loaded from: classes8.dex */
public class JCEECPublicKey implements ECPublicKey, org.bouncycastle.jce.interfaces.ECPublicKey {
    private String algorithm;
    private ECParameterSpec ecSpec;
    private e gostParams;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private h f85298q;
    private boolean withCompression;

    JCEECPublicKey(w wVar) {
        this.algorithm = "EC";
        populateFromPubKeyInfo(wVar);
    }

    private ECParameterSpec createSpec(EllipticCurve ellipticCurve, n nVar) {
        return new ECParameterSpec(ellipticCurve, zi0.b.f(nVar.b()), nVar.e(), nVar.c().intValue());
    }

    private void extractBytes(byte[] bArr, int i11, BigInteger bigInteger) {
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray.length < 32) {
            byte[] bArr2 = new byte[32];
            System.arraycopy(byteArray, 0, bArr2, 32 - byteArray.length, byteArray.length);
            byteArray = bArr2;
        }
        for (int i12 = 0; i12 != 32; i12++) {
            bArr[i11 + i12] = byteArray[(byteArray.length - 1) - i12];
        }
    }

    private void populateFromPubKeyInfo(w wVar) {
        hj0.d dVarG;
        ECParameterSpec eCParameterSpec;
        byte[] bArrP;
        org.bouncycastle.asn1.n v0Var;
        byte b11;
        if (wVar.h().g().equals(ph0.a.f86561m)) {
            l0 l0VarJ = wVar.j();
            this.algorithm = "ECGOST3410";
            try {
                byte[] bArrP2 = ((org.bouncycastle.asn1.n) ASN1Primitive.j(l0VarJ.p())).p();
                byte[] bArr = new byte[65];
                bArr[0] = 4;
                for (int i11 = 1; i11 <= 32; i11++) {
                    bArr[i11] = bArrP2[32 - i11];
                    bArr[i11 + 32] = bArrP2[64 - i11];
                }
                e eVar = new e((q) wVar.h().j());
                this.gostParams = eVar;
                gj0.b bVarA = ej0.a.a(ph0.b.c(eVar.j()));
                hj0.d dVarA = bVarA.a();
                EllipticCurve ellipticCurveB = zi0.b.b(dVarA, bVarA.e());
                this.f85298q = dVarA.k(bArr);
                this.ecSpec = new gj0.c(ph0.b.c(this.gostParams.j()), ellipticCurveB, zi0.b.f(bVarA.b()), bVarA.d(), bVarA.c());
                return;
            } catch (IOException unused) {
                throw new IllegalArgumentException("error recovering public key");
            }
        }
        ji0.h hVar = new ji0.h((ASN1Primitive) wVar.h().j());
        if (hVar.j()) {
            m mVar = (m) hVar.h();
            j jVarG = zi0.c.g(mVar);
            dVarG = jVarG.g();
            eCParameterSpec = new gj0.c(zi0.c.d(mVar), zi0.b.b(dVarG, jVarG.l()), zi0.b.f(jVarG.h()), jVarG.k(), jVarG.i());
        } else {
            if (hVar.i()) {
                this.ecSpec = null;
                dVarG = BouncyCastleProvider.CONFIGURATION.a().a();
                bArrP = wVar.j().p();
                v0Var = new v0(bArrP);
                if (bArrP[0] == 4 && bArrP[1] == bArrP.length - 2 && (((b11 = bArrP[2]) == 2 || b11 == 3) && new o().a(dVarG) >= bArrP.length - 3)) {
                    try {
                        v0Var = (org.bouncycastle.asn1.n) ASN1Primitive.j(bArrP);
                    } catch (IOException unused2) {
                        throw new IllegalArgumentException("error recovering public key");
                    }
                }
                this.f85298q = new l(dVarG, v0Var).g();
            }
            j jVarJ = j.j(hVar.h());
            dVarG = jVarJ.g();
            eCParameterSpec = new ECParameterSpec(zi0.b.b(dVarG, jVarJ.l()), zi0.b.f(jVarJ.h()), jVarJ.k(), jVarJ.i().intValue());
        }
        this.ecSpec = eCParameterSpec;
        bArrP = wVar.j().p();
        v0Var = new v0(bArrP);
        if (bArrP[0] == 4) {
            v0Var = (org.bouncycastle.asn1.n) ASN1Primitive.j(bArrP);
        }
        this.f85298q = new l(dVarG, v0Var).g();
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        populateFromPubKeyInfo(w.i(ASN1Primitive.j((byte[]) objectInputStream.readObject())));
        this.algorithm = (String) objectInputStream.readObject();
        this.withCompression = objectInputStream.readBoolean();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeObject(getEncoded());
        objectOutputStream.writeObject(this.algorithm);
        objectOutputStream.writeBoolean(this.withCompression);
    }

    public h engineGetQ() {
        return this.f85298q;
    }

    gj0.d engineGetSpec() {
        ECParameterSpec eCParameterSpec = this.ecSpec;
        return eCParameterSpec != null ? zi0.b.g(eCParameterSpec, this.withCompression) : BouncyCastleProvider.CONFIGURATION.a();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof JCEECPublicKey)) {
            return false;
        }
        JCEECPublicKey jCEECPublicKey = (JCEECPublicKey) obj;
        return engineGetQ().e(jCEECPublicKey.engineGetQ()) && engineGetSpec().equals(jCEECPublicKey.engineGetSpec());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return this.algorithm;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        ji0.h hVar;
        w wVar;
        ASN1Encodable hVar2;
        if (this.algorithm.equals("ECGOST3410")) {
            ASN1Encodable aSN1Encodable = this.gostParams;
            if (aSN1Encodable == null) {
                ECParameterSpec eCParameterSpec = this.ecSpec;
                if (eCParameterSpec instanceof gj0.c) {
                    hVar2 = new e(ph0.b.d(((gj0.c) eCParameterSpec).a()), ph0.a.f86564p);
                } else {
                    hj0.d dVarA = zi0.b.a(eCParameterSpec.getCurve());
                    hVar2 = new ji0.h(new j(dVarA, zi0.b.d(dVarA, this.ecSpec.getGenerator(), this.withCompression), this.ecSpec.getOrder(), BigInteger.valueOf(this.ecSpec.getCofactor()), this.ecSpec.getCurve().getSeed()));
                }
                aSN1Encodable = hVar2;
            }
            BigInteger bigIntegerT = this.f85298q.f().t();
            BigInteger bigIntegerT2 = this.f85298q.g().t();
            byte[] bArr = new byte[64];
            extractBytes(bArr, 0, bigIntegerT);
            extractBytes(bArr, 32, bigIntegerT2);
            try {
                wVar = new w(new ii0.a(ph0.a.f86561m, aSN1Encodable), new v0(bArr));
            } catch (IOException unused) {
                return null;
            }
        } else {
            ECParameterSpec eCParameterSpec2 = this.ecSpec;
            if (eCParameterSpec2 instanceof gj0.c) {
                m mVarH = zi0.c.h(((gj0.c) eCParameterSpec2).a());
                if (mVarH == null) {
                    mVarH = new m(((gj0.c) this.ecSpec).a());
                }
                hVar = new ji0.h(mVarH);
            } else if (eCParameterSpec2 == null) {
                hVar = new ji0.h((k) t0.f84956a);
            } else {
                hj0.d dVarA2 = zi0.b.a(eCParameterSpec2.getCurve());
                hVar = new ji0.h(new j(dVarA2, zi0.b.d(dVarA2, this.ecSpec.getGenerator(), this.withCompression), this.ecSpec.getOrder(), BigInteger.valueOf(this.ecSpec.getCofactor()), this.ecSpec.getCurve().getSeed()));
            }
            wVar = new w(new ii0.a(p.W2, hVar), ((org.bouncycastle.asn1.n) new l(engineGetQ().i().h(getQ().f().t(), getQ().g().t(), this.withCompression)).c()).p());
        }
        return zi0.e.d(wVar);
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
    public h getQ() {
        return this.ecSpec == null ? this.f85298q.k() : this.f85298q;
    }

    @Override // java.security.interfaces.ECPublicKey
    public ECPoint getW() {
        return zi0.b.f(this.f85298q);
    }

    public int hashCode() {
        return engineGetQ().hashCode() ^ engineGetSpec().hashCode();
    }

    public void setPointFormat(String str) {
        this.withCompression = !"UNCOMPRESSED".equalsIgnoreCase(str);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        String strD = i.d();
        stringBuffer.append("EC Public Key");
        stringBuffer.append(strD);
        stringBuffer.append("            X: ");
        stringBuffer.append(this.f85298q.f().t().toString(16));
        stringBuffer.append(strD);
        stringBuffer.append("            Y: ");
        stringBuffer.append(this.f85298q.g().t().toString(16));
        stringBuffer.append(strD);
        return stringBuffer.toString();
    }

    public JCEECPublicKey(String str, f fVar) {
        this.algorithm = str;
        throw null;
    }

    public JCEECPublicKey(String str, ECPublicKeySpec eCPublicKeySpec) {
        this.algorithm = str;
        ECParameterSpec params = eCPublicKeySpec.getParams();
        this.ecSpec = params;
        this.f85298q = zi0.b.e(params, eCPublicKeySpec.getW(), false);
    }

    public JCEECPublicKey(String str, JCEECPublicKey jCEECPublicKey) {
        this.algorithm = str;
        this.f85298q = jCEECPublicKey.f85298q;
        this.ecSpec = jCEECPublicKey.ecSpec;
        this.withCompression = jCEECPublicKey.withCompression;
        this.gostParams = jCEECPublicKey.gostParams;
    }

    public JCEECPublicKey(String str, t tVar) {
        this.algorithm = str;
        this.f85298q = tVar.c();
        this.ecSpec = null;
    }

    public JCEECPublicKey(String str, t tVar, gj0.d dVar) {
        this.algorithm = "EC";
        n nVarB = tVar.b();
        this.algorithm = str;
        this.f85298q = tVar.c();
        this.ecSpec = dVar == null ? createSpec(zi0.b.b(nVarB.a(), nVarB.f()), nVarB) : zi0.b.h(zi0.b.b(dVar.a(), dVar.e()), dVar);
    }

    public JCEECPublicKey(String str, t tVar, ECParameterSpec eCParameterSpec) {
        this.algorithm = "EC";
        n nVarB = tVar.b();
        this.algorithm = str;
        this.f85298q = tVar.c();
        if (eCParameterSpec == null) {
            this.ecSpec = createSpec(zi0.b.b(nVarB.a(), nVarB.f()), nVarB);
        } else {
            this.ecSpec = eCParameterSpec;
        }
    }

    public JCEECPublicKey(ECPublicKey eCPublicKey) {
        this.algorithm = "EC";
        this.algorithm = eCPublicKey.getAlgorithm();
        ECParameterSpec params = eCPublicKey.getParams();
        this.ecSpec = params;
        this.f85298q = zi0.b.e(params, eCPublicKey.getW(), false);
    }
}
