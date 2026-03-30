package com.tplinkra.discovery;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.service.Service;
import com.tplinkra.common.threadpools.ExecutorFactory;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.config.DiscoveryAgentConfig;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.discovery.ClientConnectionType;
import com.tplinkra.iot.discovery.DiscoveryType;
import com.tplinkra.iot.events.EventConstants;
import com.tplinkra.iot.messagebroker.AbstractMessageHandler;
import com.tplinkra.iot.messagebroker.MessageBroker;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes7.dex */
public class DiscoveryDaemon implements Runnable, DeviceCollector, Service {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final SDKLogger f72634v = SDKLogger.v(DiscoveryDaemon.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MessageBroker f72635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ClientConnectionType f72636b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private UserContext f72637c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DiscoveryContext f72638d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private DeviceCache f72639e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map<String, ScheduledExecutorService> f72640f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Map<String, ScheduledExecutorService> f72641g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Map<String, AbstractDiscoveryAgent> f72642i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Map<String, AbstractDiscoveryAgent> f72643k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Executor f72644o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Lock f72645p = new ReentrantLock();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private CountDownLatch f72646q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Thread f72647r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private AbstractMessageHandler f72648s;

    public static final class DiscoveryDaemonBuilder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private MessageBroker f72649a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ClientConnectionType f72650b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private UserContext f72651c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private DiscoveryContext f72652d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private DeviceCache f72653e;

        public DiscoveryDaemon a() {
            DiscoveryDaemon discoveryDaemon = new DiscoveryDaemon();
            ClientConnectionType clientConnectionType = this.f72650b;
            if (clientConnectionType != null) {
                discoveryDaemon.setConnectionType(clientConnectionType);
            }
            UserContext userContext = this.f72651c;
            if (userContext != null) {
                discoveryDaemon.setUserContext(userContext);
            }
            MessageBroker messageBroker = this.f72649a;
            if (messageBroker != null) {
                discoveryDaemon.f72635a = messageBroker;
            }
            DiscoveryContext discoveryContext = this.f72652d;
            if (discoveryContext != null) {
                discoveryDaemon.f72638d = discoveryContext;
            }
            DeviceCache deviceCache = this.f72653e;
            if (deviceCache != null) {
                discoveryDaemon.f72639e = deviceCache;
            } else {
                discoveryDaemon.f72639e = DeviceCache.getInstance();
                discoveryDaemon.f72639e.setMessageBroker(this.f72649a);
            }
            discoveryDaemon.f72644o = ExecutorFactory.c("discovery.discoveryDaemon");
            DiscoveryDaemonMessageHandler discoveryDaemonMessageHandlerA = DiscoveryDaemonMessageHandler.b().b(discoveryDaemon).a();
            discoveryDaemon.f72648s = discoveryDaemonMessageHandlerA;
            discoveryDaemon.f72635a.subscribe(discoveryDaemonMessageHandlerA);
            return discoveryDaemon;
        }

        public DiscoveryDaemonBuilder b(ClientConnectionType clientConnectionType) {
            this.f72650b = clientConnectionType;
            return this;
        }

        public DiscoveryDaemonBuilder c(MessageBroker messageBroker) {
            this.f72649a = messageBroker;
            return this;
        }

        public DiscoveryDaemonBuilder d(UserContext userContext) {
            this.f72651c = userContext;
            return this;
        }

        private DiscoveryDaemonBuilder() {
        }
    }

