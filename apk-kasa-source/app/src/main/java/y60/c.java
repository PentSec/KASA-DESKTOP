package y60;

import com.tplink.libtpappcommonmedia.bean.DeviceModel;
import com.tplink.libtpappcommonmedia.bean.TPMediaDevice;
import com.tplink.libtpstreampreconnect.bean.NatBean;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: ImageConnectionManager.java */
/* JADX INFO: loaded from: classes6.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, NatBean> f93117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, NatBean> f93118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicInteger f93119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private y60.b f93120d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set<String> f93121e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map<String, Integer> f93122f;

    /* JADX INFO: compiled from: ImageConnectionManager.java */
    class a implements eb0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ y60.a f93123a;

        a(final y60.a val$connection) {
            this.f93123a = val$connection;
        }

        @Override // eb0.a
        public void a(NatBean natBean) {
            if (c.this.f93120d != null) {
                c.this.f93120d.b(this.f93123a);
            }
        }

        @Override // eb0.a
        public void b(NatBean natBean) {
            if (c.this.f93120d != null) {
                c.this.f93120d.d(Collections.singletonList(this.f93123a));
            }
        }
    }

    /* JADX INFO: compiled from: ImageConnectionManager.java */
    class b implements eb0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ y60.a f93125a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f93126b;

        b(final y60.a val$deviceIdMD5, final String val$connectionP2p) {
            this.f93125a = val$deviceIdMD5;
            this.f93126b = val$connectionP2p;
        }

        @Override // eb0.a
        public void a(NatBean natBean) {
            v70.d.e("ImageConnectionManager", "Image Download P2P creates successfully " + natBean.toString());
            if (c.this.f93121e.contains(natBean.getDeviceIdMD5())) {
                v70.d.e("ImageConnectionManager", "Image Download P2P needs destroy " + natBean.toString());
                db0.a.d().b(natBean.getPortId(), natBean.getDeviceModel());
                if (c.this.f93120d != null) {
                    c.this.f93120d.s(this.f93125a);
                    return;
                }
                return;
            }
            if (c.this.f93119c.get() == 1) {
                v70.d.e("ImageConnectionManager", "Image Download P2P needs destroy " + natBean.toString());
                db0.a.d().b(natBean.getPortId(), natBean.getDeviceModel());
                if (c.this.f93120d != null) {
                    c.this.f93120d.s(this.f93125a);
                    return;
                }
                return;
            }
            c.this.f93119c.set(1);
            c.this.f93117a.put(this.f93126b, natBean);
            if (c.this.f93120d != null) {
                c.this.f93120d.b(this.f93125a);
                return;
            }
            v70.d.e("ImageConnectionManager", "Image Download P2P needs destroy " + natBean.toString());
            db0.a.d().b(natBean.getPortId(), natBean.getDeviceModel());
        }

        @Override // eb0.a
        public void b(NatBean natBean) {
            v70.d.e("ImageConnectionManager", "Image Download P2P creates failed " + natBean.toString());
            if (c.this.f93119c.get() == 2) {
                if (c.this.f93120d != null) {
                    c.this.f93120d.d(Collections.singletonList(this.f93125a));
                }
            } else if (c.this.f93119c.get() == 0) {
                c.this.f93119c.set(2);
            }
            if (c.this.f93120d != null) {
                c.this.f93120d.s(this.f93125a);
            }
        }
    }

    /* JADX INFO: renamed from: y60.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ImageConnectionManager.java */
    class C0808c implements eb0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ y60.a f93128a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f93129b;

        C0808c(final y60.a val$deviceIdMD5, final String val$connectionRelay) {
            this.f93128a = val$deviceIdMD5;
            this.f93129b = val$connectionRelay;
        }

        @Override // eb0.a
        public void a(NatBean natBean) {
            v70.d.e("ImageConnectionManager", "Image Download Relay creates successfully " + natBean.toString());
            if (c.this.f93121e.contains(natBean.getDeviceIdMD5())) {
                v70.d.e("ImageConnectionManager", "Image Download Relay needs destroy " + natBean.toString());
                db0.a.d().b(natBean.getPortId(), natBean.getDeviceModel());
                if (c.this.f93120d != null) {
                    c.this.f93120d.s(this.f93128a);
                    return;
                }
                return;
            }
            if (c.this.f93119c.get() == 1) {
                v70.d.e("ImageConnectionManager", "Image Download Relay needs destroy " + natBean.toString());
                db0.a.d().b(natBean.getPortId(), natBean.getDeviceModel());
                if (c.this.f93120d != null) {
                    c.this.f93120d.s(this.f93128a);
                    return;
                }
                return;
            }
            c.this.f93119c.set(1);
            c.this.f93118b.put(this.f93129b, natBean);
            if (c.this.f93120d != null) {
                c.this.f93120d.b(this.f93128a);
                return;
            }
            v70.d.e("ImageConnectionManager", "Image Download Relay needs destroy " + natBean.toString());
            db0.a.d().b(natBean.getPortId(), natBean.getDeviceModel());
        }

        @Override // eb0.a
        public void b(NatBean natBean) {
            v70.d.e("ImageConnectionManager", "Image Download Relay creates failed " + natBean.toString());
            if (c.this.f93119c.get() == 2) {
                if (c.this.f93120d != null) {
                    c.this.f93120d.d(Collections.singletonList(this.f93128a));
                }
            } else if (c.this.f93119c.get() == 0) {
                c.this.f93119c.set(2);
            }
            if (c.this.f93120d != null) {
                c.this.f93120d.s(this.f93128a);
            }
        }
    }

    /* JADX INFO: compiled from: ImageConnectionManager.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f93131a = new c(null);
    }

    /* synthetic */ c(a aVar) {
        this();
    }

    private void i(TPMediaDevice device, int connectionType) {
        y60.a aVar = new y60.a(device.getDeviceIdMd5(), DeviceModel.fromValue(device.getModel()));
        aVar.setConnectionType(connectionType);
        db0.a.d().a(aVar, new a(aVar));
    }

    private void j(TPMediaDevice device) {
        this.f93119c.set(0);
        String deviceIdMd5 = device.getDeviceIdMd5();
        if (m(deviceIdMd5)) {
            this.f93119c.set(2);
        }
        DeviceModel deviceModelFromValue = DeviceModel.fromValue(device.getModel());
        if (k40.a.m() && !m(deviceIdMd5)) {
            y60.a aVar = new y60.a(deviceIdMd5, deviceModelFromValue);
            aVar.setConnectionType(16);
            db0.a.d().a(aVar, new b(aVar, deviceIdMd5));
        }
        if (k40.a.n()) {
            y60.a aVar2 = new y60.a(deviceIdMd5, deviceModelFromValue);
            aVar2.setConnectionType(0);
            db0.a.d().a(aVar2, new C0808c(aVar2, deviceIdMd5));
        }
    }

    public static c l() {
        return d.f93131a;
    }

    private boolean m(String deviceIdMD5) {
        Integer num = this.f93122f.get(deviceIdMD5);
        if (num == null || num.intValue() < 2) {
            return false;
        }
        v70.d.e("ImageConnectionManager", "deviceIdMD5 " + deviceIdMD5 + " expCount " + num + " skip P2P");
        return true;
    }

    public void f(String deviceIdMD5) {
        Integer num = this.f93122f.get(deviceIdMD5);
        this.f93122f.put(deviceIdMD5, num == null ? 1 : Integer.valueOf(num.intValue() + 1));
    }

    public void g() {
        this.f93122f.clear();
    }

    public void h(String deviceIdMD5) {
        this.f93122f.remove(deviceIdMD5);
    }

    public void k(final String deviceIdMD5) {
        o(deviceIdMD5);
        this.f93121e.remove(deviceIdMD5);
        TPMediaDevice tPMediaDeviceE = m40.c.e(deviceIdMD5);
        if (tPMediaDeviceE == null) {
            y60.a aVar = new y60.a(deviceIdMD5, DeviceModel.CAMERA_OTHER);
            y60.b bVar = this.f93120d;
            if (bVar != null) {
                bVar.d(Collections.singletonList(aVar));
                return;
            }
            return;
        }
        if (m40.c.l(deviceIdMD5)) {
            i(tPMediaDeviceE, 256);
        } else if (gb0.c.i(deviceIdMD5) && gb0.c.j(deviceIdMD5)) {
            i(tPMediaDeviceE, 17);
        } else {
            j(tPMediaDeviceE);
        }
    }

    public void n() {
        Iterator<Map.Entry<String, NatBean>> it = this.f93117a.entrySet().iterator();
        while (it.hasNext()) {
            NatBean value = it.next().getValue();
            v70.d.e("ImageConnectionManager", "Image Download P2P needs destroy " + value.toString());
            db0.a.d().b(value.getPortId(), value.getDeviceModel());
        }
        this.f93117a.clear();
        Iterator<Map.Entry<String, NatBean>> it2 = this.f93118b.entrySet().iterator();
        while (it2.hasNext()) {
            NatBean value2 = it2.next().getValue();
            v70.d.e("ImageConnectionManager", "Image Download Relay needs destroy " + value2.toString());
            db0.a.d().b(value2.getPortId(), value2.getDeviceModel());
        }
        this.f93118b.clear();
        this.f93120d = null;
    }

    public void o(String deviceIdMD5) {
        v70.d.e("ImageConnectionManager", "release " + deviceIdMD5);
        this.f93121e.add(deviceIdMD5);
        NatBean natBeanRemove = this.f93117a.remove(deviceIdMD5);
        if (natBeanRemove != null) {
            v70.d.e("ImageConnectionManager", "Image Download P2P needs destroy " + natBeanRemove.toString());
            db0.a.d().b(natBeanRemove.getPortId(), natBeanRemove.getDeviceModel());
        }
        NatBean natBeanRemove2 = this.f93118b.remove(deviceIdMD5);
        if (natBeanRemove2 != null) {
            v70.d.e("ImageConnectionManager", "Image Download Relay needs destroy " + natBeanRemove2.toString());
            db0.a.d().b(natBeanRemove2.getPortId(), natBeanRemove2.getDeviceModel());
        }
    }

    public void p(y60.b callback) {
        this.f93120d = callback;
    }

    private c() {
        this.f93117a = new HashMap(2);
        this.f93118b = new HashMap(2);
        this.f93119c = new AtomicInteger(0);
        this.f93121e = new HashSet();
        this.f93122f = new HashMap();
    }
}
