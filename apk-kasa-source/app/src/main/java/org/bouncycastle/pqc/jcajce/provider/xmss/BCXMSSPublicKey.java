package org.bouncycastle.pqc.jcajce.provider.xmss;

import ck0.d;
import ii0.w;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PublicKey;
import org.bouncycastle.asn1.m;
import org.bouncycastle.crypto.e;
import org.bouncycastle.pqc.crypto.xmss.v;
import uj0.j;

/* JADX INFO: loaded from: classes8.dex */
public class BCXMSSPublicKey implements PublicKey {
    private static final long serialVersionUID = -5617456225328969766L;
    private transient v keyParams;
    private transient m treeDigest;

    public BCXMSSPublicKey(w wVar) throws IOException {
        init(wVar);
    }

    private void init(w wVar) throws IOException {
        this.treeDigest = j.h(wVar.g().j()).i().g();
        this.keyParams = (v) ck0.c.a(wVar);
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
        if (!(obj instanceof BCXMSSPublicKey)) {
            return false;
        }
        BCXMSSPublicKey bCXMSSPublicKey = (BCXMSSPublicKey) obj;
        return this.treeDigest.equals(bCXMSSPublicKey.treeDigest) && org.bouncycastle.util.a.c(this.keyParams.f(), bCXMSSPublicKey.keyParams.f());
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "XMSS";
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
        return this.keyParams.c().d();
    }

    e getKeyParams() {
        return this.keyParams;
    }

    public String getTreeDigest() {
        return a.a(this.treeDigest);
    }

    public int hashCode() {
        return this.treeDigest.hashCode() + (org.bouncycastle.util.a.w(this.keyParams.f()) * 37);
    }

    public BCXMSSPublicKey(m mVar, v vVar) {
        this.treeDigest = mVar;
        this.keyParams = vVar;
    }
}
