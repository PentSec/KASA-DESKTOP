package hb;

import android.text.TextUtils;
import com.tplink.hellotp.features.device.camera.network.upnp.provider.UpnpURLConnectionProvider;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.camera.network.TPHttpStreamingClient;
import com.tplinkra.camera.network.TPStreamingContext;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.FrameType;
import com.tplinkra.iot.devices.camera.impl.StreamNetworkType;
import com.tplinkra.iot.devices.camera.impl.StreamType;
import com.tplinkra.iot.devices.camera.impl.VideoResolution;
import com.tplinkra.network.transport.URLConnectionProvider;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: TPUpnpStreamClient.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends TPHttpStreamingClient {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f77128k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private DeviceContext f77129l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private DeviceContext f77130m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f77131n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f77132o;

    public a(TPStreamingContext tPStreamingContext, IOTContext iOTContext) {
        super(tPStreamingContext, iOTContext);
        this.f77128k = a.class.getSimpleName();
        this.f77129l = iOTContext.getDeviceContext();
        if (DeviceFactory.isClassBChildDevice(this.f72265b.getDeviceContext())) {
            DeviceContext deviceContext = this.f77129l;
            this.f77130m = deviceContext;
            if (deviceContext.getParentDeviceContext() != null) {
                this.f77129l = this.f77129l.getParentDeviceContext();
            }
        }
        k();
    }

    private int i() {
        if (StreamType.SPEAKER == this.f72264a.getStreamType()) {
            return 18443;
        }
        return StreamType.VIDEO_ON_DEMAND == this.f72264a.getStreamType() ? 17443 : 19443;
    }

    private String j() {
        StringBuilder sb2 = new StringBuilder();
        DeviceContext deviceContext = this.f77130m;
        if (deviceContext != null && DeviceFactory.isClassBChildDevice(deviceContext)) {
            if (sb2.length() > 0) {
                sb2.append("&");
            }
            sb2.append("deviceId=");
            sb2.append(this.f77130m.getDeviceId());
        }
        if (StreamType.SPEAKER == this.f72264a.getStreamType()) {
            String playerId = getStreamingContext().getPlayerId();
            if (!TextUtils.isEmpty(playerId)) {
                sb2.append("&playerId=");
                sb2.append(playerId);
            }
        } else {
            if (!TextUtils.isEmpty(this.f72264a.getVideo())) {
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
            if (!TextUtils.isEmpty(this.f72264a.getAudio())) {
                if (sb2.length() > 0) {
                    sb2.append("&");
                }
                sb2.append("audio=");
                sb2.append(this.f72264a.getAudio());
            }
            if (StreamType.VIDEO_ON_DEMAND == this.f72264a.getStreamType()) {
                if (sb2.length() > 0) {
                    sb2.append("&");
                }
                sb2.append("start_time=");
                sb2.append(this.f72264a.getCvrStartTime() / 1000);
            }
        }
        return sb2.toString();
    }

    private void k() {
        this.f77131n = o.r().y(this.f77129l);
        this.f77132o = o.r().A(this.f77129l, i());
    }

    @Override // com.tplinkra.camera.network.TPHttpStreamingClient
    protected StreamNetworkType f() {
        return StreamNetworkType.UPNP;
    }

    @Override // com.tplinkra.camera.network.TPHttpStreamingClient
    protected URLConnectionProvider g() throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        return new UpnpURLConnectionProvider();
    }

    @Override // com.tplinkra.camera.network.TPHttpStreamingClient
    protected Map<String, String> getHeaders() {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(this.f77131n) && this.f77132o > 0) {
            d(map, this.f77129l);
            if (StreamType.SPEAKER == this.f72264a.getStreamType()) {
                map.put("Host", this.f77131n + SSLClient.COLON + this.f77132o);
                map.put("X-APP-ID", "SASDFJKLWEIO12378945");
                map.put("Content-Type", "multipart/x-mixed-replace;boundary=audio-boundary--");
            } else {
                if (FrameType.IFRAME == this.f72264a.getFrameType()) {
                    map.put("streamType", "I-Frame");
                }
                if (StreamType.VIDEO_ON_DEMAND == this.f72264a.getStreamType()) {
                    map.put("X-PLAYER-ID", this.f72264a.getPlayerId());
                }
            }
        }
        return map;
    }

    @Override // com.tplinkra.camera.network.TPHttpStreamingClient
    protected String getUrl() {
        String str;
        if (TextUtils.isEmpty(this.f77131n) || this.f77132o <= 0) {
            return "";
        }
        StreamType streamType = StreamType.SPEAKER;
        StreamType streamType2 = this.f72264a.getStreamType();
        String str2 = SSLClient.HTTP_PREFIX;
        if (streamType == streamType2) {
            TPStreamingContext tPStreamingContext = this.f72264a;
            if (tPStreamingContext == null || !tPStreamingContext.d()) {
                str = String.format(Locale.US, "/speaker/audio/%sblock", this.f72264a.getAudio().toLowerCase());
            } else {
                str = String.format(Locale.US, "/https/speaker/audio/%sblock", this.f72264a.getAudio().toLowerCase());
                str2 = SSLClient.HTTPS_PREFIX;
            }
        } else {
            TPStreamingContext tPStreamingContext2 = this.f72264a;
            if (tPStreamingContext2 == null || StreamType.VIDEO_ON_DEMAND != tPStreamingContext2.getStreamType()) {
                TPStreamingContext tPStreamingContext3 = this.f72264a;
                if (tPStreamingContext3 == null || !tPStreamingContext3.d()) {
                    str = "/stream/mixed";
                } else {
                    str = "/https/stream/mixed";
                }
            } else {
                str = "/vod/data/mixstream";
            }
            str2 = SSLClient.HTTPS_PREFIX;
        }
        String strJ = j();
        if (strJ.isEmpty()) {
            return str2 + this.f77131n + SSLClient.COLON + this.f77132o + str;
        }
        return str2 + this.f77131n + SSLClient.COLON + this.f77132o + str + "?" + strJ;
    }
}