    private void A(Map<String, AbstractDiscoveryAgent> map) {
        List<DeviceContext> listD;
        if (map == null || map.isEmpty()) {
            return;
        }
        Iterator<Map.Entry<String, AbstractDiscoveryAgent>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            AbstractDiscoveryAgent value = it.next().getValue();
            DiscoveryContext discoveryContext = value.getDiscoveryContext();
            discoveryContext.setClientConnectionType(this.f72636b);
            discoveryContext.setUserContext(this.f72637c);
            DiscoveryAgentConfig agentConfig = value.getAgentConfig();
            if (agentConfig != null && Utils.O(agentConfig.getHubDevice(), false) && (listD = this.f72639e.d(agentConfig.getKey())) != null && !listD.isEmpty()) {
                discoveryContext.setParentDeviceContexts(listD);
            }
            value.setDiscoveryContext(discoveryContext);
        }
    }

    public static DiscoveryDaemonBuilder o() {
        return new DiscoveryDaemonBuilder();
    }

    private DiscoveryContext q(DiscoveryAgentConfig discoveryAgentConfig, DiscoveryType discoveryType) {
        DiscoveryContext discoveryContext = new DiscoveryContext();
        DiscoveryContext discoveryContext2 = this.f72638d;
        if (discoveryContext2 != null) {
            discoveryContext.d(discoveryContext2);
        }
        discoveryContext.setDiscoveryType(discoveryType);
        discoveryContext.setClientConnectionType(this.f72636b);
        discoveryContext.setUserContext(this.f72637c);
        discoveryContext.setDiscoveryKey(discoveryAgentConfig.getKey());
        discoveryContext.setLocalDefaultTTL(discoveryAgentConfig.getLocalTTL());
        discoveryContext.setRemoteDefaultTTL(discoveryAgentConfig.getRemoteTTL());
        discoveryContext.setHub(discoveryAgentConfig.getHubDevice());
        discoveryContext.setDeviceCollector(this);
        return discoveryContext;
    }

    private void r() {
        p(true);
    }

    private ScheduledExecutorService u(DiscoveryAgent discoveryAgent, Integer num) {
        ScheduledExecutorService scheduledExecutorServiceG = ExecutorFactory.g(Utils.H("discovery.scheduleAnAgent"));
        scheduledExecutorServiceG.scheduleWithFixedDelay(discoveryAgent, 0L, num.intValue(), TimeUnit.MILLISECONDS);
        return scheduledExecutorServiceG;
    }

    private void v() {
        Map<String, ScheduledExecutorService> map = this.f72640f;
        if (map != null) {
            Iterator<ScheduledExecutorService> it = map.values().iterator();
            while (it.hasNext()) {
                it.next().shutdown();
            }
        }
        Map<String, ScheduledExecutorService> map2 = this.f72641g;
        if (map2 != null) {
            Iterator<ScheduledExecutorService> it2 = map2.values().iterator();
            while (it2.hasNext()) {
                it2.next().shutdown();
            }
        }
    }

    @Override // com.tplinkra.discovery.DeviceCollector
    public void b(List<DeviceContext> list, String str, DiscoveryType discoveryType) {
        DiscoveryAgentConfig discoveryAgentConfig = DiscoveryAgentFactory.getDiscoveryAgentConfig(str);
        if (discoveryAgentConfig == null || !Utils.P(discoveryAgentConfig.getDisableAging(), false)) {
            this.f72639e.a(null, list, str, discoveryType);
        }
    }

    @Override // com.tplinkra.discovery.DeviceCollector
    public void c(String str, DiscoveryType discoveryType) {
        DiscoveryAgentConfig discoveryAgentConfig = DiscoveryAgentFactory.getDiscoveryAgentConfig(str);
        if (discoveryAgentConfig == null || !Utils.P(discoveryAgentConfig.getDisableAging(), false)) {
            this.f72639e.b(str, discoveryType);
        }
    }

    @Override // com.tplinkra.discovery.DeviceCollector
    public void d(String str, DiscoveryType discoveryType) {
        f72634v.info("discovery failed for " + str + ", type: " + discoveryType);
        this.f72639e.e(str, discoveryType);
    }

    @Override // com.tplinkra.discovery.DeviceCollector
    public void e(DeviceContext deviceContext, List<DeviceContext> list, String str, DiscoveryType discoveryType) {
        if (deviceContext != null) {
            qb0.a.d("DiscoveryDaemon", "wwwww: collect device: parentDeviceContext isRemote: " + deviceContext.isRemote() + "   isLocal: " + deviceContext.isLocal());
        }
        this.f72639e.m(deviceContext, list, str, discoveryType);
    }

    @Override // com.tplinkra.discovery.DeviceCollector
    public void f(DeviceContext deviceContext) {
        this.f72639e.i(deviceContext);
        this.f72639e.h(EventConstants.Discovery.DEVICE_FOUND, deviceContext);
    }

    public ClientConnectionType getConnectionType() {
        return this.f72636b;
    }

    public DeviceCache getDeviceCache() {
        return this.f72639e;
    }

    public DiscoveryContext getDiscoveryContext() {
        return this.f72638d;
    }

    public MessageBroker getMessageBroker() {
        return this.f72635a;
    }

    public UserContext getUserContext() {
        return this.f72637c;
    }

    public void n(DeviceContext deviceContext) {
        this.f72639e.n(deviceContext);
    }

    public void p(boolean z11) {
        for (DiscoveryAgent discoveryAgent : DiscoveryAgentFactory.getDiscoveryAgents()) {
            DiscoveryAgentConfig agentConfig = discoveryAgent.getAgentConfig();
            Integer cellularDiscoveryInterval = -1;
            ClientConnectionType clientConnectionType = this.f72636b;
            if (clientConnectionType == ClientConnectionType.LOCAL) {
                cellularDiscoveryInterval = agentConfig.getRemoteDiscoveryInterval();
            } else if (clientConnectionType == ClientConnectionType.CELLULAR) {
                cellularDiscoveryInterval = agentConfig.getCellularDiscoveryInterval();
            }
            if (cellularDiscoveryInterval.intValue() > 0) {
                DiscoveryContext discoveryContextQ = q(agentConfig, DiscoveryType.CLOUD);
                if (discoveryContextQ.c()) {
                    discoveryAgent.setDiscoveryContext(discoveryContextQ);
                    if (z11) {
                        this.f72640f.put(agentConfig.getKey(), u(discoveryAgent, cellularDiscoveryInterval));
                        this.f72642i.put(agentConfig.getKey(), (AbstractDiscoveryAgent) discoveryAgent);
                    } else {
                        this.f72644o.execute(discoveryAgent);
                    }
                }
            }
            if (agentConfig.getLocalDiscoveryInterval().intValue() > 0) {
                DiscoveryAgent discoveryAgentMo74clone = discoveryAgent.mo74clone();
                DiscoveryContext discoveryContextQ2 = q(agentConfig, DiscoveryType.LOCAL);
                if (Utils.O(agentConfig.getHubDevice(), false)) {
                    List<DeviceContext> listD = this.f72639e.d(agentConfig.getKey());
                    qb0.a.d("DiscoveryDaemon", "wwwww: hub device discovery");
                    if (listD != null && !listD.isEmpty()) {
                        qb0.a.d("DiscoveryDaemon", "wwww: hubDevices size = " + listD.size());
                        discoveryContextQ2.setParentDeviceContexts(listD);
                    }
                    discoveryAgent.setDiscoveryContext(discoveryContextQ2);
                }
                discoveryAgentMo74clone.setDiscoveryContext(discoveryContextQ2);
                if (z11) {
                    this.f72641g.put(agentConfig.getKey(), u(discoveryAgentMo74clone, agentConfig.getLocalDiscoveryInterval()));
                    this.f72643k.put(agentConfig.getKey(), (AbstractDiscoveryAgent) discoveryAgentMo74clone);
                } else {
                    this.f72644o.execute(discoveryAgentMo74clone);
                }
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            r();
            this.f72646q.await();
        } catch (Exception e11) {
            f72634v.n(e11.getMessage(), e11);
        }
    }

    public boolean s() {
        return this.f72647r != null;
    }

    public void setConnectionType(ClientConnectionType clientConnectionType) {
        this.f72636b = clientConnectionType;
    }

    public void setUserContext(UserContext userContext) {
        this.f72637c = userContext;
    }

    public void t(DeviceContext deviceContext) {
        this.f72639e.j(deviceContext.getDeviceId());
    }

    public void w() {
        try {
            f72634v.e("sdk.discovery.daemon.start", "start discovery daemon");
            this.f72645p.lock();
            if (this.f72646q != null) {
                return;
            }
            this.f72646q = new CountDownLatch(1);
            this.f72641g = new ConcurrentHashMap();
            this.f72640f = new ConcurrentHashMap();
            this.f72643k = new ConcurrentHashMap();
            this.f72642i = new ConcurrentHashMap();
            Thread thread = new Thread(this);
            this.f72647r = thread;
            thread.start();
        } finally {
            this.f72645p.unlock();
        }
    }

    public void x(DiscoveryContext discoveryContext) {
        this.f72638d = discoveryContext;
        w();
    }

    public void y() {
        f72634v.e("sdk.discovery.daemon.stop", "stop discovery daemon");
        if (this.f72646q == null) {
            return;
        }
        try {
            this.f72645p.lock();
            this.f72646q.countDown();
            v();
            this.f72647r = null;
            this.f72646q = null;
            this.f72641g = null;
            this.f72640f = null;
            this.f72643k = null;
            this.f72642i = null;
        } finally {
            this.f72645p.unlock();
        }
    }

    protected void z() {
        A(this.f72643k);
        A(this.f72642i);
    }
}
