package com.tplinkra.discovery;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.discovery.DiscoveryType;
import com.tplinkra.iot.discovery.DiscoveryUtils;
import com.tplinkra.iot.events.EventConstants;
import com.tplinkra.iot.events.Message;
import com.tplinkra.iot.events.SimpleEvent;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iot.messagebroker.MessageBrokerFactory;
import com.tplinkra.iot.messagebroker.impl.PostEventRequest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes7.dex */
public class DeviceCache {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final SDKLogger f72614d = SDKLogger.v(DeviceCache.class);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile DeviceCache f72615e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f72616f = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MessageBroker f72617a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Lock f72619c = new ReentrantLock();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, DeviceContext> f72618b = new ConcurrentHashMap();

    private DeviceCache(MessageBroker messageBroker) {
        this.f72617a = messageBroker;
    }

    private boolean f(DeviceContext deviceContext, DeviceContext deviceContext2) {
        return (deviceContext == null || deviceContext2 == null || !deviceContext.equals(deviceContext2)) ? false : true;
    }

    public static boolean g() {
        return f72615e != null;
    }

    public static DeviceCache getInstance() {
        if (f72615e == null) {
            synchronized (f72616f) {
                f72615e = new DeviceCache(MessageBrokerFactory.getDefaultMessageBroker());
            }
        }
        return f72615e;
    }

    public void a(DeviceContext deviceContext, List<DeviceContext> list, String str, DiscoveryType discoveryType) {
        Iterator<Map.Entry<String, DeviceContext>> it = this.f72618b.entrySet().iterator();
        while (it.hasNext()) {
            DeviceContextImpl deviceContextImpl = (DeviceContextImpl) it.next().getValue();
            DiscoveryContext discoveryContextResolveDeviceDiscoveryInfo = DiscoveryAgentFactory.resolveDeviceDiscoveryInfo(deviceContextImpl.getDeviceType(), deviceContextImpl.getModel());
            if (discoveryContextResolveDeviceDiscoveryInfo != null && discoveryContextResolveDeviceDiscoveryInfo.getDiscoveryKey().equals(str)) {
                DeviceContextImpl parentDeviceContext = deviceContextImpl.getParentDeviceContext();
                if ((deviceContext == null && !list.contains(deviceContextImpl)) || (f(parentDeviceContext, deviceContext) && (list.isEmpty() || !list.contains(deviceContextImpl)))) {
                    if (DiscoveryAgentFactory.shouldRemoveAgedDevice(deviceContextImpl.getDeviceType(), deviceContextImpl.getModel(), discoveryType)) {
                        j(deviceContextImpl.getDeviceId());
                    } else if (discoveryType == DiscoveryType.LOCAL) {
                        deviceContextImpl.setIsLocal(Boolean.FALSE);
                    } else if (discoveryType == DiscoveryType.CLOUD) {
                        deviceContextImpl.setIsRemote(Boolean.FALSE);
                        deviceContextImpl.setCloudStatus(null);
                    }
                }
            }
        }
    }

    public void b(String str, DiscoveryType discoveryType) {
        if (Utils.h0(str) || discoveryType == null) {
            return;
        }
        try {
            this.f72619c.lock();
            Iterator<Map.Entry<String, DeviceContext>> it = this.f72618b.entrySet().iterator();
            while (it.hasNext()) {
                DeviceContext value = it.next().getValue();
                DiscoveryContext discoveryContextResolveDeviceDiscoveryInfo = DiscoveryAgentFactory.resolveDeviceDiscoveryInfo(value.getDeviceType(), value.getModel());
                if (discoveryContextResolveDeviceDiscoveryInfo != null && str.equals(discoveryContextResolveDeviceDiscoveryInfo.getDiscoveryKey()) && value.ageDevice(discoveryType).booleanValue() && !Utils.O(value.isLocal(), false) && !Utils.O(value.isRemote(), false)) {
                    f72614d.e(DiscoveryUtils.c(), "age device: " + value.getDeviceAddress() + ", key: " + str + ", type: " + discoveryType);
                    h(EventConstants.Discovery.CACHE_DEVICE_UPDATED, value);
                }
            }
        } finally {
            this.f72619c.unlock();
        }
    }

    public DeviceContext c(String str) {
        return this.f72618b.get(str);
    }

