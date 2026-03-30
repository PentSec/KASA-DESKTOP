package cd;

import ae.c;
import androidx.annotation.NonNull;
import com.tplink.hellotp.features.device.b;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: LightRecentRepository.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f1923e = 5;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static List<LightState> f1924f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static List<LightState> f1925g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static List<LightState> f1926h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.tplink.hellotp.features.device.b f1928b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f1930d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Lock f1927a = new ReentrantLock();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f1929c = new c();

    public b(a aVar) {
        this.f1930d = aVar;
        com.tplink.hellotp.features.device.b bVar = new com.tplink.hellotp.features.device.b();
        this.f1928b = bVar;
        bVar.c();
        c();
    }

    private int a(List<LightState> list, LightState lightState) {
        for (LightState lightState2 : list) {
            if (this.f1929c.compare(lightState, lightState2) == 0) {
                return list.indexOf(lightState2);
            }
        }
        return -1;
    }

    private void c() {
        if (f1924f == null) {
            f1924f = this.f1930d.a("key_light_recents");
        }
        if (f1925g == null) {
            f1925g = this.f1930d.a("key_white_light_only_recents");
        }
        if (f1926h == null) {
            f1926h = this.f1930d.a("key_rgb_light_recents");
        }
    }

    private void e(List<LightState> list, LightState lightState) {
        try {
            this.f1927a.lock();
            int iA = a(list, lightState);
            if (iA >= 0) {
                list.remove(iA);
                list.add(0, lightState);
            } else {
                if (list.size() == f1923e) {
                    list.remove(list.size() - 1);
                    list.add(0, lightState);
                } else {
                    list.add(0, lightState);
                }
            }
        } finally {
            this.f1927a.unlock();
        }
    }

    @NonNull
    public List<LightState> b(DeviceContext deviceContext) {
        b.C0246b c0246bA = this.f1928b.a(deviceContext);
        return c0246bA instanceof b.d ? f1926h : c0246bA instanceof b.f ? f1925g : c0246bA instanceof b.e ? f1924f : Collections.emptyList();
    }

    public void d(DeviceContext deviceContext, LightState lightState) {
        b.C0246b c0246bA = this.f1928b.a(deviceContext);
        if (c0246bA instanceof b.d) {
            e(f1926h, lightState);
            this.f1930d.b("key_rgb_light_recents", f1926h);
        } else if (c0246bA instanceof b.f) {
            e(f1925g, lightState);
            this.f1930d.b("key_white_light_only_recents", f1925g);
        } else if (c0246bA instanceof b.e) {
            e(f1924f, lightState);
            this.f1930d.b("key_light_recents", f1924f);
        }
    }
}
