package bb;

import androidx.work.WorkRequest;
import com.tplinkra.camera.network.TPStreamingUtils;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.UpnpDesc;
import com.tplinkra.iot.devices.common.UpnpStatus;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: UpnpHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f1151a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, Long> f1152b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, Integer> f1153c = new ConcurrentHashMap();

    private boolean A(DeviceContext deviceContext) {
        return y(deviceContext, UpnpDesc.VOD);
    }

    private void g(DeviceContext deviceContext, final UpnpDesc upnpDesc) {
        ze0.q.h0(deviceContext).i0(new df0.l() { // from class: bb.p
            @Override // df0.l
            public final Object apply(Object obj) {
                return this.f1149a.n(upnpDesc, (DeviceContext) obj);
            }
        }).R0(jf0.a.c()).L0();
    }

    private void h(DeviceContext deviceContext, UpnpDesc upnpDesc) {
        this.f1153c.remove(deviceContext.getDeviceId() + "." + upnpDesc.getValue());
    }

    private void i(String str) {
        this.f1153c.remove(str + "." + UpnpDesc.LIVE.getValue());
        this.f1153c.remove(str + "." + UpnpDesc.VOD.getValue());
        this.f1153c.remove(str + "." + UpnpDesc.SPEAKER.getValue());
    }

    private int k(DeviceContext deviceContext, UpnpDesc upnpDesc) {
        Integer num = this.f1153c.get(deviceContext.getDeviceId() + "." + upnpDesc.getValue());
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    private boolean l(DeviceContext deviceContext, UpnpDesc upnpDesc) {
        return deviceContext != null && (System.currentTimeMillis() / 1000) - hb.o.r().D(deviceContext, upnpDesc) > 86400;
    }

    private boolean m(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return false;
        }
        return DeviceFactory.isClassBChildDevice(deviceContext) ? (deviceContext.getParentDeviceContext() == null || deviceContext.getParentDeviceContext().getDeviceNewFeature() == null || !org.apache.commons.lang.b.d(deviceContext.getParentDeviceContext().getDeviceNewFeature().getSupportUpnp())) ? false : true : deviceContext.getDeviceNewFeature() != null && org.apache.commons.lang.b.d(deviceContext.getDeviceNewFeature().getSupportUpnp());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean n(UpnpDesc upnpDesc, DeviceContext deviceContext) throws Exception {
        if (!TPStreamingUtils.d(deviceContext) && hb.o.r().F(deviceContext) && v(deviceContext, upnpDesc)) {
            UpnpStatus upnpStatusO = hb.o.r().o(deviceContext, upnpDesc);
            com.tplink.common.j.a("UpnpHelper", "device " + deviceContext.getDeviceId() + " desc " + upnpDesc + " upnp pre status " + upnpStatusO);
            hb.o.r().m0(deviceContext, upnpDesc, upnpStatusO);
        }
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(DeviceContext deviceContext) {
        g(deviceContext, UpnpDesc.LIVE);
        g(deviceContext, UpnpDesc.VOD);
        g(deviceContext, UpnpDesc.SPEAKER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p(DeviceContext deviceContext) {
        g(deviceContext, UpnpDesc.LIVE);
        g(deviceContext, UpnpDesc.VOD);
        g(deviceContext, UpnpDesc.SPEAKER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q(List list, boolean z11, Integer num) throws Exception {
        ArrayList<DeviceContext> arrayList = new ArrayList(list);
        if (z11) {
            return;
        }
        for (final DeviceContext deviceContext : arrayList) {
            if (deviceContext != null && !u(deviceContext.getDeviceId())) {
                this.f1152b.put(deviceContext.getDeviceId(), Long.valueOf(System.currentTimeMillis()));
                if (m(deviceContext)) {
                    if (hb.o.r().G(deviceContext)) {
                        boolean zT = t(deviceContext);
                        boolean zA = A(deviceContext);
                        boolean z12 = z(deviceContext);
                        if (zT || zA || z12) {
                            hb.o.r().z(deviceContext, null, new Runnable() { // from class: bb.o
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.f1147a.p(deviceContext);
                                }
                            });
                        } else {
                            g(deviceContext, UpnpDesc.LIVE);
                            g(deviceContext, UpnpDesc.VOD);
                            g(deviceContext, UpnpDesc.SPEAKER);
                        }
                    } else {
                        h(deviceContext, UpnpDesc.LIVE);
                        h(deviceContext, UpnpDesc.VOD);
                        h(deviceContext, UpnpDesc.SPEAKER);
                        hb.o.r().z(deviceContext, null, new Runnable() { // from class: bb.n
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f1145a.o(deviceContext);
                            }
                        });
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r(io.reactivex.disposables.b bVar) throws Exception {
        this.f1151a.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s() throws Exception {
        this.f1151a.set(false);
    }

    private boolean t(DeviceContext deviceContext) {
        return y(deviceContext, UpnpDesc.LIVE);
    }

    private boolean u(String str) {
        Long l11 = this.f1152b.get(str);
        return l11 != null && System.currentTimeMillis() - l11.longValue() < WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS;
    }

    private boolean v(DeviceContext deviceContext, UpnpDesc upnpDesc) {
        return hb.o.r().J(deviceContext, upnpDesc) || (hb.o.r().H(deviceContext, upnpDesc) && l(deviceContext, upnpDesc));
    }

    private boolean y(DeviceContext deviceContext, UpnpDesc upnpDesc) {
        int iK = k(deviceContext, upnpDesc);
        if (hb.o.r().H(deviceContext, upnpDesc) && iK < 3) {
            w(deviceContext, upnpDesc, iK + 1);
            return true;
        }
        if (hb.o.r().H(deviceContext, upnpDesc) && l(deviceContext, upnpDesc)) {
            h(deviceContext, upnpDesc);
            return true;
        }
        h(deviceContext, upnpDesc);
        return false;
    }

    private boolean z(DeviceContext deviceContext) {
        return y(deviceContext, UpnpDesc.SPEAKER);
    }

    public void j(final List<DeviceContext> list, final boolean z11) {
        if (list == null || this.f1151a.get()) {
            return;
        }
        ze0.q.h0(1).G(new df0.g() { // from class: bb.k
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f1140a.q(list, z11, (Integer) obj);
            }
        }).R0(jf0.a.c()).H(new df0.g() { // from class: bb.l
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f1143a.r((io.reactivex.disposables.b) obj);
            }
        }).A(new df0.a() { // from class: bb.m
            @Override // df0.a
            public final void run() throws Exception {
                this.f1144a.s();
            }
        }).E(new d()).L0();
    }

    public void w(DeviceContext deviceContext, UpnpDesc upnpDesc, int i11) {
        this.f1153c.put(deviceContext.getDeviceId() + "." + upnpDesc.getValue(), Integer.valueOf(i11));
    }

    public void x(String str) {
        com.tplink.common.j.b("UpnpHelper", "removeDeviceCache " + str);
        i(str);
        hb.o.r().b0(str);
    }
}
