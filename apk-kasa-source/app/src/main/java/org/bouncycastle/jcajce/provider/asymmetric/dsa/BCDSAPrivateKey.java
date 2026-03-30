package org.bouncycastle.jcajce.provider.asymmetric.dsa;

import ai0.h;
import fj0.b;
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
import org.bouncycastle.util.i;
import vi0.k;
import zi0.e;
import zi0.f;

/* JADX INFO: loaded from: classes8.dex */
public class BCDSAPrivateKey implements DSAPrivateKey, b {
    private static final long serialVersionUID = -4677259546958385734L;
    private transient f attrCarrier = new f();
    private transient DSAParams dsaSpec;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private BigInteger f85261x;

    protected BCDSAPrivateKey() {
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.dsaSpec = new DSAParameterSpec((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject());
        this.attrCarrier = new f();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.dsaSpec.getP());
        objectOutputStream.writeObject(this.dsaSpec.getQ());
        objectOutputStream.writeObject(this.dsaSpec.getG());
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
        return e.b(new ii0.a(p.I3, new j(this.dsaSpec.getP(), this.dsaSpec.getQ(), this.dsaSpec.getG()).c()), new org.bouncycastle.asn1.j(getX()));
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
        return this.f85261x;
    }

    public int hashCode() {
        return ((getX().hashCode() ^ getParams().getG().hashCode()) ^ getParams().getP().hashCode()) ^ getParams().getQ().hashCode();
    }

    @Override // fj0.b
    public void setBagAttribute(m mVar, ASN1Encodable aSN1Encodable) {
        this.attrCarrier.setBagAttribute(mVar, aSN1Encodable);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        String strD = i.d();
        BigInteger bigIntegerModPow = getParams().getG().modPow(this.f85261x, getParams().getP());
        stringBuffer.append("DSA Private Key [");
        stringBuffer.append(a.a(bigIntegerModPow, getParams()));
        stringBuffer.append("]");
        stringBuffer.append(strD);
        stringBuffer.append("            Y: ");
        stringBuffer.append(bigIntegerModPow.toString(16));
        stringBuffer.append(strD);
        return stringBuffer.toString();
    }

    public BCDSAPrivateKey(h hVar) throws IOException {
        j jVarH = j.h(hVar.i().j());
        this.f85261x = ((org.bouncycastle.asn1.j) hVar.l()).q();
        this.dsaSpec = new DSAParameterSpec(jVarH.i(), jVarH.j(), jVarH.g());
    }

    BCDSAPrivateKey(DSAPrivateKey dSAPrivateKey) {
        this.f85261x = dSAPrivateKey.getX();
        this.dsaSpec = dSAPrivateKey.getParams();
    }

    BCDSAPrivateKey(DSAPrivateKeySpec dSAPrivateKeySpec) {
        this.f85261x = dSAPrivateKeySpec.getX();
        this.dsaSpec = new DSAParameterSpec(dSAPrivateKeySpec.getP(), dSAPrivateKeySpec.getQ(), dSAPrivateKeySpec.getG());
    }

    BCDSAPrivateKey(k kVar) {
        this.f85261x = kVar.c();
        this.dsaSpec = new DSAParameterSpec(kVar.b().b(), kVar.b().c(), kVar.b().a());
    }
}
