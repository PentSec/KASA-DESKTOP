package ae0;

import androidx.exifinterface.media.ExifInterface;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.JSchException;
import com.jcraft.jsch.Session;
import com.jcraft.jsch.SocketFactory;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: SSH2Session.java */
/* JADX INFO: loaded from: classes6.dex */
class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Session f362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f364c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f365d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f366e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f367f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private SocketFactory f368g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f369h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f370i;

    d0(String str, int i11, String str2, String str3, int i12, SocketFactory socketFactory) {
        this.f364c = str;
        this.f365d = i11;
        this.f366e = str2;
        this.f367f = str3;
        this.f368g = socketFactory;
        this.f370i = i12;
    }

    private ze0.t<i> A(final int i11, final String str, final int i12) {
        return ze0.q.Z(new Callable() { // from class: ae0.y
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f405a.x(i11, str, i12);
            }
        }).s0(new df0.l() { // from class: ae0.z
            @Override // df0.l
            public final Object apply(Object obj) {
                return d0.y((Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ze0.t<i> l(Session session) {
        return ze0.q.h0(session).P(new df0.l() { // from class: ae0.b0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f359a.p((Session) obj);
            }
        }).A0(1L, new df0.n() { // from class: ae0.c0
            @Override // df0.n
            public final boolean test(Object obj) {
                return this.f361a.q((Throwable) obj);
            }
        }).s0(new df0.l() { // from class: ae0.t
            @Override // df0.l
            public final Object apply(Object obj) {
                return d0.r((Throwable) obj);
            }
        });
    }

    private ze0.q<Session> m(JSch jSch) {
        return ze0.q.h0(jSch).i0(new df0.l() { // from class: ae0.a0
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f357a.s((JSch) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t p(Session session) throws Exception {
        this.f362a = session;
        f0 f0Var = new f0();
        f0Var.a(this.f367f);
        this.f362a.setUserInfo(f0Var);
        int i11 = this.f370i;
        if (i11 >= 0) {
            this.f362a.setServerAliveInterval(i11);
        }
        this.f362a.setConfig("MaxAuthTries", ExifInterface.GPS_MEASUREMENT_2D);
        SocketFactory socketFactory = this.f368g;
        if (socketFactory != null) {
            Session session2 = this.f362a;
            if (this.f369h) {
                socketFactory = null;
            }
            session2.setSocketFactory(socketFactory);
        }
        this.f362a.connect();
        return ze0.q.h0(new i(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean q(Throwable th2) throws Exception {
        boolean z11 = false;
        if (this.f368g != null && (th2 instanceof JSchException)) {
            if (th2.getMessage() != null && th2.getMessage().contains("Session.connect: java.net.SocketException")) {
                z11 = true;
            }
            this.f369h = z11;
        }
        return z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ i r(Throwable th2) throws Exception {
        String message = th2.getMessage();
        if (message != null) {
            if (message.contains("Auth fail")) {
                return new i(11, th2.toString());
            }
            if (message.contains("Connection time out") || message.contains(RtspHeaders.Values.TIMEOUT)) {
                return new i(12, th2.toString());
            }
        }
        return new i(1, th2.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Session s(JSch jSch) throws Exception {
        return jSch.getSession(this.f366e, this.f364c, this.f365d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ i t() throws Exception {
        Session session = this.f362a;
        if (session != null && session.isConnected()) {
            if (this.f362a.getPortForwardingL() != null) {
                this.f362a.delPortForwardingL(this.f363b);
            }
            this.f362a.disconnect();
        }
        return new i(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ i u(Throwable th2) throws Exception {
        return new i(3, th2.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(i iVar) throws Exception {
        this.f362a = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ze0.t w(i iVar) throws Exception {
        return iVar.a() == 0 ? A(0, "127.0.0.1", TDPDefine.TDP_SERVER_PORT) : ze0.q.h0(iVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ i x(int i11, String str, int i12) throws Exception {
        this.f363b = this.f362a.setPortForwardingL(i11, str, i12);
        return new i(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ i y(Throwable th2) throws Exception {
        return new i(2, th2.toString());
    }

    ze0.q<i> n() {
        return ze0.q.Z(new Callable() { // from class: ae0.s
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f401a.t();
            }
        }).s0(new df0.l() { // from class: ae0.u
            @Override // df0.l
            public final Object apply(Object obj) {
                return d0.u((Throwable) obj);
            }
        }).G(new df0.g() { // from class: ae0.v
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f402a.v((i) obj);
            }
        });
    }

    int o() {
        return this.f363b;
    }

    ze0.t<i> z(JSch jSch) {
        return m(jSch).P(new df0.l() { // from class: ae0.w
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f403a.l((Session) obj);
            }
        }).P(new df0.l() { // from class: ae0.x
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f404a.w((i) obj);
            }
        });
    }
}
