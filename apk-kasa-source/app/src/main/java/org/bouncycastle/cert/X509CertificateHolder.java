package org.bouncycastle.cert;

import ii0.h;
import ii0.l;
import ii0.m;
import ii0.w;
import ii0.y;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public class X509CertificateHolder implements Serializable {
    private static final long serialVersionUID = 20170722001L;
    private transient m extensions;
    private transient h x509Certificate;

    public X509CertificateHolder(h hVar) {
        init(hVar);
    }

    private void init(h hVar) {
        this.x509Certificate = hVar;
        this.extensions = hVar.p().h();
    }

    private static h parseBytes(byte[] bArr) throws IOException {
        try {
            return h.h(b.f(bArr));
        } catch (ClassCastException e11) {
            throw new CertIOException("malformed data: " + e11.getMessage(), e11);
        } catch (IllegalArgumentException e12) {
            throw new CertIOException("malformed data: " + e12.getMessage(), e12);
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        init(h.h(objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof X509CertificateHolder) {
            return this.x509Certificate.equals(((X509CertificateHolder) obj).x509Certificate);
        }
        return false;
    }

    public Set getCriticalExtensionOIDs() {
        return b.b(this.extensions);
    }

    public byte[] getEncoded() throws IOException {
        return this.x509Certificate.e();
    }

    public l getExtension(org.bouncycastle.asn1.m mVar) {
        m mVar2 = this.extensions;
        if (mVar2 != null) {
            return mVar2.h(mVar);
        }
        return null;
    }

    public List getExtensionOIDs() {
        return b.c(this.extensions);
    }

    public m getExtensions() {
        return this.extensions;
    }

    public gi0.c getIssuer() {
        return gi0.c.i(this.x509Certificate.i());
    }

    public Set getNonCriticalExtensionOIDs() {
        return b.d(this.extensions);
    }

    public Date getNotAfter() {
        return this.x509Certificate.g().g();
    }

    public Date getNotBefore() {
        return this.x509Certificate.m().g();
    }

    public BigInteger getSerialNumber() {
        return this.x509Certificate.j().q();
    }

    public byte[] getSignature() {
        return this.x509Certificate.k().q();
    }

    public ii0.a getSignatureAlgorithm() {
        return this.x509Certificate.l();
    }

    public gi0.c getSubject() {
        return gi0.c.i(this.x509Certificate.n());
    }

    public w getSubjectPublicKeyInfo() {
        return this.x509Certificate.o();
    }

    public int getVersion() {
        return this.x509Certificate.q();
    }

    public int getVersionNumber() {
        return this.x509Certificate.q();
    }

    public boolean hasExtensions() {
        return this.extensions != null;
    }

    public int hashCode() {
        return this.x509Certificate.hashCode();
    }

    public boolean isSignatureValid(rj0.c cVar) throws CertException {
        y yVarP = this.x509Certificate.p();
        if (!b.e(yVarP.m(), this.x509Certificate.l())) {
            throw new CertException("signature invalid - algorithm identifier mismatch");
        }
        try {
            cVar.a(yVarP.m());
            throw null;
        } catch (Exception e11) {
            throw new CertException("unable to process signature: " + e11.getMessage(), e11);
        }
    }

    public boolean isValidOn(Date date) {
        return (date.before(this.x509Certificate.m().g()) || date.after(this.x509Certificate.g().g())) ? false : true;
    }

    public h toASN1Structure() {
        return this.x509Certificate;
    }

    public X509CertificateHolder(byte[] bArr) throws IOException {
        this(parseBytes(bArr));
    }
}
