package org.bouncycastle.jcajce.provider.asymmetric.x509;

import ai0.d;
import ai0.g;
import ai0.l;
import dj0.a;
import dj0.c;
import ik0.b;
import ik0.f;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.security.NoSuchProviderException;
import java.security.cert.CertPath;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.b1;
import org.bouncycastle.asn1.e;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.z0;

/* JADX INFO: loaded from: classes8.dex */
public class PKIXCertPath extends CertPath {
    static final List certPathEncodings;
    private List certificates;
    private final c helper;

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add("PkiPath");
        arrayList.add("PEM");
        arrayList.add("PKCS7");
        certPathEncodings = Collections.unmodifiableList(arrayList);
    }

    PKIXCertPath(InputStream inputStream, String str) throws CertificateException {
        super("X.509");
        a aVar = new a();
        this.helper = aVar;
        try {
            if (!str.equalsIgnoreCase("PkiPath")) {
                if (!str.equalsIgnoreCase("PKCS7") && !str.equalsIgnoreCase("PEM")) {
                    throw new CertificateException("unsupported encoding: " + str);
                }
                BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
                this.certificates = new ArrayList();
                CertificateFactory certificateFactoryB = aVar.b("X.509");
                while (true) {
                    Certificate certificateGenerateCertificate = certificateFactoryB.generateCertificate(bufferedInputStream);
                    if (certificateGenerateCertificate == null) {
                        break;
                    } else {
                        this.certificates.add(certificateGenerateCertificate);
                    }
                }
            } else {
                ASN1Primitive aSN1PrimitiveL = new i(inputStream).l();
                if (!(aSN1PrimitiveL instanceof q)) {
                    throw new CertificateException("input stream does not contain a ASN1 SEQUENCE while reading PkiPath encoded data to load CertPath");
                }
                Enumeration enumerationR = ((q) aSN1PrimitiveL).r();
                this.certificates = new ArrayList();
                CertificateFactory certificateFactoryB2 = aVar.b("X.509");
                while (enumerationR.hasMoreElements()) {
                    this.certificates.add(0, certificateFactoryB2.generateCertificate(new ByteArrayInputStream(((ASN1Encodable) enumerationR.nextElement()).c().f("DER"))));
                }
            }
            this.certificates = sortCerts(this.certificates);
        } catch (IOException e11) {
            throw new CertificateException("IOException throw while decoding CertPath:\n" + e11.toString());
        } catch (NoSuchProviderException e12) {
            throw new CertificateException("BouncyCastle provider not found while trying to get a CertificateFactory:\n" + e12.toString());
        }
    }

    private List sortCerts(List list) {
        boolean z11;
        boolean z12;
        if (list.size() < 2) {
            return list;
        }
        X500Principal issuerX500Principal = ((X509Certificate) list.get(0)).getIssuerX500Principal();
        int i11 = 1;
        while (true) {
            if (i11 == list.size()) {
                z11 = true;
                break;
            }
            if (!issuerX500Principal.equals(((X509Certificate) list.get(i11)).getSubjectX500Principal())) {
                z11 = false;
                break;
            }
            issuerX500Principal = ((X509Certificate) list.get(i11)).getIssuerX500Principal();
            i11++;
        }
        if (z11) {
            return list;
        }
        ArrayList arrayList = new ArrayList(list.size());
        ArrayList arrayList2 = new ArrayList(list);
        for (int i12 = 0; i12 < list.size(); i12++) {
            X509Certificate x509Certificate = (X509Certificate) list.get(i12);
            X500Principal subjectX500Principal = x509Certificate.getSubjectX500Principal();
            int i13 = 0;
            while (true) {
                if (i13 == list.size()) {
                    z12 = false;
                    break;
                }
                if (((X509Certificate) list.get(i13)).getIssuerX500Principal().equals(subjectX500Principal)) {
                    z12 = true;
                    break;
                }
                i13++;
            }
            if (!z12) {
                arrayList.add(x509Certificate);
                list.remove(i12);
            }
        }
        if (arrayList.size() > 1) {
            return arrayList2;
        }
        for (int i14 = 0; i14 != arrayList.size(); i14++) {
            X500Principal issuerX500Principal2 = ((X509Certificate) arrayList.get(i14)).getIssuerX500Principal();
            int i15 = 0;
            while (true) {
                if (i15 < list.size()) {
                    X509Certificate x509Certificate2 = (X509Certificate) list.get(i15);
                    if (issuerX500Principal2.equals(x509Certificate2.getSubjectX500Principal())) {
                        arrayList.add(x509Certificate2);
                        list.remove(i15);
                        break;
                    }
                    i15++;
                }
            }
        }
        return list.size() > 0 ? arrayList2 : arrayList;
    }

    private ASN1Primitive toASN1Object(X509Certificate x509Certificate) throws CertificateEncodingException {
        try {
            return new i(x509Certificate.getEncoded()).l();
        } catch (Exception e11) {
            throw new CertificateEncodingException("Exception while encoding certificate: " + e11.toString());
        }
    }

    private byte[] toDEREncoded(ASN1Encodable aSN1Encodable) throws CertificateEncodingException {
        try {
            return aSN1Encodable.c().f("DER");
        } catch (IOException e11) {
            throw new CertificateEncodingException("Exception thrown: " + e11);
        }
    }

    @Override // java.security.cert.CertPath
    public List getCertificates() {
        return Collections.unmodifiableList(new ArrayList(this.certificates));
    }

    @Override // java.security.cert.CertPath
    public byte[] getEncoded() throws CertificateEncodingException {
        Iterator encodings = getEncodings();
        if (!encodings.hasNext()) {
            return null;
        }
        Object next = encodings.next();
        if (next instanceof String) {
            return getEncoded((String) next);
        }
        return null;
    }

    @Override // java.security.cert.CertPath
    public Iterator getEncodings() {
        return certPathEncodings.iterator();
    }

    PKIXCertPath(List list) {
        super("X.509");
        this.helper = new a();
        this.certificates = sortCerts(new ArrayList(list));
    }

    @Override // java.security.cert.CertPath
    public byte[] getEncoded(String str) throws CertificateEncodingException {
        if (str.equalsIgnoreCase("PkiPath")) {
            e eVar = new e();
            List list = this.certificates;
            ListIterator listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                eVar.a(toASN1Object((X509Certificate) listIterator.previous()));
            }
            return toDEREncoded(new z0(eVar));
        }
        int i11 = 0;
        if (str.equalsIgnoreCase("PKCS7")) {
            d dVar = new d(g.f583w0, null);
            e eVar2 = new e();
            while (i11 != this.certificates.size()) {
                eVar2.a(toASN1Object((X509Certificate) this.certificates.get(i11)));
                i11++;
            }
            return toDEREncoded(new d(g.f586x0, new l(new j(1L), new b1(), dVar, new b1(eVar2), null, new b1())));
        }
        if (!str.equalsIgnoreCase("PEM")) {
            throw new CertificateEncodingException("unsupported encoding: " + str);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        f fVar = new f(new OutputStreamWriter(byteArrayOutputStream));
        while (i11 != this.certificates.size()) {
            try {
                fVar.b(new b("CERTIFICATE", ((X509Certificate) this.certificates.get(i11)).getEncoded()));
                i11++;
            } catch (Exception unused) {
                throw new CertificateEncodingException("can't encode certificate for PEM encoded path");
            }
        }
        fVar.close();
        return byteArrayOutputStream.toByteArray();
    }
}
