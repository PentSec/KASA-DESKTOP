package k50;

import com.tplink.libtpappcommonmedia.bean.TPMediaDevice;
import com.tplink.libtpstreampreconnect.bean.Status;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import ze0.q;

/* JADX INFO: compiled from: UpnpHelper.java */
/* JADX INFO: loaded from: classes6.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f80615a = new AtomicBoolean(false);

    private boolean e(String deviceIdMD5) {
        return deviceIdMD5 != null && (System.currentTimeMillis() / 1000) - ((long) gb0.c.h(deviceIdMD5)) > 86400;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(final List deviceContextList, Integer integer) throws Exception {
        v70.d.c("UpnpHelper", "do upnp pre connection");
        for (TPMediaDevice tPMediaDevice : new ArrayList(deviceContextList)) {
            String deviceIdMd5 = tPMediaDevice.getDeviceIdMd5();
            if (!m40.c.l(deviceIdMd5) && gb0.c.i(deviceIdMd5) && (gb0.c.k(deviceIdMd5) || e(deviceIdMd5))) {
                Status statusB = gb0.c.b(deviceIdMd5, 0);
                v70.d.c("UpnpHelper", "got device " + tPMediaDevice.getDeviceIdMd5() + " upnp pre status " + statusB);
                if (statusB != Status.unknown) {
                    gb0.c.n(deviceIdMd5, statusB);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(io.reactivex.disposables.b disposable) throws Exception {
        this.f80615a.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h() throws Exception {
        this.f80615a.set(false);
    }

    public void d(final List<TPMediaDevice> deviceContextList) {
        if (deviceContextList == null || this.f80615a.get()) {
            return;
        }
        q.h0(1).G(new df0.g() { // from class: k50.d
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f80611a.f(deviceContextList, (Integer) obj);
            }
        }).R0(jf0.a.c()).H(new df0.g() { // from class: k50.e
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f80613a.g((io.reactivex.disposables.b) obj);
            }
        }).A(new df0.a() { // from class: k50.f
            @Override // df0.a
            public final void run() throws Exception {
                this.f80614a.h();
            }
        }).E(new bb.d()).L0();
    }
}
