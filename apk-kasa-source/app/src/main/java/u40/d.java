package u40;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.SecureRandom;
import javax.net.ssl.SSLSocketFactory;
import org.bouncycastle.crypto.tls.l0;

/* JADX INFO: compiled from: TPSSLSocketFactory.java */
/* JADX INFO: loaded from: classes6.dex */
public class d extends SSLSocketFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String[] f90612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String[] f90613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private v40.b f90614c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f90615d = 30000;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f90616e = 15000;

    public d(String[] protocols, String[] suites, v40.b tlsPSKBean) {
        this.f90612a = protocols;
        this.f90613b = suites;
        this.f90614c = tlsPSKBean;
    }

    private Socket a(Socket socket, String host, int port) throws IOException {
        if (socket == null) {
            socket = new Socket();
        }
        if (!socket.isConnected()) {
            socket.connect(new InetSocketAddress(host, port), this.f90615d);
            socket.setSoTimeout(this.f90616e);
        }
        return new c(new l0(socket.getInputStream(), socket.getOutputStream(), new SecureRandom()), this.f90612a, this.f90613b, this.f90614c);
    }

    public void b(int timeout) {
        this.f90615d = timeout;
    }

    public void c(int timeout) {
        this.f90616e = timeout;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public Socket createSocket(Socket s11, String host, int port, boolean autoClose) throws IOException {
        return a(s11, host, port);
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getDefaultCipherSuites() {
        String[] strArr = this.f90613b;
        return strArr == null ? new String[0] : strArr;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getSupportedCipherSuites() {
        String[] strArr = this.f90613b;
        return strArr == null ? new String[0] : strArr;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String host, int port) throws IOException {
        return a(null, host, port);
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String host, int port, InetAddress localHost, int localPort) throws IOException {
        return a(null, host, port);
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress host, int port) throws IOException {
        return a(null, host.getHostName(), port);
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress address, int port, InetAddress localAddress, int localPort) throws IOException {
        return a(null, address.getHostName(), port);
    }
}
