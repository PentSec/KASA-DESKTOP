package com.tplink.hellotp.discovery;

import com.tplink.hellotp.util.r;
import com.tplinkra.discovery.DiscoveryAgent;
import com.tplinkra.discovery.DiscoveryContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.config.DiscoveryAgentConfig;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.discovery.DiscoveryUtils;
import com.tplinkra.tpcommon.discovery.InvokeGetSysInfo;
import com.tplinkra.tpcommon.discovery.TPCommonDiscoveryAgent;
import com.tplinkra.tplink.appserver.AppServer;
import com.tplinkra.tplink.appserver.AppServerFactory;
import com.tplinkra.tplink.appserver.impl.GetDeviceListRequest;
import com.tplinkra.tplink.appserver.impl.GetDeviceListResponse;
import java.util.List;

/* JADX INFO: compiled from: TPOnboardingDiscoveryAgent.java */
/* JADX INFO: loaded from: classes3.dex */
public class l extends TPCommonDiscoveryAgent {
    public l(DiscoveryAgentConfig discoveryAgentConfig) {
        super(discoveryAgentConfig);
    }

    private void a(String str, DiscoveryContext discoveryContext) {
        List<DeviceContextImpl> listing;
        r.a(str, "onboarding cloud discovery: " + this.agentConfig.getKey());
        AppServer appServerFactory = AppServerFactory.getInstance();
        GetDeviceListRequest getDeviceListRequest = new GetDeviceListRequest();
        getDeviceListRequest.setAppServerUrl(zd0.a.r().u());
        IOTResponse<GetDeviceListResponse> deviceList = appServerFactory.getDeviceList(IOTRequest.builder().withRequest(getDeviceListRequest).withAccountToken(discoveryContext.getUserContext().getAccountToken()).withRequestId(str).build());
        if (deviceList.getStatus() != IOTResponseStatus.SUCCESS) {
            return;
        }
        GetDeviceListResponse data = deviceList.getData();
        List<DeviceContext> parentDeviceContexts = discoveryContext.getParentDeviceContexts();
        if (parentDeviceContexts == null || parentDeviceContexts.isEmpty()) {
            return;
        }
        DeviceContext deviceContext = parentDeviceContexts.get(0);
        if (data == null || (listing = data.getListing()) == null || !listing.contains(deviceContext)) {
            return;
        }
        InvokeGetSysInfo.builder().requestId(str).deviceContext(listing.get(listing.indexOf(deviceContext))).discoveryContext(discoveryContext).discoveryAgentConfig(this.agentConfig).useIOTCloudData(false).build().invoke();
    }

    @Override // com.tplinkra.tpcommon.discovery.TPCommonDiscoveryAgent, com.tplinkra.discovery.AbstractDiscoveryAgent
    public void discoverCloud() {
        String strC = DiscoveryUtils.c();
        try {
            DiscoveryContext discoveryContext = getDiscoveryContext();
            if (discoveryContext == null) {
                return;
            }
            a(strC, discoveryContext);
        } catch (Throwable th2) {
            r.b(strC, th2.getMessage());
            this.discoveryContext.getDeviceCollector().d(this.discoveryContext.getDiscoveryKey(), this.discoveryContext.getDiscoveryType());
        }
    }

    @Override // com.tplinkra.tpcommon.discovery.TPCommonDiscoveryAgent, com.tplinkra.discovery.AbstractDiscoveryAgent
    /* JADX INFO: renamed from: clone */
    public DiscoveryAgent mo74clone() {
        l lVar = new l(getAgentConfig());
        lVar.setDiscoveryContext(this.discoveryContext.clone());
        return lVar;
    }
}
