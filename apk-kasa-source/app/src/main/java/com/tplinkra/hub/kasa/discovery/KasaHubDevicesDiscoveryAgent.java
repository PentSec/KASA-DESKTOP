package com.tplinkra.hub.kasa.discovery;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.discovery.AbstractDiscoveryAgent;
import com.tplinkra.discovery.DeviceCollector;
import com.tplinkra.discovery.DiscoveryAgent;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.config.DiscoveryAgentConfig;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.hub.Hub;
import com.tplinkra.iot.devices.hub.impl.GetDeviceListRequest;
import com.tplinkra.iot.devices.hub.impl.GetDeviceListResponse;
import com.tplinkra.iot.discovery.DiscoveryUtils;
import com.tplinkra.tpcommon.discovery.TPDiscoveryUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import qb0.a;

/* JADX INFO: loaded from: classes7.dex */
public class KasaHubDevicesDiscoveryAgent extends AbstractDiscoveryAgent {
    private static final SDKLogger logger = SDKLogger.v(KasaHubDevicesDiscoveryAgent.class);

    public KasaHubDevicesDiscoveryAgent(DiscoveryAgentConfig discoveryAgentConfig) {
        super(discoveryAgentConfig);
    }

    private void getDeviceList(String str, DeviceContext deviceContext, DeviceCollector deviceCollector) {
        try {
            GetDeviceListRequest getDeviceListRequest = new GetDeviceListRequest();
            getDeviceListRequest.setVerbose(Boolean.TRUE);
            GetDeviceListResponse data = ((Hub) DeviceFactory.resolve(deviceContext)).getDeviceList(IOTRequest.builder().withUserContext(this.discoveryContext.getUserContext()).withDeviceContext(deviceContext).withRequest(getDeviceListRequest).withRequestId(str).build()).getData();
            if (data == null) {
                return;
            }
            List<DeviceContext> arrayList = new ArrayList<>();
            if (data.getListing() != null) {
                arrayList = data.getListing();
            }
            TPDiscoveryUtils.sanitizeDeviceContextList(str, arrayList);
            if (deviceCollector != null) {
                if (deviceContext != null) {
                    a.d("KasaHubDevicesDiscoveryAgent", "wwww: deviceId = " + deviceContext.getDeviceId() + "  deviceType = " + deviceContext.getDeviceType());
                }
                deviceCollector.e(deviceContext, arrayList, this.discoveryContext.getDiscoveryKey(), this.discoveryContext.getDiscoveryType());
            }
        } catch (Exception e11) {
            logger.c(str, e11.getMessage(), e11);
            if (deviceCollector != null) {
                deviceCollector.d(this.discoveryContext.getDiscoveryKey(), this.discoveryContext.getDiscoveryType());
            }
        }
    }

    @Override // com.tplinkra.discovery.AbstractDiscoveryAgent
    protected void discoverLocal() {
        String strC = DiscoveryUtils.c();
        DeviceCollector deviceCollector = this.discoveryContext.getDeviceCollector();
        a.d(strC, "wwww: local discovery: " + getAgentConfig().getKey());
        List<DeviceContext> parentDeviceContexts = this.discoveryContext.getParentDeviceContexts();
        if (parentDeviceContexts == null || parentDeviceContexts.isEmpty()) {
            return;
        }
        Iterator<DeviceContext> it = parentDeviceContexts.iterator();
        while (it.hasNext()) {
            getDeviceList(strC, it.next(), deviceCollector);
        }
    }

    @Override // com.tplinkra.discovery.AbstractDiscoveryAgent
    /* JADX INFO: renamed from: clone */
    public DiscoveryAgent mo74clone() {
        return new KasaHubDevicesDiscoveryAgent(getAgentConfig());
    }

    @Override // com.tplinkra.discovery.AbstractDiscoveryAgent
    protected void discoverCloud() {
    }
}
