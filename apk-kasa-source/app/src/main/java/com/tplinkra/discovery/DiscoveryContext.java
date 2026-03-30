package com.tplinkra.discovery;

import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.discovery.ClientConnectionType;
import com.tplinkra.iot.discovery.DiscoveryType;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class DiscoveryContext {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private UserContext f72620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private UserContextProvider f72621b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DiscoveryType f72622c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f72623d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Integer f72624e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Integer f72625f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ClientConnectionType f72626g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Boolean f72627h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f72628i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Boolean f72629j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Boolean f72630k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private List<DeviceContext> f72631l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private DeviceCollector f72632m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Boolean f72633n;

    public static final class DiscoveryContextBuilder {
        private DiscoveryContextBuilder() {
        }
    }

    private void b(DiscoveryContext discoveryContext, DiscoveryContext discoveryContext2) {
        if (discoveryContext2 == null) {
            return;
        }
        if (discoveryContext2.getUserContext() != null) {
            discoveryContext.f72620a = discoveryContext2.getUserContext();
        }
        if (discoveryContext2.getUserContextProvider() != null) {
            discoveryContext.setUserContextProvider(discoveryContext2.getUserContextProvider());
        }
        if (discoveryContext2.getDiscoveryType() != null) {
            discoveryContext.f72622c = discoveryContext2.getDiscoveryType();
        }
        if (discoveryContext2.getDiscoveryKey() != null) {
            discoveryContext.f72623d = discoveryContext2.getDiscoveryKey();
        }
        if (discoveryContext2.getLocalDefaultTTL() != null) {
            discoveryContext.f72624e = discoveryContext2.getLocalDefaultTTL();
        }
        if (discoveryContext2.getRemoteDefaultTTL() != null) {
            discoveryContext.f72625f = discoveryContext2.getRemoteDefaultTTL();
        }
        if (discoveryContext2.getClientConnectionType() != null) {
            discoveryContext.f72626g = discoveryContext2.getClientConnectionType();
        }
        if (discoveryContext2.getHub() != null) {
            discoveryContext.f72627h = discoveryContext2.getHub();
        }
        if (discoveryContext2.getHubDeviceDiscoveryAgentKey() != null) {
            discoveryContext.f72628i = discoveryContext2.getHubDeviceDiscoveryAgentKey();
        }
        if (discoveryContext2.getRemoveLocalAgedDevice() != null) {
            discoveryContext.f72629j = discoveryContext2.getRemoveLocalAgedDevice();
        }
        if (discoveryContext2.getRemoveRemoteAgedDevice() != null) {
            discoveryContext.f72630k = discoveryContext2.getRemoveRemoteAgedDevice();
        }
        if (discoveryContext2.getParentDeviceContexts() != null) {
            discoveryContext.f72631l = discoveryContext2.getParentDeviceContexts();
        }
        if (discoveryContext2.getDeviceCollector() != null) {
            discoveryContext.f72632m = discoveryContext2.getDeviceCollector();
        }
        if (discoveryContext2.getDisableRequestedDeviceLocalDiscovery() != null) {
            discoveryContext.f72633n = discoveryContext2.getDisableRequestedDeviceLocalDiscovery();
        }
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public DiscoveryContext clone() {
        DiscoveryContext discoveryContext = new DiscoveryContext();
        b(discoveryContext, this);
        return discoveryContext;
    }

    public boolean c() {
        return (this.f72621b == null && this.f72620a == null) ? false : true;
    }

    public void d(DiscoveryContext discoveryContext) {
        if (discoveryContext == null) {
            return;
        }
        if (discoveryContext.getUserContext() != null) {
            this.f72620a = discoveryContext.getUserContext();
        }
        if (discoveryContext.getUserContextProvider() != null) {
            this.f72621b = discoveryContext.getUserContextProvider();
        }
        if (discoveryContext.getDiscoveryType() != null) {
            this.f72622c = discoveryContext.getDiscoveryType();
        }
        if (discoveryContext.getDiscoveryKey() != null) {
            this.f72623d = discoveryContext.getDiscoveryKey();
        }
        if (discoveryContext.getLocalDefaultTTL() != null) {
            this.f72624e = discoveryContext.getLocalDefaultTTL();
        }
        if (discoveryContext.getRemoteDefaultTTL() != null) {
            this.f72625f = discoveryContext.getRemoteDefaultTTL();
        }
        if (discoveryContext.getClientConnectionType() != null) {
            this.f72626g = discoveryContext.getClientConnectionType();
        }
        if (discoveryContext.getHub() != null) {
            this.f72627h = discoveryContext.getHub();
        }
        if (discoveryContext.getHubDeviceDiscoveryAgentKey() != null) {
            this.f72628i = discoveryContext.getHubDeviceDiscoveryAgentKey();
        }
        if (discoveryContext.getRemoveLocalAgedDevice() != null) {
            this.f72629j = discoveryContext.getRemoveLocalAgedDevice();
        }
        if (discoveryContext.getRemoveRemoteAgedDevice() != null) {
            this.f72630k = discoveryContext.getRemoveRemoteAgedDevice();
        }
        if (discoveryContext.getParentDeviceContexts() != null) {
            this.f72631l = discoveryContext.getParentDeviceContexts();
        }
        if (discoveryContext.getDeviceCollector() != null) {
            this.f72632m = discoveryContext.getDeviceCollector();
        }
        if (discoveryContext.getDisableRequestedDeviceLocalDiscovery() != null) {
            this.f72633n = discoveryContext.getDisableRequestedDeviceLocalDiscovery();
        }
    }

    public ClientConnectionType getClientConnectionType() {
        return this.f72626g;
    }

    public DeviceCollector getDeviceCollector() {
        return this.f72632m;
    }

    public Boolean getDisableRequestedDeviceLocalDiscovery() {
        return this.f72633n;
    }

    public String getDiscoveryKey() {
        return this.f72623d;
    }

    public DiscoveryType getDiscoveryType() {
        return this.f72622c;
    }

    public Boolean getHub() {
        return this.f72627h;
    }

    public String getHubDeviceDiscoveryAgentKey() {
        return this.f72628i;
    }

    public Integer getLocalDefaultTTL() {
        return this.f72624e;
    }

    public List<DeviceContext> getParentDeviceContexts() {
        return this.f72631l;
    }

    public Integer getRemoteDefaultTTL() {
        return this.f72625f;
    }

    public Boolean getRemoveLocalAgedDevice() {
        return this.f72629j;
    }

    public Boolean getRemoveRemoteAgedDevice() {
        return this.f72630k;
    }

    public UserContext getUserContext() {
        return this.f72620a;
    }

    public UserContextProvider getUserContextProvider() {
        return this.f72621b;
    }

    public void setClientConnectionType(ClientConnectionType clientConnectionType) {
        this.f72626g = clientConnectionType;
    }

    public void setDeviceCollector(DeviceCollector deviceCollector) {
        this.f72632m = deviceCollector;
    }

    public void setDisableRequestedDeviceLocalDiscovery(Boolean bool) {
        this.f72633n = bool;
    }

    public void setDiscoveryKey(String str) {
        this.f72623d = str;
    }

    public void setDiscoveryType(DiscoveryType discoveryType) {
        this.f72622c = discoveryType;
    }

    public void setHub(Boolean bool) {
        this.f72627h = bool;
    }

    public void setHubDeviceDiscoveryAgentKey(String str) {
        this.f72628i = str;
    }

    public void setLocalDefaultTTL(Integer num) {
        this.f72624e = num;
    }

    public void setParentDeviceContexts(List<DeviceContext> list) {
        this.f72631l = list;
    }

    public void setRemoteDefaultTTL(Integer num) {
        this.f72625f = num;
    }

    public void setRemoveLocalAgedDevice(Boolean bool) {
        this.f72629j = bool;
    }

    public void setRemoveRemoteAgedDevice(Boolean bool) {
        this.f72630k = bool;
    }

    public void setUserContext(UserContext userContext) {
        this.f72620a = userContext;
    }

    public void setUserContextProvider(UserContextProvider userContextProvider) {
        this.f72621b = userContextProvider;
    }
}
