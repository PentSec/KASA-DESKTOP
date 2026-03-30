package h90;

import m90.b;
import v70.d;

/* JADX INFO: compiled from: P2PContext.java */
/* JADX INFO: loaded from: classes6.dex */
public abstract class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected k90.a f77105d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected m90.a f77106e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected j90.a<byte[]> f77107f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final String f77102a = "P2PContext";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected String f77103b = "relayc/1.0.0";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected String f77104c = "00:00:00:00:00:00";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected boolean f77108g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected boolean f77109h = false;

    protected a(m90.a cloudInfo, final String clientHwaddr, final String clientType) {
        this.f77106e = cloudInfo;
        if (cloudInfo.s() == null) {
            cloudInfo.R("");
        }
        c(clientHwaddr);
        d(clientType);
    }

    private void c(String clientHwaddr) {
        if (clientHwaddr == null || clientHwaddr.length() >= 128) {
            d.c("P2PContext", "warning, invalid value(" + clientHwaddr + ") for 'client_hwaddr', keep un-changed");
            return;
        }
        d.c("P2PContext", "'client_hwaddr' changed, " + this.f77104c + " -> " + clientHwaddr);
        this.f77104c = clientHwaddr;
    }

    private void d(String clientType) {
        if (clientType == null || clientType.length() >= 128) {
            d.c("P2PContext", "warning, invalid value(" + clientType + ") for 'client_type', keep un-changed");
            return;
        }
        d.c("P2PContext", "'client_type' changed, " + this.f77103b + " -> " + clientType);
        this.f77103b = clientType;
    }

    public abstract void b(b device, int streamType, int resolution);

    public abstract void e();

    protected long f() {
        return System.currentTimeMillis();
    }

    public abstract void g(byte[] data);

    public void h(k90.a errorCollector) {
        this.f77105d = errorCollector;
    }

    public void i(j90.a<byte[]> p2pCallback) {
        this.f77107f = p2pCallback;
    }

    public void j(boolean preConnection) {
        this.f77109h = preConnection;
    }
}
