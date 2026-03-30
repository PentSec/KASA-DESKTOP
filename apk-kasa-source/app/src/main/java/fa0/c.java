package fa0;

import com.tplink.libtpmediastatistics.SSLClient;
import ia0.e;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketAddress;
import java.net.SocketTimeoutException;
import v70.d;

/* JADX INFO: compiled from: PunchContext.java */
/* JADX INFO: loaded from: classes6.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DatagramSocket f75923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DatagramSocket f75924b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MulticastSocket f75925c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ea0.c f75926d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ea0.c f75927e;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f75932j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f75934l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f75935m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final String f75936n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f75937o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final byte[] f75938p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final byte[] f75939q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private j90.a<byte[]> f75943u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private k90.a f75944v;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Object f75928f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f75929g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private e f75930h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f75931i = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f75933k = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f75940r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f75941s = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f75942t = 0;

    public c(String session, ea0.c appNatInfo, ea0.c deviceNatInfo, DatagramSocket socket) {
        this.f75932j = false;
        this.f75934l = -1;
        this.f75936n = session;
        this.f75926d = appNatInfo;
        this.f75927e = deviceNatInfo;
        this.f75923a = socket;
        String str = ((char) (session.charAt(0) + 1)) + session.substring(1);
        this.f75937o = str;
        this.f75935m = session.length();
        this.f75938p = session.getBytes();
        this.f75939q = str.getBytes();
        if (deviceNatInfo.c() == m90.c.f82622e) {
            this.f75932j = true;
        }
        try {
            MulticastSocket multicastSocket = new MulticastSocket((SocketAddress) null);
            this.f75925c = multicastSocket;
            multicastSocket.setReuseAddress(true);
            if (socket.getReuseAddress()) {
                d.c("STUN_CONTEXT_PUNCH_CONTEXT", "support reuse address");
                this.f75925c.bind(new InetSocketAddress(appNatInfo.a(), appNatInfo.b()));
            } else {
                d.c("STUN_CONTEXT_PUNCH_CONTEXT", "don't support reuse address");
                this.f75925c.bind(new InetSocketAddress(appNatInfo.a(), 0));
            }
            this.f75925c.setTimeToLive(5);
            socket.setSendBufferSize(131072);
            socket.setReceiveBufferSize(131072);
            socket.setSoTimeout(2500);
            if (appNatInfo.b() == appNatInfo.e()) {
                this.f75940r |= 1;
                DatagramSocket datagramSocket = new DatagramSocket(new InetSocketAddress(appNatInfo.a(), c(appNatInfo.b())));
                this.f75924b = datagramSocket;
                datagramSocket.setSendBufferSize(131072);
                this.f75924b.setReceiveBufferSize(131072);
                this.f75924b.setSoTimeout(2500);
            }
            if (deviceNatInfo.b() == deviceNatInfo.e()) {
                this.f75940r |= 2;
                this.f75934l = c(deviceNatInfo.b());
            }
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    private int c(int port) {
        int i11 = port + 1000;
        return i11 >= 65536 ? (i11 % 65536) + 49152 : i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(final DatagramSocket socketReceiver) {
        int length = this.f75936n.getBytes().length;
        DatagramPacket datagramPacket = new DatagramPacket(new byte[length], length);
        while (!this.f75933k) {
            try {
                socketReceiver.receive(datagramPacket);
                String hostAddress = datagramPacket.getAddress().getHostAddress();
                int port = datagramPacket.getPort();
                String str = new String(datagramPacket.getData());
                if (str.equals(this.f75936n)) {
                    d.c("STUN_CONTEXT_PUNCH_CONTEXT_RECEIVE", "receive syn [" + str + "] from " + hostAddress + SSLClient.COLON + port);
                    g(socketReceiver, hostAddress, port);
                    if (this.f75932j) {
                        h(socketReceiver, hostAddress, port);
                    }
                } else if (str.equals(this.f75937o)) {
                    d.c("STUN_CONTEXT_PUNCH_CONTEXT_RECEIVE", "receive ack [" + str + "] from " + hostAddress + SSLClient.COLON + port);
                    DatagramPacket datagramPacket2 = new DatagramPacket(this.f75937o.getBytes(), this.f75937o.getBytes().length, new InetSocketAddress(hostAddress, port));
                    for (int i11 = 0; i11 < 3; i11++) {
                        socketReceiver.send(datagramPacket2);
                    }
                    d.c("STUN_CONTEXT_PUNCH_CONTEXT", "udt connect ip:" + hostAddress);
                    int iM = m(hostAddress, port, socketReceiver);
                    if (iM == 1) {
                        n();
                        this.f75943u.c();
                        return;
                    } else {
                        if (iM == -1) {
                            this.f75944v.d(-2030);
                            this.f75943u.a();
                            return;
                        }
                        return;
                    }
                }
            } catch (SocketTimeoutException unused) {
                d.c("STUN_CONTEXT_PUNCH_CONTEXT", "throw timeout exception when receive syn/ack");
                this.f75944v.d(-2027);
                int i12 = this.f75942t;
                this.f75942t = i12 + 1;
                if (i12 >= 4) {
                    this.f75943u.a();
                    return;
                }
            } catch (IOException unused2) {
                this.f75944v.d(-2027);
                this.f75943u.a();
                return;
            } catch (Exception e11) {
                e11.printStackTrace();
                this.f75944v.d(-2027);
                this.f75943u.a();
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        byte[] bArr = new byte[32768];
        while (!this.f75933k) {
            try {
                int iB = this.f75930h.b(bArr);
                if (iB > 0) {
                    byte[] bArr2 = new byte[iB];
                    System.arraycopy(bArr, 0, bArr2, 0, iB);
                    this.f75943u.b(bArr2);
                }
            } catch (IOException unused) {
                this.f75944v.d(-2029);
            } catch (Exception unused2) {
                return;
            }
        }
    }

    private void g(DatagramSocket socket, String ip2, int port) {
        int length = this.f75939q.length;
        try {
            DatagramPacket datagramPacket = new DatagramPacket(this.f75939q, length, new InetSocketAddress(ip2, port));
            d.c("STUN_CONTEXT_PUNCH_CONTEXT_SEND", "send ack [" + this.f75937o + "] to " + ip2 + SSLClient.COLON + port);
            socket.send(datagramPacket);
            int i11 = this.f75941s + 1;
            this.f75941s = i11;
            if (i11 >= 3) {
                for (int i12 = 0; i12 < 10; i12++) {
                    socket.send(new DatagramPacket(this.f75939q, length, new InetSocketAddress(ip2, ((socket == this.f75923a && port == this.f75927e.e()) ? i12 : 0) + port)));
                }
            }
        } catch (IOException unused) {
        }
    }

    private void h(DatagramSocket socket, String ip2, int port) {
        int length = this.f75939q.length;
        for (int i11 = 0; i11 < 10; i11++) {
            try {
                DatagramPacket datagramPacket = new DatagramPacket(this.f75939q, length, new InetSocketAddress(ip2, port + i11));
                for (int i12 = 0; i12 < 3; i12++) {
                    socket.send(datagramPacket);
                }
            } catch (Exception unused) {
                return;
            }
        }
    }

    private void j(boolean isAppFpAddress, boolean isDeviceFpAddress) {
        DatagramSocket datagramSocket = isAppFpAddress ? this.f75924b : this.f75923a;
        int length = this.f75938p.length;
        try {
            String strA = this.f75927e.a();
            int iB = this.f75927e.b();
            String strD = this.f75927e.d();
            int iE = isDeviceFpAddress ? this.f75934l : this.f75927e.e();
            DatagramPacket datagramPacket = new DatagramPacket(new byte[0], 0, new InetSocketAddress(strD, iE));
            for (int i11 = 0; i11 < 3; i11++) {
                this.f75925c.send(datagramPacket);
            }
            DatagramPacket datagramPacket2 = new DatagramPacket(this.f75938p, length, new InetSocketAddress(strA, iB));
            for (int i12 = 0; i12 < 3; i12++) {
                datagramSocket.send(datagramPacket2);
            }
            d.c("STUN_CONTEXT_PUNCH_CONTEXT_SEND", "send syn [" + this.f75936n + "] to " + strA + SSLClient.COLON + iB);
            DatagramPacket datagramPacket3 = new DatagramPacket(this.f75938p, length, new InetSocketAddress(strD, iE));
            for (int i13 = 0; i13 < 6; i13++) {
                datagramSocket.send(datagramPacket3);
            }
            d.c("STUN_CONTEXT_PUNCH_CONTEXT_SEND", "send syn [" + this.f75936n + "] to " + strD + SSLClient.COLON + iE);
        } catch (IOException unused) {
        }
    }

    private void k(DatagramSocket socket, String ip2, int port) {
        int length = this.f75938p.length;
        for (int i11 = 0; i11 < 10; i11++) {
            try {
                DatagramPacket datagramPacket = new DatagramPacket(this.f75938p, length, new InetSocketAddress(ip2, port + i11));
                for (int i12 = 0; i12 < 3; i12++) {
                    socket.send(datagramPacket);
                }
            } catch (Exception unused) {
                return;
            }
        }
    }

    private void l(final DatagramSocket socketReceiver) {
        n90.b.a(new Runnable() { // from class: fa0.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f75920a.d(socketReceiver);
            }
        });
    }

    private int m(String ip2, int port, DatagramSocket datagramSocket) {
        e eVar;
        e eVar2 = null;
        try {
            eVar = new e(new ia0.d(datagramSocket));
        } catch (Exception e11) {
            e = e11;
        }
        try {
            eVar.e(1L);
            eVar.d(0L);
            boolean zA = eVar.a(ip2, port);
            synchronized (this.f75928f) {
                if (this.f75929g || !zA) {
                    d.c("STUN_CONTEXT_PUNCH_CONTEXT", "punch failure!!!");
                    eVar.f();
                    return 0;
                }
                this.f75929g = true;
                this.f75930h = eVar;
                d.c("STUN_CONTEXT_PUNCH_CONTEXT", "punch success!!!");
                return 1;
            }
        } catch (Exception e12) {
            e = e12;
            eVar2 = eVar;
            e.printStackTrace();
            if (eVar2 == null) {
                return -1;
            }
            eVar2.f();
            return -1;
        }
    }

    public void f(j90.a<byte[]> punchCallback, k90.a errorCollector) {
        this.f75943u = punchCallback;
        this.f75944v = errorCollector;
    }

    public void i(byte[] data) {
        try {
            this.f75930h.c(data);
        } catch (Exception unused) {
        }
    }

    public void n() {
        n90.b.a(new Runnable() { // from class: fa0.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f75922a.e();
            }
        });
    }

    public void o() {
        this.f75933k = true;
        e eVar = this.f75930h;
        if (eVar != null) {
            eVar.f();
        }
        MulticastSocket multicastSocket = this.f75925c;
        if (multicastSocket != null && !multicastSocket.isClosed()) {
            this.f75925c.close();
        }
        DatagramSocket datagramSocket = this.f75923a;
        if (datagramSocket != null && !datagramSocket.isClosed()) {
            this.f75923a.close();
        }
        DatagramSocket datagramSocket2 = this.f75924b;
        if (datagramSocket2 != null && !datagramSocket2.isClosed()) {
            this.f75924b.close();
        }
        d.c("STUN_CONTEXT_PUNCH_CONTEXT", "close UDT connection");
    }

    public void p() {
        DatagramSocket datagramSocket;
        if (this.f75933k) {
            return;
        }
        String strD = this.f75927e.d();
        int i11 = this.f75940r;
        if (i11 == 1) {
            DatagramSocket datagramSocket2 = this.f75924b;
            if (datagramSocket2 != null) {
                l(datagramSocket2);
                j(true, false);
                if (this.f75932j) {
                    k(this.f75924b, strD, this.f75927e.e());
                }
            }
        } else if (i11 != 2) {
            if (i11 == 3 && (datagramSocket = this.f75924b) != null) {
                l(datagramSocket);
                j(true, true);
                if (this.f75932j) {
                    k(this.f75924b, strD, this.f75934l);
                }
            }
        } else if (this.f75923a != null) {
            j(false, true);
            if (this.f75932j) {
                k(this.f75923a, strD, this.f75934l);
            }
        }
        DatagramSocket datagramSocket3 = this.f75923a;
        if (datagramSocket3 == null) {
            return;
        }
        l(datagramSocket3);
        j(false, false);
        if (this.f75932j) {
            k(this.f75923a, strD, this.f75927e.e());
        }
        MulticastSocket multicastSocket = this.f75925c;
        if (multicastSocket == null || multicastSocket.isClosed()) {
            return;
        }
        this.f75925c.close();
    }
}
