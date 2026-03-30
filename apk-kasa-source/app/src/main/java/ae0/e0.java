package ae0;

import com.jcraft.jsch.SocketFactory;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

/* JADX INFO: compiled from: SSH2SocketFactory.java */
/* JADX INFO: loaded from: classes6.dex */
public class e0 implements SocketFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final javax.net.SocketFactory f372a;

    public e0(javax.net.SocketFactory socketFactory) {
        this.f372a = socketFactory;
    }

    @Override // com.jcraft.jsch.SocketFactory
    public Socket createSocket(String str, int i11) throws IOException {
        return this.f372a.createSocket(str, i11);
    }

    @Override // com.jcraft.jsch.SocketFactory
    public InputStream getInputStream(Socket socket) throws IOException {
        return socket.getInputStream();
    }

    @Override // com.jcraft.jsch.SocketFactory
    public OutputStream getOutputStream(Socket socket) throws IOException {
        return socket.getOutputStream();
    }
}
