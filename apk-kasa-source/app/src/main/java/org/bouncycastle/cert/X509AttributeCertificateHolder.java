package org.bouncycastle.cert;

import ii0.d;
import ii0.e;
import ii0.f;
import ii0.l;
import ii0.m;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.q;

/* JADX INFO: loaded from: classes8.dex */
public class X509AttributeCertificateHolder implements Serializable {
    private static d[] EMPTY_ARRAY = new d[0];
    private static final long serialVersionUID = 20170722001L;
    private transient e attrCert;
    private transient m extensions;

    public X509AttributeCertificateHolder(e eVar) {
        init(eVar);
    }

    private void init(e eVar) {
        this.attrCert = eVar;
        this.extensions = eVar.g().i();
    }

    private static e parseBytes(byte[] bArr) throws IOException {
        try {
            return e.h(b.f(bArr));
        } catch (ClassCastException e11) {
            throw new CertIOException("malformed data: " + e11.getMessage(), e11);
        } catch (IllegalArgumentException e12) {
            throw new CertIOException("malformed data: " + e12.getMessage(), e12);
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        init(e.h(objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof X509AttributeCertificateHolder) {
            return this.attrCert.equals(((X509AttributeCertificateHolder) obj).attrCert);
        }
        return false;
    }

    public d[] getAttributes() {
        q qVarH = this.attrCert.g().h();
        d[] dVarArr = new d[qVarH.size()];
        for (int i11 = 0; i11 != qVarH.size(); i11++) {
            dVarArr[i11] = d.h(qVarH.q(i11));
        }
        return dVarArr;
    }

    public Set getCriticalExtensionOIDs() {
        return b.b(this.extensions);
    }

    public byte[] getEncoded() throws IOException {
        return this.attrCert.e();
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

    public a getHolder() {
        return new a((q) this.attrCert.g().j().c());
    }

    public ki0.a getIssuer() {
        return new ki0.a(this.attrCert.g().l());
    }

    public boolean[] getIssuerUniqueID() {
        return b.a(this.attrCert.g().m());
    }

    public Set getNonCriticalExtensionOIDs() {
        return b.d(this.extensions);
    }

    public Date getNotAfter() {
        return b.g(this.attrCert.g().g().h());
    }

    public Date getNotBefore() {
        return b.g(this.attrCert.g().g().i());
    }

    public BigInteger getSerialNumber() {
        return this.attrCert.g().n().q();
    }

    public byte[] getSignature() {
        return this.attrCert.j().q();
    }

    public ii0.a getSignatureAlgorithm() {
        return this.attrCert.i();
    }

    public int getVersion() {
        return this.attrCert.g().p().intValueExact() + 1;
    }

    public boolean hasExtensions() {
        return this.extensions != null;
    }

    public int hashCode() {
        return this.attrCert.hashCode();
    }

    public boolean isSignatureValid(rj0.c cVar) throws CertException {
        f fVarG = this.attrCert.g();
        if (!b.e(fVarG.o(), this.attrCert.i())) {
            throw new CertException("signature invalid - algorithm identifier mismatch");
        }
        try {
            cVar.a(fVarG.o());
            throw null;
        } catch (Exception e11) {
            throw new CertException("unable to process signature: " + e11.getMessage(), e11);
        }
    }

    public boolean isValidOn(Date date) {
        ii0.c cVarG = this.attrCert.g().g();
        return (date.before(b.g(cVarG.i())) || date.after(b.g(cVarG.h()))) ? false : true;
    }

    public e toASN1Structure() {
        return this.attrCert;
    }

    public X509AttributeCertificateHolder(byte[] bArr) throws IOException {
        this(parseBytes(bArr));
    }

    public d[] getAttributes(org.bouncycastle.asn1.m mVar) {
        q qVarH = this.attrCert.g().h();
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 != qVarH.size(); i11++) {
            d dVarH = d.h(qVarH.q(i11));
            if (dVarH.g().equals((ASN1Primitive) mVar)) {
                arrayList.add(dVarH);
            }
        }
        return arrayList.size() == 0 ? EMPTY_ARRAY : (d[]) arrayList.toArray(new d[arrayList.size()]);
    }
}
