package ib0;

import com.tplink.libtpappcommonmedia.bean.DeviceModel;
import com.tplink.libtpappcommonmedia.bean.TPMediaDevice;
import com.tplink.libtpstreampreconnect.bean.NatBean;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: DoubleTalkConnectionManager.java */
/* JADX INFO: loaded from: classes6.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, NatBean> f78093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, NatBean> f78094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ib0.b f78095c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set<String> f78096d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<String, Integer> f78097e;

    /* JADX INFO: compiled from: DoubleTalkConnectionManager.java */
    class a implements eb0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ib0.a f78098a;

        a(final ib0.a val$connection) {
            this.f78098a = val$connection;
        }

        @Override // eb0.a
        public void a(NatBean natBean) {
            if (c.this.f78095c != null) {
                this.f78098a.c(0);
                c.this.f78095c.p(this.f78098a);
            }
        }

        @Override // eb0.a
        public void b(NatBean natBean) {
            if (c.this.f78095c != null) {
                this.f78098a.c(2);
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.f78098a);
                c.this.f78095c.C(arrayList);
            }
        }
    }

    /* JADX INFO: compiled from: DoubleTalkConnectionManager.java */
    class b implements eb0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ib0.a f78100a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AtomicInteger f78101b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f78102c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ List f78103d;

        b(final ib0.a val$failure, final AtomicInteger val$deviceIdMD5, final String val$connectionStatus, final List val$connectionP2p) {
            this.f78100a = val$failure;
            this.f78101b = val$deviceIdMD5;
            this.f78102c = val$connectionStatus;
            this.f78103d = val$connectionP2p;
        }

        @Override // eb0.a
        public void a(NatBean natBean) {
            v70.d.e("DoubleTalkConnectionManager", "DoubleTalk P2P creates successfully " + natBean.toString());
            if (c.this.f78096d.contains(natBean.getDeviceIdMD5())) {
                v70.d.e("DoubleTalkConnectionManager", "DoubleTalk P2P needs destroy " + natBean.toString());
                db0.a.d().b(natBean.getPortId(), natBean.getDeviceModel());
                if (c.this.f78095c != null) {
                    this.f78100a.c(0);
                    c.this.f78095c.f(this.f78100a);
                    return;
                }
                return;
            }
            if (this.f78101b.get() == 1) {
                v70.d.e("DoubleTalkConnectionManager", "DoubleTalk P2P needs destroy " + natBean.toString());
                db0.a.d().b(natBean.getPortId(), natBean.getDeviceModel());
                if (c.this.f78095c != null) {
                    this.f78100a.c(0);
                    c.this.f78095c.f(this.f78100a);
                    return;
                }
                return;
            }
            this.f78100a.c(0);
            this.f78101b.set(1);
            c.this.f78093a.put(this.f78102c, natBean);
            if (c.this.f78095c != null) {
                c.this.f78095c.p(this.f78100a);
                return;
            }
            v70.d.e("DoubleTalkConnectionManager", "DoubleTalk P2P needs destroy " + natBean.toString());
            db0.a.d().b(natBean.getPortId(), natBean.getDeviceModel());
        }

        @Override // eb0.a
        public void b(NatBean natBean) {
            v70.d.e("DoubleTalkConnectionManager", "DoubleTalk P2P creates failed " + natBean.toString());
            this.f78100a.c(2);
            this.f78103d.add(this.f78100a);
            if (this.f78101b.get() == 2) {
                if (c.this.f78095c != null) {
                    c.this.f78095c.C(this.f78103d);
                }
            } else if (this.f78101b.get() == 0) {
                this.f78101b.set(2);
            }
            if (c.this.f78095c != null) {
                c.this.f78095c.f(this.f78100a);
            }
        }
    }

    /* JADX INFO: renamed from: ib0.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DoubleTalkConnectionManager.java */
    class C0529c implements eb0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ib0.a f78105a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AtomicInteger f78106b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f78107c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ List f78108d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f78109e;

        C0529c(final ib0.a val$finalIsSubDevice, final AtomicInteger val$failure, final String val$deviceIdMD5, final List val$connectionStatus, final boolean val$connectionRelay) {
            this.f78105a = val$finalIsSubDevice;
            this.f78106b = val$failure;
            this.f78107c = val$deviceIdMD5;
            this.f78108d = val$connectionStatus;
            this.f78109e = val$connectionRelay;
        }

        @Override // eb0.a
        public void a(NatBean natBean) {
            v70.d.e("DoubleTalkConnectionManager", "DoubleTalk Relay creates successfully " + natBean.toString());
            if (c.this.f78096d.contains(natBean.getDeviceIdMD5())) {
                v70.d.e("DoubleTalkConnectionManager", "DoubleTalk Relay needs destroy " + natBean.toString());
                db0.a.d().b(natBean.getPortId(), natBean.getDeviceModel());
                if (c.this.f78095c != null) {
                    this.f78105a.c(0);
                    c.this.f78095c.f(this.f78105a);
                    return;
                }
                return;
            }
            if (this.f78106b.get() == 1) {
                v70.d.e("DoubleTalkConnectionManager", "DoubleTalk Relay needs destroy " + natBean.toString());
                db0.a.d().b(natBean.getPortId(), natBean.getDeviceModel());
                if (c.this.f78095c != null) {
                    this.f78105a.c(0);
                    c.this.f78095c.f(this.f78105a);
                    return;
                }
                return;
            }
            this.f78106b.set(1);
            c.this.f78094b.put(this.f78107c, natBean);
            if (c.this.f78095c != null) {
                c.this.f78095c.p(this.f78105a);
                return;
            }
            v70.d.e("DoubleTalkConnectionManager", "DoubleTalk Relay needs destroy " + natBean.toString());
            db0.a.d().b(natBean.getPortId(), natBean.getDeviceModel());
        }

        @Override // eb0.a
        public void b(NatBean natBean) {
            v70.d.e("DoubleTalkConnectionManager", "DoubleTalk Relay creates failed " + natBean.toString());
            if (natBean.getErrorCode() == -52411) {
                this.f78105a.c(1);
            } else {
                this.f78105a.c(2);
            }
            this.f78108d.add(this.f78105a);
            if (this.f78106b.get() == 2 || this.f78109e) {
                if (c.this.f78095c != null) {
                    c.this.f78095c.C(this.f78108d);
                }
            } else if (this.f78106b.get() == 0) {
                this.f78106b.set(2);
            }
            if (c.this.f78095c != null) {
                c.this.f78095c.f(this.f78105a);
            }
        }
    }

    /* JADX INFO: compiled from: DoubleTalkConnectionManager.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f78111a = new c(null);
    }

    /* synthetic */ c(a aVar) {
        this();
    }

    private void h(String deviceIdMD5, String model, boolean supportGetConnectionStatus, String talkMode, int connectionType) {
        ib0.a aVar = new ib0.a(deviceIdMD5, DeviceModel.fromValue(model));
        aVar.setTalkMode(talkMode);
        aVar.setMediaType(2);
        aVar.setConnectionType(connectionType);
        aVar.d(supportGetConnectionStatus);
        db0.a.d().a(aVar, new a(aVar));
    }

    private void i(String deviceIdMD5, String model, boolean supportGetConnectionStatus, String talkMode) {
        DeviceModel deviceModelFromValue = DeviceModel.fromValue(model);
        ArrayList arrayList = new ArrayList();
        AtomicInteger atomicInteger = new AtomicInteger(0);
        TPMediaDevice tPMediaDeviceE = m40.c.e(deviceIdMD5);
        boolean zIsSubDevice = tPMediaDeviceE != null ? tPMediaDeviceE.isSubDevice() : false;
        if (l(deviceIdMD5) || zIsSubDevice) {
            atomicInteger.set(2);
        }
        if (k40.a.k() && !l(deviceIdMD5) && !zIsSubDevice) {
            ib0.a aVar = new ib0.a(deviceIdMD5, deviceModelFromValue);
            aVar.setTalkMode(talkMode);
            aVar.setMediaType(2);
            aVar.setConnectionType(16);
            aVar.d(supportGetConnectionStatus);
            db0.a.d().a(aVar, new b(aVar, atomicInteger, deviceIdMD5, arrayList));
        }
        if (k40.a.l()) {
            ib0.a aVar2 = new ib0.a(deviceIdMD5, deviceModelFromValue);
            aVar2.setTalkMode(talkMode);
            aVar2.setMediaType(2);
            aVar2.setConnectionType(0);
            aVar2.d(supportGetConnectionStatus);
            db0.a.d().a(aVar2, new C0529c(aVar2, atomicInteger, deviceIdMD5, arrayList, zIsSubDevice));
        }
    }

    public static c k() {
        return d.f78111a;
    }

    private boolean l(String deviceIdMD5) {
        Integer num = this.f78097e.get(deviceIdMD5);
        if (num == null || num.intValue() < 2) {
            return false;
        }
        v70.d.e("DoubleTalkConnectionManager", "deviceIdMD5 " + deviceIdMD5 + " expCount " + num + " skip P2P");
        return true;
    }

    public void e(String deviceIdMD5) {
        v70.d.e("DoubleTalkConnectionManager", "deviceIdMD5 " + deviceIdMD5 + " addDoubleTalkP2PException ");
        Integer num = this.f78097e.get(deviceIdMD5);
        this.f78097e.put(deviceIdMD5, num == null ? 1 : Integer.valueOf(num.intValue() + 1));
    }

    public void f() {
        this.f78097e.clear();
    }

    public void g(String deviceIdMD5) {
        v70.d.e("DoubleTalkConnectionManager", "deviceIdMD5 " + deviceIdMD5 + " cleanDoubleTalkP2PException ");
        this.f78097e.remove(deviceIdMD5);
    }

    public void j(final String deviceIdMD5, String talkMode) {
        n(deviceIdMD5);
        this.f78096d.remove(deviceIdMD5);
        TPMediaDevice tPMediaDeviceE = m40.c.e(deviceIdMD5);
        if (tPMediaDeviceE == null) {
            ib0.a aVar = new ib0.a(deviceIdMD5, DeviceModel.CAMERA_OTHER);
            aVar.setTalkMode(talkMode);
            aVar.setMediaType(2);
            ib0.b bVar = this.f78095c;
            if (bVar != null) {
                bVar.C(Collections.singletonList(aVar));
                return;
            }
            return;
        }
        if (m40.c.l(deviceIdMD5)) {
            h(deviceIdMD5, tPMediaDeviceE.getModel(), true, talkMode, 256);
        } else if (gb0.c.i(deviceIdMD5) && gb0.c.j(deviceIdMD5)) {
            h(deviceIdMD5, tPMediaDeviceE.getModel(), true, talkMode, 17);
        } else {
            i(deviceIdMD5, tPMediaDeviceE.getModel(), true, talkMode);
        }
    }

    public void m() {
        Map<String, NatBean> map = this.f78093a;
        if (map != null) {
            Iterator<Map.Entry<String, NatBean>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                NatBean value = it.next().getValue();
                v70.d.e("DoubleTalkConnectionManager", "DoubleTalk P2P needs destroy " + value.toString());
                db0.a.d().b(value.getPortId(), value.getDeviceModel());
            }
            this.f78093a.clear();
        }
        Map<String, NatBean> map2 = this.f78094b;
        if (map2 != null) {
            Iterator<Map.Entry<String, NatBean>> it2 = map2.entrySet().iterator();
            while (it2.hasNext()) {
                NatBean value2 = it2.next().getValue();
                v70.d.e("DoubleTalkConnectionManager", "DoubleTalk Relay needs destroy " + value2.toString());
                db0.a.d().b(value2.getPortId(), value2.getDeviceModel());
            }
            this.f78094b.clear();
        }
        this.f78095c = null;
    }

    public void n(String deviceIdMD5) {
        NatBean natBeanRemove;
        NatBean natBeanRemove2;
        v70.d.e("DoubleTalkConnectionManager", "release " + deviceIdMD5);
        this.f78096d.add(deviceIdMD5);
        Map<String, NatBean> map = this.f78093a;
        if (map != null && (natBeanRemove2 = map.remove(deviceIdMD5)) != null) {
            v70.d.e("DoubleTalkConnectionManager", "DoubleTalk P2P needs destroy " + natBeanRemove2.toString());
            db0.a.d().b(natBeanRemove2.getPortId(), natBeanRemove2.getDeviceModel());
        }
        Map<String, NatBean> map2 = this.f78094b;
        if (map2 == null || (natBeanRemove = map2.remove(deviceIdMD5)) == null) {
            return;
        }
        v70.d.e("DoubleTalkConnectionManager", "DoubleTalk Relay needs destroy " + natBeanRemove.toString());
        db0.a.d().b(natBeanRemove.getPortId(), natBeanRemove.getDeviceModel());
    }

    public void o(ib0.b doubleTalkConnectionCallback) {
        this.f78095c = doubleTalkConnectionCallback;
    }

    private c() {
        this.f78093a = new HashMap(2);
        this.f78094b = new HashMap(2);
        this.f78096d = new HashSet();
        this.f78097e = new HashMap();
    }
}
