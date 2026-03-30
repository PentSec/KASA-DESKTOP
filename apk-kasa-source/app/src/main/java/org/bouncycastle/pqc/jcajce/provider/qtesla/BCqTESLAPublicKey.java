package org.bouncycastle.pqc.jcajce.provider.qtesla;

import ck0.c;
import ck0.d;
import ii0.w;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PublicKey;
import org.bouncycastle.crypto.e;
import yj0.b;

/* JADX INFO: loaded from: classes8.dex */
public class BCqTESLAPublicKey implements PublicKey {
    private static final long serialVersionUID = 1;
    private transient b keyParams;

    public BCqTESLAPublicKey(w wVar) throws IOException {
        init(wVar);
    }

    private void init(w wVar) throws IOException {
        this.keyParams = (b) c.a(wVar);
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
        if (!(obj instanceof BCqTESLAPublicKey)) {
            return false;
        }
        BCqTESLAPublicKey bCqTESLAPublicKey = (BCqTESLAPublicKey) obj;
        return this.keyParams.c() == bCqTESLAPublicKey.keyParams.c() && org.bouncycastle.util.a.c(this.keyParams.b(), bCqTESLAPublicKey.keyParams.b());
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return yj0.c.a(this.keyParams.c());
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

    e getKeyParams() {
        return this.keyParams;
    }

    public fk0.a getParams() {
        return new fk0.a(getAlgorithm());
    }

    public int hashCode() {
        return this.keyParams.c() + (org.bouncycastle.util.a.w(this.keyParams.b()) * 37);
    }

    public BCqTESLAPublicKey(b bVar) {
        this.keyParams = bVar;
    }
}
