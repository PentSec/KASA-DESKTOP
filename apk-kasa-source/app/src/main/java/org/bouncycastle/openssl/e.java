package org.bouncycastle.openssl;

import com.tplink.libtpmediastatistics.SSLClient;
import ii0.w;
import java.io.IOException;
import java.io.Reader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.t0;
import org.bouncycastle.cert.X509AttributeCertificateHolder;
import org.bouncycastle.cert.X509CRLHolder;
import org.bouncycastle.cert.X509CertificateHolder;

/* JADX INFO: loaded from: classes8.dex */
public class e extends ik0.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f85342a;

    private class b implements org.bouncycastle.openssl.d {
        private b() {
        }

        @Override // org.bouncycastle.openssl.d
        public org.bouncycastle.openssl.c a(byte[] bArr) throws IOException {
            try {
                q qVarN = q.n(bArr);
                if (qVarN.size() != 6) {
                    throw new PEMException("malformed sequence in DSA private key");
                }
                org.bouncycastle.asn1.j jVarN = org.bouncycastle.asn1.j.n(qVarN.q(1));
                org.bouncycastle.asn1.j jVarN2 = org.bouncycastle.asn1.j.n(qVarN.q(2));
                org.bouncycastle.asn1.j jVarN3 = org.bouncycastle.asn1.j.n(qVarN.q(3));
                org.bouncycastle.asn1.j jVarN4 = org.bouncycastle.asn1.j.n(qVarN.q(4));
                org.bouncycastle.asn1.j jVarN5 = org.bouncycastle.asn1.j.n(qVarN.q(5));
                org.bouncycastle.asn1.m mVar = ji0.p.I3;
                return new org.bouncycastle.openssl.c(new w(new ii0.a(mVar, new ii0.j(jVarN.q(), jVarN2.q(), jVarN3.q())), jVarN4), new ai0.h(new ii0.a(mVar, new ii0.j(jVarN.q(), jVarN2.q(), jVarN3.q())), jVarN5));
            } catch (IOException e11) {
                throw e11;
            } catch (Exception e12) {
                throw new PEMException("problem creating DSA private key: " + e12.toString(), e12);
            }
        }
    }

    private class c implements ik0.d {
        private c() {
        }

        @Override // ik0.d
        public Object a(ik0.b bVar) throws IOException {
            try {
                ASN1Primitive aSN1PrimitiveJ = ASN1Primitive.j(bVar.b());
                if (aSN1PrimitiveJ instanceof org.bouncycastle.asn1.m) {
                    return ASN1Primitive.j(bVar.b());
                }
                if (aSN1PrimitiveJ instanceof q) {
                    return ji0.j.j(aSN1PrimitiveJ);
                }
                return null;
            } catch (IOException e11) {
                throw e11;
            } catch (Exception e12) {
                throw new PEMException("exception extracting EC named curve: " + e12.toString());
            }
        }
    }

    private class d implements org.bouncycastle.openssl.d {
        private d() {
        }

        @Override // org.bouncycastle.openssl.d
        public org.bouncycastle.openssl.c a(byte[] bArr) throws IOException {
            try {
                ci0.a aVarG = ci0.a.g(q.n(bArr));
                ii0.a aVar = new ii0.a(ji0.p.W2, aVarG.j());
                ai0.h hVar = new ai0.h(aVar, aVarG);
                return aVarG.k() != null ? new org.bouncycastle.openssl.c(new w(aVar, aVarG.k().p()), hVar) : new org.bouncycastle.openssl.c(null, hVar);
            } catch (IOException e11) {
                throw e11;
            } catch (Exception e12) {
                throw new PEMException("problem creating EC private key: " + e12.toString(), e12);
            }
        }
    }

    /* JADX INFO: renamed from: org.bouncycastle.openssl.e$e, reason: collision with other inner class name */
    private class C0659e implements ik0.d {
        public C0659e() {
        }

        @Override // ik0.d
        public Object a(ik0.b bVar) throws IOException {
            try {
                return new tj0.b(ai0.f.g(bVar.b()));
            } catch (Exception e11) {
                throw new PEMException("problem parsing ENCRYPTED PRIVATE KEY: " + e11.toString(), e11);
            }
        }
    }

    private class f implements ik0.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final org.bouncycastle.openssl.d f85347a;

        public f(org.bouncycastle.openssl.d dVar) {
            this.f85347a = dVar;
        }

        @Override // ik0.d
        public Object a(ik0.b bVar) throws IOException {
            boolean z11 = false;
            String strC = null;
            for (ik0.a aVar : bVar.c()) {
                if (aVar.b().equals("Proc-Type") && aVar.c().equals("4,ENCRYPTED")) {
                    z11 = true;
                } else if (aVar.b().equals("DEK-Info")) {
                    strC = aVar.c();
                }
            }
            byte[] bArrB = bVar.b();
            try {
                if (!z11) {
                    return this.f85347a.a(bArrB);
                }
                StringTokenizer stringTokenizer = new StringTokenizer(strC, SSLClient.COMMA);
                return new org.bouncycastle.openssl.b(stringTokenizer.nextToken(), org.bouncycastle.util.encoders.d.a(stringTokenizer.nextToken()), bArrB, this.f85347a);
            } catch (IOException e11) {
                if (z11) {
                    throw new PEMException("exception decoding - please check password and data.", e11);
                }
                throw new PEMException(e11.getMessage(), e11);
            } catch (IllegalArgumentException e12) {
                if (z11) {
                    throw new PEMException("exception decoding - please check password and data.", e12);
                }
                throw new PEMException(e12.getMessage(), e12);
            }
        }
    }

    private class g implements ik0.d {
        private g() {
        }

        @Override // ik0.d
        public Object a(ik0.b bVar) throws IOException {
            try {
                return new tj0.a(bVar.b());
            } catch (Exception e11) {
                throw new PEMException("problem parsing certrequest: " + e11.toString(), e11);
            }
        }
    }

    private class h implements ik0.d {
        private h() {
        }

        @Override // ik0.d
        public Object a(ik0.b bVar) throws IOException {
            try {
                return nh0.a.g(new org.bouncycastle.asn1.i(bVar.b()).l());
            } catch (Exception e11) {
                throw new PEMException("problem parsing PKCS7 object: " + e11.toString(), e11);
            }
        }
    }

    private class i implements ik0.d {
        public i() {
        }

        @Override // ik0.d
        public Object a(ik0.b bVar) throws IOException {
            try {
                return ai0.h.h(bVar.b());
            } catch (Exception e11) {
                throw new PEMException("problem parsing PRIVATE KEY: " + e11.toString(), e11);
            }
        }
    }

    private class j implements ik0.d {
        public j() {
        }

        @Override // ik0.d
        public Object a(ik0.b bVar) throws IOException {
            return w.i(bVar.b());
        }
    }

    private class k implements org.bouncycastle.openssl.d {
        private k() {
        }

        @Override // org.bouncycastle.openssl.d
        public org.bouncycastle.openssl.c a(byte[] bArr) throws IOException {
            try {
                q qVarN = q.n(bArr);
                if (qVarN.size() != 9) {
                    throw new PEMException("malformed sequence in RSA private key");
                }
                ai0.i iVarJ = ai0.i.j(qVarN);
                ai0.j jVar = new ai0.j(iVarJ.k(), iVarJ.o());
                ii0.a aVar = new ii0.a(ai0.g.f543j, t0.f84956a);
                return new org.bouncycastle.openssl.c(new w(aVar, jVar), new ai0.h(aVar, iVarJ));
            } catch (IOException e11) {
                throw e11;
            } catch (Exception e12) {
                throw new PEMException("problem creating RSA private key: " + e12.toString(), e12);
            }
        }
    }

    private class l implements ik0.d {
        public l() {
        }

        @Override // ik0.d
        public Object a(ik0.b bVar) throws IOException {
            try {
                return new w(new ii0.a(ai0.g.f543j, t0.f84956a), ai0.j.g(bVar.b()));
            } catch (IOException e11) {
                throw e11;
            } catch (Exception e12) {
                throw new PEMException("problem extracting key: " + e12.toString(), e12);
            }
        }
    }

    private class m implements ik0.d {
        private m() {
        }

        @Override // ik0.d
        public Object a(ik0.b bVar) throws IOException {
            return new X509AttributeCertificateHolder(bVar.b());
        }
    }

    private class n implements ik0.d {
        private n() {
        }

        @Override // ik0.d
        public Object a(ik0.b bVar) throws IOException {
            try {
                return new X509CRLHolder(bVar.b());
            } catch (Exception e11) {
                throw new PEMException("problem parsing cert: " + e11.toString(), e11);
            }
        }
    }

    private class o implements ik0.d {
        private o() {
        }

        @Override // ik0.d
        public Object a(ik0.b bVar) throws IOException {
            try {
                return new X509CertificateHolder(bVar.b());
            } catch (Exception e11) {
                throw new PEMException("problem parsing cert: " + e11.toString(), e11);
            }
        }
    }

    private class p implements ik0.d {
        private p() {
        }

        @Override // ik0.d
        public Object a(ik0.b bVar) throws IOException {
            try {
                return new org.bouncycastle.openssl.f(bVar.b());
            } catch (Exception e11) {
                throw new PEMException("problem parsing cert: " + e11.toString(), e11);
            }
        }
    }

    public e(Reader reader) {
        super(reader);
        HashMap map = new HashMap();
        this.f85342a = map;
        map.put("CERTIFICATE REQUEST", new g());
        map.put("NEW CERTIFICATE REQUEST", new g());
        map.put("CERTIFICATE", new o());
        map.put("TRUSTED CERTIFICATE", new p());
        map.put("X509 CERTIFICATE", new o());
        map.put("X509 CRL", new n());
        map.put("PKCS7", new h());
        map.put("CMS", new h());
        map.put("ATTRIBUTE CERTIFICATE", new m());
        map.put("EC PARAMETERS", new c());
        map.put("PUBLIC KEY", new j());
        map.put("RSA PUBLIC KEY", new l());
        map.put("RSA PRIVATE KEY", new f(new k()));
        map.put("DSA PRIVATE KEY", new f(new b()));
        map.put("EC PRIVATE KEY", new f(new d()));
        map.put("ENCRYPTED PRIVATE KEY", new C0659e());
        map.put("PRIVATE KEY", new i());
    }

    public Object readObject() throws IOException {
        ik0.b bVarB = b();
        if (bVarB == null) {
            return null;
        }
        String strD = bVarB.d();
        if (this.f85342a.containsKey(strD)) {
            return ((ik0.d) this.f85342a.get(strD)).a(bVarB);
        }
        throw new IOException("unrecognised object: " + strD);
    }
}
