package fb;

import com.tplinkra.camera.network.MediaCollector;
import com.tplinkra.camera.network.MediaStream;
import com.tplinkra.camera.network.MediaStreamResponse;
import com.tplinkra.camera.network.TPLocalStreamingClient;
import com.tplinkra.camera.network.TPStreamingClient;
import com.tplinkra.camera.network.TPStreamingContext;
import com.tplinkra.common.threadpools.ExecutorFactory;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.devices.camera.impl.MediaData;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: LocalStream.java */
/* JADX INFO: loaded from: classes3.dex */
public class b implements f, MediaCollector {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TPStreamingContext f75946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private IOTContext f75947c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AtomicReference<MediaStream> f75945a = new AtomicReference<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Executor f75949e = ExecutorFactory.c("local.stream");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f75948d = false;

    public b(TPStreamingContext tPStreamingContext, IOTContext iOTContext) {
        this.f75946b = tPStreamingContext;
        this.f75947c = iOTContext;
    }

    private TPStreamingClient a(TPStreamingContext tPStreamingContext, IOTContext iOTContext) {
        return new TPLocalStreamingClient(tPStreamingContext, iOTContext);
    }

    private MediaStream c(TPStreamingClient tPStreamingClient) {
        TPStreamingContext tPStreamingContextA = this.f75946b.a();
        tPStreamingContextA.setMediaCollector(this);
        if (tPStreamingClient instanceof db.c) {
            ((db.c) tPStreamingClient).setTpStreamingContext(tPStreamingContextA);
        }
        return new MediaStream(tPStreamingClient);
    }

    @Override // com.tplinkra.camera.network.MediaCollector
    public void b(MediaStreamResponse mediaStreamResponse) {
        if (this.f75946b.getMediaCollector() != null) {
            this.f75946b.getMediaCollector().b(mediaStreamResponse);
        }
    }

    @Override // com.tplinkra.camera.network.MediaCollector
    public void d(MediaData mediaData) {
        if (this.f75946b.getMediaCollector() != null) {
            this.f75946b.getMediaCollector().d(mediaData);
        }
    }

    public void e() {
        if (this.f75948d) {
            return;
        }
        MediaStream mediaStream = new MediaStream(a(this.f75946b, this.f75947c));
        this.f75949e.execute(mediaStream);
        MediaStream andSet = this.f75945a.getAndSet(mediaStream);
        if (andSet != null) {
            andSet.f();
        }
    }

    @Override // com.tplinkra.camera.network.MediaCollector
    public void f(MediaStreamResponse mediaStreamResponse) {
        if (this.f75946b.getMediaCollector() != null) {
            this.f75946b.getMediaCollector().f(mediaStreamResponse);
        }
        MediaStream mediaStream = this.f75945a.get();
        if (mediaStream == null || !(mediaStream.getStreamingClient() instanceof db.c)) {
            return;
        }
        ((db.c) mediaStream.getStreamingClient()).v();
    }

    @Override // fb.f
    public void stop() {
        this.f75948d = false;
        MediaStream andSet = this.f75945a.getAndSet(null);
        if (andSet != null && (andSet.getStreamingClient() instanceof db.c)) {
            ((db.c) andSet.getStreamingClient()).r();
        }
        if (andSet != null) {
            andSet.f();
        }
    }

    public b(TPStreamingContext tPStreamingContext, IOTContext iOTContext, TPStreamingClient tPStreamingClient) {
        this.f75946b = tPStreamingContext;
        this.f75947c = iOTContext;
        MediaStream mediaStreamC = c(tPStreamingClient);
        this.f75949e.execute(mediaStreamC);
        MediaStream andSet = this.f75945a.getAndSet(mediaStreamC);
        if (andSet != null) {
            andSet.f();
        }
    }
}
