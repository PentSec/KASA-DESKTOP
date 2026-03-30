package z90;

import android.text.TextUtils;
import com.tplink.libtpp2pcommon.enumpkg.StreamType;
import ea0.b;
import ea0.c;
import java.net.DatagramSocket;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.NetworkInterface;
import java.util.Enumeration;
import v70.d;

/* JADX INFO: compiled from: StunContext.java */
/* JADX INFO: loaded from: classes6.dex */
public class a extends h90.a {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f93692u = l90.a.f81764a;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private DatagramSocket f93693i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f93694j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private b f93695k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private da0.a f93696l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f93697m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f93698n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private c f93699o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private c f93700p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private fa0.c f93701q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f93702r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final aa0.b f93703s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final j90.a<byte[]> f93704t;

    /* JADX INFO: renamed from: z90.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: StunContext.java */
    class C0822a implements j90.a<byte[]> {
        C0822a() {
        }

        @Override // j90.a
        public void a() {
            long jF = a.this.f();
            a.this.f93703s.m(jF);
            a.this.f93703s.h(jF);
            d.b("STUN_CONTEXT", a.this.f93703s);
            ((h90.a) a.this).f77107f.a();
        }

        @Override // j90.a
        public void c() {
            long jF = a.this.f();
            a.this.f93703s.m(jF);
            a.this.f93703s.p(jF);
            d.b("STUN_CONTEXT", a.this.f93703s);
            ((h90.a) a.this).f77107f.c();
        }

