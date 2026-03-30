package ji;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplinkra.camera.network.MediaCollector;
import com.tplinkra.camera.network.MediaStreamResponse;
import com.tplinkra.camera.network.TPStreamingContext;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.devices.camera.impl.FrameType;
import com.tplinkra.iot.devices.camera.impl.MediaData;
import com.tplinkra.iot.devices.camera.impl.StreamType;
import kotlin.Metadata;

/* JADX INFO: compiled from: AbstractMediaBlob.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u0000 Q2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001'B=\b\u0016\u0012\u0006\u0010@\u001a\u00020;\u0012\u0006\u0010E\u001a\u00020A\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010M\u001a\u0004\u0018\u00010F\u0012\u0006\u0010:\u001a\u000208\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\bm\u0010nJ\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\b\u001a\u00020\u0006J\u000e\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tJ\u0012\u0010\f\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u001c\u0010\r\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\u0010\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u0012\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016J\u001a\u0010\u0018\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0016J\u0012\u0010\u001a\u001a\u00020\u00192\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0004J\u0012\u0010\u001c\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u000eH\u0016J \u0010\"\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001fH\u0016J \u0010#\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001fH\u0016J\u0010\u0010$\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001dH\u0016J\u0010\u0010%\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001dH\u0016R$\u0010-\u001a\u0004\u0018\u00010&8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R$\u00104\u001a\u0004\u0018\u00010.8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0018\u00107\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010:\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00109R\u0017\u0010@\u001a\u00020;8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0017\u0010E\u001a\u00020A8\u0006¢\u0006\f\n\u0004\b\u001c\u0010B\u001a\u0004\bC\u0010DR$\u0010M\u001a\u0004\u0018\u00010F8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR$\u0010S\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\"\u0010_\u001a\u00020\u00198\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\bZ\u0010\\\"\u0004\b]\u0010^R$\u0010e\u001a\u0004\u0018\u00010`8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010a\u001a\u0004\bT\u0010b\"\u0004\bc\u0010dR$\u0010l\u001a\u0004\u0018\u00010f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010k¨\u0006o"}, d2 = {"Lji/a;", "Landroid/view/TextureView$SurfaceTextureListener;", "Lcom/tplinkra/camera/network/MediaCollector;", "Lji/b;", "Landroid/view/TextureView;", "textureView", "Lpf0/j;", "q", "v", "Lcom/tplinkra/iot/devices/camera/impl/StreamType;", "streamType", "w", "x", "y", "Lcom/tplinkra/camera/network/MediaStreamResponse;", "mediaStreamResponse", "b", "Lcom/tplinkra/iot/devices/camera/impl/MediaData;", "mediaData", "d", "", "raw", "", "durationMs", "m0", "", "p", StreamControlType.RESPONSE, "f", "Landroid/graphics/SurfaceTexture;", "surfaceTexture", "", "width", "height", "onSurfaceTextureAvailable", "onSurfaceTextureSizeChanged", "onSurfaceTextureDestroyed", "onSurfaceTextureUpdated", "Lji/s;", "a", "Lji/s;", "m", "()Lji/s;", "setVideoPlayer", "(Lji/s;)V", "videoPlayer", "Lji/d;", "Lji/d;", "h", "()Lji/d;", "setAudioPlayer", "(Lji/d;)V", "audioPlayer", "c", "Landroid/graphics/SurfaceTexture;", "savedSurfaceTexture", "Lzd0/a;", "Lzd0/a;", "appConfig", "Lcom/tplinkra/camera/network/TPStreamingContext;", "e", "Lcom/tplinkra/camera/network/TPStreamingContext;", "l", "()Lcom/tplinkra/camera/network/TPStreamingContext;", "tpStreamingContext", "Lcom/tplinkra/iot/IOTContext;", "Lcom/tplinkra/iot/IOTContext;", "i", "()Lcom/tplinkra/iot/IOTContext;", "iotContext", "Lji/q;", "g", "Lji/q;", "j", "()Lji/q;", "s", "(Lji/q;)V", "mediaRendererListener", "Lji/b;", "getAudioConsumeListener", "()Lji/b;", "r", "(Lji/b;)V", "audioConsumeListener", "k", "Lcom/tplinkra/iot/devices/camera/impl/StreamType;", "getStreamType", "()Lcom/tplinkra/iot/devices/camera/impl/StreamType;", "setStreamType", "(Lcom/tplinkra/iot/devices/camera/impl/StreamType;)V", "o", "Z", "()Z", "setVideoStartDecoding", "(Z)V", "videoStartDecoding", "Lii/e;", "Lii/e;", "()Lii/e;", "t", "(Lii/e;)V", "mp4DataOutput", "Lji/v;", "Lji/v;", "n", "()Lji/v;", "u", "(Lji/v;)V", "videoRecordListener", "<init>", "(Lcom/tplinkra/camera/network/TPStreamingContext;Lcom/tplinkra/iot/IOTContext;Landroid/view/TextureView;Lji/q;Lzd0/a;Lcom/tplinkra/iot/devices/camera/impl/StreamType;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class a implements TextureView.SurfaceTextureListener, MediaCollector, ji.b {

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f80032s;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private s videoPlayer;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private d audioPlayer;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private SurfaceTexture savedSurfaceTexture;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final TPStreamingContext tpStreamingContext;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final IOTContext iotContext;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private q mediaRendererListener;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private ji.b audioConsumeListener;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private StreamType streamType;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private boolean videoStartDecoding;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private ii.e mp4DataOutput;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private v videoRecordListener;

    /* JADX INFO: renamed from: ji.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: AbstractMediaBlob.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lji/a$a;", "", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return a.f80032s;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: AbstractMediaBlob.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f80045a;

        static {
            int[] iArr = new int[StreamType.values().length];
            try {
                iArr[StreamType.VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StreamType.AUDIO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f80045a = iArr;
        }
    }

    static {
        String simpleName = a.class.getSimpleName();
        kotlin.jvm.internal.j.g(simpleName, "AbstractMediaBlob::class.java.simpleName");
        f80032s = simpleName;
    }

    public a(TPStreamingContext tpStreamingContext, IOTContext iotContext, TextureView textureView, q qVar, zd0.a appConfig, StreamType streamType) {
        kotlin.jvm.internal.j.h(tpStreamingContext, "tpStreamingContext");
        kotlin.jvm.internal.j.h(iotContext, "iotContext");
        kotlin.jvm.internal.j.h(textureView, "textureView");
        kotlin.jvm.internal.j.h(appConfig, "appConfig");
        this.appConfig = appConfig;
        this.tpStreamingContext = tpStreamingContext;
        this.iotContext = iotContext;
        this.mediaRendererListener = qVar;
        this.streamType = streamType;
        q(textureView);
    }

    @Override // com.tplinkra.camera.network.MediaCollector
    public void b(MediaStreamResponse mediaStreamResponse) {
        kotlin.jvm.internal.j.h(mediaStreamResponse, "mediaStreamResponse");
        q qVar = this.mediaRendererListener;
        if (qVar != null) {
            qVar.r1(mediaStreamResponse);
        }
        this.videoStartDecoding = false;
    }

    @Override // com.tplinkra.camera.network.MediaCollector
    public void d(MediaData mediaData) {
        q qVar = this.mediaRendererListener;
        if (qVar != null) {
            qVar.Yb(mediaData, p(mediaData != null ? mediaData.getStreamType() : null));
        }
        if (this.videoStartDecoding || !p(StreamType.VIDEO)) {
            return;
        }
        this.videoStartDecoding = true;
    }

    @Override // com.tplinkra.camera.network.MediaCollector
    public void f(MediaStreamResponse mediaStreamResponse) {
        if (this.iotContext.getDeviceContext() != null) {
            String str = f80032s;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("onStreamFailed for: ");
            sb2.append(this.iotContext.getDeviceContext().getDeviceAddress());
            sb2.append(" errorCode = ");
            sb2.append(mediaStreamResponse != null ? mediaStreamResponse.getResponseCode() : null);
            sb2.append(" errorMsg = ");
            sb2.append(mediaStreamResponse != null ? mediaStreamResponse.getResponseMessage() : null);
            com.tplink.hellotp.util.r.b(str, sb2.toString());
        }
        q qVar = this.mediaRendererListener;
        if (qVar != null) {
            qVar.B1(mediaStreamResponse);
        }
        this.videoStartDecoding = false;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    protected final d getAudioPlayer() {
        return this.audioPlayer;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final IOTContext getIotContext() {
        return this.iotContext;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final q getMediaRendererListener() {
        return this.mediaRendererListener;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    protected final ii.e getMp4DataOutput() {
        return this.mp4DataOutput;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final TPStreamingContext getTpStreamingContext() {
        return this.tpStreamingContext;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    protected final s getVideoPlayer() {
        return this.videoPlayer;
    }

    @Override // ji.b
    public void m0(byte[] bArr, long j11) {
        ji.b bVar = this.audioConsumeListener;
        if (bVar != null) {
            bVar.m0(bArr, j11);
        }
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final v getVideoRecordListener() {
        return this.videoRecordListener;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    protected final boolean getVideoStartDecoding() {
        return this.videoStartDecoding;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i11, int i12) {
        kotlin.jvm.internal.j.h(surfaceTexture, "surfaceTexture");
        com.tplink.hellotp.util.r.a(f80032s, "onSurfaceTextureAvailable size=" + i11 + 'x' + i12 + ", st=" + surfaceTexture);
        if (this.savedSurfaceTexture == null) {
            this.savedSurfaceTexture = surfaceTexture;
        }
        v();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        kotlin.jvm.internal.j.h(surfaceTexture, "surfaceTexture");
        com.tplink.hellotp.util.r.a(f80032s, "onSurfaceTextureDestroyed st=" + surfaceTexture);
        return this.savedSurfaceTexture == null;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i11, int i12) {
        kotlin.jvm.internal.j.h(surfaceTexture, "surfaceTexture");
        com.tplink.hellotp.util.r.a(f80032s, "onSurfaceTextureSizeChanged size=" + i11 + 'x' + i12 + ", st=" + surfaceTexture);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        kotlin.jvm.internal.j.h(surfaceTexture, "surfaceTexture");
    }

    protected final boolean p(StreamType streamType) {
        if (StreamType.VIDEO == streamType) {
            s sVar = this.videoPlayer;
            return sVar != null && sVar.c();
        }
        if (StreamType.AUDIO != streamType) {
            return false;
        }
        d dVar = this.audioPlayer;
        return dVar != null && dVar.c();
    }

    public final void q(TextureView textureView) {
        kotlin.jvm.internal.j.h(textureView, "textureView");
        String str = f80032s;
        com.tplink.hellotp.util.r.a(str, "recreateView: " + textureView);
        textureView.setSurfaceTextureListener(this);
        if (textureView.isAvailable()) {
            SurfaceTexture surfaceTexture = textureView.getSurfaceTexture();
            if (surfaceTexture != null) {
                onSurfaceTextureAvailable(surfaceTexture, textureView.getWidth(), textureView.getHeight());
                return;
            }
            return;
        }
        if (this.savedSurfaceTexture != null) {
            com.tplink.hellotp.util.r.a(str, "using saved st=" + this.savedSurfaceTexture);
            SurfaceTexture surfaceTexture2 = this.savedSurfaceTexture;
            if (surfaceTexture2 != null) {
                textureView.setSurfaceTexture(surfaceTexture2);
            }
        }
    }

    public final void r(ji.b bVar) {
        this.audioConsumeListener = bVar;
    }

    public final void s(q qVar) {
        this.mediaRendererListener = qVar;
    }

    protected final void t(ii.e eVar) {
        this.mp4DataOutput = eVar;
    }

    public final void u(v vVar) {
        this.videoRecordListener = vVar;
    }

    public final void v() {
        if (this.iotContext.getDeviceContext() != null) {
            com.tplink.hellotp.util.r.a(f80032s, "startPlay for: " + this.iotContext.getDeviceContext().getDeviceAddress());
        }
        if (this.savedSurfaceTexture == null) {
            return;
        }
        if (this.videoPlayer == null) {
            this.videoPlayer = new s(this.tpStreamingContext, new Surface(this.savedSurfaceTexture), this.mediaRendererListener, this.appConfig);
        }
        if (this.tpStreamingContext.getFrameType() != FrameType.IFRAME && this.audioPlayer == null) {
            this.audioPlayer = new d(this.tpStreamingContext, this.appConfig, this);
        }
        StreamType streamType = this.streamType;
        if (streamType == null) {
            w(StreamType.VIDEO);
            w(StreamType.AUDIO);
            return;
        }
        int i11 = streamType == null ? -1 : b.f80045a[streamType.ordinal()];
        if (i11 == 1) {
            w(StreamType.VIDEO);
        } else if (i11 == 2) {
            w(StreamType.AUDIO);
        } else {
            w(StreamType.VIDEO);
            w(StreamType.AUDIO);
        }
    }

    public final void w(StreamType streamType) {
        d dVar;
        kotlin.jvm.internal.j.h(streamType, "streamType");
        if (this.iotContext.getDeviceContext() != null) {
            com.tplink.hellotp.util.r.a(f80032s, "startPlay for: " + this.iotContext.getDeviceContext().getDeviceAddress());
        }
        if (StreamType.VIDEO != streamType || this.savedSurfaceTexture == null) {
            if (StreamType.AUDIO != streamType || (dVar = this.audioPlayer) == null) {
                return;
            }
            dVar.o();
            return;
        }
        s sVar = this.videoPlayer;
        if (sVar != null) {
            sVar.o();
        }
    }

    public void x(TextureView textureView) {
        if (this.iotContext.getDeviceContext() != null) {
            com.tplink.hellotp.util.r.a(f80032s, "stopPlay for: " + this.iotContext.getDeviceContext().getDeviceAddress());
        }
        y(StreamType.VIDEO, textureView);
        y(StreamType.AUDIO, null);
    }

    public void y(StreamType streamType, TextureView textureView) {
        if (this.iotContext.getDeviceContext() != null) {
            com.tplink.hellotp.util.r.a(f80032s, "stopPlay for: " + this.iotContext.getDeviceContext().getDeviceAddress());
        }
        if (StreamType.VIDEO != streamType || textureView == null) {
            if (StreamType.AUDIO == streamType) {
                d dVar = this.audioPlayer;
                if (dVar != null) {
                    dVar.n(false);
                }
                this.audioPlayer = null;
                return;
            }
            return;
        }
        s sVar = this.videoPlayer;
        if (sVar != null) {
            sVar.n(false);
        }
        textureView.setSurfaceTextureListener(null);
        this.savedSurfaceTexture = null;
        this.videoPlayer = null;
    }
}
