package org.bouncycastle.jcajce.provider.asymmetric.dh;

import ai0.e;
import ii0.w;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPublicKeySpec;
import ji0.d;
import ji0.f;
import ji0.p;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.m;
import org.bouncycastle.asn1.q;
import vi0.g;
import vi0.h;

/* JADX INFO: loaded from: classes8.dex */
public class BCDHPublicKey implements DHPublicKey {
    static final long serialVersionUID = -216691575254424324L;
    private transient g dhPublicKey;
    private transient DHParameterSpec dhSpec;
    private transient w info;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private BigInteger f85260y;

    public BCDHPublicKey(w wVar) {
        this.info = wVar;
        try {
            this.f85260y = ((j) wVar.k()).q();
            q qVarN = q.n(wVar.g().j());
            m mVarG = wVar.g().g();
            if (mVarG.equals(ai0.g.T) || isPKCSParam(qVarN)) {
                e eVarH = e.h(qVarN);
                this.dhSpec = eVarH.i() != null ? new DHParameterSpec(eVarH.j(), eVarH.g(), eVarH.i().intValue()) : new DHParameterSpec(eVarH.j(), eVarH.g());
                this.dhPublicKey = new g(this.f85260y, new vi0.e(this.dhSpec.getP(), this.dhSpec.getG()));
            } else {
                if (!mVarG.equals(p.P3)) {
                    throw new IllegalArgumentException("unknown algorithm type: " + mVarG);
                }
                d dVarH = d.h(qVarN);
                f fVarM = dVarH.m();
                if (fVarM != null) {
                    this.dhPublicKey = new g(this.f85260y, new vi0.e(dVarH.k(), dVarH.g(), dVarH.l(), dVarH.i(), new h(fVarM.i(), fVarM.h().intValue())));
                } else {
                    this.dhPublicKey = new g(this.f85260y, new vi0.e(dVarH.k(), dVarH.g(), dVarH.l(), dVarH.i(), null));
                }
                this.dhSpec = new cj0.a(this.dhPublicKey.b());
            }
        } catch (IOException unused) {
            throw new IllegalArgumentException("invalid info structure in DH public key");
        }
    }

    private boolean isPKCSParam(q qVar) {
        if (qVar.size() == 2) {
            return true;
        }
        if (qVar.size() > 3) {
            return false;
        }
        return j.n(qVar.q(2)).q().compareTo(BigInteger.valueOf((long) j.n(qVar.q(0)).q().bitLength())) <= 0;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.dhSpec = new DHParameterSpec((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject(), objectInputStream.readInt());
        this.info = null;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.dhSpec.getP());
        objectOutputStream.writeObject(this.dhSpec.getG());
        objectOutputStream.writeInt(this.dhSpec.getL());
    }

    public g engineGetKeyParameters() {
        return this.dhPublicKey;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DHPublicKey)) {
            return false;
        }
        DHPublicKey dHPublicKey = (DHPublicKey) obj;
        return getY().equals(dHPublicKey.getY()) && getParams().getG().equals(dHPublicKey.getParams().getG()) && getParams().getP().equals(dHPublicKey.getParams().getP()) && getParams().getL() == dHPublicKey.getParams().getL();
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "DH";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        w wVar = this.info;
        if (wVar != null) {
            return zi0.e.d(wVar);
        }
        DHParameterSpec dHParameterSpec = this.dhSpec;
        if (!(dHParameterSpec instanceof cj0.a) || ((cj0.a) dHParameterSpec).b() == null) {
            return zi0.e.c(new ii0.a(ai0.g.T, new e(this.dhSpec.getP(), this.dhSpec.getG(), this.dhSpec.getL()).c()), new j(this.f85260y));
        }
        vi0.e eVarA = ((cj0.a) this.dhSpec).a();
        h hVarH = eVarA.h();
        return zi0.e.c(new ii0.a(p.P3, new d(eVarA.f(), eVarA.b(), eVarA.g(), eVarA.c(), hVarH != null ? new f(hVarH.b(), hVarH.a()) : null).c()), new j(this.f85260y));
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    @Override // javax.crypto.interfaces.DHKey
    public DHParameterSpec getParams() {
        return this.dhSpec;
    }

    @Override // javax.crypto.interfaces.DHPublicKey
    public BigInteger getY() {
        return this.f85260y;
    }

    public int hashCode() {
        return ((getY().hashCode() ^ getParams().getG().hashCode()) ^ getParams().getP().hashCode()) ^ getParams().getL();
    }

    public String toString() {
        return a.c("DH", this.f85260y, new vi0.e(this.dhSpec.getP(), this.dhSpec.getG()));
    }

    BCDHPublicKey(BigInteger bigInteger, DHParameterSpec dHParameterSpec) {
        this.f85260y = bigInteger;
        this.dhSpec = dHParameterSpec;
        this.dhPublicKey = dHParameterSpec instanceof cj0.a ? new g(bigInteger, ((cj0.a) dHParameterSpec).a()) : new g(bigInteger, new vi0.e(dHParameterSpec.getP(), dHParameterSpec.getG()));
    }

    BCDHPublicKey(DHPublicKey dHPublicKey) {
        this.f85260y = dHPublicKey.getY();
        this.dhSpec = dHPublicKey.getParams();
        this.dhPublicKey = new g(this.f85260y, new vi0.e(this.dhSpec.getP(), this.dhSpec.getG()));
    }

    BCDHPublicKey(DHPublicKeySpec dHPublicKeySpec) {
        this.f85260y = dHPublicKeySpec.getY();
        this.dhSpec = new DHParameterSpec(dHPublicKeySpec.getP(), dHPublicKeySpec.getG());
        this.dhPublicKey = new g(this.f85260y, new vi0.e(dHPublicKeySpec.getP(), dHPublicKeySpec.getG()));
    }

    BCDHPublicKey(g gVar) {
        this.f85260y = gVar.c();
        this.dhSpec = new cj0.a(gVar.b());
        this.dhPublicKey = gVar;
    }
}
