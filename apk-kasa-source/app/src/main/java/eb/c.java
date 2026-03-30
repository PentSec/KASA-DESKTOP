package eb;

import com.tplink.common.j;
import com.tplinkra.camera.network.MediaStreamResponse;
import com.tplinkra.camera.network.TPCloudStreamingClient;
import com.tplinkra.camera.network.TPStreamingClient;
import com.tplinkra.camera.network.TPStreamingContext;
import com.tplinkra.common.threadpools.ExecutorFactory;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.devices.camera.impl.StreamNetworkType;
import com.tplinkra.iot.devices.common.UpnpDesc;
import hb.o;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: RemoteSpeaker.java */
/* JADX INFO: loaded from: classes3.dex */
public class c implements d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TPStreamingContext f75066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private IOTContext f75067c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private MediaStreamResponse f75070f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AtomicInteger f75072h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Executor f75073i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private gb.b f75074j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f75065a = c.class.getSimpleName();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicReference<TPStreamingClient> f75068d = new AtomicReference<>(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private StreamNetworkType f75069e = StreamNetworkType.INVALID;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Object f75071g = new Object();

    /* JADX INFO: compiled from: RemoteSpeaker.java */
    private class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        TPStreamingClient f75075a;

        public a(TPStreamingClient tPStreamingClient) {
            this.f75075a = tPStreamingClient;
        }

        @Override // java.lang.Runnable
        public void run() {
            MediaStreamResponse mediaStreamResponseConnect = this.f75075a.connect();
            if (mediaStreamResponseConnect != null) {
                j.b(c.this.f75065a, "client connect result " + mediaStreamResponseConnect.getResponseStatus() + " errorCode " + mediaStreamResponseConnect.getResponseCode() + " exception " + mediaStreamResponseConnect.getException() + " type " + mediaStreamResponseConnect.getStreamNatType());
            }
            if (mediaStreamResponseConnect == null || mediaStreamResponseConnect.getResponseStatus() != IOTResponseStatus.SUCCESS) {
                c.this.f75070f = mediaStreamResponseConnect;
                c.this.f75069e = mediaStreamResponseConnect.getStreamNatType();
                this.f75075a.close();
                if (c.this.f75072h.get() == 2) {
                    synchronized (c.this.f75071g) {
                        c.this.f75071g.notifyAll();
                    }
                    return;
                } else {
                    if (c.this.f75072h.get() == 0) {
                        c.this.f75072h.set(2);
                        return;
                    }
                    return;
                }
            }
            if (c.this.f75072h.get() == 1) {
                this.f75075a.close();
                return;
            }
            c.this.f75072h.set(1);
            TPStreamingClient tPStreamingClient = (TPStreamingClient) c.this.f75068d.getAndSet(this.f75075a);
            if (tPStreamingClient != null) {
                tPStreamingClient.close();
            }
            c.this.f75069e = mediaStreamResponseConnect.getStreamNatType();
            synchronized (c.this.f75071g) {
                c.this.f75071g.notifyAll();
            }
        }
    }

    public c(TPStreamingContext tPStreamingContext, IOTContext iOTContext, boolean z11) {
        AtomicInteger atomicInteger = new AtomicInteger(0);
        this.f75072h = atomicInteger;
        this.f75073i = ExecutorFactory.c("remote.speaker");
        this.f75074j = new gb.b() { // from class: eb.b
            @Override // gb.b
            public final void a(TPStreamingContext tPStreamingContext2, IOTContext iOTContext2) {
                this.f75064a.k(tPStreamingContext2, iOTContext2);
            }
        };
        this.f75066b = tPStreamingContext;
        this.f75067c = iOTContext;
        atomicInteger.set(2);
        if (z11) {
            o.r().p(iOTContext.getDeviceContext(), UpnpDesc.SPEAKER, null);
        }
        if (l()) {
            atomicInteger.set(0);
            this.f75073i.execute(new a(new gb.c(tPStreamingContext, iOTContext, this.f75074j)));
        }
        this.f75073i.execute(new a(new TPCloudStreamingClient(tPStreamingContext, iOTContext)));
    }

    private String j(TPStreamingContext tPStreamingContext, IOTContext iOTContext) {
        return iOTContext.getDeviceContext().getDeviceId() + "." + tPStreamingContext.getStreamType().getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(TPStreamingContext tPStreamingContext, IOTContext iOTContext) {
        gb.a.b().d(j(tPStreamingContext, iOTContext), false);
    }

    private boolean l() {
        if (!gb.a.b().c(j(this.f75066b, this.f75067c)) || this.f75067c.getDeviceContext() == null || this.f75067c.getDeviceContext().getDeviceNewFeature() == null) {
            return false;
        }
        return org.apache.commons.lang.b.d(this.f75067c.getDeviceContext().getDeviceNewFeature().getSupportP2p());
    }

    @Override // eb.d
    public MediaStreamResponse a(byte[] bArr) {
        TPStreamingClient tPStreamingClient = this.f75068d.get();
        return tPStreamingClient != null ? tPStreamingClient.a(bArr) : new MediaStreamResponse(IOTResponseStatus.ERROR, new Exception("streamingClient is nil"), this.f75069e);
    }

    @Override // eb.d
    public MediaStreamResponse b() {
        TPStreamingClient tPStreamingClient = this.f75068d.get();
        return tPStreamingClient != null ? tPStreamingClient.b() : new MediaStreamResponse(IOTResponseStatus.ERROR, new Exception("streamingClient is nil"), this.f75069e);
    }

    @Override // eb.d
    public void close() {
        TPStreamingClient tPStreamingClient = this.f75068d.get();
        if (tPStreamingClient != null) {
            tPStreamingClient.close();
        }
    }

    @Override // eb.d
    public MediaStreamResponse connect() {
        if (this.f75072h.get() != 1) {
            try {
                synchronized (this.f75071g) {
                    this.f75071g.wait();
                }
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
        }
        if (this.f75072h.get() == 1) {
            j.b(this.f75065a, "open remote speaker success " + this.f75069e);
            return new MediaStreamResponse(IOTResponseStatus.SUCCESS, null, this.f75069e);
        }
        MediaStreamResponse mediaStreamResponse = this.f75070f;
        if (mediaStreamResponse != null) {
            return mediaStreamResponse;
        }
        MediaStreamResponse mediaStreamResponse2 = new MediaStreamResponse(IOTResponseStatus.ERROR, null, this.f75069e);
        mediaStreamResponse2.setResponseCode(-1);
        return mediaStreamResponse2;
    }
}
