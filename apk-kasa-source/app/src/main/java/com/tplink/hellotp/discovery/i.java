package com.tplink.hellotp.discovery;

import androidx.annotation.Nullable;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.threadpools.ExecutorFactory;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.discovery.DeviceCollector;
import com.tplinkra.discovery.DiscoveryAgent;
import com.tplinkra.discovery.DiscoveryContext;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.discovery.DiscoveryType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: OnboardingDiscovery.java */
/* JADX INFO: loaded from: classes3.dex */
public class i implements DeviceCollector {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f11264e = "i";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DiscoveryAgent f11265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<ScheduledExecutorService> f11266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f11267c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DeviceContext f11268d = j();

    /* JADX INFO: compiled from: OnboardingDiscovery.java */
    public interface a {
        void w6(DeviceContext deviceContext);
    }

    public i(a aVar, DiscoveryAgent discoveryAgent) {
        this.f11267c = aVar;
        this.f11265a = discoveryAgent;
    }

    private void a() {
        DiscoveryContext discoveryContext = this.f11265a.getDiscoveryContext();
        discoveryContext.setDiscoveryType(DiscoveryType.CLOUD);
        discoveryContext.setDeviceCollector(this);
        this.f11265a.setDiscoveryContext(discoveryContext);
        Integer remoteDiscoveryInterval = this.f11265a.getAgentConfig().getRemoteDiscoveryInterval();
        if (remoteDiscoveryInterval == null || remoteDiscoveryInterval.intValue() <= 0) {
            return;
        }
        n(this.f11265a, remoteDiscoveryInterval);
    }

    private void g() {
        DiscoveryAgent discoveryAgentMo74clone = this.f11265a.mo74clone();
        DiscoveryContext discoveryContext = discoveryAgentMo74clone.getDiscoveryContext();
        discoveryContext.setDiscoveryType(DiscoveryType.LOCAL);
        discoveryContext.setDeviceCollector(this);
        discoveryAgentMo74clone.setDiscoveryContext(discoveryContext);
        Integer localDiscoveryInterval = this.f11265a.getAgentConfig().getLocalDiscoveryInterval();
        if (localDiscoveryInterval == null || localDiscoveryInterval.intValue() <= 0) {
            return;
        }
        n(discoveryAgentMo74clone, localDiscoveryInterval);
    }

    @Nullable
    private DeviceContext j() {
        List<DeviceContext> parentDeviceContexts = this.f11265a.getDiscoveryContext().getParentDeviceContexts();
        if (parentDeviceContexts == null || parentDeviceContexts.isEmpty()) {
            return null;
        }
        return parentDeviceContexts.get(0);
    }

    private boolean k(DeviceContext deviceContext) {
        return l(false, deviceContext) || l(true, deviceContext);
    }

    private boolean l(boolean z11, DeviceContext deviceContext) {
        return z11 ? Utils.O(deviceContext.isRemote(), false) : Utils.O(deviceContext.isLocal(), false) && !zk.c.b(deviceContext);
    }

    private void n(DiscoveryAgent discoveryAgent, Integer num) {
        ScheduledExecutorService scheduledExecutorServiceG = ExecutorFactory.g(Utils.H("discovery.scheduleAnAgent"));
        this.f11266b.add(scheduledExecutorServiceG);
        scheduledExecutorServiceG.scheduleWithFixedDelay(discoveryAgent, 0L, num.intValue(), TimeUnit.MILLISECONDS);
    }

    @Override // com.tplinkra.discovery.DeviceCollector
    public void d(String str, DiscoveryType discoveryType) {
        r.a(f11264e, "onCollectionFailed s: " + str + " discoveryType: " + discoveryType);
    }

    @Override // com.tplinkra.discovery.DeviceCollector
    public void f(DeviceContext deviceContext) {
        List<DeviceContext> childDevices;
        if (this.f11267c != null) {
            if (this.f11268d == null) {
                String str = f11264e;
                r.a(str, "onboarding: onDiscoverNewDevice for SoftAp mode");
                if (deviceContext != null) {
                    r.a(str, "onboarding: onDiscoverNewDevice deviceModel = " + deviceContext.getDeviceModel());
                }
                this.f11267c.w6(deviceContext);
                return;
            }
            if (DeviceFactory.isClassBChildDevice(deviceContext) && k(deviceContext)) {
                r.a(f11264e, "onboarding: onDiscoverNewDevice for hub device");
                this.f11267c.w6(deviceContext);
                return;
            }
            String str2 = f11264e;
            r.a(str2, "onboarding: discovered:" + deviceContext.getDeviceAddress() + " onboarding Device:" + this.f11268d.getDeviceAddress());
            r.a(str2, "onboarding: discovered:" + deviceContext.getIPAddress() + " onboarding Device:" + this.f11268d.getIPAddress());
            if (deviceContext.equals(this.f11268d) && k(deviceContext)) {
                boolean z11 = !l(true, this.f11268d) && l(true, deviceContext);
                r.a(str2, "onboarding: discovered onboarding device");
                ((DeviceContextImpl) this.f11268d).mergeFrom((DeviceContextImpl) deviceContext);
                if (deviceContext.getChildDevices() != null) {
                    r.a(str2, "onboarding: getChildDevices size = " + deviceContext.getChildDevices().size());
                    if (td0.b.y(deviceContext) && (childDevices = this.f11268d.getChildDevices()) != null && !childDevices.isEmpty()) {
                        for (DeviceContext deviceContext2 : deviceContext.getChildDevices()) {
                            for (DeviceContext deviceContext3 : childDevices) {
                                if (deviceContext3 != null && deviceContext2 != null && deviceContext3.getDeviceId().equals(deviceContext2.getDeviceId())) {
                                    ((DeviceContextImpl) deviceContext2).mergeFrom((DeviceContextImpl) deviceContext3);
                                }
                            }
                        }
                    }
                    ((DeviceContextImpl) this.f11268d).setChildDevices(deviceContext.getChildDevices());
                } else {
                    r.a(str2, "onboarding: getChildDevices is null...");
                }
                if (z11) {
                    r.a(f11264e, "onboarding: onDiscoverNewDevice for Cloud device");
                    this.f11267c.w6(this.f11268d);
                }
            }
        }
    }

    public DeviceContext h() {
        if (l(false, this.f11268d)) {
            return this.f11268d;
        }
        return null;
    }

    public DeviceContext i() {
        if (l(true, this.f11268d)) {
            return this.f11268d;
        }
        return null;
    }

    public boolean m() {
        List<ScheduledExecutorService> list = this.f11266b;
        return (list == null || list.isEmpty()) ? false : true;
    }

    public void o(boolean z11) {
        if (this.f11266b == null) {
            this.f11266b = new ArrayList();
        }
        if (z11) {
            a();
        }
        g();
    }

    public void p() {
        List<ScheduledExecutorService> list = this.f11266b;
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<ScheduledExecutorService> it = this.f11266b.iterator();
        while (it.hasNext()) {
            it.next().shutdownNow();
        }
        this.f11266b = null;
    }

    @Override // com.tplinkra.discovery.DeviceCollector
    public void c(String str, DiscoveryType discoveryType) {
    }

    @Override // com.tplinkra.discovery.DeviceCollector
    public void b(List<DeviceContext> list, String str, DiscoveryType discoveryType) {
    }

    @Override // com.tplinkra.discovery.DeviceCollector
    public void e(DeviceContext deviceContext, List<DeviceContext> list, String str, DiscoveryType discoveryType) {
    }
}
