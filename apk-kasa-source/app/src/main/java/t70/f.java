package t70;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.tplink.libtpappcommonmedia.bean.TPMediaDevice;
import com.tplink.libtpappcommonmedia.bean.stream.BitStreamType;
import com.tplink.libtpmediastatistics.stat.CameraConnInfo;
import com.tplink.libtpmediastatistics.stat.ConnInfoCollect;
import com.tplink.libtpmediastatistics.stat.StatInstance;
import com.tplink.libtpmediastatistics.stat.StatStreamType;
import com.tplink.libtpstreampreconnect.bean.NatBean;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: LiveConnectionManager.java */
/* JADX INFO: loaded from: classes6.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f90001a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, t70.b> f90002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HandlerThread f90003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f90004d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f90005e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f90006f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private List<TPMediaDevice> f90007g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private List<TPMediaDevice> f90008h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Object f90009i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private k50.g f90010j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private io.reactivex.disposables.a f90011k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private e f90012l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private e f90013m;

    /* JADX INFO: compiled from: LiveConnectionManager.java */
    class b implements e {
        b() {
        }

        @Override // t70.e
        public void q(List<t70.d> connections) {
            if (f.this.f90001a != null) {
                Iterator<t70.d> it = connections.iterator();
                while (it.hasNext()) {
                    v70.d.e("LiveConnectionManager", "live connection failure" + it.next().toString());
                }
                f.this.f90001a.q(connections);
            }
        }

        @Override // t70.e
        public void r(NatBean natBean) {
            if (f.this.f90001a != null) {
                f.this.f90001a.r(natBean);
            }
        }

        @Override // t70.e
        public void u(List<t70.d> connections) {
            if (f.this.f90001a != null) {
                Iterator<t70.d> it = connections.iterator();
                while (it.hasNext()) {
                    v70.d.e("LiveConnectionManager", "live connection success" + it.next().toString());
                }
                f.this.f90001a.u(connections);
            }
        }
    }

    /* JADX INFO: compiled from: LiveConnectionManager.java */
    private static class c extends Handler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private f f90016a;

        c(f connectionManager, Looper looper) {
            super(looper);
            this.f90016a = (f) new WeakReference(connectionManager).get();
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            f fVar = this.f90016a;
            if (fVar == null) {
                return;
            }
            int i11 = msg.what;
            if (1 == i11) {
                fVar.e();
            } else if (2 == i11) {
                v70.d.e("LiveConnectionManager", "in background 2 minutes");
                this.f90016a.x();
                this.f90016a.h();
            }
        }
    }

    /* JADX INFO: compiled from: LiveConnectionManager.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static f f90017a = new f(null);
    }

    /* synthetic */ f(a aVar) {
        this();
    }

    private void D() {
        c cVar = this.f90004d;
        if (cVar != null) {
            cVar.removeMessages(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (this.f90006f) {
            return;
        }
        HandlerThread handlerThread = this.f90003c;
        if (handlerThread == null || !handlerThread.isAlive()) {
            HandlerThread handlerThread2 = new HandlerThread(f.class.getName());
            this.f90003c = handlerThread2;
            handlerThread2.start();
        }
        if (this.f90004d == null) {
            this.f90004d = new c(this, this.f90003c.getLooper());
        }
        this.f90004d.removeMessages(1);
        u();
        c cVar = this.f90004d;
        if (cVar != null) {
            cVar.sendEmptyMessageDelayed(1, AbstractTrafficShapingHandler.DEFAULT_MAX_TIME);
        }
    }

    private void f(List<TPMediaDevice> deviceContextList) {
        if (deviceContextList == null) {
            return;
        }
        for (TPMediaDevice tPMediaDevice : new ArrayList(deviceContextList)) {
            boolean zL = m40.c.l(tPMediaDevice.getDeviceIdMd5());
            boolean zM = m40.c.m(tPMediaDevice.getDeviceIdMd5());
            if (!zL && zM) {
                m(tPMediaDevice.getDeviceIdMd5(), BitStreamType.MAIN_HD);
            }
        }
    }

    private List<String> g(List<TPMediaDevice> deviceList) {
        boolean zL;
        if (deviceList == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(deviceList);
        Iterator<Map.Entry<String, t70.b>> it = this.f90002b.entrySet().iterator();
        while (it.hasNext()) {
            t70.b value = it.next().getValue();
            if (value.I()) {
                int size = arrayList2.size();
                boolean z11 = false;
                int i11 = 0;
                while (true) {
                    if (i11 >= size) {
                        zL = false;
                        break;
                    }
                    TPMediaDevice tPMediaDevice = (TPMediaDevice) arrayList2.get(i11);
                    if (tPMediaDevice.getDeviceIdMd5().equals(value.G())) {
                        zL = m40.c.l(tPMediaDevice.getDeviceIdMd5());
                        if (m40.c.m(tPMediaDevice.getDeviceIdMd5())) {
                            z11 = true;
                        }
                    } else {
                        i11++;
                    }
                }
                if (!z11 || zL) {
                    value.F();
                    arrayList.add(value.G());
                }
            } else if (!value.H()) {
                value.F();
                arrayList.add(value.G());
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f90002b.keySet());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            t70.b bVar = this.f90002b.get((String) it.next());
            if (bVar != null) {
                bVar.z();
                bVar.K();
                bVar.L();
                v70.d.c("LiveConnectionManager", "destroyAllConnections");
            }
        }
        synchronized (this.f90009i) {
            this.f90008h.clear();
        }
    }

    public static f n() {
        return d.f90017a;
    }

    private boolean o(String deviceIDMD5) {
        Iterator<TPMediaDevice> it = this.f90008h.iterator();
        while (it.hasNext()) {
            if (deviceIDMD5.equals(it.next().getDeviceIdMd5())) {
                return true;
            }
        }
        return false;
    }

    private void v(boolean updateDevice) {
        if (this.f90006f || !k40.a.s() || TextUtils.isEmpty(k40.a.e())) {
            return;
        }
        List<String> listG = g(this.f90007g);
        ArrayList arrayList = new ArrayList();
        if (updateDevice) {
            synchronized (this.f90009i) {
                if (this.f90008h.isEmpty()) {
                    this.f90008h.addAll(this.f90007g);
                    arrayList.addAll(this.f90007g);
                } else {
                    for (TPMediaDevice tPMediaDevice : new ArrayList(this.f90007g)) {
                        if (!o(tPMediaDevice.getDeviceIdMd5())) {
                            arrayList.add(tPMediaDevice);
                            this.f90008h.add(tPMediaDevice);
                        } else if (listG.contains(tPMediaDevice.getDeviceIdMd5())) {
                            arrayList.add(tPMediaDevice);
                        }
                    }
                }
            }
        } else {
            arrayList.addAll(this.f90007g);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        f(arrayList);
    }

    private void w() {
        this.f90010j.d(this.f90007g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        c cVar = this.f90004d;
        if (cVar != null) {
            cVar.removeCallbacksAndMessages(null);
            this.f90004d = null;
        }
        HandlerThread handlerThread = this.f90003c;
        if (handlerThread != null) {
            handlerThread.quit();
            this.f90003c = null;
        }
    }

    public void A(String deviceIdMD5, boolean isForce) {
        t70.b bVar = this.f90002b.get(deviceIdMD5);
        if (bVar != null) {
            bVar.N(isForce);
        }
    }

    public void B(String deviceIdMD5, boolean isForce) {
        t70.b bVar = this.f90002b.get(deviceIdMD5);
        if (bVar != null) {
            bVar.O(isForce);
        }
    }

    public void C(String deviceIdMD5, boolean skip) {
        t70.b bVar = this.f90002b.get(deviceIdMD5);
        if (bVar != null) {
            bVar.T(skip);
        }
    }

    public void i(@NonNull String deviceIdMD5) {
        t70.b bVar;
        if (!this.f90002b.containsKey(deviceIdMD5) || (bVar = this.f90002b.get(deviceIdMD5)) == null) {
            return;
        }
        bVar.C();
    }

    public void j(@NonNull String deviceIdMD5, int connectionType) {
        t70.b bVar;
        if (!this.f90002b.containsKey(deviceIdMD5) || (bVar = this.f90002b.get(deviceIdMD5)) == null) {
            return;
        }
        bVar.D(connectionType);
    }

    public void k(@NonNull String deviceIdMD5, BitStreamType resolutionType) {
        if (n40.a.c(deviceIdMD5)) {
            resolutionType = m40.c.l(deviceIdMD5) ? BitStreamType.MAIN_HD : BitStreamType.MINOR_VGA;
            n40.a.e(deviceIdMD5, resolutionType);
        }
        t70.b bVar = this.f90002b.get(deviceIdMD5);
        if (bVar != null) {
            bVar.S(resolutionType);
        } else {
            bVar = new t70.b(deviceIdMD5);
            bVar.S(resolutionType);
            this.f90002b.put(deviceIdMD5, bVar);
        }
        bVar.Q(this.f90013m);
        bVar.M(false);
        bVar.P(true);
        bVar.u();
    }

    public void l(@NonNull final String deviceIdMD5) {
        if (TextUtils.isEmpty(deviceIdMD5) || !m40.c.t(deviceIdMD5) || m40.c.l(deviceIdMD5) || !m40.c.m(deviceIdMD5)) {
            return;
        }
        t70.b bVar = this.f90002b.get(deviceIdMD5);
        BitStreamType bitStreamType = BitStreamType.MAIN_HD;
        if (bVar != null) {
            bVar.S(bitStreamType);
        } else {
            bVar = new t70.b(deviceIdMD5);
            bVar.S(bitStreamType);
            this.f90002b.put(deviceIdMD5, bVar);
        }
        bVar.y();
    }

    void m(@NonNull final String deviceIdMD5, BitStreamType resolutionType) {
        if (k40.a.s()) {
            t70.b bVar = this.f90002b.get(deviceIdMD5);
            if (bVar != null) {
                bVar.S(resolutionType);
            } else {
                bVar = new t70.b(deviceIdMD5);
                bVar.S(resolutionType);
                this.f90002b.put(deviceIdMD5, bVar);
            }
            bVar.R(this.f90012l);
            bVar.M(false);
            bVar.w();
        }
    }

    public void p() {
        D();
        h();
    }

    public void r() {
        this.f90006f = true;
        v70.d.c("LiveConnectionManager", "onPreConnectionPause");
        D();
    }

    public void s() {
        this.f90006f = false;
        v70.d.c("LiveConnectionManager", "onPreConnectionResume");
        e();
    }

    public void t(List<TPMediaDevice> list) {
        this.f90007g.clear();
        for (TPMediaDevice tPMediaDevice : new ArrayList(list)) {
            if (m40.c.n(tPMediaDevice.getDeviceIdMd5())) {
                this.f90007g.add(tPMediaDevice);
            }
        }
        v(true);
        w();
    }

    public void u() {
        v(false);
    }

    public void y() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f90002b.keySet());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            t70.b bVar = this.f90002b.get((String) it.next());
            if (bVar != null) {
                bVar.K();
                bVar.L();
            }
        }
    }

    public void z(e connectionCallback) {
        this.f90001a = connectionCallback;
    }

    private f() {
        this.f90005e = 15000;
        this.f90009i = new Object();
        this.f90011k = new io.reactivex.disposables.a();
        this.f90012l = new a();
        this.f90013m = new b();
        this.f90002b = new ConcurrentHashMap();
        HandlerThread handlerThread = new HandlerThread(f.class.getName());
        this.f90003c = handlerThread;
        handlerThread.start();
        this.f90004d = new c(this, this.f90003c.getLooper());
        this.f90007g = Collections.synchronizedList(new ArrayList());
        this.f90008h = Collections.synchronizedList(new ArrayList());
        this.f90010j = new k50.g();
    }

    /* JADX INFO: compiled from: LiveConnectionManager.java */
    class a implements e {
        a() {
        }

        @Override // t70.e
        public void q(List<t70.d> list) {
            for (t70.d dVar : list) {
                v70.d.e("LiveConnectionManager", "pre-connection failure" + dVar.toString());
                String deviceIdMD5 = dVar.getDeviceIdMD5();
                aa0.b p2pStatistics = dVar.getP2pStatistics();
                ConnInfoCollect connInfoCollect = StatInstance.getInstance().getConnInfoCollect(deviceIdMD5, StatStreamType.PREVIEW);
                if (connInfoCollect != null) {
                    CameraConnInfo cameraConnInfo = new CameraConnInfo();
                    cameraConnInfo.setUsingPreConnect(Integer.valueOf(dVar.isP2PPreConnection() ? 1 : 0));
                    cameraConnInfo.setStartTime(Long.valueOf(p2pStatistics.d()));
                    cameraConnInfo.setPreparedTime(Long.valueOf(p2pStatistics.c()));
                    cameraConnInfo.setFailTime(Long.valueOf(p2pStatistics.b()));
                    cameraConnInfo.setFailReason(p2pStatistics.a());
                    connInfoCollect.addP2pConnInfoList(cameraConnInfo);
                }
            }
        }

        @Override // t70.e
        public void u(List<t70.d> connections) {
            Iterator<t70.d> it = connections.iterator();
            while (it.hasNext()) {
                v70.d.e("LiveConnectionManager", "pre-connection success" + it.next().toString());
            }
        }

        @Override // t70.e
        public void r(NatBean natBean) {
        }
    }

    public void q() {
    }
}
