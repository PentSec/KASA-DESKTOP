package ea0;

import com.tplink.libtpp2pstun.libs.stun.attribute.MessageAttributeException;
import com.tplink.libtpp2pstun.libs.stun.attribute.MessageAttributeInterface$MessageAttributeType;
import com.tplink.libtpp2pstun.libs.stun.attribute.MessageAttributeParsingException;
import com.tplink.libtpp2pstun.libs.stun.header.MessageHeaderInterface$MessageHeaderType;
import com.tplink.libtpp2pstun.libs.stun.header.MessageHeaderParsingException;
import com.tplink.libtpp2pstun.libs.stun.util.UtilityException;
import ga0.e;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketTimeoutException;

/* JADX INFO: compiled from: NatDiscoveryContext.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    InetAddress f75040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f75041b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f75042c;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    ea0.a f75048i;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f75043d = 100;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    e f75044e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    ga0.b f75045f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    boolean f75046g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    DatagramSocket f75047h = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    boolean f75049j = false;

    /* JADX INFO: compiled from: NatDiscoveryContext.java */
    public static class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private b f75050a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f75051b;

        public a(b fdt) {
            this.f75050a = fdt;
        }

        public boolean a() {
            return this.f75051b;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                this.f75051b = this.f75050a.j();
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: ea0.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: NatDiscoveryContext.java */
    public static class C0465b extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private b f75052a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f75053b;

        public C0465b(b fdt) {
            this.f75052a = fdt;
        }

        public boolean a() {
            return this.f75053b;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                this.f75053b = this.f75052a.i();
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: compiled from: NatDiscoveryContext.java */
    public static class c extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private b f75054a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f75055b;

        public c(b fdt) {
            this.f75054a = fdt;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                this.f75055b = this.f75054a.k();
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: compiled from: NatDiscoveryContext.java */
    public static class d extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private b f75056a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f75057b;

        public d(b fdt) {
            this.f75056a = fdt;
        }

        public int a() {
            return this.f75057b;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                this.f75057b = this.f75056a.l();
            } catch (Exception unused) {
            }
        }
    }

    public b(InetAddress sourceIaddress, String stunServer, int stunServerPort) {
        this.f75048i = null;
        this.f75040a = sourceIaddress;
        this.f75041b = stunServer;
        this.f75042c = stunServerPort;
        this.f75048i = new ea0.a(sourceIaddress);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean i() throws MessageAttributeParsingException, IOException, UtilityException, MessageHeaderParsingException {
        int i11 = this.f75043d;
        DatagramSocket datagramSocket = new DatagramSocket(new InetSocketAddress(this.f75040a, 0));
        this.f75047h = datagramSocket;
        datagramSocket.connect(new InetSocketAddress(this.f75041b, this.f75042c));
        this.f75047h.setSoTimeout(i11);
        if (!this.f75049j) {
            try {
                ha0.a aVar = new ha0.a(MessageHeaderInterface$MessageHeaderType.BindingRequest);
                aVar.c();
                aVar.a(new ga0.a());
                byte[] bArrD = aVar.d();
                this.f75047h.send(new DatagramPacket(bArrD, bArrD.length));
                v70.d.c("NatDiscoveryContext", "Test 1: Binding Request sent.");
                ha0.a aVar2 = new ha0.a();
                int i12 = 0;
                while (true) {
                    if (aVar2.b(aVar)) {
                        break;
                    }
                    DatagramPacket datagramPacket = new DatagramPacket(new byte[200], 200);
                    this.f75047h.receive(datagramPacket);
                    ha0.a aVarH = ha0.a.h(datagramPacket.getData());
                    aVarH.g(datagramPacket.getData());
                    int i13 = i12 + 1;
                    if (i12 >= 10) {
                        aVar2 = aVarH;
                        break;
                    }
                    i12 = i13;
                    aVar2 = aVarH;
                }
                this.f75044e = (e) aVar2.e(MessageAttributeInterface$MessageAttributeType.MappedAddress);
                this.f75045f = (ga0.b) aVar2.e(MessageAttributeInterface$MessageAttributeType.ChangedAddress);
                ga0.d dVar = (ga0.d) aVar2.e(MessageAttributeInterface$MessageAttributeType.ErrorCode);
                if (dVar != null) {
                    this.f75048i.h(dVar.i(), dVar.h());
                    v70.d.c("NatDiscoveryContext", "Message header contains an Errorcode message attribute.");
                    return false;
                }
                e eVar = this.f75044e;
                if (eVar != null && this.f75045f != null) {
                    this.f75048i.n(eVar.h().b());
                    this.f75048i.o(this.f75044e.i());
                    this.f75048i.l(this.f75047h.getLocalAddress());
                    this.f75048i.m(this.f75047h.getLocalPort());
                    if (this.f75044e.i() != this.f75047h.getLocalPort() || !this.f75044e.h().b().equals(this.f75047h.getLocalAddress())) {
                        v70.d.c("NatDiscoveryContext", "Node is natted.");
                        return true;
                    }
                    v70.d.c("NatDiscoveryContext", "Node is not natted.");
                    this.f75046g = false;
                    return true;
                }
                this.f75048i.h(700, "The server is sending an incomplete response (Mapped Address and Changed Address message attributes are missing). The client should not retry.");
                v70.d.c("NatDiscoveryContext", "Response does not contain a Mapped Address or Changed Address message attribute.");
                return false;
            } catch (SocketTimeoutException unused) {
                v70.d.c("NatDiscoveryContext", "Test 1: Socket timeout while receiving the response.");
                this.f75048i.g();
                v70.d.c("NatDiscoveryContext", "Node is not capable of UDP communication.");
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean j() throws MessageAttributeParsingException, IOException, UtilityException, MessageHeaderParsingException {
        int i11 = this.f75043d;
        if (!this.f75049j) {
            try {
                this.f75047h.connect(this.f75045f.h().b(), this.f75045f.i());
                this.f75047h.setSoTimeout(i11);
                ha0.a aVar = new ha0.a(MessageHeaderInterface$MessageHeaderType.BindingRequest);
                aVar.c();
                aVar.a(new ga0.a());
                byte[] bArrD = aVar.d();
                this.f75047h.send(new DatagramPacket(bArrD, bArrD.length));
                v70.d.c("NatDiscoveryContext", "Test 1 redo with changed address: Binding Request sent.");
                ha0.a aVar2 = new ha0.a();
                int i12 = 0;
                while (true) {
                    if (aVar2.b(aVar)) {
                        break;
                    }
                    DatagramPacket datagramPacket = new DatagramPacket(new byte[200], 200);
                    this.f75047h.receive(datagramPacket);
                    ha0.a aVarH = ha0.a.h(datagramPacket.getData());
                    aVarH.g(datagramPacket.getData());
                    int i13 = i12 + 1;
                    if (i12 >= 10) {
                        aVar2 = aVarH;
                        break;
                    }
                    i12 = i13;
                    aVar2 = aVarH;
                }
                e eVar = (e) aVar2.e(MessageAttributeInterface$MessageAttributeType.MappedAddress);
                ga0.d dVar = (ga0.d) aVar2.e(MessageAttributeInterface$MessageAttributeType.ErrorCode);
                if (dVar != null) {
                    this.f75048i.h(dVar.i(), dVar.h());
                    v70.d.c("NatDiscoveryContext", "Message header contains an Errorcode message attribute.");
                    return false;
                }
                if (eVar == null) {
                    this.f75048i.h(700, "The server is sending an incomplete response (Mapped Address message attribute is missing). The client should not retry.");
                    v70.d.c("NatDiscoveryContext", "Response does not contain a Mapped Address message attribute.");
                    return false;
                }
                if (this.f75044e.i() == eVar.i() && this.f75044e.h().b().equals(eVar.h().b())) {
                    return true;
                }
                this.f75048i.q();
                v70.d.c("NatDiscoveryContext", "Node is behind a symmetric NAT.");
                return false;
            } catch (SocketTimeoutException unused) {
                v70.d.c("NatDiscoveryContext", "Test 1 redo with changed address: Socket timeout while receiving the response.");
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int k() throws IOException, UtilityException, MessageAttributeException, MessageHeaderParsingException {
        int i11 = this.f75043d;
        if (this.f75049j) {
            return 3;
        }
        DatagramSocket datagramSocket = null;
        try {
            DatagramSocket datagramSocket2 = new DatagramSocket(new InetSocketAddress(this.f75040a, 0));
            datagramSocket2.connect(new InetSocketAddress(this.f75041b, this.f75042c));
            datagramSocket2.setSoTimeout(i11);
            ha0.a aVar = new ha0.a(MessageHeaderInterface$MessageHeaderType.BindingRequest);
            aVar.c();
            ga0.a aVar2 = new ga0.a();
            aVar2.i();
            aVar2.j();
            aVar.a(aVar2);
            byte[] bArrD = aVar.d();
            datagramSocket2.send(new DatagramPacket(bArrD, bArrD.length));
            v70.d.c("NatDiscoveryContext", "Test 2: Binding Request sent.");
            int localPort = datagramSocket2.getLocalPort();
            InetAddress localAddress = datagramSocket2.getLocalAddress();
            datagramSocket2.close();
            DatagramSocket datagramSocket3 = new DatagramSocket(localPort, localAddress);
            try {
                datagramSocket3.connect(this.f75045f.h().b(), this.f75045f.i());
                datagramSocket3.setSoTimeout(i11);
                ha0.a aVar3 = new ha0.a();
                int i12 = 0;
                while (true) {
                    if (aVar3.b(aVar)) {
                        break;
                    }
                    DatagramPacket datagramPacket = new DatagramPacket(new byte[200], 200);
                    datagramSocket3.receive(datagramPacket);
                    ha0.a aVarH = ha0.a.h(datagramPacket.getData());
                    aVarH.g(datagramPacket.getData());
                    int i13 = i12 + 1;
                    if (i12 >= 10) {
                        aVar3 = aVarH;
                        break;
                    }
                    i12 = i13;
                    aVar3 = aVarH;
                }
                datagramSocket3.close();
                ga0.d dVar = (ga0.d) aVar3.e(MessageAttributeInterface$MessageAttributeType.ErrorCode);
                if (dVar == null) {
                    return 1;
                }
                this.f75048i.h(dVar.i(), dVar.h());
                v70.d.c("NatDiscoveryContext", "Message header contains an Errorcode message attribute.");
                return 0;
            } catch (SocketTimeoutException unused) {
                datagramSocket = datagramSocket3;
                if (datagramSocket != null) {
                    datagramSocket.close();
                }
                v70.d.c("NatDiscoveryContext", "Test 2: Socket timeout while receiving the response.");
                return 2;
            }
        } catch (SocketTimeoutException unused2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int l() throws IOException, UtilityException, MessageAttributeException, MessageHeaderParsingException {
        ha0.a aVar;
        DatagramSocket datagramSocket;
        int i11 = this.f75043d;
        if (this.f75049j) {
            return 3;
        }
        DatagramSocket datagramSocket2 = null;
        try {
            DatagramSocket datagramSocket3 = new DatagramSocket(new InetSocketAddress(this.f75040a, 0));
            datagramSocket3.connect(new InetSocketAddress(this.f75041b, this.f75042c));
            datagramSocket3.setSoTimeout(i11);
            aVar = new ha0.a(MessageHeaderInterface$MessageHeaderType.BindingRequest);
            aVar.c();
            ga0.a aVar2 = new ga0.a();
            aVar2.j();
            aVar.a(aVar2);
            byte[] bArrD = aVar.d();
            datagramSocket3.send(new DatagramPacket(bArrD, bArrD.length));
            v70.d.c("NatDiscoveryContext", "Test 3: Binding Request sent.");
            int localPort = datagramSocket3.getLocalPort();
            InetAddress localAddress = datagramSocket3.getLocalAddress();
            datagramSocket3.close();
            datagramSocket = new DatagramSocket(localPort, localAddress);
        } catch (SocketTimeoutException unused) {
        }
        try {
            datagramSocket.connect(InetAddress.getByName(this.f75041b), this.f75045f.i());
            datagramSocket.setSoTimeout(i11);
            ha0.a aVar3 = new ha0.a();
            int i12 = 0;
            while (true) {
                if (aVar3.b(aVar)) {
                    break;
                }
                DatagramPacket datagramPacket = new DatagramPacket(new byte[200], 200);
                datagramSocket.receive(datagramPacket);
                ha0.a aVarH = ha0.a.h(datagramPacket.getData());
                aVarH.g(datagramPacket.getData());
                int i13 = i12 + 1;
                if (i12 >= 10) {
                    aVar3 = aVarH;
                    break;
                }
                i12 = i13;
                aVar3 = aVarH;
            }
            datagramSocket.close();
            ga0.d dVar = (ga0.d) aVar3.e(MessageAttributeInterface$MessageAttributeType.ErrorCode);
            if (dVar == null) {
                return 1;
            }
            this.f75048i.h(dVar.i(), dVar.h());
            v70.d.c("NatDiscoveryContext", "Message header contains an Errorcode message attribute.");
            return 0;
        } catch (SocketTimeoutException unused2) {
            datagramSocket2 = datagramSocket;
            if (datagramSocket2 != null) {
                datagramSocket2.close();
            }
            v70.d.c("NatDiscoveryContext", "Test 3: Socket timeout while receiving the response.");
            return 2;
        }
    }

    public ea0.a e() {
        return this.f75048i;
    }

    public void f() {
        this.f75043d *= 2;
    }

    public void g() {
        this.f75049j = true;
    }

    public ea0.a h() throws IOException, UtilityException, MessageAttributeException, MessageHeaderParsingException {
        int iA;
        this.f75044e = null;
        this.f75045f = null;
        this.f75046g = true;
        this.f75047h = null;
        C0465b c0465b = new C0465b(this);
        c0465b.start();
        c cVar = new c(this);
        cVar.start();
        while (true) {
            if (!c0465b.isAlive() && !cVar.isAlive()) {
                break;
            }
            try {
                Thread.sleep(100L);
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
        }
        if (c0465b.a()) {
            int iK = k();
            if (iK != -1) {
                if (iK == 1 && !this.f75046g) {
                    this.f75048i.j();
                }
                if (iK == 1 && this.f75046g) {
                    this.f75048i.i();
                }
                if (iK == 2 && !this.f75046g) {
                    this.f75048i.r();
                }
            }
            if (iK == 2 && this.f75046g) {
                a aVar = new a(this);
                aVar.start();
                d dVar = new d(this);
                dVar.start();
                while (true) {
                    if (!aVar.isAlive() && !dVar.isAlive()) {
                        break;
                    }
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException e12) {
                        e12.printStackTrace();
                    }
                }
                if (aVar.a() && (iA = dVar.a()) != -1) {
                    if (iA == 1 && this.f75046g) {
                        this.f75048i.p();
                    }
                    if (iA == 2) {
                        this.f75048i.k();
                    }
                }
            }
        }
        DatagramSocket datagramSocket = this.f75047h;
        if (datagramSocket != null && !datagramSocket.isClosed()) {
            this.f75047h.close();
        }
        return this.f75048i;
    }

    public void m() throws MessageAttributeParsingException, IOException, UtilityException, MessageHeaderParsingException {
        i();
        DatagramSocket datagramSocket = this.f75047h;
        if (datagramSocket != null) {
            datagramSocket.close();
        }
    }
}
