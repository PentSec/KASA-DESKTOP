package org.bouncycastle.pqc.jcajce.provider.qtesla;

import ai0.h;
import ck0.b;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PrivateKey;
import org.bouncycastle.asn1.s;
import org.bouncycastle.crypto.e;
import yj0.c;

/* JADX INFO: loaded from: classes8.dex */
public class BCqTESLAPrivateKey implements PrivateKey {
    private static final long serialVersionUID = 1;
    private transient s attributes;
    private transient yj0.a keyParams;

    public BCqTESLAPrivateKey(h hVar) throws IOException {
        init(hVar);
    }

    private void init(h hVar) throws IOException {
        this.attributes = hVar.g();
        this.keyParams = (yj0.a) ck0.a.b(hVar);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        init(h.h((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BCqTESLAPrivateKey)) {
            return false;
        }
        BCqTESLAPrivateKey bCqTESLAPrivateKey = (BCqTESLAPrivateKey) obj;
        return this.keyParams.c() == bCqTESLAPrivateKey.keyParams.c() && org.bouncycastle.util.a.c(this.keyParams.b(), bCqTESLAPrivateKey.keyParams.b());
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return c.a(this.keyParams.c());
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            return b.a(this.keyParams, this.attributes).e();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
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

    public BCqTESLAPrivateKey(yj0.a aVar) {
        this.keyParams = aVar;
    }
}