        @Override // j90.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(byte[] data) {
            ((h90.a) a.this).f77107f.b(data);
        }
    }

    public a(m90.a cloudInfo, final String clientHwaddr, final String clientType, boolean isSubDevice) {
        super(cloudInfo, clientHwaddr, clientType);
        this.f93693i = null;
        this.f93694j = false;
        this.f93696l = null;
        this.f93697m = null;
        this.f93698n = null;
        this.f93699o = null;
        this.f93700p = null;
        this.f93701q = null;
        this.f93704t = new C0822a();
        this.f93702r = isSubDevice;
        aa0.b bVar = new aa0.b();
        this.f93703s = bVar;
        bVar.o(f());
    }

    private boolean s(ea0.a info) {
        return info == null || info.a() == null || info.d() == null || info.c() == -1 || info.e() == -1;
    }

    private void u() {
        if (this.f93694j) {
            return;
        }
        this.f93703s.n(f());
        fa0.c cVar = new fa0.c(this.f93698n, this.f93699o, this.f93700p, this.f93693i);
        this.f93701q = cVar;
        cVar.f(this.f93704t, this.f77105d);
        this.f93701q.p();
    }

    @Override // h90.a
    public void b(m90.b device, int streamType, int resolution) {
        d.c("STUN_CONTEXT", "Build Stun Connection Start!!!");
        this.f93703s.f(device.g());
        device.t(streamType == StreamType.STREAM_TYPE_PLAYBACK.getValue() ? 0 : -1);
        device.z(this.f93702r);
        if (device.f().isEmpty()) {
            device.x("https://n-wap-gw.tplinkcloud.com");
        }
        this.f77106e.B(device);
        this.f93697m = this.f77106e.e().f();
        try {
            if (q()) {
                d.c("STUN_CONTEXT", "获取APP端NAT信息成功");
                DatagramSocket datagramSocket = new DatagramSocket(new InetSocketAddress(this.f93699o.a(), this.f93699o.b()));
                this.f93693i = datagramSocket;
                datagramSocket.setReuseAddress(true);
                t();
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // h90.a
    public void e() {
        d.c("STUN_CONTEXT", "destroy all connections");
        this.f93694j = true;
        fa0.c cVar = this.f93701q;
        if (cVar != null) {
            cVar.o();
        } else {
            DatagramSocket datagramSocket = this.f93693i;
            if (datagramSocket != null) {
                datagramSocket.close();
            }
        }
        da0.a aVar = this.f93696l;
        if (aVar != null) {
            aVar.b();
        }
        b bVar = this.f93695k;
        if (bVar != null) {
            bVar.g();
        }
    }

    @Override // h90.a
    public void g(byte[] data) {
        this.f93701q.i(data);
    }

    public boolean q() {
        ea0.a aVarE;
        if (this.f93694j) {
            return false;
        }
        try {
            String hostAddress = InetAddress.getByName(this.f77106e.p()).getHostAddress();
            this.f77106e.P(hostAddress);
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            if (networkInterfaces == null) {
                return false;
            }
            InetAddress inetAddress = null;
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddressNextElement = inetAddresses.nextElement();
                    if ((inetAddressNextElement instanceof Inet4Address) && !inetAddressNextElement.isLoopbackAddress() && !inetAddressNextElement.isLinkLocalAddress()) {
                        inetAddress = inetAddressNextElement;
                    }
                }
                if (inetAddress != null) {
                    break;
                }
            }
            if (inetAddress == null) {
                this.f93703s.h(f());
                this.f77107f.a();
                return false;
            }
            c cVar = new c();
            d.c("STUN_CONTEXT", "绑定内网ip：" + inetAddress.getHostAddress());
            this.f93695k = new b(inetAddress, hostAddress, f93692u);
            this.f93703s.j(f());
            int i11 = 0;
            do {
                if (!TextUtils.equals(aa0.a.d().a(), inetAddress.getHostAddress()) || aa0.a.d().b() == -1) {
                    this.f93695k.h();
                    aVarE = this.f93695k.e();
                } else {
                    this.f93695k.m();
                    aVarE = this.f93695k.e();
                    aVarE.s(aa0.a.d().b());
                    d.c("STUN_CONTEXT", "使用缓存NAT类型: " + aa0.a.d().b());
                }
                this.f93695k.f();
                i11++;
                if (!s(aVarE)) {
                    break;
                }
            } while (i11 < 5);
            this.f93703s.i(f());
            cVar.f(aVarE.b());
            cVar.g(aVarE.c());
            cVar.i(aVarE.d());
            cVar.j(aVarE.e());
            cVar.h(aVarE.f());
            if (!TextUtils.isEmpty(cVar.a()) && cVar.b() != -1 && !TextUtils.isEmpty(cVar.d()) && cVar.e() != -1) {
                aa0.a.d().e(cVar.a());
                aa0.a.d().f(cVar.c());
            }
            this.f93699o = cVar;
            d.b("STUN_CONTEXT", aVarE);
            d.c("STUN_CONTEXT", this.f93699o.toString());
            if (!TextUtils.isEmpty(cVar.d()) && cVar.e() != -1) {
                return true;
            }
            this.f77105d.d(-2006);
            this.f93703s.h(f());
            this.f77107f.a();
            return false;
        } catch (Exception e11) {
            d.c("STUN_CONTEXT", "获取APP端NAT信息失败");
            this.f77105d.d(-2006);
            this.f93703s.h(f());
            this.f77107f.a();
            e11.printStackTrace();
            return false;
        }
    }

    public aa0.b r() {
        return this.f93703s;
    }

    public void t() {
        if (this.f93694j) {
            return;
        }
        this.f93703s.l(f());
        da0.a aVar = new da0.a(this.f93697m, this.f77103b, this.f77106e, this.f93699o);
        this.f93696l = aVar;
        aVar.h(this.f77105d);
        this.f93696l.i();
        this.f93703s.k(f());
        if (!this.f93696l.g()) {
            d.c("STUN_CONTEXT", "获取设备端NAT信息失败");
            return;
        }
        d.c("STUN_CONTEXT", "获取设备端NAT信息成功");
        this.f93698n = this.f93696l.e();
        this.f93700p = this.f93696l.c();
        u();
    }
}
