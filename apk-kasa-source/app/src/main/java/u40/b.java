package u40;

import java.security.Principal;
import java.security.cert.Certificate;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSessionContext;
import javax.security.cert.X509Certificate;

/* JADX INFO: compiled from: TPSSLSession.java */
/* JADX INFO: loaded from: classes6.dex */
public class b implements SSLSession {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f90606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f90607b;

    b() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f90606a = jCurrentTimeMillis;
        this.f90607b = jCurrentTimeMillis;
    }

    @Override // javax.net.ssl.SSLSession
    public int getApplicationBufferSize() {
        return 16384;
    }

    @Override // javax.net.ssl.SSLSession
    public String getCipherSuite() {
        return "TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA";
    }

    @Override // javax.net.ssl.SSLSession
    public long getCreationTime() {
        return this.f90606a;
    }

    @Override // javax.net.ssl.SSLSession
    public byte[] getId() {
        return new byte[0];
    }

    @Override // javax.net.ssl.SSLSession
    public long getLastAccessedTime() {
        return this.f90607b;
    }

    @Override // javax.net.ssl.SSLSession
    public Certificate[] getLocalCertificates() {
        return new Certificate[0];
    }

    @Override // javax.net.ssl.SSLSession
    public Principal getLocalPrincipal() {
        return null;
    }

    @Override // javax.net.ssl.SSLSession
    public int getPacketBufferSize() {
        return 16709;
    }

    @Override // javax.net.ssl.SSLSession
    public X509Certificate[] getPeerCertificateChain() throws SSLPeerUnverifiedException {
        return new X509Certificate[0];
    }

    @Override // javax.net.ssl.SSLSession
    public Certificate[] getPeerCertificates() throws SSLPeerUnverifiedException {
        return new Certificate[0];
    }

    @Override // javax.net.ssl.SSLSession
    public String getPeerHost() {
        return null;
    }

    @Override // javax.net.ssl.SSLSession
    public int getPeerPort() {
        return 0;
    }

    @Override // javax.net.ssl.SSLSession
    public Principal getPeerPrincipal() throws SSLPeerUnverifiedException {
        return null;
    }

    @Override // javax.net.ssl.SSLSession
    public String getProtocol() {
        return "TLSv1.2";
    }

    @Override // javax.net.ssl.SSLSession
    public SSLSessionContext getSessionContext() {
        return null;
    }

    @Override // javax.net.ssl.SSLSession
    public Object getValue(String name) {
        return null;
    }

    @Override // javax.net.ssl.SSLSession
    public String[] getValueNames() {
        return new String[0];
    }

    @Override // javax.net.ssl.SSLSession
    public boolean isValid() {
        return false;
    }

    @Override // javax.net.ssl.SSLSession
    public void removeValue(String name) {
    }

    @Override // javax.net.ssl.SSLSession
    public void invalidate() {
    }

    @Override // javax.net.ssl.SSLSession
    public void putValue(String name, Object value) {
    }
}
