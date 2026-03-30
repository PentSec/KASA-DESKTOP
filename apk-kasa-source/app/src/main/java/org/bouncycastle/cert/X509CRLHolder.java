package org.bouncycastle.cert;

import ii0.i;
import ii0.l;
import ii0.m;
import ii0.o;
import ii0.p;
import ii0.s;
import ii0.x;
import ii0.z;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Enumeration;
import java.util.List;
import java.util.Set;
import org.bouncycastle.asn1.ASN1Primitive;

/* JADX INFO: loaded from: classes8.dex */
public class X509CRLHolder implements Serializable {
    private static final long serialVersionUID = 20170722001L;
    private transient m extensions;
    private transient boolean isIndirect;
    private transient p issuerName;
    private transient i x509CRL;

    public X509CRLHolder(i iVar) {
        init(iVar);
    }

    private void init(i iVar) {
        this.x509CRL = iVar;
        m mVarG = iVar.m().g();
        this.extensions = mVarG;
        this.isIndirect = isIndirectCRL(mVarG);
        this.issuerName = new p(new o(iVar.h()));
    }

    private static boolean isIndirectCRL(m mVar) {
        l lVarH;
        return (mVar == null || (lVarH = mVar.h(l.f78511w)) == null || !s.i(lVarH.k()).j()) ? false : true;
    }

    private static i parseStream(InputStream inputStream) throws IOException {
        try {
            ASN1Primitive aSN1PrimitiveL = new org.bouncycastle.asn1.i(inputStream, true).l();
            if (aSN1PrimitiveL != null) {
                return i.g(aSN1PrimitiveL);
            }
            throw new IOException("no content found");
        } catch (ClassCastException e11) {
            throw new CertIOException("malformed data: " + e11.getMessage(), e11);
        } catch (IllegalArgumentException e12) {
            throw new CertIOException("malformed data: " + e12.getMessage(), e12);
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        init(i.g(objectInputStream.readObject()));
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(getEncoded());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof X509CRLHolder) {
            return this.x509CRL.equals(((X509CRLHolder) obj).x509CRL);
        }
        return false;
    }

    public Set getCriticalExtensionOIDs() {
        return b.b(this.extensions);
    }

    public byte[] getEncoded() throws IOException {
        return this.x509CRL.e();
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
        return gi0.c.i(this.x509CRL.h());
    }

    public Date getNextUpdate() {
        z zVarI = this.x509CRL.i();
        if (zVarI != null) {
            return zVarI.g();
        }
        return null;
    }

    public Set getNonCriticalExtensionOIDs() {
        return b.d(this.extensions);
    }

    public c getRevokedCertificate(BigInteger bigInteger) {
        l lVarH;
        p pVarG = this.issuerName;
        Enumeration enumerationJ = this.x509CRL.j();
        while (enumerationJ.hasMoreElements()) {
            x.b bVar = (x.b) enumerationJ.nextElement();
            if (bVar.i().hasValue(bigInteger)) {
                return new c(bVar, this.isIndirect, pVarG);
            }
            if (this.isIndirect && bVar.j() && (lVarH = bVar.g().h(l.f78512x)) != null) {
                pVarG = p.g(lVarH.k());
            }
        }
        return null;
    }

    public Collection getRevokedCertificates() {
        ArrayList arrayList = new ArrayList(this.x509CRL.k().length);
        p pVarA = this.issuerName;
        Enumeration enumerationJ = this.x509CRL.j();
        while (enumerationJ.hasMoreElements()) {
            c cVar = new c((x.b) enumerationJ.nextElement(), this.isIndirect, pVarA);
            arrayList.add(cVar);
            pVarA = cVar.a();
        }
        return arrayList;
    }

    public Date getThisUpdate() {
        return this.x509CRL.n().g();
    }

    public boolean hasExtensions() {
        return this.extensions != null;
    }

    public int hashCode() {
        return this.x509CRL.hashCode();
    }

    public boolean isSignatureValid(rj0.c cVar) throws CertException {
        x xVarM = this.x509CRL.m();
        if (!b.e(xVarM.m(), this.x509CRL.l())) {
            throw new CertException("signature invalid - algorithm identifier mismatch");
        }
        try {
            cVar.a(xVarM.m());
            throw null;
        } catch (Exception e11) {
            throw new CertException("unable to process signature: " + e11.getMessage(), e11);
        }
    }

    public i toASN1Structure() {
        return this.x509CRL;
    }

    public X509CRLHolder(InputStream inputStream) throws IOException {
        this(parseStream(inputStream));
    }

    public X509CRLHolder(byte[] bArr) throws IOException {
        this(parseStream(new ByteArrayInputStream(bArr)));
    }
}
