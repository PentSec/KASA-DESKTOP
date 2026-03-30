package ia0;

import com.j256.ormlite.stmt.query.SimpleComparison;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.SynchronousQueue;

/* JADX INFO: compiled from: UDPEndPoint.java */
/* JADX INFO: loaded from: classes6.dex */
public class d {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f77955p = "ia0.d";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f77956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DatagramSocket f77957b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private k f77959d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private h f77960e;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private k f77968m;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Long, k> f77958c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final SynchronousQueue<k> f77961f = new SynchronousQueue<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f77962g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile boolean f77963h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile int f77964i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f77965j = System.currentTimeMillis();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final DatagramPacket f77966k = new DatagramPacket(new byte[1400], 1400);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f77967l = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f77969n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Object f77970o = new Object();

    /* JADX INFO: compiled from: UDPEndPoint.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                d.this.c();
            } catch (Exception e11) {
                v70.d.b(d.f77955p, e11);
            }
        }
    }

    public d(DatagramSocket socket) throws SocketException {
        this.f77957b = socket;
        this.f77956a = socket.getLocalPort();
        socket.setSoTimeout(100000);
        socket.setReceiveBufferSize(131072);
    }

    public void b(Long destinationID, k session) {
        v70.d.g("Storing session <" + destinationID + SimpleComparison.GREATER_THAN_OPERATION);
        this.f77964i = this.f77964i + 1;
        this.f77958c.put(destinationID, session);
    }

    protected void c() throws IOException {
        k kVar;
        while (!this.f77963h) {
            try {
                this.f77957b.receive(this.f77966k);
                ja0.b bVar = new ja0.b(this.f77966k.getAddress(), this.f77966k.getPort());
                h hVarB = com.tplink.libtpp2pstun.libs.udt.packets.g.b(this.f77966k.getData(), this.f77966k.getLength());
                this.f77960e = hVarB;
                if (hVarB.j()) {
                    synchronized (this.f77970o) {
                        long jK = ((com.tplink.libtpp2pstun.libs.udt.packets.c) hVarB).k();
                        Long lValueOf = Long.valueOf(hVarB.s());
                        v70.d.c(f77955p, "peer destinationId: " + lValueOf);
                        k cVar = jK == 0 ? this.f77959d : this.f77958c.get(lValueOf);
                        if (cVar == null) {
                            cVar = new c(this.f77966k, this);
                            cVar.f78079n = this.f77965j;
                            b(Long.valueOf(cVar.i()), cVar);
                            if (this.f77962g) {
                                v70.d.a("Pooling new request.");
                                this.f77961f.put(cVar);
                                v70.d.a("Request taken for processing.");
                            }
                        }
                        bVar.d(((com.tplink.libtpp2pstun.libs.udt.packets.c) hVarB).r());
                        cVar.m(hVarB, bVar);
                    }
                } else {
                    long jS = hVarB.s();
                    if (jS == this.f77967l) {
                        kVar = this.f77968m;
                    } else {
                        kVar = this.f77958c.get(Long.valueOf(jS));
                        this.f77968m = kVar;
                        this.f77967l = jS;
                    }
                    if (kVar == null) {
                        int i11 = this.f77969n + 1;
                        this.f77969n = i11;
                        if (i11 % 100 == 1) {
                            v70.d.c(f77955p, "Unknown session <" + jS + "> requested from <" + bVar + "> packet type " + hVarB.getClass().getName());
                        }
                    } else {
                        kVar.m(hVarB, bVar);
                    }
                }
            } catch (Exception e11) {
                v70.d.k(f77955p, "Got: " + e11.getMessage() + "\n" + e11);
            }
        }
    }

    protected void d(h packet) throws IOException {
        byte[] encoded = packet.getEncoded();
        DatagramPacket datagramPacketB = packet.getSession().b();
        datagramPacketB.setData(encoded);
        this.f77957b.send(datagramPacketB);
    }

    public InetAddress e() {
        return this.f77957b.getLocalAddress();
    }

    public int f() {
        return this.f77957b.getLocalPort();
    }

    public k g(long socketid) {
        this.f77964i--;
        v70.d.g("Storing Sessionnum:" + this.f77964i);
        return this.f77958c.remove(Long.valueOf(socketid));
    }

    public void h(k clientSession) {
        this.f77959d = clientSession;
    }

    public void i() {
        j(false);
    }

    public void j(boolean serverSocketModeEnabled) {
        this.f77962g = serverSocketModeEnabled;
        Thread threadNewThread = ma0.i.a().newThread(new a());
        threadNewThread.setDaemon(true);
        threadNewThread.start();
        v70.d.g("UDTEndpoint started.");
    }

    public void k() {
        l lVarH;
        this.f77963h = true;
        for (Long l11 : this.f77958c.keySet()) {
            try {
                k kVar = this.f77958c.get(l11);
                g(l11.longValue());
                if (kVar != null && (lVarH = kVar.h()) != null) {
                    lVarH.f().E();
                    lVarH.g().u();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        if (this.f77957b.isClosed()) {
            return;
        }
        this.f77957b.close();
    }

    public String toString() {
        return "UDPEndpoint port=" + this.f77956a;
    }
}
