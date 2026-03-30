package org.bouncycastle.jcajce.provider.asymmetric.ec;

import fj0.b;
import gj0.d;
import gj0.e;
import hj0.h;
import ii0.w;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.interfaces.ECPrivateKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPrivateKeySpec;
import java.util.Enumeration;
import ji0.p;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.l0;
import org.bouncycastle.asn1.m;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import vi0.n;
import vi0.s;
import zi0.c;
import zi0.f;

/* JADX INFO: loaded from: classes8.dex */
public class BCECPrivateKey implements ECPrivateKey, org.bouncycastle.jce.interfaces.ECPrivateKey, b {
    static final long serialVersionUID = 994553197664784084L;
    private String algorithm;
    private transient f attrCarrier;
    private transient aj0.b configuration;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private transient BigInteger f85265d;
    private transient ECParameterSpec ecSpec;
    private transient l0 publicKey;
    private boolean withCompression;

    protected BCECPrivateKey() {
        this.algorithm = "EC";
        this.attrCarrier = new f();
    }

    private h calculateQ(d dVar) {
        return dVar.b().y(this.f85265d).A();
    }

    private l0 getPublicKeyDetails(BCECPublicKey bCECPublicKey) {
        try {
            return w.i(ASN1Primitive.j(bCECPublicKey.getEncoded())).j();
        } catch (IOException unused) {
            return null;
        }
    }

