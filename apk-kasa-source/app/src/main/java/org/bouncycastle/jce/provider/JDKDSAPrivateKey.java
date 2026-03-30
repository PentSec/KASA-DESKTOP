package org.bouncycastle.jce.provider;

import ai0.h;
import ii0.j;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.interfaces.DSAParams;
import java.security.interfaces.DSAPrivateKey;
import java.security.spec.DSAParameterSpec;
import java.security.spec.DSAPrivateKeySpec;
import java.util.Enumeration;
import ji0.p;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.m;
import vi0.k;
import zi0.f;

/* JADX INFO: loaded from: classes8.dex */
public class JDKDSAPrivateKey implements DSAPrivateKey, fj0.b {
    private static final long serialVersionUID = -4677259546958385734L;
    private f attrCarrier = new f();
    DSAParams dsaSpec;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    BigInteger f85301x;

    protected JDKDSAPrivateKey() {
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        this.f85301x = (BigInteger) objectInputStream.readObject();
        this.dsaSpec = new DSAParameterSpec((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject());
        f fVar = new f();
        this.attrCarrier = fVar;
        fVar.a(objectInputStream);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeObject(this.f85301x);
        objectOutputStream.writeObject(this.dsaSpec.getP());
        objectOutputStream.writeObject(this.dsaSpec.getQ());
        objectOutputStream.writeObject(this.dsaSpec.getG());
        this.attrCarrier.b(objectOutputStream);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DSAPrivateKey)) {
            return false;
        }
        DSAPrivateKey dSAPrivateKey = (DSAPrivateKey) obj;
        return getX().equals(dSAPrivateKey.getX()) && getParams().getG().equals(dSAPrivateKey.getParams().getG()) && getParams().getP().equals(dSAPrivateKey.getParams().getP()) && getParams().getQ().equals(dSAPrivateKey.getParams().getQ());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "DSA";
    }

    @Override // fj0.b
    public ASN1Encodable getBagAttribute(m mVar) {
        return this.attrCarrier.getBagAttribute(mVar);
    }

    @Override // fj0.b
    public Enumeration getBagAttributeKeys() {
        return this.attrCarrier.getBagAttributeKeys();
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return new h(new ii0.a(p.I3, new j(this.dsaSpec.getP(), this.dsaSpec.getQ(), this.dsaSpec.getG())), new org.bouncycastle.asn1.j(getX())).f("DER");
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    @Override // java.security.interfaces.DSAKey
    public DSAParams getParams() {
        return this.dsaSpec;
    }

    @Override // java.security.interfaces.DSAPrivateKey
    public BigInteger getX() {
        return this.f85301x;
    }

    public int hashCode() {
        return ((getX().hashCode() ^ getParams().getG().hashCode()) ^ getParams().getP().hashCode()) ^ getParams().getQ().hashCode();
    }

    @Override // fj0.b
    public void setBagAttribute(m mVar, ASN1Encodable aSN1Encodable) {
        this.attrCarrier.setBagAttribute(mVar, aSN1Encodable);
    }

    JDKDSAPrivateKey(h hVar) throws IOException {
        j jVarH = j.h(hVar.i().j());
        this.f85301x = org.bouncycastle.asn1.j.n(hVar.l()).q();
        this.dsaSpec = new DSAParameterSpec(jVarH.i(), jVarH.j(), jVarH.g());
    }

    JDKDSAPrivateKey(DSAPrivateKey dSAPrivateKey) {
        this.f85301x = dSAPrivateKey.getX();
        this.dsaSpec = dSAPrivateKey.getParams();
    }

    JDKDSAPrivateKey(DSAPrivateKeySpec dSAPrivateKeySpec) {
        this.f85301x = dSAPrivateKeySpec.getX();
        this.dsaSpec = new DSAParameterSpec(dSAPrivateKeySpec.getP(), dSAPrivateKeySpec.getQ(), dSAPrivateKeySpec.getG());
    }

    JDKDSAPrivateKey(k kVar) {
        this.f85301x = kVar.c();
        this.dsaSpec = new DSAParameterSpec(kVar.b().b(), kVar.b().c(), kVar.b().a());
    }
}
