package cb;

import android.text.TextUtils;
import com.tplink.hellotp.features.device.camera.network.upnp.provider.UpnpURLConnectionProvider;
import com.tplink.hellotp.util.r;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.camera.network.MediaStreamResponse;
import com.tplinkra.camera.network.TPStreamingContext;
import com.tplinkra.camera.network.downloadimage.AbstractImageStreamClient;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.StreamNetworkType;
import com.tplinkra.network.transport.URLConnectionProvider;
import hb.o;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: TPUpnpImageStreamClient.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends AbstractImageStreamClient {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private DeviceContext f1869n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private DeviceContext f1870o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f1871p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f1872q;

    public a(TPStreamingContext tPStreamingContext, IOTContext iOTContext) {
        super(tPStreamingContext, iOTContext);
        this.f1869n = iOTContext.getDeviceContext();
        if (DeviceFactory.isClassBChildDevice(this.f72265b.getDeviceContext())) {
            DeviceContext deviceContext = this.f1869n;
            this.f1870o = deviceContext;
            if (deviceContext.getParentDeviceContext() != null) {
                this.f1869n = this.f1869n.getParentDeviceContext();
            }
        }
        this.f1871p = o.r().y(this.f1869n);
        this.f1872q = o.r().A(this.f1869n, 17443);
    }

    private String i() {
        StringBuilder sb2 = new StringBuilder();
        DeviceContext deviceContext = this.f1870o;
        if (deviceContext != null && DeviceFactory.isClassBChildDevice(deviceContext)) {
            if (sb2.length() > 0) {
                sb2.append("&");
            }
            sb2.append("deviceId=");
            sb2.append(this.f1870o.getDeviceId());
        }
        return sb2.toString();
    }

    @Override // com.tplinkra.camera.network.downloadimage.AbstractImageStreamClient, com.tplinkra.camera.network.TPHttpStreamingClient, com.tplinkra.camera.network.TPStreamingClient
    public MediaStreamResponse connect() {
        MediaStreamResponse mediaStreamResponseConnect = super.connect();
        r.a("TPUpnpImageStreamClient", "code " + mediaStreamResponseConnect.getResponseCode() + " status " + mediaStreamResponseConnect.getResponseStatus() + " exception " + mediaStreamResponseConnect.getException() + " natType " + mediaStreamResponseConnect.getStreamNatType());
        return mediaStreamResponseConnect;
    }

    @Override // com.tplinkra.camera.network.TPHttpStreamingClient
    protected StreamNetworkType f() {
        return StreamNetworkType.UPNP;
    }

    @Override // com.tplinkra.camera.network.TPHttpStreamingClient
    protected URLConnectionProvider g() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        return new UpnpURLConnectionProvider();
    }

    @Override // com.tplinkra.camera.network.downloadimage.AbstractImageStreamClient, com.tplinkra.camera.network.TPHttpStreamingClient, com.tplinkra.camera.network.TPStreamingClient
    public MediaStreamResponse getData() {
        r.a("TPUpnpImageStreamClient", "getData natType" + f());
        return super.getData();
    }

    @Override // com.tplinkra.camera.network.TPHttpStreamingClient
    protected Map<String, String> getHeaders() {
        HashMap map = new HashMap();
        d(map, this.f1869n);
        map.put("X-PLAYER-ID", this.f72264a.getPlayerId());
        return map;
    }

    @Override // com.tplinkra.camera.network.TPHttpStreamingClient
    protected String getUrl() {
        if (TextUtils.isEmpty(this.f1871p) || this.f1872q <= 0) {
            return "";
        }
        String strI = i();
        if (strI.isEmpty()) {
            return SSLClient.HTTPS_PREFIX + this.f1871p + SSLClient.COLON + this.f1872q + "/vod/data/picturestream";
        }
        return SSLClient.HTTPS_PREFIX + this.f1871p + SSLClient.COLON + this.f1872q + "/vod/data/picturestream?" + strI;
    }
}
