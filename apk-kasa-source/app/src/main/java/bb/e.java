package bb;

import com.tplinkra.camera.network.TPStreamingContext;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.CameraDeviceState;
import com.tplinkra.iot.devices.camera.impl.StreamType;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: LocalProxyHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public class e implements fb.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f1117a = e.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f1118b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, Long> f1119c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private fb.a f1120d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f1121e;

    public e(boolean z11) {
        this.f1121e = z11;
        fb.h.k().z(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(List list, boolean z11, boolean z12, UserContext userContext, Integer num) throws Exception {
        TPStreamingContext tPStreamingContext;
        ArrayList<DeviceContext> arrayList = new ArrayList(list);
        if (z11) {
            return;
        }
        for (DeviceContext deviceContext : arrayList) {
            if (deviceContext != null && (z12 || !i(deviceContext.getDeviceId()))) {
                this.f1119c.put(deviceContext.getDeviceId(), Long.valueOf(System.currentTimeMillis()));
                IOTContextImpl iOTContextImpl = new IOTContextImpl(userContext, deviceContext);
                CameraDeviceState cameraDeviceState = (CameraDeviceState) td0.b.e(deviceContext, CameraDeviceState.class);
                if (this.f1121e) {
                    tPStreamingContext = cameraDeviceState != null ? new TPStreamingContext(ho.a.f77480a.b(cameraDeviceState)) : new TPStreamingContext();
                } else {
                    tPStreamingContext = cameraDeviceState != null ? new TPStreamingContext(ho.a.f77480a.b(cameraDeviceState)) : new TPStreamingContext();
                    tPStreamingContext.setStreamType(StreamType.VIDEO_ON_DEMAND);
                }
                fb.h.k().j(tPStreamingContext, iOTContextImpl);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(io.reactivex.disposables.b bVar) throws Exception {
        this.f1118b.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h() throws Exception {
        this.f1118b.set(false);
    }

    private boolean i(String str) {
        Long l11 = this.f1119c.get(str);
        return l11 != null && System.currentTimeMillis() - l11.longValue() < 1000;
    }

    @Override // fb.a
    public void a(TPStreamingContext tPStreamingContext, IOTContext iOTContext) {
        fb.a aVar = this.f1120d;
        if (aVar != null) {
            aVar.a(tPStreamingContext, iOTContext);
        }
    }

    public void e(final UserContext userContext, final List<DeviceContext> list, final boolean z11, final boolean z12) {
        if (list == null || this.f1118b.get()) {
            return;
        }
        ze0.q.h0(1).G(new df0.g() { // from class: bb.a
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f1110a.f(list, z11, z12, userContext, (Integer) obj);
            }
        }).R0(jf0.a.c()).H(new df0.g() { // from class: bb.b
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f1115a.g((io.reactivex.disposables.b) obj);
            }
        }).A(new df0.a() { // from class: bb.c
            @Override // df0.a
            public final void run() throws Exception {
                this.f1116a.h();
            }
        }).E(new d()).L0();
    }

    public void j(String str) {
        com.tplink.common.j.b(this.f1117a, "removeDeviceCache " + str);
        if (this.f1121e) {
            fb.h.k().w(str);
            db.a.c().a(str);
        } else {
            fb.h.k().y(str);
            db.a.c().b(str);
        }
    }

    public void k(fb.a aVar) {
        this.f1120d = aVar;
    }
}
