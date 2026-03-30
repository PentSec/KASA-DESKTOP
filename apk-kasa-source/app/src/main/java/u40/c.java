package u40;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import javax.net.ssl.HandshakeCompletedListener;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import org.bouncycastle.crypto.tls.l0;

/* JADX INFO: compiled from: TPSSLSocket.java */
/* JADX INFO: loaded from: classes6.dex */
public class c extends SSLSocket {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private l0 f90608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String[] f90609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String[] f90610c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private v40.b f90611d;

    c(l0 tlsClientProtocol, String[] protocols, String[] suites, v40.b tlsPSKBean) {
        this.f90608a = tlsClientProtocol;
        this.f90609b = protocols;
        this.f90610c = suites;
        this.f90611d = tlsPSKBean;
    }

    @Override // java.net.Socket, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        l0 l0Var = this.f90608a;
        if (l0Var != null) {
            l0Var.g();
        }
        super.close();
    }

    public void connect() throws IOException {
        l0 l0Var = this.f90608a;
        if (l0Var != null) {
            l0Var.Z(new a(this.f90611d));
        }
    }

    @Override // javax.net.ssl.SSLSocket
    public boolean getEnableSessionCreation() {
        return true;
    }

    @Override // javax.net.ssl.SSLSocket
    public String[] getEnabledCipherSuites() {
        String[] strArr = this.f90610c;
        return strArr == null ? new String[0] : strArr;
    }

    @Override // javax.net.ssl.SSLSocket
    public String[] getEnabledProtocols() {
        String[] strArr = this.f90609b;
        return strArr == null ? new String[0] : strArr;
    }

    @Override // java.net.Socket
    public InputStream getInputStream() throws IOException {
        l0 l0Var = this.f90608a;
        if (l0Var != null) {
            return l0Var.q();
        }
        return null;
    }

    @Override // javax.net.ssl.SSLSocket
    public boolean getNeedClientAuth() {
        return false;
    }

    @Override // java.net.Socket
    public OutputStream getOutputStream() throws IOException {
        l0 l0Var = this.f90608a;
        if (l0Var != null) {
            return l0Var.r();
        }
        return null;
    }

    @Override // javax.net.ssl.SSLSocket
    public SSLSession getSession() {
        return new b();
    }

    @Override // javax.net.ssl.SSLSocket
    public String[] getSupportedCipherSuites() {
        String[] strArr = this.f90610c;
        return strArr == null ? new String[0] : strArr;
    }

    @Override // javax.net.ssl.SSLSocket
    public String[] getSupportedProtocols() {
        String[] strArr = this.f90609b;
        return strArr == null ? new String[0] : strArr;
    }

    @Override // javax.net.ssl.SSLSocket
    public boolean getUseClientMode() {
        return true;
    }

    @Override // javax.net.ssl.SSLSocket
    public boolean getWantClientAuth() {
        return false;
    }

    @Override // javax.net.ssl.SSLSocket
    public void startHandshake() throws IOException {
        l0 l0Var = this.f90608a;
        if (l0Var != null) {
            l0Var.Z(new a(this.f90611d));
        }
    }

    @Override // javax.net.ssl.SSLSocket
    public void addHandshakeCompletedListener(HandshakeCompletedListener listener) {
    }

    @Override // javax.net.ssl.SSLSocket
    public void removeHandshakeCompletedListener(HandshakeCompletedListener listener) {
    }

    @Override // javax.net.ssl.SSLSocket
    public void setEnableSessionCreation(boolean flag) {
    }

    @Override // javax.net.ssl.SSLSocket
    public void setEnabledCipherSuites(String[] suites) {
    }

    @Override // javax.net.ssl.SSLSocket
    public void setEnabledProtocols(String[] protocols) {
    }

    @Override // javax.net.ssl.SSLSocket
    public void setNeedClientAuth(boolean need) {
    }

    @Override // javax.net.ssl.SSLSocket
    public void setUseClientMode(boolean mode) {
    }

    @Override // javax.net.ssl.SSLSocket
    public void setWantClientAuth(boolean want) {
    }
}
