package fb;

import androidx.annotation.NonNull;
import bb.r;
import com.tplink.common.j;
import com.tplinkra.camera.network.TPStreamingClient;
import com.tplinkra.camera.network.TPStreamingContext;
import com.tplinkra.camera.network.TPStreamingUtils;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.StreamType;
import com.tplinkra.iot.devices.common.UpnpDesc;
import com.tplinkra.iot.exceptions.InvalidRequestException;
import hb.o;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: StreamCache.java */
/* JADX INFO: loaded from: classes3.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f75960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, f> f75961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, TPStreamingClient> f75962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<String, TPStreamingClient> f75963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<String, Boolean> f75964e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private fb.a f75965f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private gb.b f75966g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private db.b f75967h;

    /* JADX INFO: compiled from: StreamCache.java */
    class a implements db.b {
        a() {
        }

        @Override // db.b
        public void a(@NonNull TPStreamingContext tPStreamingContext, @NonNull IOTContext iOTContext) {
            if (h.this.f75965f != null) {
                h.this.f75965f.a(tPStreamingContext, iOTContext);
            }
        }

        @Override // db.b
        public void b(@NonNull TPStreamingContext tPStreamingContext, @NonNull IOTContext iOTContext) {
            j.b(h.this.f75960a, "updateProxyRetryStatus: false");
            db.a.c().e(h.this.m(tPStreamingContext, iOTContext), false);
        }
    }

    /* JADX INFO: compiled from: StreamCache.java */
    class b implements r {
        b() {
        }

        @Override // bb.r
        public void a(TPStreamingContext tPStreamingContext, IOTContext iOTContext) {
            h.this.f75964e.put(h.this.n(tPStreamingContext, iOTContext), Boolean.TRUE);
        }

        @Override // bb.r
        public void b(TPStreamingContext tPStreamingContext, IOTContext iOTContext) {
            h.this.f75964e.remove(h.this.n(tPStreamingContext, iOTContext));
        }
    }

    /* JADX INFO: compiled from: StreamCache.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static h f75970a = new h(null);
    }

    /* synthetic */ h(a aVar) {
        this();
    }

    private boolean C(String str) {
        return !org.apache.commons.lang.b.d(this.f75964e.get(str));
    }

    private void g(TPStreamingContext tPStreamingContext, IOTContext iOTContext) {
        if (tPStreamingContext == null) {
            throw new InvalidRequestException("streamingContext is required.");
        }
        if (iOTContext == null) {
            throw new InvalidRequestException("iotContext is required.");
        }
        if (iOTContext.getDeviceContext() == null) {
            throw new InvalidRequestException("DeviceContext is required.");
        }
        if (TextUtils.a(iOTContext.getDeviceContext().getDeviceId())) {
            throw new InvalidRequestException("DeviceContext deviceId is required.");
        }
    }

    public static h k() {
        return c.f75970a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String m(TPStreamingContext tPStreamingContext, IOTContext iOTContext) {
        return iOTContext.getDeviceContext().getDeviceId() + "." + tPStreamingContext.getStreamType().getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String n(TPStreamingContext tPStreamingContext, IOTContext iOTContext) {
        return iOTContext.getDeviceContext().getDeviceId() + "." + tPStreamingContext.getStreamType().getValue();
    }

    private UpnpDesc o(TPStreamingContext tPStreamingContext) {
        return StreamType.VIDEO_ON_DEMAND == tPStreamingContext.getStreamType() ? UpnpDesc.VOD : UpnpDesc.LIVE;
    }

    private boolean q(IOTContext iOTContext) {
        return (iOTContext.getDeviceContext() == null || iOTContext.getDeviceContext().getStreamVersion() == null || iOTContext.getDeviceContext().getStreamVersion().intValue() < 1) ? false : true;
    }

    private boolean r(DeviceContext deviceContext) {
        return TPStreamingUtils.d(deviceContext);
    }

    private boolean s(IOTContext iOTContext) {
        if (iOTContext.getDeviceContext() == null || iOTContext.getDeviceContext().getDeviceNewFeature() == null) {
            return false;
        }
        return org.apache.commons.lang.b.d(iOTContext.getDeviceContext().getDeviceNewFeature().getSupportP2p());
    }

    private boolean t(IOTContext iOTContext) {
        return (iOTContext.getDeviceContext() == null || !org.apache.commons.lang.b.d(iOTContext.getDeviceContext().isDeviceOnline()) || r(iOTContext.getDeviceContext())) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(TPStreamingContext tPStreamingContext, IOTContext iOTContext) {
        gb.a.b().d(m(tPStreamingContext, iOTContext), false);
    }

    public void A(TPStreamingContext tPStreamingContext, IOTContext iOTContext) {
        g(tPStreamingContext, iOTContext);
        if (r(iOTContext.getDeviceContext())) {
            if (!tPStreamingContext.c() && !this.f75963d.isEmpty()) {
                TPStreamingClient tPStreamingClient = this.f75963d.get(n(tPStreamingContext, iOTContext));
                if (tPStreamingClient instanceof db.c) {
                    db.c cVar = (db.c) tPStreamingClient;
                    if (!cVar.B() && cVar.A()) {
                        fb.b bVar = new fb.b(tPStreamingContext, iOTContext, tPStreamingClient);
                        f fVarRemove = this.f75961b.remove(n(tPStreamingContext, iOTContext));
                        if (fVarRemove != null) {
                            fVarRemove.stop();
                        }
                        this.f75961b.put(n(tPStreamingContext, iOTContext), bVar);
                        bVar.e();
                        return;
                    }
                }
            }
            fb.b bVar2 = new fb.b(tPStreamingContext, iOTContext);
            f fVarRemove2 = this.f75961b.remove(n(tPStreamingContext, iOTContext));
            if (fVarRemove2 != null) {
                fVarRemove2.stop();
            }
            this.f75961b.put(n(tPStreamingContext, iOTContext), bVar2);
            bVar2.e();
            return;
        }
        if (o.r().F(iOTContext.getDeviceContext()) && o.r().I(iOTContext.getDeviceContext(), o(tPStreamingContext)) && C(n(tPStreamingContext, iOTContext))) {
            i iVar = new i(tPStreamingContext, iOTContext);
            iVar.c(new b());
            f fVarRemove3 = this.f75961b.remove(n(tPStreamingContext, iOTContext));
            if (fVarRemove3 != null) {
                fVarRemove3.stop();
            }
            this.f75961b.put(n(tPStreamingContext, iOTContext), iVar);
            iVar.e();
            return;
        }
        boolean z11 = o.r().X(iOTContext.getDeviceContext(), o(tPStreamingContext)) && C(n(tPStreamingContext, iOTContext));
        if (!tPStreamingContext.b()) {
            TPStreamingClient tPStreamingClient2 = this.f75962c.get(n(tPStreamingContext, iOTContext));
            if (tPStreamingClient2 instanceof gb.c) {
                gb.c cVar2 = (gb.c) tPStreamingClient2;
                if (cVar2.A()) {
                    e eVar = new e(tPStreamingContext, iOTContext, cVar2, z11);
                    f fVarRemove4 = this.f75961b.remove(n(tPStreamingContext, iOTContext));
                    if (fVarRemove4 != null) {
                        fVarRemove4.stop();
                    }
                    this.f75961b.put(n(tPStreamingContext, iOTContext), eVar);
                    eVar.q();
                    return;
                }
            }
        }
        e eVar2 = new e(tPStreamingContext, iOTContext, z11);
        f fVarRemove5 = this.f75961b.remove(n(tPStreamingContext, iOTContext));
        if (fVarRemove5 != null) {
            fVarRemove5.stop();
        }
        this.f75961b.put(n(tPStreamingContext, iOTContext), eVar2);
        eVar2.q();
    }

    public void B(TPStreamingContext tPStreamingContext, IOTContext iOTContext) {
        g(tPStreamingContext, iOTContext);
        f fVarRemove = this.f75961b.remove(n(tPStreamingContext, iOTContext));
        if (fVarRemove != null) {
            fVarRemove.stop();
        }
    }

    public void h() {
        this.f75964e.clear();
    }

    public void i(TPStreamingContext tPStreamingContext, IOTContext iOTContext) {
        if (t(iOTContext) && s(iOTContext) && gb.a.b().c(m(tPStreamingContext, iOTContext))) {
            if (iOTContext.getDeviceContext() != null) {
                tPStreamingContext.setEnableHttps(td0.b.l0(iOTContext.getDeviceContext()));
            }
            tPStreamingContext.setResolution(null);
            TPStreamingClient tPStreamingClient = this.f75962c.get(n(tPStreamingContext, iOTContext));
            if (tPStreamingClient == null) {
                j.a(this.f75960a, "Device alias:" + iOTContext.getDeviceContext().getDeviceAlias() + ". Stream type:" + tPStreamingContext.getStreamType() + ". doP2pPreConnection, client not exist, to create a new one. ");
                gb.c cVar = new gb.c(tPStreamingContext, iOTContext, this.f75966g);
                cVar.C(true);
                cVar.s(false, true);
                this.f75962c.put(n(tPStreamingContext, iOTContext), cVar);
                return;
            }
            j.a(this.f75960a, "Device alias:" + iOTContext.getDeviceContext().getDeviceAlias() + ". Stream type:" + tPStreamingContext.getStreamType() + ". doP2pPreConnection, client already exist.");
            if (tPStreamingClient instanceof gb.c) {
                gb.c cVar2 = (gb.c) tPStreamingClient;
                if (cVar2.A()) {
                    j.a(this.f75960a, "prepare connect is available");
                    return;
                }
                cVar2.C(false);
                cVar2.close();
                cVar2.C(true);
                j.a(this.f75960a, "prepare connect is expired, reconnect");
                cVar2.setTpStreamingContext(tPStreamingContext);
                cVar2.s(false, true);
            }
        }
    }

    public void j(TPStreamingContext tPStreamingContext, IOTContext iOTContext) {
        if (r(iOTContext.getDeviceContext()) && q(iOTContext) && db.a.c().d(m(tPStreamingContext, iOTContext))) {
            if (iOTContext.getDeviceContext() != null) {
                tPStreamingContext.setEnableHttps(td0.b.l0(iOTContext.getDeviceContext()));
            }
            tPStreamingContext.setResolution(null);
            TPStreamingClient tPStreamingClient = this.f75963d.get(n(tPStreamingContext, iOTContext));
            if (tPStreamingClient == null) {
                j.a(this.f75960a, "Device alias:" + iOTContext.getDeviceContext().getDeviceAlias() + ". Stream type:" + tPStreamingContext.getStreamType() + ". doProxyPreConnection, client not exist, to create a new one. ");
                db.c cVar = new db.c(tPStreamingContext, iOTContext, this.f75967h);
                if (StreamType.VIDEO_ON_DEMAND == tPStreamingContext.getStreamType()) {
                    cVar.t();
                } else {
                    cVar.s();
                }
                this.f75963d.put(n(tPStreamingContext, iOTContext), cVar);
                return;
            }
            j.a(this.f75960a, "Device alias:" + iOTContext.getDeviceContext().getDeviceAlias() + ". Stream type:" + tPStreamingContext.getStreamType() + ". doProxyPreConnection, client already exist.");
            if (tPStreamingClient instanceof db.c) {
                db.c cVar2 = (db.c) tPStreamingClient;
                if (cVar2.B()) {
                    j.a(this.f75960a, "prepare try connecting");
                    return;
                }
                if (cVar2.A() || cVar2.D()) {
                    j.a(this.f75960a, "prepare connect is available or connection is using");
                    return;
                }
                cVar2.r();
                j.a(this.f75960a, "prepare connect is expired, reconnect");
                cVar2.setTpStreamingContext(tPStreamingContext);
                if (StreamType.VIDEO_ON_DEMAND == tPStreamingContext.getStreamType()) {
                    cVar2.t();
                } else {
                    cVar2.s();
                }
            }
        }
    }

    public int l() {
        return this.f75961b.size();
    }

    public boolean p() {
        return !this.f75961b.isEmpty();
    }

    public void w(String str) {
        TPStreamingClient tPStreamingClientRemove = this.f75963d.remove(str + "." + StreamType.MIXED.getValue());
        if (tPStreamingClientRemove instanceof db.c) {
            ((db.c) tPStreamingClientRemove).r();
        }
    }

    public void x(String str) {
        TPStreamingClient tPStreamingClientRemove = this.f75962c.remove(str + "." + StreamType.MIXED.getValue());
        if (tPStreamingClientRemove instanceof gb.c) {
            gb.c cVar = (gb.c) tPStreamingClientRemove;
            cVar.C(false);
            cVar.close();
        }
    }

    public void y(String str) {
        TPStreamingClient tPStreamingClientRemove = this.f75963d.remove(str + "." + StreamType.VIDEO_ON_DEMAND.getValue());
        if (tPStreamingClientRemove instanceof db.c) {
            ((db.c) tPStreamingClientRemove).r();
        }
    }

    public void z(fb.a aVar) {
        this.f75965f = aVar;
    }

    private h() {
        this.f75960a = h.class.getSimpleName();
        this.f75961b = new ConcurrentHashMap();
        this.f75962c = new ConcurrentHashMap();
        this.f75963d = new ConcurrentHashMap();
        this.f75964e = new ConcurrentHashMap();
        this.f75966g = new gb.b() { // from class: fb.g
            @Override // gb.b
            public final void a(TPStreamingContext tPStreamingContext, IOTContext iOTContext) {
                this.f75959a.u(tPStreamingContext, iOTContext);
            }
        };
        this.f75967h = new a();
    }

    public void v() {
    }
}
