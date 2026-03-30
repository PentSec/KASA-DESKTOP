package org.bouncycastle.jcajce.provider.asymmetric.ecgost12;

import aj0.b;
import bi0.a;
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
import org.bouncycastle.asn1.v0;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import ph0.e;
import vi0.n;
import vi0.o;
import vi0.t;
import zi0.c;

/* JADX INFO: loaded from: classes8.dex */
public class BCECGOST3410_2012PublicKey implements ECPublicKey, org.bouncycastle.jce.interfaces.ECPublicKey {
    static final long serialVersionUID = 7026240464295649314L;
    private String algorithm;
    private transient t ecPublicKey;
    private transient ECParameterSpec ecSpec;
    private transient e gostParams;
    private boolean withCompression;

    public BCECGOST3410_2012PublicKey(f fVar, b bVar) {
        this.algorithm = "ECGOST3410-2012";
        throw null;
    }

    private ECParameterSpec createSpec(EllipticCurve ellipticCurve, n nVar) {
        return new ECParameterSpec(ellipticCurve, zi0.b.f(nVar.b()), nVar.e(), nVar.c().intValue());
    }

    private void extractBytes(byte[] bArr, int i11, int i12, BigInteger bigInteger) {
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray.length < i11) {
            byte[] bArr2 = new byte[i11];
            System.arraycopy(byteArray, 0, bArr2, i11 - byteArray.length, byteArray.length);
            byteArray = bArr2;
        }
        for (int i13 = 0; i13 != i11; i13++) {
            bArr[i12 + i13] = byteArray[(byteArray.length - 1) - i13];
        }
    }

    private void populateFromPubKeyInfo(w wVar) {
        m mVarG = wVar.g().g();
        l0 l0VarJ = wVar.j();
        this.algorithm = "ECGOST3410-2012";
        try {
            byte[] bArrP = ((org.bouncycastle.asn1.n) ASN1Primitive.j(l0VarJ.p())).p();
            int i11 = mVarG.equals(a.f1295h) ? 64 : 32;
            int i12 = i11 * 2;
            byte[] bArr = new byte[i12 + 1];
            bArr[0] = 4;
            for (int i13 = 1; i13 <= i11; i13++) {
                bArr[i13] = bArrP[i11 - i13];
                bArr[i13 + i11] = bArrP[i12 - i13];
            }
            e eVarI = e.i(wVar.g().j());
            this.gostParams = eVarI;
            gj0.b bVarA = ej0.a.a(ph0.b.c(eVarI.j()));
            d dVarA = bVarA.a();
            EllipticCurve ellipticCurveB = zi0.b.b(dVarA, bVarA.e());
            this.ecPublicKey = new t(dVarA.k(bArr), c.e(null, bVarA));
            this.ecSpec = new gj0.c(ph0.b.c(this.gostParams.j()), ellipticCurveB, zi0.b.f(bVarA.b()), bVarA.d(), bVarA.c());
        } catch (IOException unused) {
            throw new IllegalArgumentException("error recovering public key");
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        populateFromPubKeyInfo(w.i(ASN1Primitive.j((byte[]) objectInputStream.readObject())));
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
        if (!(obj instanceof BCECGOST3410_2012PublicKey)) {
            return false;
        }
        BCECGOST3410_2012PublicKey bCECGOST3410_2012PublicKey = (BCECGOST3410_2012PublicKey) obj;
        return this.ecPublicKey.c().e(bCECGOST3410_2012PublicKey.ecPublicKey.c()) && engineGetSpec().equals(bCECGOST3410_2012PublicKey.engineGetSpec());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return this.algorithm;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        m mVar;
        int i11;
        ASN1Encodable hVar;
        e eVar;
        BigInteger bigIntegerT = this.ecPublicKey.c().f().t();
        BigInteger bigIntegerT2 = this.ecPublicKey.c().g().t();
        boolean z11 = bigIntegerT.bitLength() > 256;
        e gostParams = getGostParams();
        ASN1Encodable aSN1Encodable = gostParams;
        if (gostParams == null) {
            ECParameterSpec eCParameterSpec = this.ecSpec;
            if (eCParameterSpec instanceof gj0.c) {
                m mVarD = ph0.b.d(((gj0.c) eCParameterSpec).a());
                if (z11) {
                    hVar = eVar;
                    eVar = new e(mVarD, a.f1291d);
                } else {
                    hVar = eVar;
                    eVar = new e(mVarD, a.f1290c);
                }
            } else {
                d dVarA = zi0.b.a(eCParameterSpec.getCurve());
                hVar = new h(new j(dVarA, zi0.b.d(dVarA, this.ecSpec.getGenerator(), this.withCompression), this.ecSpec.getOrder(), BigInteger.valueOf(this.ecSpec.getCofactor()), this.ecSpec.getCurve().getSeed()));
            }
            aSN1Encodable = hVar;
        }
        int i12 = 64;
        if (z11) {
            mVar = a.f1295h;
            i11 = 64;
            i12 = 128;
        } else {
            mVar = a.f1294g;
            i11 = 32;
        }
        byte[] bArr = new byte[i12];
        int i13 = i12 / 2;
        extractBytes(bArr, i13, 0, bigIntegerT);
        extractBytes(bArr, i13, i11, bigIntegerT2);
        try {
            return zi0.e.d(new w(new ii0.a(mVar, aSN1Encodable), new v0(bArr)));
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public e getGostParams() {
        if (this.gostParams == null && (this.ecSpec instanceof gj0.c)) {
            this.gostParams = this.ecPublicKey.c().f().t().bitLength() > 256 ? new e(ph0.b.d(((gj0.c) this.ecSpec).a()), a.f1291d) : new e(ph0.b.d(((gj0.c) this.ecSpec).a()), a.f1290c);
        }
        return this.gostParams;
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
        return this.ecSpec == null ? this.ecPublicKey.c().k() : this.ecPublicKey.c();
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
        return c.k(this.algorithm, this.ecPublicKey.c(), engineGetSpec());
    }

    BCECGOST3410_2012PublicKey(w wVar) {
        this.algorithm = "ECGOST3410-2012";
        populateFromPubKeyInfo(wVar);
    }

    public BCECGOST3410_2012PublicKey(String str, t tVar) {
        this.algorithm = str;
        this.ecPublicKey = tVar;
        this.ecSpec = null;
    }

    public BCECGOST3410_2012PublicKey(String str, t tVar, gj0.d dVar) {
        this.algorithm = "ECGOST3410-2012";
        n nVarB = tVar.b();
        this.algorithm = str;
        this.ecPublicKey = tVar;
        this.ecSpec = dVar == null ? createSpec(zi0.b.b(nVarB.a(), nVarB.f()), nVarB) : zi0.b.h(zi0.b.b(dVar.a(), dVar.e()), dVar);
    }

    public BCECGOST3410_2012PublicKey(String str, t tVar, ECParameterSpec eCParameterSpec) {
        this.algorithm = "ECGOST3410-2012";
        n nVarB = tVar.b();
        this.algorithm = str;
        this.ecPublicKey = tVar;
        if (nVarB instanceof o) {
            o oVar = (o) nVarB;
            this.gostParams = new e(oVar.k(), oVar.i(), oVar.j());
        }
        if (eCParameterSpec == null) {
            this.ecSpec = createSpec(zi0.b.b(nVarB.a(), nVarB.f()), nVarB);
        } else {
            this.ecSpec = eCParameterSpec;
        }
    }

    public BCECGOST3410_2012PublicKey(ECPublicKey eCPublicKey) {
        this.algorithm = "ECGOST3410-2012";
        this.algorithm = eCPublicKey.getAlgorithm();
        ECParameterSpec params = eCPublicKey.getParams();
        this.ecSpec = params;
        this.ecPublicKey = new t(zi0.b.e(params, eCPublicKey.getW(), false), zi0.b.l(null, eCPublicKey.getParams()));
    }

    public BCECGOST3410_2012PublicKey(ECPublicKeySpec eCPublicKeySpec) {
        this.algorithm = "ECGOST3410-2012";
        ECParameterSpec params = eCPublicKeySpec.getParams();
        this.ecSpec = params;
        this.ecPublicKey = new t(zi0.b.e(params, eCPublicKeySpec.getW(), false), zi0.b.l(null, eCPublicKeySpec.getParams()));
    }

    public BCECGOST3410_2012PublicKey(BCECGOST3410_2012PublicKey bCECGOST3410_2012PublicKey) {
        this.algorithm = "ECGOST3410-2012";
        this.ecPublicKey = bCECGOST3410_2012PublicKey.ecPublicKey;
        this.ecSpec = bCECGOST3410_2012PublicKey.ecSpec;
        this.withCompression = bCECGOST3410_2012PublicKey.withCompression;
        this.gostParams = bCECGOST3410_2012PublicKey.gostParams;
    }
}
