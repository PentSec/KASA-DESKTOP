package ia0;

import com.tplink.libtpmediastatistics.SSLClient;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.DatagramPacket;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: ServerSession.java */
/* JADX INFO: loaded from: classes6.dex */
public class c extends k {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final String f77950u = "ia0.c";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final d f77951q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private h f77952r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f77953s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f77954t;

    public c(DatagramPacket dp2, d endPoint) throws SocketException, UnknownHostException {
        super("ServerSession localPort=" + endPoint.f() + " peer=" + dp2.getAddress() + SSLClient.COLON + dp2.getPort(), new ja0.b(dp2.getAddress(), dp2.getPort()));
        this.f77953s = 0L;
        this.f77954t = "";
        this.f77951q = endPoint;
        this.f77954t = dp2.getAddress() + SSLClient.COLON + dp2.getPort();
        v70.d.g("Created " + toString() + " talking to " + dp2.getAddress() + SSLClient.COLON + dp2.getPort());
    }

    private String q() {
        return this.f77954t + SSLClient.COLON + ((System.currentTimeMillis() - this.f78079n) / 60000);
    }

    private long r() {
        byte[] bytes;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[4]);
        String strE = ma0.g.e(q());
        try {
            bytes = strE.getBytes("utf-8");
        } catch (UnsupportedEncodingException unused) {
            bytes = strE.getBytes();
        }
        if (bytes.length > 4) {
            byteBufferWrap.put(bytes, 0, 4);
        } else {
            byteBufferWrap.put(bytes);
        }
        byteBufferWrap.flip();
        return byteBufferWrap.getInt();
    }

    @Override // ia0.k
    public void m(h packet, ja0.b peer) {
        this.f77952r = packet;
        if (packet instanceof com.tplink.libtpp2pstun.libs.udt.packets.c) {
            com.tplink.libtpp2pstun.libs.udt.packets.c cVar = (com.tplink.libtpp2pstun.libs.udt.packets.c) packet;
            v70.d.g("Received " + cVar);
            if (j() <= 2) {
                this.f78075j.d(cVar.r());
                if (j() <= 1) {
                    p(1);
                }
                try {
                    s(cVar);
                    p(2);
                    this.f78069d = new l(this.f77951q, this);
                    this.f78072g.init();
                    return;
                } catch (IOException e11) {
                    v70.d.c(f77950u, "Error processing ConnectionHandshake" + e11);
                    p(99);
                    return;
                }
            }
            try {
                s(cVar);
            } catch (IOException e12) {
                e12.printStackTrace();
            }
        } else if (packet instanceof com.tplink.libtpp2pstun.libs.udt.packets.d) {
            this.f78069d.f().w();
            this.f78066a = true;
            return;
        }
        if (j() == 2) {
            this.f78066a = true;
            if (packet instanceof com.tplink.libtpp2pstun.libs.udt.packets.d) {
                return;
            }
            if (packet instanceof com.tplink.libtpp2pstun.libs.udt.packets.h) {
                try {
                    this.f78069d.f().E();
                } catch (IOException e13) {
                    v70.d.b(f77950u, e13);
                }
                p(4);
                this.f78066a = false;
                v70.d.g("Connection shutdown initiated by the other side.");
                return;
            }
            try {
                if (packet.A()) {
                    this.f78069d.g().o(packet);
                } else {
                    this.f78069d.f().t(packet);
                }
            } catch (Exception e14) {
                v70.d.b(f77950u, e14);
                p(99);
            }
        }
    }

    protected void s(com.tplink.libtpp2pstun.libs.udt.packets.c handshake) throws IOException {
        com.tplink.libtpp2pstun.libs.udt.packets.c cVar = new com.tplink.libtpp2pstun.libs.udt.packets.c();
        long jMin = Math.min(handshake.p(), c());
        long jL = handshake.l();
        o(jL);
        n((int) jMin);
        cVar.x(jMin);
        cVar.E(4L);
        cVar.v(jL);
        cVar.u(-1L);
        if (handshake.k() == -1) {
            cVar.u(-2L);
        } else if (handshake.k() == -2) {
            return;
        }
        cVar.w(handshake.n());
        cVar.C(this.f78078m);
        cVar.f(d().c());
        if (this.f77953s == 0) {
            this.f77953s = r();
        }
        cVar.F(this.f77953s);
        cVar.g(this);
        v70.d.g("Sending reply " + cVar);
        this.f77951q.d(cVar);
    }
}
