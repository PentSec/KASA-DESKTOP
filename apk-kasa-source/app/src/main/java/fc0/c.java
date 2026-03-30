package fc0;

import com.tplink.libtpappcommonmedia.bean.DeviceModel;
import com.tplink.libtpappcommonmedia.bean.TPMediaDevice;
import com.tplink.libtpstreampreconnect.bean.NatBean;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import v70.d;

/* JADX INFO: compiled from: VideoConnectionManager.java */
/* JADX INFO: loaded from: classes6.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private fc0.b f75984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<String> f75985b;

    /* JADX INFO: compiled from: VideoConnectionManager.java */
    class a implements eb0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ fc0.a f75986a;

        a(final fc0.a val$connection) {
            this.f75986a = val$connection;
        }

        @Override // eb0.a
        public void a(NatBean natBean) {
            if (c.this.f75984a != null) {
                c.this.f75984a.A(this.f75986a);
            }
        }

        @Override // eb0.a
        public void b(NatBean natBean) {
            if (c.this.f75984a != null) {
                c.this.f75984a.x(Collections.singletonList(this.f75986a));
            }
        }
    }

    /* JADX INFO: compiled from: VideoConnectionManager.java */
    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f75988a = new c(null);
    }

    /* synthetic */ c(a aVar) {
        this();
    }

    private void e(TPMediaDevice device, int connectionType) {
        fc0.a aVar = new fc0.a(device.getDeviceIdMd5(), DeviceModel.fromValue(device.getModel()));
        aVar.setConnectionType(connectionType);
        db0.a.d().a(aVar, new a(aVar));
    }

    public static c g() {
        return b.f75988a;
    }

    public void f(String deviceIdMD5) {
        i(deviceIdMD5);
        this.f75985b.remove(deviceIdMD5);
        TPMediaDevice tPMediaDeviceE = m40.c.e(deviceIdMD5);
        if (tPMediaDeviceE == null) {
            fc0.b bVar = this.f75984a;
            if (bVar != null) {
                bVar.x(Collections.singletonList(new fc0.a(deviceIdMD5, DeviceModel.CAMERA_OTHER)));
                return;
            }
            return;
        }
        if (m40.c.l(deviceIdMD5)) {
            e(tPMediaDeviceE, 256);
        } else if (this.f75984a != null) {
            fc0.a aVar = new fc0.a(deviceIdMD5, DeviceModel.CAMERA_OTHER);
            aVar.b(true);
            this.f75984a.x(Collections.singletonList(aVar));
        }
    }

    public void h() {
        this.f75984a = null;
    }

    public void i(String deviceIdMD5) {
        d.e("VideoConnectionManager", "release " + deviceIdMD5);
        this.f75985b.add(deviceIdMD5);
    }

    public void j(fc0.b callback) {
        this.f75984a = callback;
    }

    private c() {
        this.f75985b = new HashSet();
    }

    public void b(String deviceIdMD5) {
    }

    public void d(String deviceIdMD5) {
    }

    public void c() {
    }
}