    private void populateFromPrivKeyInfo(ai0.h hVar) throws IOException {
        ji0.h hVarG = ji0.h.g(hVar.i().j());
        this.ecSpec = zi0.b.i(hVarG, zi0.b.k(this.configuration, hVarG));
        ASN1Encodable aSN1EncodableL = hVar.l();
        if (aSN1EncodableL instanceof j) {
            this.f85265d = j.n(aSN1EncodableL).q();
            return;
        }
        ci0.a aVarG = ci0.a.g(aSN1EncodableL);
        this.f85265d = aVarG.h();
        this.publicKey = aVarG.k();
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        byte[] bArr = (byte[]) objectInputStream.readObject();
        this.configuration = BouncyCastleProvider.CONFIGURATION;
        populateFromPrivKeyInfo(ai0.h.h(ASN1Primitive.j(bArr)));
        this.attrCarrier = new f();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    d engineGetSpec() {
        ECParameterSpec eCParameterSpec = this.ecSpec;
        return eCParameterSpec != null ? zi0.b.g(eCParameterSpec, this.withCompression) : this.configuration.a();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BCECPrivateKey)) {
            return false;
        }
        BCECPrivateKey bCECPrivateKey = (BCECPrivateKey) obj;
        return getD().equals(bCECPrivateKey.getD()) && engineGetSpec().equals(bCECPrivateKey.engineGetSpec());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return this.algorithm;
    }

    @Override // fj0.b
    public ASN1Encodable getBagAttribute(m mVar) {
        return this.attrCarrier.getBagAttribute(mVar);
    }

    @Override // fj0.b
    public Enumeration getBagAttributeKeys() {
        return this.attrCarrier.getBagAttributeKeys();
    }

    @Override // org.bouncycastle.jce.interfaces.ECPrivateKey
    public BigInteger getD() {
        return this.f85265d;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        ji0.h hVarA = a.a(this.ecSpec, this.withCompression);
        ECParameterSpec eCParameterSpec = this.ecSpec;
        int i11 = eCParameterSpec == null ? c.i(this.configuration, null, getS()) : c.i(this.configuration, eCParameterSpec.getOrder(), getS());
        try {
            return new ai0.h(new ii0.a(p.W2, hVarA), this.publicKey != null ? new ci0.a(i11, getS(), this.publicKey, hVarA) : new ci0.a(i11, getS(), hVarA)).f("DER");
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    @Override // org.bouncycastle.jce.interfaces.ECPrivateKey
    public d getParameters() {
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

    @Override // java.security.interfaces.ECPrivateKey
    public BigInteger getS() {
        return this.f85265d;
    }

    public int hashCode() {
        return getD().hashCode() ^ engineGetSpec().hashCode();
    }

    @Override // fj0.b
    public void setBagAttribute(m mVar, ASN1Encodable aSN1Encodable) {
        this.attrCarrier.setBagAttribute(mVar, aSN1Encodable);
    }

    public void setPointFormat(String str) {
        this.withCompression = !"UNCOMPRESSED".equalsIgnoreCase(str);
    }

    public String toString() {
        return c.j("EC", this.f85265d, engineGetSpec());
    }

    BCECPrivateKey(String str, ai0.h hVar, aj0.b bVar) throws IOException {
        this.algorithm = "EC";
        this.attrCarrier = new f();
        this.algorithm = str;
        this.configuration = bVar;
        populateFromPrivKeyInfo(hVar);
    }

    public BCECPrivateKey(String str, e eVar, aj0.b bVar) {
        this.algorithm = "EC";
        this.attrCarrier = new f();
        this.algorithm = str;
        throw null;
    }

    public BCECPrivateKey(String str, ECPrivateKeySpec eCPrivateKeySpec, aj0.b bVar) {
        this.algorithm = "EC";
        this.attrCarrier = new f();
        this.algorithm = str;
        this.f85265d = eCPrivateKeySpec.getS();
        this.ecSpec = eCPrivateKeySpec.getParams();
        this.configuration = bVar;
    }

    public BCECPrivateKey(String str, BCECPrivateKey bCECPrivateKey) {
        this.algorithm = "EC";
        this.attrCarrier = new f();
        this.algorithm = str;
        this.f85265d = bCECPrivateKey.f85265d;
        this.ecSpec = bCECPrivateKey.ecSpec;
        this.withCompression = bCECPrivateKey.withCompression;
        this.attrCarrier = bCECPrivateKey.attrCarrier;
        this.publicKey = bCECPrivateKey.publicKey;
        this.configuration = bCECPrivateKey.configuration;
    }

    public BCECPrivateKey(String str, s sVar, aj0.b bVar) {
        this.algorithm = "EC";
        this.attrCarrier = new f();
        this.algorithm = str;
        this.f85265d = sVar.c();
        this.ecSpec = null;
        this.configuration = bVar;
    }

    public BCECPrivateKey(String str, s sVar, BCECPublicKey bCECPublicKey, d dVar, aj0.b bVar) {
        this.algorithm = "EC";
        this.attrCarrier = new f();
        this.algorithm = str;
        this.f85265d = sVar.c();
        this.configuration = bVar;
        if (dVar == null) {
            n nVarB = sVar.b();
            this.ecSpec = new ECParameterSpec(zi0.b.b(nVarB.a(), nVarB.f()), zi0.b.f(nVarB.b()), nVarB.e(), nVarB.c().intValue());
        } else {
            this.ecSpec = zi0.b.h(zi0.b.b(dVar.a(), dVar.e()), dVar);
        }
        try {
            this.publicKey = getPublicKeyDetails(bCECPublicKey);
        } catch (Exception unused) {
            this.publicKey = null;
        }
    }

    public BCECPrivateKey(String str, s sVar, BCECPublicKey bCECPublicKey, ECParameterSpec eCParameterSpec, aj0.b bVar) {
        this.algorithm = "EC";
        this.attrCarrier = new f();
        this.algorithm = str;
        this.f85265d = sVar.c();
        this.configuration = bVar;
        if (eCParameterSpec == null) {
            n nVarB = sVar.b();
            eCParameterSpec = new ECParameterSpec(zi0.b.b(nVarB.a(), nVarB.f()), zi0.b.f(nVarB.b()), nVarB.e(), nVarB.c().intValue());
        }
        this.ecSpec = eCParameterSpec;
        this.publicKey = getPublicKeyDetails(bCECPublicKey);
    }

    public BCECPrivateKey(ECPrivateKey eCPrivateKey, aj0.b bVar) {
        this.algorithm = "EC";
        this.attrCarrier = new f();
        this.f85265d = eCPrivateKey.getS();
        this.algorithm = eCPrivateKey.getAlgorithm();
        this.ecSpec = eCPrivateKey.getParams();
        this.configuration = bVar;
    }
}
