package com.tplinkra.camera.network;

import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.StreamNetworkType;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class TPLocalSpeakerClient extends TPHttpStreamingClient {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static SDKLogger f72271m = SDKLogger.v(TPLocalSpeakerClient.class);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private DeviceContext f72272k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private DeviceContext f72273l;

    public TPLocalSpeakerClient(TPStreamingContext tPStreamingContext, IOTContext iOTContext) {
        super(tPStreamingContext, iOTContext);
        this.f72272k = iOTContext.getDeviceContext();
        if (DeviceFactory.isClassBChildDevice(this.f72265b.getDeviceContext())) {
            DeviceContext deviceContext = this.f72272k;
            this.f72273l = deviceContext;
            if (deviceContext.getParentDeviceContext() != null) {
                this.f72272k = this.f72272k.getParentDeviceContext();
            }
        }
    }

    private String i() {
        StringBuilder sb2 = new StringBuilder();
        DeviceContext deviceContext = this.f72273l;
        if (deviceContext != null && DeviceFactory.isClassBChildDevice(deviceContext)) {
            if (sb2.length() > 0) {
                sb2.append("&");
            }
            sb2.append("deviceId=");
            sb2.append(this.f72273l.getDeviceId());
        }
        String playerId = getStreamingContext().getPlayerId();
        if (!TextUtils.a(playerId)) {
            sb2.append("&playerId=");
            sb2.append(playerId);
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
        TPStreamingContext tPStreamingContext = this.f72264a;
        int i11 = (tPStreamingContext == null || !tPStreamingContext.d()) ? 8081 : 18443;
        d(map, this.f72272k);
        map.put("Host", this.f72265b.getDeviceContext().getIPAddress() + SSLClient.COLON + i11);
        map.put("X-APP-ID", "SASDFJKLWEIO12378945");
        map.put("Content-Type", "multipart/x-mixed-replace;boundary=audio-boundary--");
        return map;
    }

    @Override // com.tplinkra.camera.network.TPHttpStreamingClient
    public String getUrl() {
        String str;
        int i11;
        Locale locale = Locale.US;
        String str2 = String.format(locale, "/speaker/audio/%sblock", this.f72264a.getAudio().toLowerCase());
        String iPAddress = this.f72272k.getIPAddress();
        TPStreamingContext tPStreamingContext = this.f72264a;
        if (tPStreamingContext == null || !tPStreamingContext.d()) {
            str = SSLClient.HTTP_PREFIX;
            i11 = 8081;
        } else {
            str2 = String.format(locale, "/https/speaker/audio/%sblock", this.f72264a.getAudio().toLowerCase());
            str = SSLClient.HTTPS_PREFIX;
            i11 = 18443;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str + iPAddress + SSLClient.COLON + i11 + str2);
        String strI = i();
        if (!TextUtils.a(strI)) {
            sb2.append("?" + strI);
        }
        return sb2.toString();
    }
}
