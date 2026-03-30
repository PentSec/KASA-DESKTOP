package org.bouncycastle.jce.provider;

import ai0.e;
import ai0.g;
import ai0.h;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.util.Enumeration;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPrivateKeySpec;
import ji0.p;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.m;
import org.bouncycastle.asn1.q;
import zi0.f;

/* JADX INFO: loaded from: classes8.dex */
public class JCEDHPrivateKey implements DHPrivateKey, fj0.b {
    static final long serialVersionUID = 311058815616901812L;
    private fj0.b attrCarrier = new f();
    private DHParameterSpec dhSpec;
    private h info;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    BigInteger f85295x;

    protected JCEDHPrivateKey() {
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        this.f85295x = (BigInteger) objectInputStream.readObject();
        this.dhSpec = new DHParameterSpec((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject(), objectInputStream.readInt());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeObject(getX());
        objectOutputStream.writeObject(this.dhSpec.getP());
        objectOutputStream.writeObject(this.dhSpec.getG());
        objectOutputStream.writeInt(this.dhSpec.getL());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "DH";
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
            h hVar = this.info;
            return hVar != null ? hVar.f("DER") : new h(new ii0.a(g.T, new e(this.dhSpec.getP(), this.dhSpec.getG(), this.dhSpec.getL())), new j(getX())).f("DER");
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    @Override // javax.crypto.interfaces.DHKey
    public DHParameterSpec getParams() {
        return this.dhSpec;
    }

    @Override // javax.crypto.interfaces.DHPrivateKey
    public BigInteger getX() {
        return this.f85295x;
    }

    @Override // fj0.b
    public void setBagAttribute(m mVar, ASN1Encodable aSN1Encodable) {
        this.attrCarrier.setBagAttribute(mVar, aSN1Encodable);
    }

    JCEDHPrivateKey(h hVar) throws IOException {
        DHParameterSpec dHParameterSpec;
        q qVarN = q.n(hVar.i().j());
        j jVarN = j.n(hVar.l());
        m mVarG = hVar.i().g();
        this.info = hVar;
        this.f85295x = jVarN.q();
        if (mVarG.equals(g.T)) {
            e eVarH = e.h(qVarN);
            dHParameterSpec = eVarH.i() != null ? new DHParameterSpec(eVarH.j(), eVarH.g(), eVarH.i().intValue()) : new DHParameterSpec(eVarH.j(), eVarH.g());
        } else {
            if (!mVarG.equals(p.P3)) {
                throw new IllegalArgumentException("unknown algorithm type: " + mVarG);
            }
            ji0.a aVarH = ji0.a.h(qVarN);
            dHParameterSpec = new DHParameterSpec(aVarH.j().q(), aVarH.g().q());
        }
        this.dhSpec = dHParameterSpec;
    }

    JCEDHPrivateKey(DHPrivateKey dHPrivateKey) {
        this.f85295x = dHPrivateKey.getX();
        this.dhSpec = dHPrivateKey.getParams();
    }

    JCEDHPrivateKey(DHPrivateKeySpec dHPrivateKeySpec) {
        this.f85295x = dHPrivateKeySpec.getX();
        this.dhSpec = new DHParameterSpec(dHPrivateKeySpec.getP(), dHPrivateKeySpec.getG());
    }

    JCEDHPrivateKey(vi0.f fVar) {
        this.f85295x = fVar.c();
        this.dhSpec = new DHParameterSpec(fVar.b().f(), fVar.b().b(), fVar.b().d());
    }
}
