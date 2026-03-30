package com.tplinkra.camera.network.downloadimage;

import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.camera.network.TPStreamingContext;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.StreamNetworkType;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class TPLocalImageStreamClient extends AbstractImageStreamClient {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final SDKLogger f72296o = SDKLogger.v(TPLocalImageStreamClient.class);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private DeviceContext f72297n;

    public TPLocalImageStreamClient(TPStreamingContext tPStreamingContext, IOTContext iOTContext) {
        super(tPStreamingContext, iOTContext);
        this.f72297n = iOTContext.getDeviceContext();
    }

    @Override // com.tplinkra.camera.network.TPHttpStreamingClient
    protected StreamNetworkType f() {
        return StreamNetworkType.LOCAL;
    }

    @Override // com.tplinkra.camera.network.TPHttpStreamingClient
    protected Map<String, String> getHeaders() {
        HashMap map = new HashMap();
        d(map, this.f72297n);
        map.put("X-PLAYER-ID", this.f72264a.getPlayerId());
        return map;
    }

    @Override // com.tplinkra.camera.network.TPHttpStreamingClient
    protected String getUrl() {
        return SSLClient.HTTPS_PREFIX + this.f72297n.getIPAddress() + SSLClient.COLON + "17443/vod/data/picturestream";
    }
}
