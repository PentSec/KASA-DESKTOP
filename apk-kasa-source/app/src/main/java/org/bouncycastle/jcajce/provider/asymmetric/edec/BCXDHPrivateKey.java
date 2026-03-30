package org.bouncycastle.jcajce.provider.asymmetric.edec;

import ai0.h;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PrivateKey;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.n;
import org.bouncycastle.asn1.s;
import org.bouncycastle.jcajce.interfaces.XDHKey;
import vi0.l0;
import vi0.n0;

/* JADX INFO: loaded from: classes8.dex */
public class BCXDHPrivateKey implements XDHKey, PrivateKey {
    static final long serialVersionUID = 1;
    private final byte[] attributes;
    private final boolean hasPublicKey;
    private transient vi0.b xdhPrivateKey;

    BCXDHPrivateKey(h hVar) throws IOException {
        this.hasPublicKey = hVar.k();
        this.attributes = hVar.g() != null ? hVar.g().e() : null;
        populateFromPrivateKeyInfo(hVar);
    }

    private void populateFromPrivateKeyInfo(h hVar) throws IOException {
        ASN1Encodable aSN1EncodableL = hVar.l();
        this.xdhPrivateKey = qh0.a.f87160c.equals(hVar.i().g()) ? new n0(n.n(aSN1EncodableL).p(), 0) : new l0(n.n(aSN1EncodableL).p(), 0);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        populateFromPrivateKeyInfo(h.h((byte[]) objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    vi0.b engineGetKeyParameters() {
        return this.xdhPrivateKey;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof BCXDHPrivateKey) {
            return org.bouncycastle.util.a.c(((BCXDHPrivateKey) obj).getEncoded(), getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return this.xdhPrivateKey instanceof n0 ? "X448" : "X25519";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            s sVarO = s.o(this.attributes);
            h hVarA = xi0.b.a(this.xdhPrivateKey, sVarO);
            return this.hasPublicKey ? hVarA.e() : new h(hVarA.i(), hVarA.l(), sVarO).e();
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // java.security.Key
    public String getFormat() {
        return "PKCS#8";
    }

    public int hashCode() {
        return org.bouncycastle.util.a.w(getEncoded());
    }

    public String toString() {
        vi0.b bVar = this.xdhPrivateKey;
        return b.c("Private Key", getAlgorithm(), bVar instanceof n0 ? ((n0) bVar).b() : ((l0) bVar).b());
    }

    BCXDHPrivateKey(vi0.b bVar) {
        this.hasPublicKey = true;
        this.attributes = null;
        this.xdhPrivateKey = bVar;
    }
}
