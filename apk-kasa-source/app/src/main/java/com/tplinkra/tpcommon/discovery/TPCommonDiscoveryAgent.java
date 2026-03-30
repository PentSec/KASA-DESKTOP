package com.tplinkra.tpcommon.discovery;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.discovery.AbstractDiscoveryAgent;
import com.tplinkra.discovery.DiscoveryAgent;
import com.tplinkra.discovery.DiscoveryContext;
import com.tplinkra.iot.config.DiscoveryAgentConfig;
import com.tplinkra.iot.discovery.DiscoveryType;
import com.tplinkra.iot.discovery.DiscoveryUtils;

/* JADX INFO: loaded from: classes7.dex */
public class TPCommonDiscoveryAgent extends AbstractDiscoveryAgent {
    public static final int DEFAULT_TIMEOUT = 5000;
    public static final int LOCAL_INTERVAL = 3000;
    public static final String UDP_ADDRESS = "255.255.255.255";
    public static final int UDP_PORT = 9999;
    private static final SDKLogger logger = SDKLogger.v(TPCommonDiscoveryAgent.class);
    private TPDeviceDiscovery tpDeviceDiscovery;

    public TPCommonDiscoveryAgent(DiscoveryAgentConfig discoveryAgentConfig) {
        super(discoveryAgentConfig);
        this.tpDeviceDiscovery = new TPDeviceDiscovery();
    }

    @Override // com.tplinkra.discovery.AbstractDiscoveryAgent
    public void discoverCloud() {
        String strC = DiscoveryUtils.c();
        try {
            DiscoveryContext discoveryContext = getDiscoveryContext();
            if (discoveryContext == null) {
                return;
            }
            this.tpDeviceDiscovery.discoverCloud(strC, discoveryContext, getAgentConfig());
        } catch (Throwable th2) {
            logger.c(strC, th2.getMessage(), th2);
            this.discoveryContext.getDeviceCollector().d(this.discoveryContext.getDiscoveryKey(), this.discoveryContext.getDiscoveryType());
        }
    }

    @Override // com.tplinkra.discovery.AbstractDiscoveryAgent
    public void discoverLocal() {
        String strC = DiscoveryUtils.c();
        try {
            DiscoveryContext discoveryContext = getDiscoveryContext();
            if (discoveryContext == null) {
                return;
            }
            this.tpDeviceDiscovery.tdpBroadcastDiscovery(strC, discoveryContext, getAgentConfig());
            this.tpDeviceDiscovery.broadcastDiscovery(strC, discoveryContext, getAgentConfig(), TPDiscoveryUtils.onboardingGetLocalSendData(), 9999, "255.255.255.255", 3000, true);
            discoveryContext.getDeviceCollector().c(getAgentConfig().getKey(), DiscoveryType.LOCAL);
        } catch (Throwable th2) {
            logger.c(strC, th2.getMessage(), th2);
        }
    }

    @Override // com.tplinkra.discovery.AbstractDiscoveryAgent
    /* JADX INFO: renamed from: clone */
    public DiscoveryAgent mo74clone() {
        return new TPCommonDiscoveryAgent(getAgentConfig());
    }
}
