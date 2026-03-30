package ia0;

import java.io.IOException;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: UDTClient.java */
/* JADX INFO: loaded from: classes6.dex */
public class e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f77972h = "ia0.e";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f77973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f77974b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f77975c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Thread f77976d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f77977e = 10000;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f77978f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f77979g = 1;

    public e(d endpoint) throws SocketException, UnknownHostException {
        this.f77973a = endpoint;
    }

    public boolean a(String host, int port) throws InterruptedException, IOException {
        a aVar = new a(this.f77973a, new ja0.b(InetAddress.getByName(host), port));
        this.f77974b = aVar;
        aVar.t(this.f77979g);
        v70.d.c("UDPEndPoint", "my destinationId: " + this.f77974b.i());
        if (this.f77979g == 0) {
            this.f77973a.h(this.f77974b);
        }
        this.f77973a.b(Long.valueOf(this.f77974b.i()), this.f77974b);
        this.f77973a.i();
        this.f77974b.u(this.f77978f);
        this.f77974b.q();
        while (!this.f77975c && !this.f77974b.l()) {
            Thread.sleep(50L);
        }
        v70.d.g("The UDTClient is connected");
        return this.f77974b.l();
    }

    public int b(byte[] data) throws IOException {
        return this.f77974b.h().e().read(data);
    }

    public void c(byte[] data) throws IOException {
        if (this.f77975c) {
            return;
        }
        this.f77974b.h().b(data);
    }

    public void d(long connectionTye) {
        this.f77979g = connectionTye;
    }

    public void e(long socketType) {
        this.f77978f = socketType;
    }

    public void f() {
        if (this.f77974b.l() && this.f77974b.f78066a) {
            com.tplink.libtpp2pstun.libs.udt.packets.h hVar = new com.tplink.libtpp2pstun.libs.udt.packets.h();
            hVar.f(this.f77974b.d().c());
            hVar.g(this.f77974b);
            try {
                this.f77973a.d(hVar);
                TimeUnit.MILLISECONDS.sleep(100L);
                this.f77973a.k();
            } catch (Exception e11) {
                v70.d.c(f77972h, "ERROR: Connection could not be stopped!\n" + e11);
            }
            this.f77975c = true;
        }
        this.f77973a.k();
    }
}
