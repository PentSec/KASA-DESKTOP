package ea0;

import com.tplink.libtpmediastatistics.SSLClient;
import java.net.InetAddress;

/* JADX INFO: compiled from: DiscoveryInfo.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private InetAddress f75024a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f75027d;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private InetAddress f75035l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private InetAddress f75037n;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f75025b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f75026c = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f75028e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f75029f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f75030g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f75031h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f75032i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f75033j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f75034k = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f75036m = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f75038o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f75039p = m90.c.f82625h;

    public a(InetAddress testIP) {
        this.f75024a = testIP;
    }

    public InetAddress a() {
        return this.f75024a;
    }

    public String b() {
        InetAddress inetAddress = this.f75037n;
        if (inetAddress == null) {
            return null;
        }
        return inetAddress.getHostAddress();
    }

    public int c() {
        return this.f75038o;
    }

    public String d() {
        InetAddress inetAddress = this.f75035l;
        if (inetAddress == null) {
            return null;
        }
        return inetAddress.getHostAddress();
    }

    public int e() {
        return this.f75036m;
    }

    public int f() {
        return this.f75039p;
    }

    public void g() {
        this.f75039p = m90.c.f82624g;
        this.f75029f = true;
    }

    public void h(int responseCode, String reason) {
        this.f75025b = true;
        this.f75026c = responseCode;
        this.f75027d = reason;
    }

    public void i() {
        this.f75039p = m90.c.f82619b;
        this.f75030g = true;
    }

    public void j() {
        this.f75039p = m90.c.f82618a;
        this.f75028e = true;
    }

    public void k() {
        this.f75039p = m90.c.f82621d;
        this.f75032i = true;
    }

    public void l(InetAddress privateIp) {
        this.f75037n = privateIp;
    }

    public void m(int privatePort) {
        this.f75038o = privatePort;
    }

    public void n(InetAddress publicIP) {
        this.f75035l = publicIP;
    }

    public void o(int publicPort) {
        this.f75036m = publicPort;
    }

    public void p() {
        this.f75039p = m90.c.f82620c;
        this.f75031h = true;
    }

    public void q() {
        this.f75039p = m90.c.f82622e;
        this.f75033j = true;
    }

    public void r() {
        this.f75039p = m90.c.f82623f;
        this.f75034k = true;
    }

    public void s(int type) {
        this.f75039p = type;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("\n");
        stringBuffer.append("Local address: ");
        InetAddress inetAddress = this.f75037n;
        if (inetAddress != null) {
            stringBuffer.append(inetAddress.getHostAddress());
            stringBuffer.append(SSLClient.COLON);
            stringBuffer.append(this.f75038o);
        } else {
            stringBuffer.append("unknown");
        }
        stringBuffer.append("\n");
        if (this.f75025b) {
            stringBuffer.append(this.f75027d + " - Responsecode: " + this.f75026c);
            return stringBuffer.toString();
        }
        stringBuffer.append("Result: ");
        if (this.f75028e) {
            stringBuffer.append("Open access to the Internet.\n");
        }
        if (this.f75029f) {
            stringBuffer.append("Firewall blocks UDP.\n");
        }
        if (this.f75030g) {
            stringBuffer.append("Full Cone NAT handles connections.\n");
        }
        if (this.f75031h) {
            stringBuffer.append("Restricted Cone NAT handles connections.\n");
        }
        if (this.f75032i) {
            stringBuffer.append("Port restricted Cone NAT handles connections.\n");
        }
        if (this.f75033j) {
            stringBuffer.append("Symmetric Cone NAT handles connections.\n");
        }
        if (this.f75034k) {
            stringBuffer.append("Symmetric UDP Firewall handles connections.\n");
        }
        if (!this.f75028e && !this.f75029f && !this.f75030g && !this.f75031h && !this.f75032i && !this.f75033j && !this.f75034k) {
            stringBuffer.append("unkown\n");
        }
        stringBuffer.append("Public address: ");
        InetAddress inetAddress2 = this.f75035l;
        if (inetAddress2 != null) {
            stringBuffer.append(inetAddress2.getHostAddress());
            stringBuffer.append(this.f75036m);
        } else {
            stringBuffer.append("unknown");
        }
        stringBuffer.append("\n");
        return stringBuffer.toString();
    }
}
