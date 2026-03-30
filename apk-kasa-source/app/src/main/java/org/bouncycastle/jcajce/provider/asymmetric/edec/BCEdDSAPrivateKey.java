package org.bouncycastle.jcajce.provider.asymmetric.edec;

import ai0.h;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.PrivateKey;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.n;
import org.bouncycastle.asn1.s;
import org.bouncycastle.jcajce.interfaces.EdDSAKey;
import vi0.u;
import vi0.w;

/* JADX INFO: loaded from: classes8.dex */
public class BCEdDSAPrivateKey implements EdDSAKey, PrivateKey {
    static final long serialVersionUID = 1;
    private final byte[] attributes;
    private transient vi0.b eddsaPrivateKey;
    private final boolean hasPublicKey;

    BCEdDSAPrivateKey(h hVar) throws IOException {
        this.hasPublicKey = hVar.k();
        this.attributes = hVar.g() != null ? hVar.g().e() : null;
        populateFromPrivateKeyInfo(hVar);
    }

    private void populateFromPrivateKeyInfo(h hVar) throws IOException {
        ASN1Encodable aSN1EncodableL = hVar.l();
        this.eddsaPrivateKey = qh0.a.f87162e.equals(hVar.i().g()) ? new w(n.n(aSN1EncodableL).p(), 0) : new u(n.n(aSN1EncodableL).p(), 0);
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
        return this.eddsaPrivateKey;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof BCEdDSAPrivateKey) {
            return org.bouncycastle.util.a.c(((BCEdDSAPrivateKey) obj).getEncoded(), getEncoded());
        }
        return false;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return this.eddsaPrivateKey instanceof w ? "Ed448" : "Ed25519";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        try {
            s sVarO = s.o(this.attributes);
            h hVarA = xi0.b.a(this.eddsaPrivateKey, sVarO);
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
        vi0.b bVar = this.eddsaPrivateKey;
        return b.c("Private Key", getAlgorithm(), bVar instanceof w ? ((w) bVar).b() : ((u) bVar).b());
    }

    BCEdDSAPrivateKey(vi0.b bVar) {
        this.hasPublicKey = true;
        this.attributes = null;
        this.eddsaPrivateKey = bVar;
    }
}
