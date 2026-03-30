package org.bouncycastle.jce.provider;

import ai0.e;
import ai0.g;
import ii0.w;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import javax.crypto.interfaces.DHPublicKey;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.DHPublicKeySpec;
import ji0.p;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.m;
import org.bouncycastle.asn1.q;

/* JADX INFO: loaded from: classes8.dex */
public class JCEDHPublicKey implements DHPublicKey {
    static final long serialVersionUID = -216691575254424324L;
    private DHParameterSpec dhSpec;
    private w info;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private BigInteger f85296y;

    JCEDHPublicKey(w wVar) {
        DHParameterSpec dHParameterSpec;
        this.info = wVar;
        try {
            this.f85296y = ((j) wVar.k()).q();
            q qVarN = q.n(wVar.h().j());
            m mVarG = wVar.h().g();
            if (mVarG.equals(g.T) || isPKCSParam(qVarN)) {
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

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        this.f85296y = (BigInteger) objectInputStream.readObject();
        this.dhSpec = new DHParameterSpec((BigInteger) objectInputStream.readObject(), (BigInteger) objectInputStream.readObject(), objectInputStream.readInt());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeObject(getY());
        objectOutputStream.writeObject(this.dhSpec.getP());
        objectOutputStream.writeObject(this.dhSpec.getG());
        objectOutputStream.writeInt(this.dhSpec.getL());
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "DH";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        w wVar = this.info;
        return wVar != null ? zi0.e.d(wVar) : zi0.e.c(new ii0.a(g.T, new e(this.dhSpec.getP(), this.dhSpec.getG(), this.dhSpec.getL())), new j(this.f85296y));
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
        return this.f85296y;
    }

    JCEDHPublicKey(BigInteger bigInteger, DHParameterSpec dHParameterSpec) {
        this.f85296y = bigInteger;
        this.dhSpec = dHParameterSpec;
    }

    JCEDHPublicKey(DHPublicKey dHPublicKey) {
        this.f85296y = dHPublicKey.getY();
        this.dhSpec = dHPublicKey.getParams();
    }

    JCEDHPublicKey(DHPublicKeySpec dHPublicKeySpec) {
        this.f85296y = dHPublicKeySpec.getY();
        this.dhSpec = new DHParameterSpec(dHPublicKeySpec.getP(), dHPublicKeySpec.getG());
    }

    JCEDHPublicKey(vi0.g gVar) {
        this.f85296y = gVar.c();
        this.dhSpec = new DHParameterSpec(gVar.b().f(), gVar.b().b(), gVar.b().d());
    }
}
