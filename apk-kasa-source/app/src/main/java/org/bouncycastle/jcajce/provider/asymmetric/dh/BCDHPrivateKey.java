package org.bouncycastle.jcajce.provider.asymmetric.dh;

import ai0.g;
import ai0.h;
import fj0.b;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.util.Enumeration;
import javax.crypto.interfaces.DHPrivateKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPrivateKeySpec;
import ji0.d;
import ji0.p;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.m;
import org.bouncycastle.asn1.q;
import vi0.e;
import zi0.f;

/* JADX INFO: loaded from: classes8.dex */
public class BCDHPrivateKey implements DHPrivateKey, b {
    static final long serialVersionUID = 311058815616901812L;
    private transient f attrCarrier = new f();
    private transient vi0.f dhPrivateKey;
    private transient DHParameterSpec dhSpec;
    private transient h info;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private BigInteger f85259x;

    protected BCDHPrivateKey() {
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.dhSpec = new DHParameterSpec((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject(), objectInputStream.readInt());
        this.info = null;
        this.attrCarrier = new f();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.dhSpec.getP());
        objectOutputStream.writeObject(this.dhSpec.getG());
        objectOutputStream.writeInt(this.dhSpec.getL());
    }

    vi0.f engineGetKeyParameters() {
        vi0.f fVar = this.dhPrivateKey;
        if (fVar != null) {
            return fVar;
        }
        DHParameterSpec dHParameterSpec = this.dhSpec;
        return dHParameterSpec instanceof cj0.a ? new vi0.f(this.f85259x, ((cj0.a) dHParameterSpec).a()) : new vi0.f(this.f85259x, new e(dHParameterSpec.getP(), this.dhSpec.getG(), null, this.dhSpec.getL()));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DHPrivateKey)) {
            return false;
        }
        DHPrivateKey dHPrivateKey = (DHPrivateKey) obj;
        return getX().equals(dHPrivateKey.getX()) && getParams().getG().equals(dHPrivateKey.getParams().getG()) && getParams().getP().equals(dHPrivateKey.getParams().getP()) && getParams().getL() == dHPrivateKey.getParams().getL();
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
        h hVar;
        try {
            h hVar2 = this.info;
            if (hVar2 != null) {
                return hVar2.f("DER");
            }
            DHParameterSpec dHParameterSpec = this.dhSpec;
            if (!(dHParameterSpec instanceof cj0.a) || ((cj0.a) dHParameterSpec).b() == null) {
                hVar = new h(new ii0.a(g.T, new ai0.e(this.dhSpec.getP(), this.dhSpec.getG(), this.dhSpec.getL()).c()), new j(getX()));
            } else {
                e eVarA = ((cj0.a) this.dhSpec).a();
                vi0.h hVarH = eVarA.h();
                hVar = new h(new ii0.a(p.P3, new d(eVarA.f(), eVarA.b(), eVarA.g(), eVarA.c(), hVarH != null ? new ji0.f(hVarH.b(), hVarH.a()) : null).c()), new j(getX()));
            }
            return hVar.f("DER");
        } catch (Exception unused) {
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
        return this.f85259x;
    }

    public int hashCode() {
        return ((getX().hashCode() ^ getParams().getG().hashCode()) ^ getParams().getP().hashCode()) ^ getParams().getL();
    }

    @Override // fj0.b
    public void setBagAttribute(m mVar, ASN1Encodable aSN1Encodable) {
        this.attrCarrier.setBagAttribute(mVar, aSN1Encodable);
    }

    public String toString() {
        return a.b("DH", this.f85259x, new e(this.dhSpec.getP(), this.dhSpec.getG()));
    }

    public BCDHPrivateKey(h hVar) throws IOException {
        vi0.f fVar;
        q qVarN = q.n(hVar.i().j());
        j jVar = (j) hVar.l();
        m mVarG = hVar.i().g();
        this.info = hVar;
        this.f85259x = jVar.q();
        if (mVarG.equals(g.T)) {
            ai0.e eVarH = ai0.e.h(qVarN);
            if (eVarH.i() != null) {
                this.dhSpec = new DHParameterSpec(eVarH.j(), eVarH.g(), eVarH.i().intValue());
                fVar = new vi0.f(this.f85259x, new e(eVarH.j(), eVarH.g(), null, eVarH.i().intValue()));
            } else {
                this.dhSpec = new DHParameterSpec(eVarH.j(), eVarH.g());
                fVar = new vi0.f(this.f85259x, new e(eVarH.j(), eVarH.g()));
            }
        } else {
            if (!mVarG.equals(p.P3)) {
                throw new IllegalArgumentException("unknown algorithm type: " + mVarG);
            }
            d dVarH = d.h(qVarN);
            this.dhSpec = new cj0.a(dVarH.k(), dVarH.l(), dVarH.g(), dVarH.i(), 0);
            fVar = new vi0.f(this.f85259x, new e(dVarH.k(), dVarH.g(), dVarH.l(), dVarH.i(), null));
        }
        this.dhPrivateKey = fVar;
    }

    BCDHPrivateKey(DHPrivateKey dHPrivateKey) {
        this.f85259x = dHPrivateKey.getX();
        this.dhSpec = dHPrivateKey.getParams();
    }

    BCDHPrivateKey(DHPrivateKeySpec dHPrivateKeySpec) {
        this.f85259x = dHPrivateKeySpec.getX();
        this.dhSpec = new DHParameterSpec(dHPrivateKeySpec.getP(), dHPrivateKeySpec.getG());
    }

    BCDHPrivateKey(vi0.f fVar) {
        this.f85259x = fVar.c();
        this.dhSpec = new cj0.a(fVar.b());
    }
}
