package o7;

import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.util.LinkedList;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: SSLSocketFactoryCompat.java */
/* JADX INFO: loaded from: classes3.dex */
public class f extends SSLSocketFactory {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String[] f83958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String[] f83959c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SSLSocketFactory f83960a;

    static {
        try {
            SSLSocket sSLSocket = (SSLSocket) SSLSocketFactory.getDefault().createSocket();
            if (sSLSocket != null) {
                LinkedList linkedList = new LinkedList();
                for (String str : sSLSocket.getSupportedProtocols()) {
                    if (!str.toUpperCase().contains("SSL")) {
                        linkedList.add(str);
                    }
                }
                f83958b = (String[]) linkedList.toArray(new String[linkedList.size()]);
            }
        } catch (IOException e11) {
            throw new RuntimeException(e11);
        }
    }

    public f(SSLSocketFactory sSLSocketFactory) {
        this.f83960a = sSLSocketFactory;
    }

    private Socket a(Socket socket) {
        String[] strArr;
        if ((socket instanceof SSLSocket) && (strArr = f83958b) != null) {
            ((SSLSocket) socket).setEnabledProtocols(strArr);
        }
        return socket;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket() throws IOException {
        return this.f83960a.createSocket();
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getDefaultCipherSuites() {
        return f83959c;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getSupportedCipherSuites() {
        return f83959c;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public Socket createSocket(Socket socket, String str, int i11, boolean z11) throws IOException {
        return a(this.f83960a.createSocket(socket, str, i11, z11));
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i11) throws IOException {
        return a(this.f83960a.createSocket(str, i11));
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i11, InetAddress inetAddress, int i12) throws IOException {
        return a(this.f83960a.createSocket(str, i11, inetAddress, i12));
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i11) throws IOException {
        return a(this.f83960a.createSocket(inetAddress, i11));
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i11, InetAddress inetAddress2, int i12) throws IOException {
        return a(this.f83960a.createSocket(inetAddress, i11, inetAddress2, i12));
    }
}
