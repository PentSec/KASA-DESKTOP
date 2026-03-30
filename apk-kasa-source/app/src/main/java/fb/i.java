package fb;

import bb.r;
import com.tplink.common.j;
import com.tplinkra.camera.network.MediaCollector;
import com.tplinkra.camera.network.MediaStream;
import com.tplinkra.camera.network.MediaStreamResponse;
import com.tplinkra.camera.network.TPStreamingClient;
import com.tplinkra.camera.network.TPStreamingContext;
import com.tplinkra.common.threadpools.ExecutorFactory;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.devices.camera.impl.MediaData;
import com.tplinkra.iot.devices.camera.impl.StreamType;
import com.tplinkra.iot.devices.common.UpnpDesc;
import com.tplinkra.iot.devices.common.UpnpStatus;
import hb.o;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: UpnpStream.java */
/* JADX INFO: loaded from: classes3.dex */
public class i implements f, MediaCollector {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TPStreamingContext f75973c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private IOTContext f75974d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private r f75975e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f75971a = i.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AtomicReference<MediaStream> f75972b = new AtomicReference<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Executor f75976f = ExecutorFactory.c("upnp.stream");

    public i(TPStreamingContext tPStreamingContext, IOTContext iOTContext) {
        this.f75973c = tPStreamingContext;
        this.f75974d = iOTContext;
    }

    private TPStreamingClient a(TPStreamingContext tPStreamingContext, IOTContext iOTContext) {
        return new hb.a(tPStreamingContext, iOTContext);
    }

    @Override // com.tplinkra.camera.network.MediaCollector
    public void b(MediaStreamResponse mediaStreamResponse) {
        j.b(this.f75971a, "nat " + mediaStreamResponse.getStreamNatType() + " onStreamConnected");
        r rVar = this.f75975e;
        if (rVar != null) {
            rVar.b(this.f75973c, this.f75974d);
        }
        if (this.f75973c.getMediaCollector() != null) {
            this.f75973c.getMediaCollector().b(mediaStreamResponse);
        }
    }

    public void c(r rVar) {
        this.f75975e = rVar;
    }

    @Override // com.tplinkra.camera.network.MediaCollector
    public void d(MediaData mediaData) {
        if (this.f75973c.getMediaCollector() != null) {
            this.f75973c.getMediaCollector().d(mediaData);
        }
    }

    public void e() {
        TPStreamingContext tPStreamingContextA = this.f75973c.a();
        tPStreamingContextA.setMediaCollector(this);
        MediaStream mediaStream = new MediaStream(a(tPStreamingContextA, this.f75974d));
        this.f75976f.execute(mediaStream);
        MediaStream andSet = this.f75972b.getAndSet(mediaStream);
        if (andSet != null) {
            andSet.f();
        }
    }

    @Override // com.tplinkra.camera.network.MediaCollector
    public void f(MediaStreamResponse mediaStreamResponse) {
        j.b(this.f75971a, "nat " + mediaStreamResponse.getStreamNatType() + " response code " + mediaStreamResponse.getResponseCode() + " exception " + mediaStreamResponse.getException());
        if (mediaStreamResponse.getResponseCode() == null || 503 != mediaStreamResponse.getResponseCode().intValue()) {
            o.r().m0(this.f75974d.getDeviceContext(), StreamType.VIDEO_ON_DEMAND == this.f75973c.getStreamType() ? UpnpDesc.VOD : UpnpDesc.LIVE, UpnpStatus.FAILED);
        } else {
            r rVar = this.f75975e;
            if (rVar != null) {
                rVar.a(this.f75973c, this.f75974d);
            }
        }
        if (this.f75973c.getMediaCollector() != null) {
            this.f75973c.getMediaCollector().f(mediaStreamResponse);
        }
    }

    @Override // fb.f
    public void stop() {
        MediaStream andSet = this.f75972b.getAndSet(null);
        if (andSet != null) {
            andSet.f();
        }
    }
}