    public List<DeviceContext> d(String str) {
        if (str == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, DeviceContext>> it = this.f72618b.entrySet().iterator();
        while (it.hasNext()) {
            DeviceContext value = it.next().getValue();
            String hubDeviceDiscoveryAgentKey = DiscoveryAgentFactory.getHubDeviceDiscoveryAgentKey(value.getDeviceType(), value.getModel());
            if (value.isDeviceOnline().booleanValue() && str.equals(hubDeviceDiscoveryAgentKey)) {
                arrayList.add(value);
            }
        }
        return arrayList;
    }

    public void e(String str, DiscoveryType discoveryType) {
        if (TextUtils.a(str) || discoveryType == null) {
            return;
        }
        Iterator<Map.Entry<String, DeviceContext>> it = this.f72618b.entrySet().iterator();
        while (it.hasNext()) {
            DeviceContextImpl deviceContextImpl = (DeviceContextImpl) it.next().getValue();
            DiscoveryContext discoveryContextResolveDeviceDiscoveryInfo = DiscoveryAgentFactory.resolveDeviceDiscoveryInfo(deviceContextImpl.getDeviceType(), deviceContextImpl.getModel());
            if (discoveryContextResolveDeviceDiscoveryInfo != null) {
                String discoveryKey = discoveryContextResolveDeviceDiscoveryInfo.getDiscoveryKey();
                if (!TextUtils.a(discoveryKey) && discoveryKey.equals(str)) {
                    if (discoveryType == DiscoveryType.LOCAL) {
                        deviceContextImpl.setIsLocal(Boolean.FALSE);
                        h(EventConstants.Discovery.CACHE_DEVICE_UPDATED, deviceContextImpl);
                    } else if (discoveryType == DiscoveryType.CLOUD) {
                        deviceContextImpl.setIsRemote(Boolean.FALSE);
                        h(EventConstants.Discovery.CACHE_DEVICE_UPDATED, deviceContextImpl);
                    }
                }
            }
        }
    }

    public void h(EventConstants.EventMeta eventMeta, DeviceContext deviceContext) {
        this.f72617a.postEvent(IOTRequest.builder().withRequest(PostEventRequest.build(Message.builder().event(SimpleEvent.builder().id(DiscoveryUtils.c()).type(eventMeta.type()).name(eventMeta.name()).build()).build())).withDeviceContext(deviceContext).build());
    }

    public void i(DeviceContext deviceContext) {
        DeviceContext deviceContextN = n(deviceContext);
        if (deviceContextN == null) {
            if (DiscoveryAgentFactory.isHub(deviceContext.getDeviceType(), deviceContext.getModel())) {
                h(EventConstants.Discovery.HUB_DEVICE_ADDED, deviceContext);
            }
            h(EventConstants.Discovery.CACHE_DEVICE_ADDED, deviceContext);
        } else {
            if (DiscoveryAgentFactory.isHub(deviceContextN.getDeviceType(), deviceContextN.getModel())) {
                h(EventConstants.Discovery.HUB_DEVICE_UPDATED, deviceContextN);
            }
            h(EventConstants.Discovery.CACHE_DEVICE_UPDATED, deviceContextN);
        }
    }

    public void j(String str) {
        try {
            this.f72619c.lock();
            DeviceContext deviceContext = this.f72618b.get(str);
            if (deviceContext == null) {
                return;
            }
            this.f72618b.remove(str);
            if (DiscoveryAgentFactory.isHub(deviceContext.getDeviceType(), deviceContext.getModel())) {
                h(EventConstants.Discovery.HUB_DEVICE_REMOVED, deviceContext);
            }
            h(EventConstants.Discovery.CACHE_DEVICE_REMOVED, deviceContext);
        } finally {
            this.f72619c.unlock();
        }
    }

    public void k() {
        Iterator<Map.Entry<String, DeviceContext>> it = this.f72618b.entrySet().iterator();
        while (it.hasNext()) {
            ((DeviceContextImpl) it.next().getValue()).setIsRemote(Boolean.FALSE);
        }
    }

    public void l() {
        Iterator<Map.Entry<String, DeviceContext>> it = this.f72618b.entrySet().iterator();
        while (it.hasNext()) {
            ((DeviceContextImpl) it.next().getValue()).setIsLocal(Boolean.FALSE);
        }
    }

    public void m(DeviceContext deviceContext, List<DeviceContext> list, String str, DiscoveryType discoveryType) {
        if (Utils.h0(str)) {
            return;
        }
        if (list != null && !list.isEmpty()) {
            Iterator<DeviceContext> it = list.iterator();
            while (it.hasNext()) {
                i(it.next());
            }
        }
        a(deviceContext, list, str, discoveryType);
    }

    public DeviceContext n(DeviceContext deviceContext) {
        if (Utils.h0(deviceContext.getDeviceId())) {
            throw new IllegalArgumentException("deviceId is required");
        }
        DeviceContextImpl deviceContextImpl = (DeviceContextImpl) this.f72618b.get(deviceContext.getDeviceId());
        if (DeviceFactory.isClassBChildDevice(deviceContext) && deviceContext.getParentDeviceContext() != null && !TextUtils.a(deviceContext.getParentDeviceContext().getDeviceId())) {
            DeviceContext deviceContext2 = this.f72618b.get(deviceContext.getParentDeviceContext().getDeviceId());
            if (deviceContext2 != null) {
                ((DeviceContextImpl) deviceContext).setParentDeviceContext(deviceContext2);
            }
        }
        if (deviceContextImpl == null) {
            this.f72618b.put(deviceContext.getDeviceId(), deviceContext);
        } else {
            try {
                this.f72619c.lock();
                deviceContextImpl.mergeFrom((DeviceContextImpl) deviceContext);
            } finally {
                this.f72619c.unlock();
            }
        }
        return deviceContextImpl;
    }

    public void setMessageBroker(MessageBroker messageBroker) {
        this.f72617a = messageBroker;
    }
}
