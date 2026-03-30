package eb;

import bb.r;
import com.tplink.common.j;
import com.tplinkra.camera.network.MediaStreamResponse;
import com.tplinkra.camera.network.TPStreamingClient;
import com.tplinkra.camera.network.TPStreamingContext;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.devices.common.UpnpDesc;
import com.tplinkra.iot.devices.common.UpnpStatus;
import hb.o;

/* JADX INFO: compiled from: UpnpSpeaker.java */
/* JADX INFO: loaded from: classes3.dex */
public class f implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f75080a = f.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TPStreamingClient f75081b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TPStreamingContext f75082c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private IOTContext f75083d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private r f75084e;

    public f(TPStreamingContext tPStreamingContext, IOTContext iOTContext) {
        this.f75082c = tPStreamingContext;
        this.f75083d = iOTContext;
        this.f75081b = new hb.a(tPStreamingContext, iOTContext);
    }

    @Override // eb.d
    public MediaStreamResponse a(byte[] bArr) {
        return this.f75081b.a(bArr);
    }

    @Override // eb.d
    public MediaStreamResponse b() {
        return this.f75081b.b();
    }

    public void c(r rVar) {
        this.f75084e = rVar;
    }

    @Override // eb.d
    public void close() {
        this.f75081b.close();
    }

    @Override // eb.d
    public MediaStreamResponse connect() {
        MediaStreamResponse mediaStreamResponseConnect = this.f75081b.connect();
        if (mediaStreamResponseConnect != null) {
            j.b(this.f75080a, "client connect result " + mediaStreamResponseConnect.getResponseStatus() + " type " + mediaStreamResponseConnect.getStreamNatType());
        }
        if (mediaStreamResponseConnect != null && mediaStreamResponseConnect.getResponseStatus() == IOTResponseStatus.SUCCESS) {
            r rVar = this.f75084e;
            if (rVar != null) {
                rVar.b(this.f75082c, this.f75083d);
            }
        } else if (mediaStreamResponseConnect == null || mediaStreamResponseConnect.getResponseCode() == null || 503 != mediaStreamResponseConnect.getResponseCode().intValue()) {
            o.r().m0(this.f75083d.getDeviceContext(), UpnpDesc.SPEAKER, UpnpStatus.FAILED);
        } else {
            r rVar2 = this.f75084e;
            if (rVar2 != null) {
                rVar2.a(this.f75082c, this.f75083d);
            }
        }
        return mediaStreamResponseConnect;
    }
}
