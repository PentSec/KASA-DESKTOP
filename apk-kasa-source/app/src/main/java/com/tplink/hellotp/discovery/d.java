package com.tplink.hellotp.discovery;

import android.app.Application;
import android.text.TextUtils;
import com.tplink.hellotp.util.r;
import com.tplink.libkasaapi.repository.KasaProviderRepository;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.discovery.DiscoveryContext;
import com.tplinkra.discovery.DiscoveryDaemon;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.discovery.ClientConnectionType;
import com.tplinkra.iot.events.EventConstants;
import com.tplinkra.iot.events.Message;
import com.tplinkra.iot.events.SimpleEvent;
import com.tplinkra.iot.events.data.ClientConnectionEventData;
import com.tplinkra.iot.messagebroker.AbstractMessageHandler;
import com.tplinkra.iot.messagebroker.InMemoryMessageBroker;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iot.messagebroker.impl.PostEventRequest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: DiscoveryManager.java */
/* JADX INFO: loaded from: classes3.dex */
public class d implements x7.f {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private DiscoveryDaemon f11243k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private MessageBroker f11244o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Boolean f11235a = Boolean.FALSE;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f11245p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f11246q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final String f11247r = getClass().getSimpleName();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private AbstractMessageHandler f11248s = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Application f11236b = x7.i.e();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private zd0.c f11237c = zd0.c.i();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DeviceList f11238d = new DeviceList(this.f11236b, true, DeviceListType.SAVED);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private DeviceList f11239e = new DeviceList(this.f11236b, false, DeviceListType.DISCOVERED);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private DeviceList f11240f = new DeviceList(this.f11236b, false, DeviceListType.FILTERED);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private DeviceList f11241g = new DeviceList(this.f11236b, false, DeviceListType.NEW);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<DeviceContext> f11242i = new ArrayList();

    /* JADX INFO: compiled from: DiscoveryManager.java */
    class a extends AbstractMessageHandler {
        a() {
        }

        @Override // com.tplinkra.iot.messagebroker.AbstractMessageHandler
        protected void handle(Message message) {
            if (d.this.f11235a.booleanValue()) {
                r.e(d.this.f11247r, "ignoring discovery result");
                return;
            }
            synchronized (d.this) {
                String type = message.extractor().getType();
                if (((type.hashCode() == -1035308144 && type.equals(EventConstants.Discovery.TYPE)) ? (byte) 0 : (byte) -1) == 0) {
                    String name = message.getEvent().getName();
                    if (EventConstants.Discovery.CACHE_DEVICE_REMOVED.name().equals(name)) {
                        DeviceContextImpl device = message.getDevice();
                        if (d.this.f11238d.contains(device)) {
                            d.this.v(device);
                        }
                        if (d.this.f11239e.contains(device)) {
                            d.this.f11239e.remove((DeviceContext) device);
                        }
                        if (d.this.f11240f.contains(device)) {
                            d.this.f11240f.remove((DeviceContext) device);
                        }
                        if (d.this.f11241g.contains(device)) {
                            d.this.f11241g.remove((DeviceContext) device);
                        }
                        synchronized (d.this.f11242i) {
                            if (d.this.f11242i.contains(device)) {
                                d.this.f11242i.remove(device);
                            }
                        }
                    } else if (EventConstants.Discovery.DEVICE_FOUND.name().equals(name)) {
                        DeviceContextImpl device2 = message.getDevice();
                        if (Utils.O(device2.isLocal(), false) || Utils.O(device2.isRemote(), false)) {
                            d.this.f11239e.add((DeviceContext) device2);
                            r.a(d.this.f11247r, "Discovered device: " + Utils.A0(device2));
                            r.a(d.this.f11247r, "onboarding: add Discovered device, event name: " + name.toString() + " connected network: " + x7.l.x().w(d.this.f11236b) + " Discovered device:" + Utils.A0(device2));
                        }
                    } else if (EventConstants.Discovery.CACHE_DEVICE_ADDED.name().equals(name) || EventConstants.Discovery.CACHE_DEVICE_UPDATED.name().equals(name)) {
                        DeviceContextImpl device3 = message.getDevice();
                        if (d.this.n(device3)) {
                            device3.setIsLocal(Boolean.FALSE);
                        }
                        if (device3.getCloudStatus() != null) {
                            if ("IOT.ROUTER".equals(device3.getDeviceType()) || DeviceRegistry.IOT_CAMERA.equals(device3.getDeviceType()) || DeviceRegistry.IOT_HUB.equals(device3.getDeviceType())) {
                                String strE = zd0.a.r().E();
                                String strP = zd0.a.r().P();
                                device3.setUsername(strE);
                                device3.setPassword(strP);
                            }
                            d.this.z(device3);
                        } else if (device3.getParentDeviceContext() == null) {
                            DeviceContextImpl deviceContextImpl = (DeviceContextImpl) d.this.f11238d.getByDeviceId(device3.getDeviceId());
                            if (deviceContextImpl != null) {
                                deviceContextImpl.mergeFrom(device3);
                                d.this.f11238d.add((DeviceContext) device3);
                            } else {
                                if (!td0.b.a(device3)) {
                                    return;
                                }
                                synchronized (d.this.f11242i) {
                                    if (!d.this.f11242i.contains(device3)) {
                                        d.this.f11242i.add(device3);
                                    }
                                }
                            }
                        } else if (d.this.w(device3)) {
                            d.this.z(device3);
                        } else if (td0.b.a(device3)) {
                            synchronized (d.this.f11242i) {
                                if (!d.this.f11242i.contains(device3)) {
                                    d.this.f11242i.add(device3);
                                }
                            }
                        }
                    }
                }
            }
        }

