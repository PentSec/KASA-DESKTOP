package ia0;

import java.io.IOException;
import java.net.SocketException;

/* JADX INFO: compiled from: ClientSession.java */
/* JADX INFO: loaded from: classes6.dex */
public class a extends k {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private d f77946q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f77947r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile int f77948s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f77949t;

    public a(d endPoint, ja0.b dest) throws SocketException {
        super("ClientSession localPort=" + endPoint.f(), dest);
        this.f77947r = 1L;
        this.f77948s = 0;
        this.f77949t = 1L;
        this.f77946q = endPoint;
        v70.d.a("Created " + toString());
    }

    @Override // ia0.k
    public void m(h packet, ja0.b peer) {
        this.f78068c = packet;
        if (packet instanceof com.tplink.libtpp2pstun.libs.udt.packets.c) {
            com.tplink.libtpp2pstun.libs.udt.packets.c cVar = (com.tplink.libtpp2pstun.libs.udt.packets.c) packet;
            v70.d.a("Received connection handshake from " + peer + "\n" + cVar);
            if (j() != 2) {
                if (cVar.k() == 1) {
                    try {
                        this.f78075j.d(cVar.r());
                        r(cVar);
                        return;
                    } catch (Exception e11) {
                        v70.d.b("Error creating socket", e11);
                        p(99);
                        return;
                    }
                }
                try {
                    this.f78075j.d(cVar.r());
                    r(cVar);
                    p(2);
                    Thread.sleep(50L);
                    o(cVar.l());
                    this.f78069d = new l(this.f77946q, this);
                    return;
                } catch (Exception e12) {
                    v70.d.b("Error creating socket", e12);
                    p(99);
                    return;
                }
            }
        }
        if (j() == 2) {
            if (packet instanceof com.tplink.libtpp2pstun.libs.udt.packets.h) {
                p(4);
                this.f78066a = false;
                v70.d.a("Connection shutdown initiated by the other side.");
                return;
            }
            this.f78066a = true;
            try {
                if (packet.A()) {
                    this.f78069d.g().o(this.f78068c);
                } else {
                    this.f78069d.f().t(this.f78068c);
                }
            } catch (Exception e13) {
                v70.d.b("Error in " + toString(), e13);
                p(99);
            }
        }
    }

    public void q() throws InterruptedException, IOException {
        int i11 = 0;
        while (j() != 2) {
            s();
            if (j() == 99) {
                throw new IOException("Can't connect!");
            }
            i11++;
            if (j() != 2) {
                Thread.sleep(500L);
            }
        }
        this.f78072g.init();
        v70.d.a("Connected, " + i11 + " handshake packets sent");
    }

    protected void r(com.tplink.libtpp2pstun.libs.udt.packets.c hs2) throws IOException {
        com.tplink.libtpp2pstun.libs.udt.packets.c cVar = new com.tplink.libtpp2pstun.libs.udt.packets.c();
        cVar.u(-1L);
        cVar.D(this.f77947r);
        cVar.v(hs2.l());
        cVar.x(hs2.p());
        cVar.C(this.f78078m);
        cVar.w(this.f78074i);
        cVar.F(hs2.t());
        cVar.B(hs2.q());
        cVar.g(this);
        v70.d.a("Sending confirmation " + cVar);
        this.f77946q.d(cVar);
    }

    protected void s() throws IOException {
        com.tplink.libtpp2pstun.libs.udt.packets.c cVar = new com.tplink.libtpp2pstun.libs.udt.packets.c();
        cVar.u(this.f77949t);
        cVar.D(this.f77947r);
        long jD = ma0.e.d();
        o(jD);
        cVar.v(jD);
        cVar.x(c());
        cVar.C(this.f78078m);
        cVar.w(this.f78074i);
        cVar.z(this.f77946q.e().getHostAddress());
        cVar.g(this);
        v70.d.a("Sending " + cVar);
        this.f77946q.d(cVar);
        this.f77948s = this.f77948s + 1;
    }

    public void t(long connectionType) {
        this.f77949t = connectionType;
    }

    public void u(long socketType) {
        this.f77947r = socketType;
    }
}
