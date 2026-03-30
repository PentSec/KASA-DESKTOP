package bb;

import androidx.work.WorkRequest;
import com.tplinkra.camera.network.TPStreamingContext;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.CameraDeviceState;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: P2PHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f1128a = i.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f1129b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, Long> f1130c = new ConcurrentHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(List list, boolean z11, UserContext userContext, Integer num) throws Exception {
        ArrayList<DeviceContext> arrayList = new ArrayList(list);
        if (z11) {
            return;
        }
        for (DeviceContext deviceContext : arrayList) {
            if (deviceContext != null && !h(deviceContext.getDeviceId())) {
                this.f1130c.put(deviceContext.getDeviceId(), Long.valueOf(System.currentTimeMillis()));
                IOTContextImpl iOTContextImpl = new IOTContextImpl(userContext, deviceContext);
                CameraDeviceState cameraDeviceState = (CameraDeviceState) td0.b.e(deviceContext, CameraDeviceState.class);
                fb.h.k().i(cameraDeviceState != null ? new TPStreamingContext(ho.a.f77480a.b(cameraDeviceState)) : new TPStreamingContext(), iOTContextImpl);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(io.reactivex.disposables.b bVar) throws Exception {
        this.f1129b.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g() throws Exception {
        this.f1129b.set(false);
    }

    private boolean h(String str) {
        Long l11 = this.f1130c.get(str);
        return l11 != null && System.currentTimeMillis() - l11.longValue() < WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS;
    }

    public void d(final UserContext userContext, final List<DeviceContext> list, final boolean z11) {
        if (list == null || this.f1129b.get()) {
            return;
        }
        ze0.q.h0(1).G(new df0.g() { // from class: bb.f
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f1122a.e(list, z11, userContext, (Integer) obj);
            }
        }).R0(jf0.a.c()).H(new df0.g() { // from class: bb.g
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f1126a.f((io.reactivex.disposables.b) obj);
            }
        }).A(new df0.a() { // from class: bb.h
            @Override // df0.a
            public final void run() throws Exception {
                this.f1127a.g();
            }
        }).E(new d()).L0();
    }

    public void i(String str) {
        com.tplink.common.j.b(this.f1128a, "removeDeviceCache " + str);
        fb.h.k().x(str);
        gb.a.b().a(str);
    }
}