        @Override // com.tplinkra.iot.messagebroker.AbstractMessageHandler
        protected boolean isApplicable(Message message) {
            return true;
        }
    }

    public d() {
        x7.l.x().g(this);
        InMemoryMessageBroker inMemoryMessageBroker = new InMemoryMessageBroker();
        this.f11244o = inMemoryMessageBroker;
        inMemoryMessageBroker.subscribe(this.f11248s);
        this.f11243k = DiscoveryDaemon.o().c(this.f11244o).b(x7.l.x().F(this.f11236b) ? ClientConnectionType.LOCAL : ClientConnectionType.CELLULAR).d(td0.c.o(zd0.a.r())).a();
    }

    private void H(e eVar) {
        this.f11245p = eVar.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean n(DeviceContext deviceContext) {
        return DeviceRegistry.IOT_CAMERA.equals(deviceContext.getDeviceType()) && !td0.b.l0(deviceContext);
    }

    private boolean u(DeviceContext deviceContext) {
        return (deviceContext == null || TextUtils.isEmpty(deviceContext.getDeviceId())) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean w(DeviceContext deviceContext) {
        if (deviceContext == null || deviceContext.getParentDeviceContext() == null) {
            return false;
        }
        return this.f11238d.contains(deviceContext.getParentDeviceContext());
    }

    private void x(boolean z11) {
        ClientConnectionEventData clientConnectionEventData = new ClientConnectionEventData();
        if (z11) {
            clientConnectionEventData.setConnectionType(ClientConnectionType.LOCAL);
        } else {
            clientConnectionEventData.setConnectionType(ClientConnectionType.CELLULAR);
        }
        Message.Builder builder = Message.builder();
        SimpleEvent.Builder builderId = SimpleEvent.builder().id(Utils.G());
        EventConstants.EventMeta eventMeta = EventConstants.ClientConnection.CHANGED;
        this.f11244o.postEvent(IOTRequest.builder().withRequest(PostEventRequest.build(builder.event(builderId.type(eventMeta.type()).name(eventMeta.name()).data(clientConnectionEventData).build()).build())).build());
    }

    private void y() {
        x(x7.l.x().F(this.f11236b));
    }

    public void A() {
        x7.i.u().f().e(this.f11238d);
    }

    public void B(Boolean bool) {
        r.a(this.f11247r, "setmIgnoreDiscoveryResult: " + bool);
        this.f11235a = bool;
    }

    public void C(e eVar) {
        r.a(this.f11247r, "start discovery");
        r.a(this.f11247r, "onboarding: DiscoveryManager start discovery, connected network: " + x7.l.x().w(this.f11236b));
        k();
        H(eVar);
        if (this.f11245p) {
            x(true);
        } else {
            y();
        }
        DiscoveryContext discoveryContext = new DiscoveryContext();
        if (eVar != null) {
            discoveryContext.setDisableRequestedDeviceLocalDiscovery(Boolean.valueOf(eVar.a()));
        }
        this.f11243k.x(discoveryContext);
    }

    public void D() {
        r.a(this.f11247r, "stop discovery");
        this.f11243k.y();
        r.a(this.f11247r, "onboarding: DiscoveryManager discovery stopped");
    }

    public void E() {
        F(this.f11241g);
    }

    public void F(List<DeviceContext> list) {
        synchronized (this) {
            Iterator<DeviceContext> it = list.iterator();
            while (it.hasNext()) {
                this.f11240f.add(it.next());
            }
        }
    }

    public void G(DeviceContext deviceContext) {
        if (deviceContext == null) {
            r.b(this.f11247r, "updateDeviceInSavedList - deviceContext is null");
            return;
        }
        synchronized (this) {
            DeviceContext deviceContextD = t7.a.d(deviceContext.getDeviceId());
            if (deviceContextD != null) {
                ((DeviceContextImpl) deviceContextD).mergeFrom((DeviceContextImpl) deviceContext);
            } else {
                r.b(this.f11247r, "updateDeviceInSavedList - could not find device: " + Utils.A0(deviceContext));
            }
        }
    }

    public void k() {
        synchronized (this) {
            r.a(this.f11247r, "onboarding: cleared discovered devices, connected network: " + x7.l.x().w(this.f11236b));
            this.f11239e.clear();
        }
    }

    public void l() {
        synchronized (this) {
            this.f11241g.clear();
            synchronized (this.f11242i) {
                this.f11242i.clear();
            }
        }
    }

    public void m() {
        Iterator it = new ArrayList(this.f11238d).iterator();
        while (it.hasNext()) {
            v((DeviceContext) it.next());
        }
    }

    public void o() {
        r.a(this.f11247r, "discover once");
        this.f11243k.p(false);
    }

    public List<DeviceContext> p() {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f11241g);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (this.f11240f.contains((DeviceContext) it.next())) {
                    it.remove();
                }
            }
        }
        return arrayList;
    }

    public List<DeviceContext> q() {
        return this.f11241g;
    }

    public List<DeviceContext> r() {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList();
            for (DeviceContext deviceContext : s()) {
                if (deviceContext.getVirtualDevices() == null || deviceContext.getVirtualDevices().isEmpty()) {
                    arrayList.add(deviceContext);
                } else {
                    for (Map.Entry<String, ? extends DeviceContext> entry : deviceContext.getVirtualDevices().entrySet()) {
                        if (entry.getValue() != null) {
                            arrayList.add(entry.getValue());
                        }
                    }
                }
            }
            Collections.sort(arrayList, new c());
        }
        return arrayList;
    }

    public List<DeviceContext> s() {
        return t7.a.a();
    }

    public boolean t() {
        return this.f11243k.s();
    }

    public void v(DeviceContext deviceContext) {
        synchronized (this) {
            DeviceContextImpl deviceContextImpl = (DeviceContextImpl) deviceContext;
            deviceContextImpl.setUsername(null);
            deviceContextImpl.setPassword(null);
            if (td0.b.a(deviceContext)) {
                this.f11240f.add(deviceContext);
                synchronized (this.f11242i) {
                    if (!this.f11242i.contains(deviceContext)) {
                        this.f11242i.add(deviceContext);
                    }
                }
            }
            this.f11238d.remove(deviceContext);
            this.f11243k.t(deviceContext);
        }
    }

    public void z(DeviceContext deviceContext) {
        synchronized (this) {
            this.f11240f.remove(deviceContext);
            synchronized (this.f11242i) {
                this.f11242i.remove(deviceContext);
            }
            this.f11241g.remove(deviceContext);
            if (u(deviceContext)) {
                this.f11238d.add(deviceContext);
                this.f11243k.n(deviceContext);
                ((KasaProviderRepository) com.tplink.libtpnetwork.IoTNetwork.repository.base.d.f(ac0.a.h(deviceContext.getDeviceId()), KasaProviderRepository.class)).D0(deviceContext);
            }
        }
    }

    @Override // x7.f
    public void Rf(String str) {
    }

    @Override // x7.f
    public void y3(String str) {
    }
}
