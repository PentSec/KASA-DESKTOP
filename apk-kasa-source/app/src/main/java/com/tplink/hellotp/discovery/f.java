package com.tplink.hellotp.discovery;

import android.os.Handler;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.discovery.DeviceCollector;
import com.tplinkra.discovery.DiscoveryAgent;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.NetworkType;
import com.tplinkra.iot.discovery.DiscoveryType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: IOTDeviceDiscovery.java */
/* JADX INFO: loaded from: classes3.dex */
public class f implements DeviceCollector {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f11252p = "f";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f11253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ScheduledExecutorService f11254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DiscoveryAgent f11255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11256d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private DeviceType f11257e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b f11259g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<DeviceContext> f11260i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private List<DeviceContext> f11261k = new ArrayList();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private List<DeviceContext> f11262o = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Handler f11258f = new Handler();

    /* JADX INFO: compiled from: IOTDeviceDiscovery.java */
    public interface a {
        void P();

        void q5(DeviceContext deviceContext);
    }

    /* JADX INFO: compiled from: IOTDeviceDiscovery.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (f.this.f11253a != null) {
                f.this.f11253a.P();
            }
        }
    }

    public f(DiscoveryAgent discoveryAgent, List<DeviceContext> list, a aVar, DeviceType deviceType, int i11) {
        this.f11255c = discoveryAgent;
        this.f11260i = list;
        this.f11257e = deviceType;
        this.f11256d = i11;
        String str = f11252p;
        r.a(str, "existing devices: " + Utils.A0(list));
        r.a(str, "existing devices count: " + list.size());
        this.f11253a = aVar;
    }

    @Override // com.tplinkra.discovery.DeviceCollector
    public void e(DeviceContext deviceContext, List<DeviceContext> list, String str, DiscoveryType discoveryType) {
        Iterator<DeviceContext> it = list.iterator();
        while (it.hasNext()) {
            f(it.next());
        }
    }

    @Override // com.tplinkra.discovery.DeviceCollector
    public void f(DeviceContext deviceContext) {
        r.e(f11252p, "Device found: " + Utils.A0(deviceContext));
        if (this.f11253a == null || g(deviceContext) || !h(deviceContext)) {
            return;
        }
        if (i(deviceContext)) {
            this.f11261k.add(deviceContext);
        } else {
            this.f11262o.add(deviceContext);
        }
        this.f11253a.q5(deviceContext);
    }

    public boolean g(DeviceContext deviceContext) {
        List<DeviceContext> list = this.f11260i;
        return list != null && list.contains(deviceContext);
    }

    public boolean h(DeviceContext deviceContext) {
        return (deviceContext.getNetworkType() == NetworkType.WIFI2G || deviceContext.getNetworkType() == NetworkType.WIFI5G) ? false : true;
    }

    public boolean i(DeviceContext deviceContext) {
        DeviceType deviceType = this.f11257e;
        return deviceType != null && deviceType.equals(DeviceType.getDeviceTypeFrom(deviceContext));
    }

    public void j() {
        b bVar = new b();
        this.f11259g = bVar;
        this.f11258f.postDelayed(bVar, this.f11256d);
        this.f11255c.getDiscoveryContext().setDeviceCollector(this);
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        this.f11254b = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        scheduledExecutorServiceNewSingleThreadScheduledExecutor.scheduleWithFixedDelay(this.f11255c, 0L, 5000L, TimeUnit.MILLISECONDS);
    }

    public void k() {
        b bVar = this.f11259g;
        if (bVar != null) {
            this.f11258f.removeCallbacks(bVar);
            this.f11259g = null;
        }
        ScheduledExecutorService scheduledExecutorService = this.f11254b;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
            this.f11254b = null;
        }
    }

    @Override // com.tplinkra.discovery.DeviceCollector
    public void c(String str, DiscoveryType discoveryType) {
    }

    @Override // com.tplinkra.discovery.DeviceCollector
    public void d(String str, DiscoveryType discoveryType) {
    }

    @Override // com.tplinkra.discovery.DeviceCollector
    public void b(List<DeviceContext> list, String str, DiscoveryType discoveryType) {
    }
}
