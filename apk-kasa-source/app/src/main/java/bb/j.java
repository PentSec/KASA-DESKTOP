package bb;

import com.tplink.hellotp.model.DeviceType;
import com.tplinkra.camera.network.TPStreamingContext;
import com.tplinkra.camera.network.TPStreamingUtils;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.StreamType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: PreConnectManager.java */
/* JADX INFO: loaded from: classes3.dex */
public class j implements fb.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private zd0.a f1131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<DeviceContext> f1132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<DeviceContext> f1133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i f1134d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final q f1135e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final e f1136f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final e f1137g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f1138h;

    /* JADX INFO: compiled from: PreConnectManager.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static j f1139a = new j();
    }

    public static j d() {
        return b.f1139a;
    }

    private void i() {
        this.f1134d.d(td0.c.o(this.f1131a), this.f1132b, this.f1138h);
    }

    private void j() {
        UserContext userContextO = td0.c.o(this.f1131a);
        this.f1136f.e(userContextO, this.f1133c, this.f1138h, false);
        this.f1137g.e(userContextO, this.f1133c, this.f1138h, false);
    }

    private void k() {
        this.f1135e.j(this.f1132b, this.f1138h);
    }

    private void l() {
        i();
        k();
        j();
    }

    private void m(List<DeviceContext> list) {
        this.f1132b.clear();
        this.f1133c.clear();
        ArrayList<DeviceContext> arrayList = new ArrayList(list);
        for (DeviceContext deviceContext : arrayList) {
            if (org.apache.commons.lang.b.d(deviceContext.isDeviceOnline()) && !TPStreamingUtils.d(deviceContext) && DeviceType.IP_CAMERA == DeviceType.getDeviceTypeFrom(deviceContext)) {
                this.f1132b.add(deviceContext);
            }
        }
        for (DeviceContext deviceContext2 : arrayList) {
            if (TPStreamingUtils.d(deviceContext2) && DeviceType.IP_CAMERA == DeviceType.getDeviceTypeFrom(deviceContext2)) {
                this.f1133c.add(deviceContext2);
            }
        }
    }

    @Override // fb.a
    public void a(TPStreamingContext tPStreamingContext, IOTContext iOTContext) {
        UserContext userContextO = td0.c.o(this.f1131a);
        ArrayList arrayList = new ArrayList(this.f1133c);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            DeviceContext deviceContext = (DeviceContext) it.next();
            if (deviceContext.getDeviceId().equals(iOTContext.getDeviceContext().getDeviceId())) {
                arrayList2.add(deviceContext);
                break;
            }
        }
        if (StreamType.VIDEO_ON_DEMAND == tPStreamingContext.getStreamType()) {
            this.f1137g.e(userContextO, arrayList2, false, true);
        } else {
            this.f1136f.e(userContextO, arrayList2, false, true);
        }
    }

    public void b(String str) {
        this.f1134d.i(str);
        this.f1135e.x(str);
        this.f1136f.j(str);
        this.f1137g.j(str);
    }

    public void c() {
        ArrayList<DeviceContext> arrayList = new ArrayList(this.f1132b);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            gb.a.b().a(((DeviceContext) it.next()).getDeviceId());
        }
        arrayList.clear();
        arrayList.addAll(this.f1133c);
        for (DeviceContext deviceContext : arrayList) {
            db.a.c().a(deviceContext.getDeviceId());
            db.a.c().b(deviceContext.getDeviceId());
        }
    }

    public void e(zd0.a aVar) {
        this.f1131a = aVar;
    }

    public void f() {
        this.f1138h = false;
    }

    public void g() {
        this.f1138h = true;
    }

    public void h(List<DeviceContext> list) {
        m(list);
        l();
    }

    private j() {
        this.f1138h = false;
        this.f1132b = Collections.synchronizedList(new ArrayList());
        this.f1133c = Collections.synchronizedList(new ArrayList());
        this.f1134d = new i();
        this.f1135e = new q();
        e eVar = new e(true);
        this.f1136f = eVar;
        eVar.k(this);
        e eVar2 = new e(false);
        this.f1137g = eVar2;
        eVar2.k(this);
    }
}
