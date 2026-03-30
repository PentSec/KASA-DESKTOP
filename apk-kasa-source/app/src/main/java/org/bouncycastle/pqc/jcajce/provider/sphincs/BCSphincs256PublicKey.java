package org.bouncycastle.pqc.jcajce.provider.sphincs;

import bk0.c;
import ck0.d;
import ii0.w;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PublicKey;
import org.bouncycastle.asn1.m;
import org.bouncycastle.pqc.jcajce.interfaces.SPHINCSKey;
import uj0.e;
import uj0.i;

/* JADX INFO: loaded from: classes8.dex */
public class BCSphincs256PublicKey implements PublicKey, SPHINCSKey {
    private static final long serialVersionUID = 1;
    private transient c params;
    private transient m treeDigest;

    public BCSphincs256PublicKey(w wVar) throws IOException {
        init(wVar);
    }

    private void init(w wVar) throws IOException {
        this.treeDigest = i.g(wVar.g().j()).h().g();
        this.params = (c) ck0.c.a(wVar);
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
        if (!(obj instanceof BCSphincs256PublicKey)) {
            return false;
        }
        BCSphincs256PublicKey bCSphincs256PublicKey = (BCSphincs256PublicKey) obj;
        return this.treeDigest.equals(bCSphincs256PublicKey.treeDigest) && org.bouncycastle.util.a.c(this.params.c(), bCSphincs256PublicKey.params.c());
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "SPHINCS-256";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return (this.params.b() != null ? d.a(this.params) : new w(new ii0.a(e.f90872r, new i(new ii0.a(this.treeDigest))), this.params.c())).e();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    @Override // org.bouncycastle.pqc.jcajce.interfaces.SPHINCSKey
    public byte[] getKeyData() {
        return this.params.c();
    }

    org.bouncycastle.crypto.e getKeyParams() {
        return this.params;
    }

    m getTreeDigest() {
        return this.treeDigest;
    }

    public int hashCode() {
        return this.treeDigest.hashCode() + (org.bouncycastle.util.a.w(this.params.c()) * 37);
    }

    public BCSphincs256PublicKey(m mVar, c cVar) {
        this.treeDigest = mVar;
        this.params = cVar;
    }
}
