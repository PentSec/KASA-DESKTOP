package be0;

import com.tplink.hellotp.util.r;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetSocketAddress;
import java.net.SocketException;

/* JADX INFO: compiled from: UDPClient.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DatagramSocket f1251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DatagramPacket f1252c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f1253d = new byte[8192];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1250a = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1254e = false;

    public void a(byte[] bArr, int i11) throws IOException {
        r.a("UDPClient", "broadcast");
        if (this.f1251b == null) {
            r.a("UDPClient", "must invoke open function first to create socket.");
            return;
        }
        if (bArr == null || bArr.length <= 0) {
            r.e("UDPClient", "data length < 0");
            return;
        }
        DatagramPacket datagramPacket = new DatagramPacket(bArr, bArr.length, new InetSocketAddress("255.255.255.255", i11));
        DatagramSocket datagramSocket = this.f1251b;
        if (datagramSocket != null) {
            datagramSocket.send(datagramPacket);
        }
    }

    public void b() {
        r.a("UDPClient", "close");
        DatagramSocket datagramSocket = this.f1251b;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f1251b = null;
            this.f1254e = false;
        }
    }

    public String c() {
        DatagramPacket datagramPacket = this.f1252c;
        return datagramPacket != null ? datagramPacket.getAddress().getHostAddress() : "";
    }

    public DatagramSocket d() {
        return this.f1251b;
    }

    public void e() throws SocketException {
        r.a("UDPClient", "open");
        if (this.f1251b != null) {
            r.a("UDPClient", "close socket");
            this.f1251b.close();
            this.f1251b = null;
            this.f1254e = false;
        }
        try {
            if (this.f1250a != -1) {
                this.f1251b = new DatagramSocket(this.f1250a);
            } else {
                this.f1251b = new DatagramSocket();
            }
            this.f1251b.setBroadcast(true);
            this.f1254e = true;
        } catch (SocketException e11) {
            this.f1254e = false;
            throw e11;
        }
    }

    public byte[] f(int i11) {
        if (this.f1251b == null) {
            r.a("UDPClient", "receive - must invoke open function first to create socket.");
            return null;
        }
        if (this.f1252c == null) {
            byte[] bArr = this.f1253d;
            this.f1252c = new DatagramPacket(bArr, bArr.length);
        }
        try {
            this.f1251b.setSoTimeout(i11);
        } catch (SocketException e11) {
            e11.printStackTrace();
        }
        try {
            this.f1251b.receive(this.f1252c);
            int length = this.f1252c.getLength();
            if (length > 0) {
                byte[] bArr2 = new byte[length];
                for (int i12 = 0; i12 < length; i12++) {
                    bArr2[i12] = this.f1252c.getData()[i12];
                }
                return bArr2;
            }
        } catch (IOException unused) {
        }
        return null;
    }
}
