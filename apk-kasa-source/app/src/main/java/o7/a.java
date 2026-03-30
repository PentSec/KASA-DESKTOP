package o7;

import androidx.annotation.RequiresApi;
import java.net.Socket;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509ExtendedTrustManager;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: CloudSSLSocketFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: compiled from: CloudSSLSocketFactory.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private SSLSocketFactory f83949a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private X509TrustManager f83950b;

        public SSLSocketFactory c() {
            return this.f83949a;
        }

        public X509TrustManager d() {
            return this.f83950b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static X509TrustManager c(TrustManager[] trustManagerArr) {
        for (TrustManager trustManager : trustManagerArr) {
            if (trustManager instanceof X509TrustManager) {
                return (X509TrustManager) trustManager;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static X509Certificate[] d(X509Certificate[] x509CertificateArr, X509Certificate[] x509CertificateArr2) {
        if (x509CertificateArr2 == null) {
            return x509CertificateArr;
        }
        int length = x509CertificateArr.length;
        int length2 = x509CertificateArr2.length;
        X509Certificate[] x509CertificateArr3 = new X509Certificate[length + length2];
        System.arraycopy(x509CertificateArr, 0, x509CertificateArr3, 0, length);
        System.arraycopy(x509CertificateArr2, 0, x509CertificateArr3, length, length2);
        return x509CertificateArr3;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00ac A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static o7.a.b e(java.util.List<java.lang.String> r10) throws java.lang.Throwable {
        /*
            o7.a$b r0 = new o7.a$b
            r0.<init>()
            r1 = 0
            r2 = 0
            java.lang.String r3 = "X.509"
            java.security.cert.CertificateFactory r3 = java.security.cert.CertificateFactory.getInstance(r3)     // Catch: java.lang.Throwable -> L92 java.lang.Exception -> L95
            java.lang.String r4 = java.security.KeyStore.getDefaultType()     // Catch: java.lang.Throwable -> L92 java.lang.Exception -> L95
            java.security.KeyStore r4 = java.security.KeyStore.getInstance(r4)     // Catch: java.lang.Throwable -> L92 java.lang.Exception -> L95
            r4.load(r2)     // Catch: java.lang.Throwable -> L92 java.lang.Exception -> L95
            r5 = r1
            r6 = r2
        L1a:
            int r7 = r10.size()     // Catch: java.lang.Exception -> L90 java.lang.Throwable -> La9
            if (r5 >= r7) goto L4e
            okio.Buffer r7 = new okio.Buffer     // Catch: java.lang.Exception -> L90 java.lang.Throwable -> La9
            r7.<init>()     // Catch: java.lang.Exception -> L90 java.lang.Throwable -> La9
            java.lang.Object r8 = r10.get(r5)     // Catch: java.lang.Exception -> L90 java.lang.Throwable -> La9
            java.lang.String r8 = (java.lang.String) r8     // Catch: java.lang.Exception -> L90 java.lang.Throwable -> La9
            okio.Buffer r7 = r7.writeUtf8(r8)     // Catch: java.lang.Exception -> L90 java.lang.Throwable -> La9
            java.io.InputStream r6 = r7.inputStream()     // Catch: java.lang.Exception -> L90 java.lang.Throwable -> La9
            java.security.cert.Certificate r7 = r3.generateCertificate(r6)     // Catch: java.lang.Exception -> L90 java.lang.Throwable -> La9
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L90 java.lang.Throwable -> La9
            r8.<init>()     // Catch: java.lang.Exception -> L90 java.lang.Throwable -> La9
            java.lang.String r9 = "cloud_cert"
            r8.append(r9)     // Catch: java.lang.Exception -> L90 java.lang.Throwable -> La9
            r8.append(r5)     // Catch: java.lang.Exception -> L90 java.lang.Throwable -> La9
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Exception -> L90 java.lang.Throwable -> La9
            r4.setCertificateEntry(r8, r7)     // Catch: java.lang.Exception -> L90 java.lang.Throwable -> La9
            int r5 = r5 + 1
            goto L1a
        L4e:
            java.lang.String r10 = javax.net.ssl.TrustManagerFactory.getDefaultAlgorithm()     // Catch: java.lang.Exception -> L90 java.lang.Throwable -> La9
            javax.net.ssl.TrustManagerFactory r10 = javax.net.ssl.TrustManagerFactory.getInstance(r10)     // Catch: java.lang.Exception -> L90 java.lang.Throwable -> La9
            r10.init(r4)     // Catch: java.lang.Exception -> L90 java.lang.Throwable -> La9
            javax.net.ssl.TrustManager[] r10 = r10.getTrustManagers()     // Catch: java.lang.Exception -> L90 java.lang.Throwable -> La9
            java.lang.String r3 = "TLS"
            javax.net.ssl.SSLContext r3 = javax.net.ssl.SSLContext.getInstance(r3)     // Catch: java.lang.Exception -> L90 java.lang.Throwable -> La9
            javax.net.ssl.X509TrustManager r10 = c(r10)     // Catch: java.lang.Exception -> L90 java.lang.Throwable -> La9
            o7.a$a r4 = new o7.a$a     // Catch: java.lang.Exception -> L90 java.lang.Throwable -> La9
            r4.<init>(r10)     // Catch: java.lang.Exception -> L90 java.lang.Throwable -> La9
            r10 = 1
            javax.net.ssl.TrustManager[] r10 = new javax.net.ssl.TrustManager[r10]     // Catch: java.lang.Exception -> L90 java.lang.Throwable -> La9
            r10[r1] = r4     // Catch: java.lang.Exception -> L90 java.lang.Throwable -> La9
            r3.init(r2, r10, r2)     // Catch: java.lang.Exception -> L90 java.lang.Throwable -> La9
            o7.f r10 = new o7.f     // Catch: java.lang.Exception -> L90 java.lang.Throwable -> La9
            javax.net.ssl.SSLSocketFactory r3 = r3.getSocketFactory()     // Catch: java.lang.Exception -> L90 java.lang.Throwable -> La9
            r10.<init>(r3)     // Catch: java.lang.Exception -> L90 java.lang.Throwable -> La9
            o7.a.b.a(r0, r10)     // Catch: java.lang.Exception -> L90 java.lang.Throwable -> La9
            o7.a.b.b(r0, r4)     // Catch: java.lang.Exception -> L90 java.lang.Throwable -> La9
            if (r6 == 0) goto La8
            r6.close()     // Catch: java.io.IOException -> L89
            goto La8
        L89:
            r10 = move-exception
            java.lang.Object[] r1 = new java.lang.Object[r1]
            qb0.a.h(r10, r2, r1)
            goto La8
        L90:
            r10 = move-exception
            goto L97
        L92:
            r10 = move-exception
            r6 = r2
            goto Laa
        L95:
            r10 = move-exception
            r6 = r2
        L97:
            java.lang.Object[] r3 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> La9
            qb0.a.h(r10, r2, r3)     // Catch: java.lang.Throwable -> La9
            if (r6 == 0) goto La8
            r6.close()     // Catch: java.io.IOException -> La2
            goto La8
        La2:
            r10 = move-exception
            java.lang.Object[] r1 = new java.lang.Object[r1]
            qb0.a.h(r10, r2, r1)
        La8:
            return r0
        La9:
            r10 = move-exception
        Laa:
            if (r6 == 0) goto Lb6
            r6.close()     // Catch: java.io.IOException -> Lb0
            goto Lb6
        Lb0:
            r0 = move-exception
            java.lang.Object[] r1 = new java.lang.Object[r1]
            qb0.a.h(r0, r2, r1)
        Lb6:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: o7.a.e(java.util.List):o7.a$b");
    }

    /* JADX INFO: renamed from: o7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CloudSSLSocketFactory.java */
    @RequiresApi(api = 24)
    public static class C0632a extends X509ExtendedTrustManager {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final X509TrustManager f83947a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final X509TrustManager f83948b;

        public C0632a(X509TrustManager x509TrustManager) throws NoSuchAlgorithmException, KeyStoreException {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init((KeyStore) null);
            this.f83947a = a.c(trustManagerFactory.getTrustManagers());
            this.f83948b = x509TrustManager;
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
            try {
                this.f83947a.checkClientTrusted(x509CertificateArr, str);
            } catch (CertificateException unused) {
                this.f83948b.checkClientTrusted(x509CertificateArr, str);
            }
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
            try {
                this.f83947a.checkServerTrusted(x509CertificateArr, str);
            } catch (CertificateException unused) {
                this.f83948b.checkServerTrusted(x509CertificateArr, str);
            }
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            X509Certificate[] acceptedIssuers = this.f83947a.getAcceptedIssuers();
            X509TrustManager x509TrustManager = this.f83948b;
            return a.d(acceptedIssuers, x509TrustManager == null ? null : x509TrustManager.getAcceptedIssuers());
        }

        @Override // javax.net.ssl.X509ExtendedTrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str, Socket socket) throws CertificateException {
            try {
                X509TrustManager x509TrustManager = this.f83947a;
                if (x509TrustManager instanceof X509ExtendedTrustManager) {
                    ((X509ExtendedTrustManager) x509TrustManager).checkClientTrusted(x509CertificateArr, str, socket);
                } else {
                    x509TrustManager.checkClientTrusted(x509CertificateArr, str);
                }
            } catch (CertificateException unused) {
                X509TrustManager x509TrustManager2 = this.f83948b;
                if (x509TrustManager2 instanceof X509ExtendedTrustManager) {
                    ((X509ExtendedTrustManager) x509TrustManager2).checkClientTrusted(x509CertificateArr, str, socket);
                } else {
                    x509TrustManager2.checkClientTrusted(x509CertificateArr, str);
                }
            }
        }

        @Override // javax.net.ssl.X509ExtendedTrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str, Socket socket) throws CertificateException {
            try {
                X509TrustManager x509TrustManager = this.f83947a;
                if (x509TrustManager instanceof X509ExtendedTrustManager) {
                    ((X509ExtendedTrustManager) x509TrustManager).checkServerTrusted(x509CertificateArr, str, socket);
                } else {
                    x509TrustManager.checkServerTrusted(x509CertificateArr, str);
                }
            } catch (CertificateException unused) {
                X509TrustManager x509TrustManager2 = this.f83948b;
                if (x509TrustManager2 instanceof X509ExtendedTrustManager) {
                    ((X509ExtendedTrustManager) x509TrustManager2).checkServerTrusted(x509CertificateArr, str, socket);
                } else {
                    x509TrustManager2.checkServerTrusted(x509CertificateArr, str);
                }
            }
        }

        @Override // javax.net.ssl.X509ExtendedTrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str, SSLEngine sSLEngine) throws CertificateException {
            try {
                X509TrustManager x509TrustManager = this.f83947a;
                if (x509TrustManager instanceof X509ExtendedTrustManager) {
                    ((X509ExtendedTrustManager) x509TrustManager).checkClientTrusted(x509CertificateArr, str, sSLEngine);
                } else {
                    x509TrustManager.checkClientTrusted(x509CertificateArr, str);
                }
            } catch (CertificateException unused) {
                X509TrustManager x509TrustManager2 = this.f83948b;
                if (x509TrustManager2 instanceof X509ExtendedTrustManager) {
                    ((X509ExtendedTrustManager) x509TrustManager2).checkClientTrusted(x509CertificateArr, str, sSLEngine);
                } else {
                    x509TrustManager2.checkClientTrusted(x509CertificateArr, str);
                }
            }
        }

        @Override // javax.net.ssl.X509ExtendedTrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str, SSLEngine sSLEngine) throws CertificateException {
            try {
                X509TrustManager x509TrustManager = this.f83947a;
                if (x509TrustManager instanceof X509ExtendedTrustManager) {
                    ((X509ExtendedTrustManager) x509TrustManager).checkServerTrusted(x509CertificateArr, str, sSLEngine);
                } else {
                    x509TrustManager.checkServerTrusted(x509CertificateArr, str);
                }
            } catch (CertificateException unused) {
                X509TrustManager x509TrustManager2 = this.f83948b;
                if (x509TrustManager2 instanceof X509ExtendedTrustManager) {
                    ((X509ExtendedTrustManager) x509TrustManager2).checkServerTrusted(x509CertificateArr, str, sSLEngine);
                } else {
                    x509TrustManager2.checkServerTrusted(x509CertificateArr, str);
                }
            }
        }
    }
}
