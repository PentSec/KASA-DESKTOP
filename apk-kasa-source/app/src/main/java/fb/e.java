package fb;

import com.google.android.exoplayer2.util.s;
import com.tplink.common.j;
import com.tplinkra.camera.network.MediaCollector;
import com.tplinkra.camera.network.MediaStream;
import com.tplinkra.camera.network.MediaStreamResponse;
import com.tplinkra.camera.network.TPCloudStreamingClient;
import com.tplinkra.camera.network.TPStreamingClient;
import com.tplinkra.camera.network.TPStreamingContext;
import com.tplinkra.common.threadpools.ExecutorFactory;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.devices.camera.impl.MediaData;
import com.tplinkra.iot.devices.camera.impl.StreamNetworkType;
import com.tplinkra.iot.devices.camera.impl.StreamType;
import com.tplinkra.iot.devices.common.UpnpDesc;
import com.tplinkra.iot.devices.common.UpnpStatus;
import com.tplinkra.iot.exceptions.InvalidRequestException;
import hb.o;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: RemoteStream.java */
/* JADX INFO: loaded from: classes3.dex */
public class e implements f, MediaCollector, MediaStream.OnStreamDataCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f75952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<StreamNetworkType, MediaStream> f75953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TPStreamingContext f75954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private IOTContext f75955d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f75956e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Executor f75957f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private gb.b f75958g;

    public e(TPStreamingContext tPStreamingContext, IOTContext iOTContext, boolean z11) {
        this.f75952a = e.class.getSimpleName();
        this.f75953b = new ConcurrentHashMap();
        this.f75957f = ExecutorFactory.c("remote.stream");
        this.f75958g = new gb.b() { // from class: fb.c
            @Override // gb.b
            public final void a(TPStreamingContext tPStreamingContext2, IOTContext iOTContext2) {
                this.f75950a.n(tPStreamingContext2, iOTContext2);
            }
        };
        this.f75954c = tPStreamingContext;
        this.f75955d = iOTContext;
        this.f75956e = z11;
    }

    private String g(TPStreamingContext tPStreamingContext, IOTContext iOTContext) {
        return iOTContext.getDeviceContext().getDeviceId() + "." + tPStreamingContext.getStreamType().getValue();
    }

    private MediaStream h() {
        j.b(this.f75952a, "renewRelayStream");
        TPStreamingContext tPStreamingContextA = this.f75954c.a();
        tPStreamingContextA.setMediaCollector(this);
        return new MediaStream(i(tPStreamingContextA, this.f75955d, StreamNetworkType.RELAY), this);
    }

    private TPStreamingClient i(TPStreamingContext tPStreamingContext, IOTContext iOTContext, StreamNetworkType streamNetworkType) {
        if (iOTContext.getUserContext() == null) {
            throw new InvalidRequestException("UserContext is required for relay streaming.");
        }
        if (TextUtils.a(iOTContext.getUserContext().getAccountToken())) {
            throw new InvalidRequestException("UserContext account token is required for relay streaming.");
        }
        j.b(this.f75952a, "remoteClient: " + streamNetworkType);
        return StreamNetworkType.UPNP == streamNetworkType ? new hb.a(tPStreamingContext, iOTContext) : StreamNetworkType.P2P == streamNetworkType ? new gb.c(tPStreamingContext, iOTContext, this.f75958g) : new TPCloudStreamingClient(tPStreamingContext, iOTContext);
    }

    private MediaStream j() {
        j.b(this.f75952a, "renewStunStream");
        TPStreamingContext tPStreamingContextA = this.f75954c.a();
        tPStreamingContextA.setMediaCollector(this);
        return new MediaStream(i(tPStreamingContextA, this.f75955d, StreamNetworkType.P2P), this);
    }

    private MediaStream k(TPStreamingClient tPStreamingClient) {
        TPStreamingContext tPStreamingContextA = this.f75954c.a();
        tPStreamingContextA.setMediaCollector(this);
        if (tPStreamingClient instanceof gb.c) {
            ((gb.c) tPStreamingClient).setTpStreamingContext(tPStreamingContextA);
        }
        return new MediaStream(tPStreamingClient, this);
    }

    private UpnpDesc l(TPStreamingContext tPStreamingContext) {
        return StreamType.VIDEO_ON_DEMAND == tPStreamingContext.getStreamType() ? UpnpDesc.VOD : UpnpDesc.LIVE;
    }

    private MediaStream m() {
        j.b(this.f75952a, "renewUpnpStream");
        TPStreamingContext tPStreamingContextA = this.f75954c.a();
        tPStreamingContextA.setMediaCollector(this);
        return new MediaStream(i(tPStreamingContextA, this.f75955d, StreamNetworkType.UPNP), this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n(TPStreamingContext tPStreamingContext, IOTContext iOTContext) {
        j.b(this.f75952a, "nat transport failed");
        gb.a.b().d(g(tPStreamingContext, iOTContext), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o() {
        MediaStream mediaStreamM = m();
        this.f75957f.execute(mediaStreamM);
        Map<StreamNetworkType, MediaStream> map = this.f75953b;
        StreamNetworkType streamNetworkType = StreamNetworkType.UPNP;
        MediaStream mediaStreamRemove = map.remove(streamNetworkType);
        if (mediaStreamRemove != null) {
            mediaStreamRemove.f();
        }
        this.f75953b.put(streamNetworkType, mediaStreamM);
    }

    private boolean p() {
        if (!gb.a.b().c(g(this.f75954c, this.f75955d)) || this.f75955d.getDeviceContext() == null || this.f75955d.getDeviceContext().getDeviceNewFeature() == null) {
            return false;
        }
        return org.apache.commons.lang.b.d(this.f75955d.getDeviceContext().getDeviceNewFeature().getSupportP2p());
    }

    @Override // com.tplinkra.camera.network.MediaStream.OnStreamDataCallback
    public void a(MediaStreamResponse mediaStreamResponse) {
        MediaStream mediaStreamRemove;
        j.b(this.f75952a, "nat " + mediaStreamResponse.getStreamNatType() + " onDataAvailable");
        if (mediaStreamResponse.getStreamNatType() == StreamNetworkType.P2P) {
            gb.a.b().d(g(this.f75954c, this.f75955d), true);
        }
        synchronized (this.f75953b) {
            int value = mediaStreamResponse.getStreamNatType().getValue();
            Iterator<Map.Entry<StreamNetworkType, MediaStream>> it = this.f75953b.entrySet().iterator();
            boolean z11 = false;
            while (it.hasNext()) {
                MediaStream value2 = it.next().getValue();
                if (value2.getNatType().getValue() < value) {
                    value2.f();
                    it.remove();
                    j.b(this.f75952a, "close lower level " + value2.getNatType());
                } else if (value2.getNatType().getValue() > value && value2.d()) {
                    z11 = true;
                }
            }
            if (z11 && (mediaStreamRemove = this.f75953b.remove(mediaStreamResponse.getStreamNatType())) != null) {
                mediaStreamRemove.f();
                j.b(this.f75952a, "exist high level close current " + mediaStreamRemove.getNatType());
            }
        }
    }

    @Override // com.tplinkra.camera.network.MediaCollector
    public void b(MediaStreamResponse mediaStreamResponse) {
        j.b(this.f75952a, "nat " + mediaStreamResponse.getStreamNatType() + " onStreamConnected");
        if (this.f75954c.getMediaCollector() != null) {
            this.f75954c.getMediaCollector().b(mediaStreamResponse);
        }
    }

    @Override // com.tplinkra.camera.network.MediaCollector
    public void d(MediaData mediaData) {
        if (this.f75954c.getMediaCollector() != null) {
            this.f75954c.getMediaCollector().d(mediaData);
        }
    }

    @Override // com.tplinkra.camera.network.MediaCollector
    public void f(MediaStreamResponse mediaStreamResponse) {
        j.b(this.f75952a, "nat " + mediaStreamResponse.getStreamNatType() + " onStreamFailed " + mediaStreamResponse.getResponseCode());
        if (mediaStreamResponse.getException() != null) {
            j.b(this.f75952a, "nat " + mediaStreamResponse.getStreamNatType() + " error " + mediaStreamResponse.getException().toString());
        }
        synchronized (this.f75953b) {
            if (mediaStreamResponse.getResponseCode() == null || 503 != mediaStreamResponse.getResponseCode().intValue()) {
                if (mediaStreamResponse.getStreamNatType() == StreamNetworkType.P2P) {
                    MediaStream mediaStream = this.f75953b.get(mediaStreamResponse.getStreamNatType());
                    if (mediaStream != null && (mediaStream.getStreamingClient() instanceof gb.c)) {
                        ((gb.c) mediaStream.getStreamingClient()).z();
                    }
                    gb.a.b().d(g(this.f75954c, this.f75955d), false);
                } else if (mediaStreamResponse.getStreamNatType() == StreamNetworkType.UPNP) {
                    o.r().m0(this.f75955d.getDeviceContext(), l(this.f75954c), UpnpStatus.FAILED);
                }
            }
            j.b(this.f75952a, "streams " + this.f75953b.size());
            if (((this.f75953b.size() == 1 && this.f75953b.containsKey(mediaStreamResponse.getStreamNatType())) || this.f75953b.isEmpty()) && this.f75954c.getMediaCollector() != null) {
                this.f75954c.getMediaCollector().f(mediaStreamResponse);
            }
            MediaStream mediaStreamRemove = this.f75953b.remove(mediaStreamResponse.getStreamNatType());
            if (mediaStreamRemove != null) {
                mediaStreamRemove.f();
            }
        }
    }

    public void q() {
        if (p()) {
            Map<StreamNetworkType, MediaStream> map = this.f75953b;
            StreamNetworkType streamNetworkType = StreamNetworkType.P2P;
            if (!map.containsKey(streamNetworkType)) {
                MediaStream mediaStreamJ = j();
                this.f75957f.execute(mediaStreamJ);
                MediaStream mediaStreamRemove = this.f75953b.remove(streamNetworkType);
                if (mediaStreamRemove != null) {
                    j.b(this.f75952a, "remove deprecatedStun");
                    mediaStreamRemove.f();
                }
                this.f75953b.put(streamNetworkType, mediaStreamJ);
            }
        }
        MediaStream mediaStreamH = h();
        this.f75957f.execute(mediaStreamH);
        Map<StreamNetworkType, MediaStream> map2 = this.f75953b;
        StreamNetworkType streamNetworkType2 = StreamNetworkType.RELAY;
        MediaStream mediaStreamRemove2 = map2.remove(streamNetworkType2);
        if (mediaStreamRemove2 != null) {
            j.b(this.f75952a, "remove deprecatedRelay");
            mediaStreamRemove2.f();
        }
        this.f75953b.put(streamNetworkType2, mediaStreamH);
        if (this.f75956e) {
            o.r().p(this.f75955d.getDeviceContext(), l(this.f75954c), new Runnable() { // from class: fb.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f75951a.o();
                }
            });
        }
    }

    @Override // fb.f
    public void stop() {
        Iterator<Map.Entry<StreamNetworkType, MediaStream>> it = this.f75953b.entrySet().iterator();
        while (it.hasNext()) {
            MediaStream value = it.next().getValue();
            value.f();
            it.remove();
            j.b(this.f75952a, "stop remove:" + value.getNatType() + ",track:" + s.e(new Throwable()));
        }
    }

    public e(TPStreamingContext tPStreamingContext, IOTContext iOTContext, TPStreamingClient tPStreamingClient, boolean z11) {
        String simpleName = e.class.getSimpleName();
        this.f75952a = simpleName;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.f75953b = concurrentHashMap;
        this.f75957f = ExecutorFactory.c("remote.stream");
        this.f75958g = new gb.b() { // from class: fb.c
            @Override // gb.b
            public final void a(TPStreamingContext tPStreamingContext2, IOTContext iOTContext2) {
                this.f75950a.n(tPStreamingContext2, iOTContext2);
            }
        };
        this.f75954c = tPStreamingContext;
        this.f75955d = iOTContext;
        this.f75956e = z11;
        if (p()) {
            MediaStream mediaStreamK = k(tPStreamingClient);
            this.f75957f.execute(mediaStreamK);
            StreamNetworkType streamNetworkType = StreamNetworkType.P2P;
            MediaStream mediaStream = (MediaStream) concurrentHashMap.remove(streamNetworkType);
            j.b(simpleName, "remove p2p stream on const");
            if (mediaStream != null) {
                mediaStream.f();
            }
            concurrentHashMap.put(streamNetworkType, mediaStreamK);
        }
    }
}
