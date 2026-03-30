package lb0;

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
import v70.d;

/* JADX INFO: compiled from: UsrAudioConnectionManager.java */
/* JADX INFO: loaded from: classes6.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private lb0.b f81774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, NatBean> f81775b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, NatBean> f81776c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set<String> f81777d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<String, Integer> f81778e;

    /* JADX INFO: compiled from: UsrAudioConnectionManager.java */
    class a implements eb0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ lb0.a f81779a;

        a(final lb0.a val$connection) {
            this.f81779a = val$connection;
        }

        @Override // eb0.a
        public void a(NatBean natBean) {
            if (c.this.f81774a != null) {
                this.f81779a.c(3);
                c.this.f81774a.w(this.f81779a);
            }
        }

        @Override // eb0.a
        public void b(NatBean natBean) {
            if (c.this.f81774a != null) {
                this.f81779a.c(0);
                c.this.f81774a.t(Collections.singletonList(this.f81779a));
            }
        }
    }

    /* JADX INFO: compiled from: UsrAudioConnectionManager.java */
    class b implements eb0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ lb0.a f81781a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AtomicInteger f81782b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f81783c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ List f81784d;

        b(final lb0.a val$failure, final AtomicInteger val$deviceIdMD5, final String val$connectionStatus, final List val$connectionRelay) {
            this.f81781a = val$failure;
            this.f81782b = val$deviceIdMD5;
            this.f81783c = val$connectionStatus;
            this.f81784d = val$connectionRelay;
        }

        @Override // eb0.a
        public void a(NatBean natBean) {
            d.e("UsrAudioConnectionManager", "UsrAudio Relay creates successfully " + natBean.toString());
            if (c.this.f81777d.contains(natBean.getDeviceIdMD5())) {
                d.e("UsrAudioConnectionManager", "UsrAudio Relay needs destroy " + natBean.toString());
                db0.a.d().b(natBean.getPortId(), natBean.getDeviceModel());
                if (c.this.f81774a != null) {
                    this.f81781a.c(0);
                    c.this.f81774a.B(this.f81781a);
                    return;
                }
                return;
            }
            if (this.f81782b.get() == 1) {
                d.e("UsrAudioConnectionManager", "UsrAudio Relay needs destroy " + natBean.toString());
                db0.a.d().b(natBean.getPortId(), natBean.getDeviceModel());
                if (c.this.f81774a != null) {
                    this.f81781a.c(0);
                    c.this.f81774a.B(this.f81781a);
                    return;
                }
                return;
            }
            this.f81781a.c(0);
            this.f81782b.set(1);
            c.this.f81776c.put(this.f81783c, natBean);
            if (c.this.f81774a != null) {
                c.this.f81774a.w(this.f81781a);
                return;
            }
            d.e("UsrAudioConnectionManager", "UsrAudio Relay needs destroy " + natBean.toString());
            db0.a.d().b(natBean.getPortId(), natBean.getDeviceModel());
        }

        @Override // eb0.a
        public void b(NatBean natBean) {
            d.e("UsrAudioConnectionManager", "UsrAudio Relay creates failed " + natBean.toString());
            if (natBean.getErrorCode() == -52411) {
                this.f81781a.c(1);
            } else if (natBean.getErrorCode() == -52409) {
                this.f81781a.c(2);
            } else if (natBean.getErrorCode() == -52423) {
                this.f81781a.c(4);
            } else {
                this.f81781a.c(3);
            }
            this.f81784d.add(this.f81781a);
            if (this.f81782b.get() == 2) {
                if (c.this.f81774a != null) {
                    c.this.f81774a.t(this.f81784d);
                }
            } else if (this.f81782b.get() == 0) {
                this.f81782b.set(2);
            }
            if (c.this.f81774a != null) {
                c.this.f81774a.B(this.f81781a);
            }
        }
    }

    /* JADX INFO: renamed from: lb0.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: UsrAudioConnectionManager.java */
    private static class C0596c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f81786a = new c(null);
    }

    /* synthetic */ c(a aVar) {
        this();
    }

    private void g(String deviceIdMD5, String name, String type, String audioID, String model, int connectionType) {
        lb0.a aVar = new lb0.a(deviceIdMD5, name, type, DeviceModel.fromValue(model));
        aVar.setConnectionType(connectionType);
        aVar.setAudioID(audioID);
        db0.a.d().a(aVar, new a(aVar));
    }

    private void h(String deviceIdMD5, String name, String type, String audioID, String model) {
        DeviceModel deviceModelFromValue = DeviceModel.fromValue(model);
        ArrayList arrayList = new ArrayList();
        AtomicInteger atomicInteger = new AtomicInteger(2);
        TPMediaDevice tPMediaDeviceE = m40.c.e(deviceIdMD5);
        if (tPMediaDeviceE != null) {
            tPMediaDeviceE.isSubDevice();
        }
        if (k40.a.u()) {
            lb0.a aVar = new lb0.a(deviceIdMD5, name, type, deviceModelFromValue);
            aVar.setConnectionType(0);
            aVar.setAudioID(audioID);
            db0.a.d().a(aVar, new b(aVar, atomicInteger, deviceIdMD5, arrayList));
        }
    }

    public static c j() {
        return C0596c.f81786a;
    }

    public void d(String deviceIdMD5) {
        d.e("UsrAudioConnectionManager", "deviceIdMD5 " + deviceIdMD5 + " addDoubleTalkP2PException ");
        Integer num = this.f81778e.get(deviceIdMD5);
        this.f81778e.put(deviceIdMD5, num == null ? 1 : Integer.valueOf(num.intValue() + 1));
    }

    public void e() {
        this.f81778e.clear();
    }

    public void f(String deviceIdMD5) {
        d.e("UsrAudioConnectionManager", "deviceIdMD5 " + deviceIdMD5 + " cleanDoubleTalkP2PException ");
        this.f81778e.remove(deviceIdMD5);
    }

    public void i(String deviceIdMD5, String name, String type, String audioID) {
        l(deviceIdMD5);
        this.f81777d.remove(deviceIdMD5);
        TPMediaDevice tPMediaDeviceE = m40.c.e(deviceIdMD5);
        if (tPMediaDeviceE == null) {
            lb0.a aVar = new lb0.a(deviceIdMD5, name, type, DeviceModel.CAMERA_OTHER);
            lb0.b bVar = this.f81774a;
            if (bVar != null) {
                bVar.t(Collections.singletonList(aVar));
                return;
            }
            return;
        }
        if (m40.c.l(deviceIdMD5)) {
            g(deviceIdMD5, name, type, audioID, tPMediaDeviceE.getModel(), 256);
        } else if (gb0.c.i(deviceIdMD5) && gb0.c.j(deviceIdMD5)) {
            g(deviceIdMD5, name, type, audioID, tPMediaDeviceE.getModel(), 17);
        } else {
            h(deviceIdMD5, name, type, audioID, tPMediaDeviceE.getModel());
        }
    }

    public void k() {
        Iterator<Map.Entry<String, NatBean>> it = this.f81775b.entrySet().iterator();
        while (it.hasNext()) {
            NatBean value = it.next().getValue();
            d.e("UsrAudioConnectionManager", "DoubleTalk P2P needs destroy " + value.toString());
            db0.a.d().b(value.getPortId(), value.getDeviceModel());
        }
        this.f81775b.clear();
        Iterator<Map.Entry<String, NatBean>> it2 = this.f81776c.entrySet().iterator();
        while (it2.hasNext()) {
            NatBean value2 = it2.next().getValue();
            d.e("UsrAudioConnectionManager", "DoubleTalk Relay needs destroy " + value2.toString());
            db0.a.d().b(value2.getPortId(), value2.getDeviceModel());
        }
        this.f81776c.clear();
        this.f81774a = null;
    }

    public void l(String deviceIdMD5) {
        d.e("UsrAudioConnectionManager", "release " + deviceIdMD5);
        this.f81777d.add(deviceIdMD5);
        NatBean natBeanRemove = this.f81775b.remove(deviceIdMD5);
        if (natBeanRemove != null) {
            d.e("UsrAudioConnectionManager", "DoubleTalk P2P needs destroy " + natBeanRemove.toString());
            db0.a.d().b(natBeanRemove.getPortId(), natBeanRemove.getDeviceModel());
        }
        NatBean natBeanRemove2 = this.f81776c.remove(deviceIdMD5);
        if (natBeanRemove2 != null) {
            d.e("UsrAudioConnectionManager", "DoubleTalk Relay needs destroy " + natBeanRemove2.toString());
            db0.a.d().b(natBeanRemove2.getPortId(), natBeanRemove2.getDeviceModel());
        }
    }

    public void m(lb0.b usrAudioConnectionCallback) {
        this.f81774a = usrAudioConnectionCallback;
    }

    private c() {
        this.f81775b = new HashMap(2);
        this.f81776c = new HashMap(2);
        this.f81777d = new HashSet();
        this.f81778e = new HashMap();
    }
}
