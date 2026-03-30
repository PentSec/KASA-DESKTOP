package org.bouncycastle.pqc.jcajce.provider.xmss;

import ck0.d;
import ii0.w;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PublicKey;
import org.bouncycastle.asn1.m;
import org.bouncycastle.crypto.e;
import org.bouncycastle.pqc.crypto.xmss.q;
import uj0.k;

/* JADX INFO: loaded from: classes8.dex */
public class BCXMSSMTPublicKey implements PublicKey {
    private static final long serialVersionUID = 3230324130542413475L;
    private transient q keyParams;
    private transient m treeDigest;

    public BCXMSSMTPublicKey(w wVar) throws IOException {
        init(wVar);
    }

    private void init(w wVar) throws IOException {
        this.treeDigest = k.h(wVar.g().j()).j().g();
        this.keyParams = (q) ck0.c.a(wVar);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        init(w.i((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BCXMSSMTPublicKey)) {
            return false;
        }
        BCXMSSMTPublicKey bCXMSSMTPublicKey = (BCXMSSMTPublicKey) obj;
        return this.treeDigest.equals(bCXMSSMTPublicKey.treeDigest) && org.bouncycastle.util.a.c(this.keyParams.f(), bCXMSSMTPublicKey.keyParams.f());
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "XMSSMT";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return d.a(this.keyParams).e();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int getHeight() {
        return this.keyParams.c().c();
    }

    e getKeyParams() {
        return this.keyParams;
    }

    public int getLayers() {
        return this.keyParams.c().d();
    }

    public String getTreeDigest() {
        return a.a(this.treeDigest);
    }

    public int hashCode() {
        return this.treeDigest.hashCode() + (org.bouncycastle.util.a.w(this.keyParams.f()) * 37);
    }

    public BCXMSSMTPublicKey(m mVar, q qVar) {
        this.treeDigest = mVar;
        this.keyParams = qVar;
    }
}
