package com.tplinkra.camera.network;

import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.FrameType;
import com.tplinkra.iot.devices.camera.impl.StreamNetworkType;
import com.tplinkra.iot.devices.camera.impl.StreamType;
import com.tplinkra.iot.devices.camera.impl.VideoResolution;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class TPLocalStreamingClient extends TPHttpStreamingClient {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static SDKLogger f72274m = SDKLogger.v(TPLocalStreamingClient.class);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private DeviceContext f72275k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private DeviceContext f72276l;

    public TPLocalStreamingClient(TPStreamingContext tPStreamingContext, IOTContext iOTContext) {
        super(tPStreamingContext, iOTContext);
        this.f72275k = iOTContext.getDeviceContext();
        if (DeviceFactory.isClassBChildDevice(this.f72265b.getDeviceContext())) {
            DeviceContext deviceContext = this.f72275k;
            this.f72276l = deviceContext;
            if (deviceContext.getParentDeviceContext() != null) {
                this.f72275k = this.f72275k.getParentDeviceContext();
            }
        }
    }

    private String i() {
        StringBuilder sb2 = new StringBuilder();
        if (!TextUtils.a(this.f72264a.getVideo())) {
            sb2.append("video=");
            sb2.append(this.f72264a.getVideo());
        }
        VideoResolution resolution = this.f72264a.getResolution();
        if (resolution != null) {
            if (sb2.length() > 0) {
                sb2.append("&");
            }
            sb2.append("resolution=");
            sb2.append(resolution.getValue());
        }
        if (!TextUtils.a(this.f72264a.getAudio())) {
            if (sb2.length() > 0) {
                sb2.append("&");
            }
            sb2.append("audio=");
            sb2.append(this.f72264a.getAudio());
        }
        DeviceContext deviceContext = this.f72276l;
        if (deviceContext != null && DeviceFactory.isClassBChildDevice(deviceContext)) {
            if (sb2.length() > 0) {
                sb2.append("&");
            }
            sb2.append("deviceId=");
            sb2.append(this.f72276l.getDeviceId());
        }
        if (StreamType.VIDEO_ON_DEMAND == this.f72264a.getStreamType()) {
            if (sb2.length() > 0) {
                sb2.append("&");
            }
            sb2.append("start_time=");
            sb2.append(this.f72264a.getCvrStartTime() / 1000);
        }
        return sb2.toString();
    }

    @Override // com.tplinkra.camera.network.TPHttpStreamingClient
    protected StreamNetworkType f() {
        return StreamNetworkType.LOCAL;
    }

    @Override // com.tplinkra.camera.network.TPHttpStreamingClient
    public Map<String, String> getHeaders() {
        HashMap map = new HashMap();
        d(map, this.f72275k);
        if (this.f72264a.getFrameType() == FrameType.IFRAME) {
            map.put("streamType", "I-Frame");
        }
        if (StreamType.VIDEO_ON_DEMAND == this.f72264a.getStreamType()) {
            map.put("X-PLAYER-ID", this.f72264a.getPlayerId());
        }
        return map;
    }

    @Override // com.tplinkra.camera.network.TPHttpStreamingClient
    public String getUrl() {
        int i11;
        String str;
        String iPAddress = this.f72275k.getIPAddress();
        TPStreamingContext tPStreamingContext = this.f72264a;
        String str2 = SSLClient.HTTPS_PREFIX;
        if (tPStreamingContext != null && tPStreamingContext.d() && StreamType.VIDEO_ON_DEMAND != this.f72264a.getStreamType()) {
            i11 = 19443;
            str = "/https/stream/mixed";
        } else if (StreamType.VIDEO_ON_DEMAND == this.f72264a.getStreamType()) {
            i11 = 17443;
            str = "/vod/data/mixstream";
        } else {
            str2 = SSLClient.HTTP_PREFIX;
            i11 = 8080;
            str = "/stream/mixed";
        }
        return str2 + iPAddress + SSLClient.COLON + i11 + str + "?" + i();
    }
}
