package com.tplinkra.discovery;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.config.DiscoveryAgentConfig;
import com.tplinkra.iot.discovery.ClientConnectionType;
import com.tplinkra.iot.discovery.DiscoveryType;
import com.tplinkra.iot.discovery.DiscoveryUtils;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractDiscoveryAgent implements DiscoveryAgent {
    private static final SDKLogger logger = SDKLogger.v(AbstractDiscoveryAgent.class);
    protected DiscoveryAgentConfig agentConfig;
    protected DiscoveryContext discoveryContext;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f72613a;

        static {
            int[] iArr = new int[DiscoveryType.values().length];
            f72613a = iArr;
            try {
                iArr[DiscoveryType.LOCAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f72613a[DiscoveryType.CLOUD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public AbstractDiscoveryAgent(DiscoveryAgentConfig discoveryAgentConfig) {
        this.agentConfig = discoveryAgentConfig;
    }

    @Override // 
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public abstract DiscoveryAgent mo74clone();

    protected abstract void discoverCloud();

    protected abstract void discoverLocal();

    @Override // com.tplinkra.discovery.DiscoveryAgent
    public DiscoveryAgentConfig getAgentConfig() {
        return this.agentConfig;
    }

    @Override // com.tplinkra.discovery.DiscoveryAgent
    public DiscoveryContext getDiscoveryContext() {
        return this.discoveryContext;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            int i11 = a.f72613a[this.discoveryContext.getDiscoveryType().ordinal()];
            if (i11 != 1) {
                if (i11 != 2) {
                    return;
                }
                UserContext userContext = getDiscoveryContext().getUserContext();
                List<UserContext> listB = getDiscoveryContext().getUserContextProvider() != null ? getDiscoveryContext().getUserContextProvider().b() : null;
                if ((listB == null || listB.size() <= 0) && (userContext == null || Utils.h0(userContext.getAccountToken()))) {
                    return;
                }
                discoverCloud();
                return;
            }
            boolean zO = Utils.O(getDiscoveryContext().getHub(), false);
            if (zO && getDiscoveryContext().getParentDeviceContexts() != null && !getDiscoveryContext().getParentDeviceContexts().isEmpty()) {
                qb0.a.d("AbstractDiscoveryAgent", "wwww: run hub LOCAL...");
                discoverLocal();
            } else {
                if (zO || getDiscoveryContext().getClientConnectionType() != ClientConnectionType.LOCAL) {
                    return;
                }
                qb0.a.d("AbstractDiscoveryAgent", "wwww: run others LOCAL...");
                discoverLocal();
            }
        } catch (Exception e11) {
            logger.c(DiscoveryUtils.c(), e11.getMessage(), e11);
        }
    }

    public void setAgentConfig(DiscoveryAgentConfig discoveryAgentConfig) {
        this.agentConfig = discoveryAgentConfig;
    }

    @Override // com.tplinkra.discovery.DiscoveryAgent
    public void setDiscoveryContext(DiscoveryContext discoveryContext) {
        this.discoveryContext = discoveryContext;
    }
}
