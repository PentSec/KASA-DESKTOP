package ki;

import android.view.TextureView;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.hellotp.util.r;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplinkra.camera.network.MediaStreamResponse;
import com.tplinkra.camera.network.TPStreamingContext;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.devices.camera.impl.MediaData;
import com.tplinkra.iot.devices.camera.impl.MediaDataFormat;
import com.tplinkra.iot.devices.camera.impl.StreamType;
import ii.j;
import ii.k;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import ji.q;
import ji.s;
import ji.v;
import kotlin.Metadata;

/* JADX INFO: compiled from: CVRMediaBlob.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002BE\b\u0016\u0012\u0006\u0010J\u001a\u00020I\u0012\u0006\u0010L\u001a\u00020K\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\b\u0010N\u001a\u0004\u0018\u00010M\u0012\u0006\u0010P\u001a\u00020O\u0012\b\u0010Q\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010.\u001a\u00020+¢\u0006\u0004\bR\u0010SJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\t\u001a\u00020\u0007H\u0002J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0010\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0012\u0010\u0014\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\rH\u0016J\u0012\u0010\u0017\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016J\u0006\u0010\u0018\u001a\u00020\u0007J\u0006\u0010\u0019\u001a\u00020\u0007J\u0006\u0010\u001a\u001a\u00020\u0007J\u0006\u0010\u001b\u001a\u00020\u0005J\u0006\u0010\u001c\u001a\u00020\u0007J\u000f\u0010\u001d\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010!\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016J\u001c\u0010\"\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016J\u000e\u0010$\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u0005J\u000e\u0010&\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u0003J\u0012\u0010(\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010'H\u0016J\u0012\u0010)\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010'H\u0016J\u0012\u0010*\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010'H\u0016R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00102\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00103\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u00101R\u0014\u00106\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u00105R\u0014\u00109\u001a\u00020\u00108\u0002X\u0082D¢\u0006\u0006\n\u0004\b7\u00108R\u0017\u0010=\u001a\u0002048\u0006¢\u0006\f\n\u0004\b:\u00105\u001a\u0004\b;\u0010<R\u0014\u0010?\u001a\u00020\u00058\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0006\u0010>R\u0018\u0010%\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010@R\u0016\u0010A\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010>R\u001c\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00030B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010CR\u0014\u0010H\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010G¨\u0006T"}, d2 = {"Lki/c;", "Lji/a;", "Lii/j;", "", "frameTime", "", "B", "Lpf0/j;", "P", "L", "Lcom/tplinkra/iot/devices/camera/impl/StreamType;", "streamType", ExifInterface.LONGITUDE_EAST, "Lcom/tplinkra/iot/devices/camera/impl/MediaData;", "currentVideoData", "K", "", NotificationCompat.CATEGORY_MESSAGE, "H", "mediaData", "d", "Lcom/tplinkra/camera/network/MediaStreamResponse;", StreamControlType.RESPONSE, "f", "C", "R", "D", "O", "Q", "G", "()Ljava/lang/Boolean;", "Landroid/view/TextureView;", "textureView", "x", "y", "pause", "J", "selectedTime", "I", "Lii/k;", "e", "c", "a", "Lki/d;", "v", "Lki/d;", "buffer", "Ljava/util/concurrent/ExecutorService;", "w", "Ljava/util/concurrent/ExecutorService;", "drainVideoDataThread", "drainAudioDataThread", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "drainingData", "z", "Ljava/lang/String;", "LOG_TAG", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "F", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "isPausing", "Z", "enableLog", "Ljava/lang/Long;", "statusMute", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljava/util/concurrent/atomic/AtomicReference;", "presentationTimeUs", "", "M", "Ljava/lang/Object;", "mediaThreadLock", "Lcom/tplinkra/camera/network/TPStreamingContext;", "tpStreamingContext", "Lcom/tplinkra/iot/IOTContext;", "iotContext", "Lji/q;", "mediaRendererListener", "Lzd0/a;", "appConfig", "streamMode", "<init>", "(Lcom/tplinkra/camera/network/TPStreamingContext;Lcom/tplinkra/iot/IOTContext;Landroid/view/TextureView;Lji/q;Lzd0/a;Lcom/tplinkra/iot/devices/camera/impl/StreamType;Lki/d;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class c extends ji.a implements j {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final AtomicBoolean isPausing;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final boolean enableLog;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private Long selectedTime;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private boolean statusMute;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private AtomicReference<Long> presentationTimeUs;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final Object mediaThreadLock;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final d buffer;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private ExecutorService drainVideoDataThread;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private ExecutorService drainAudioDataThread;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final AtomicBoolean drainingData;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final String LOG_TAG;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(TPStreamingContext tpStreamingContext, IOTContext iotContext, TextureView textureView, q qVar, zd0.a appConfig, StreamType streamType, d buffer) {
        super(tpStreamingContext, iotContext, textureView, qVar, appConfig, streamType);
        kotlin.jvm.internal.j.h(tpStreamingContext, "tpStreamingContext");
        kotlin.jvm.internal.j.h(iotContext, "iotContext");
        kotlin.jvm.internal.j.h(textureView, "textureView");
        kotlin.jvm.internal.j.h(appConfig, "appConfig");
        kotlin.jvm.internal.j.h(buffer, "buffer");
        this.drainingData = new AtomicBoolean(false);
        this.LOG_TAG = "CVRMediaBlob";
        this.isPausing = new AtomicBoolean(false);
        this.statusMute = true;
        this.presentationTimeUs = new AtomicReference<>(null);
        this.mediaThreadLock = new Object();
        this.buffer = buffer;
    }

    private final boolean B(long frameTime) {
        Long l11 = this.selectedTime;
        if (l11 == null) {
            return true;
        }
        kotlin.jvm.internal.j.e(l11);
        long jLongValue = frameTime - l11.longValue();
        if (jLongValue <= -8000 || jLongValue >= 8000) {
            return false;
        }
        this.selectedTime = null;
        this.isPausing.getAndSet(false);
        return true;
    }

    private final void E(StreamType streamType) {
        MediaData mediaDataD;
        while (this.drainingData.get()) {
            try {
                if (!this.isPausing.get()) {
                    H("Drain media");
                    if (streamType == StreamType.AUDIO) {
                        mediaDataD = this.buffer.c(streamType);
                        if (mediaDataD != null) {
                            Long l11 = this.presentationTimeUs.get();
                            if (l11 == null || mediaDataD.getPtsUs() < l11.longValue()) {
                                this.buffer.d(streamType);
                            } else {
                                mediaDataD = null;
                            }
                        }
                    } else {
                        mediaDataD = this.buffer.d(streamType);
                    }
                    if (mediaDataD != null) {
                        if (streamType == StreamType.VIDEO) {
                            s videoPlayer = getVideoPlayer();
                            if (videoPlayer != null) {
                                videoPlayer.k(mediaDataD);
                            }
                            this.presentationTimeUs.set(Long.valueOf(mediaDataD.getPtsUs()));
                        } else {
                            ji.d audioPlayer = getAudioPlayer();
                            if (audioPlayer != null) {
                                audioPlayer.k(mediaDataD);
                            }
                            if (mediaDataD.getRawData() != null && mediaDataD.getRawData().length > 32) {
                                this.statusMute = false;
                            } else if (mediaDataD.getRawData() != null && mediaDataD.getRawData().length == 32) {
                                this.statusMute = true;
                            }
                        }
                        if (this.presentationTimeUs.get() != null) {
                            synchronized (this.presentationTimeUs) {
                                MediaData mediaDataM133clone = mediaDataD.m133clone();
                                mediaDataM133clone.setMute(this.statusMute);
                                if (getMp4DataOutput() == null) {
                                    t(new ii.e());
                                    ii.e mp4DataOutput = getMp4DataOutput();
                                    if (mp4DataOutput != null) {
                                        mp4DataOutput.G(this);
                                    }
                                }
                                ii.e mp4DataOutput2 = getMp4DataOutput();
                                if (mp4DataOutput2 != null) {
                                    mp4DataOutput2.F(mediaDataM133clone);
                                    pf0.j jVar = pf0.j.f86523a;
                                }
                            }
                        }
                        if (MediaDataFormat.EVENT_END_FRAME == mediaDataD.getMediaDataFormat()) {
                            r.b(ji.a.INSTANCE.a(), "receive end video frame");
                            Q();
                        }
                    }
                    q mediaRendererListener = getMediaRendererListener();
                    if (mediaRendererListener != null && mediaDataD != null) {
                        mediaRendererListener.Yb(mediaDataD, p(mediaDataD.getStreamType()));
                    }
                    if (streamType == StreamType.VIDEO && mediaDataD != null) {
                        K(mediaDataD);
                    }
                }
            } catch (InterruptedException e11) {
                r.c(this.LOG_TAG, "Draining Data Failed", e11);
                return;
            }
        }
    }

    private final void H(String str) {
        if (this.enableLog) {
            r.f(this.LOG_TAG, str);
        }
    }

    private final void K(MediaData mediaData) throws InterruptedException {
        pf0.j jVar;
        d dVar = this.buffer;
        StreamType streamType = mediaData.getStreamType();
        kotlin.jvm.internal.j.g(streamType, "currentVideoData.streamType");
        MediaData mediaDataC = dVar.c(streamType);
        if (mediaDataC != null) {
            long jLongValue = mediaDataC.getCurrentFrameTimeMs().longValue();
            Long currentFrameTimeMs = mediaData.getCurrentFrameTimeMs();
            kotlin.jvm.internal.j.g(currentFrameTimeMs, "currentData.currentFrameTimeMs");
            long jLongValue2 = jLongValue - currentFrameTimeMs.longValue();
            if (jLongValue2 < 0) {
                jLongValue2 = 66;
            }
            if (jLongValue2 > 100) {
                jLongValue2 = 66;
            }
            try {
                Thread.sleep(jLongValue2);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            jVar = pf0.j.f86523a;
        } else {
            jVar = null;
        }
        if (jVar == null) {
            Thread.sleep(66L);
        }
    }

    private final void L() {
        synchronized (this.mediaThreadLock) {
            if (!this.drainingData.get()) {
                this.drainingData.getAndSet(true);
                ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(1);
                this.drainVideoDataThread = executorServiceNewFixedThreadPool;
                if (executorServiceNewFixedThreadPool != null) {
                    executorServiceNewFixedThreadPool.submit(new Runnable() { // from class: ki.a
                        @Override // java.lang.Runnable
                        public final void run() {
                            c.M(this.f80835a);
                        }
                    });
                }
                ExecutorService executorServiceNewFixedThreadPool2 = Executors.newFixedThreadPool(1);
                this.drainAudioDataThread = executorServiceNewFixedThreadPool2;
                if (executorServiceNewFixedThreadPool2 != null) {
                    executorServiceNewFixedThreadPool2.submit(new Runnable() { // from class: ki.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            c.N(this.f80836a);
                        }
                    });
                }
            }
            pf0.j jVar = pf0.j.f86523a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M(c this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.E(StreamType.VIDEO);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N(c this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.E(StreamType.AUDIO);
    }

    private final void P() {
        synchronized (this.mediaThreadLock) {
            this.drainingData.getAndSet(false);
            ExecutorService executorService = this.drainVideoDataThread;
            if (executorService != null) {
                executorService.shutdownNow();
            }
            ExecutorService executorService2 = this.drainAudioDataThread;
            if (executorService2 != null) {
                executorService2.shutdownNow();
            }
        }
    }

    public final void C() {
        this.buffer.a();
        ii.e mp4DataOutput = getMp4DataOutput();
        if (mp4DataOutput != null) {
            mp4DataOutput.p();
        }
        t(null);
        this.statusMute = true;
        this.presentationTimeUs.set(null);
    }

    public final void D() {
        ii.e mp4DataOutput = getMp4DataOutput();
        if (mp4DataOutput != null) {
            mp4DataOutput.p();
        }
        t(null);
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final AtomicBoolean getIsPausing() {
        return this.isPausing;
    }

    public final Boolean G() {
        ii.e mp4DataOutput = getMp4DataOutput();
        if (mp4DataOutput != null) {
            return Boolean.valueOf(mp4DataOutput.B());
        }
        return null;
    }

    public final void I(long j11) {
        this.selectedTime = Long.valueOf(j11);
        this.isPausing.getAndSet(true);
        this.presentationTimeUs.set(null);
    }

    public final void J(boolean z11) {
        this.isPausing.getAndSet(z11);
        if (z11) {
            this.presentationTimeUs.set(null);
        }
        if (this.drainingData.get() || this.isPausing.get()) {
            return;
        }
        L();
    }

    public final boolean O() {
        if (this.presentationTimeUs.get() == null) {
            return false;
        }
        Long l11 = this.presentationTimeUs.get();
        ii.e mp4DataOutput = getMp4DataOutput();
        if (mp4DataOutput == null) {
            return true;
        }
        mp4DataOutput.I(l11 == null ? -1L : l11.longValue());
        return true;
    }

    public final void Q() {
        ii.e mp4DataOutput = getMp4DataOutput();
        if (mp4DataOutput != null) {
            mp4DataOutput.K();
        }
    }

    public final void R() {
        s videoPlayer = getVideoPlayer();
        if (videoPlayer != null) {
            videoPlayer.p();
        }
    }

    @Override // ii.j
    public void a(k kVar) {
        v videoRecordListener;
        Long lValueOf = kVar != null ? Long.valueOf(kVar.a()) : null;
        if (lValueOf == null || (videoRecordListener = getVideoRecordListener()) == null) {
            return;
        }
        videoRecordListener.d1(lValueOf.longValue());
    }

    @Override // ii.j
    public void c(k kVar) {
        v videoRecordListener;
        if (kVar != null && kVar.d() == 1) {
            v videoRecordListener2 = getVideoRecordListener();
            if (videoRecordListener2 != null) {
                videoRecordListener2.y0(kVar.b(), null, null);
                return;
            }
            return;
        }
        if (kVar != null && kVar.d() == 2) {
            v videoRecordListener3 = getVideoRecordListener();
            if (videoRecordListener3 != null) {
                videoRecordListener3.y0(kVar.b(), kVar.c(), kVar.e());
                return;
            }
            return;
        }
        if (!(kVar != null && kVar.d() == 3) || (videoRecordListener = getVideoRecordListener()) == null) {
            return;
        }
        videoRecordListener.y0(kVar.b(), kVar.c(), kVar.e());
    }

    @Override // ji.a, com.tplinkra.camera.network.MediaCollector
    public void d(MediaData mediaData) {
        if (mediaData == null) {
            return;
        }
        if (!mediaData.isKeepAliveFrame() && mediaData.getStreamType() != null) {
            Long currentFrameTimeMs = mediaData.getCurrentFrameTimeMs();
            kotlin.jvm.internal.j.g(currentFrameTimeMs, "mediaData.currentFrameTimeMs");
            if (B(currentFrameTimeMs.longValue())) {
                d dVar = this.buffer;
                StreamType streamType = mediaData.getStreamType();
                kotlin.jvm.internal.j.g(streamType, "mediaData.streamType");
                dVar.e(mediaData, streamType);
                L();
                H("Stream available");
                return;
            }
        }
        Integer timeLeft = mediaData.getTimeLeft();
        if (timeLeft == null || timeLeft.intValue() != 0) {
            q mediaRendererListener = getMediaRendererListener();
            if (mediaRendererListener != null) {
                mediaRendererListener.Yb(mediaData, p(mediaData.getStreamType()));
                return;
            }
            return;
        }
        MediaStreamResponse mediaStreamResponse = new MediaStreamResponse();
        mediaStreamResponse.setResponseCode(Integer.valueOf(ho.a.f77480a.c()));
        q mediaRendererListener2 = getMediaRendererListener();
        if (mediaRendererListener2 != null) {
            mediaRendererListener2.B1(mediaStreamResponse);
        }
    }

    @Override // ii.j
    public void e(k kVar) {
        v videoRecordListener = getVideoRecordListener();
        if (videoRecordListener != null) {
            videoRecordListener.s1(kVar != null ? kVar.c() : null, kVar != null ? kVar.e() : null);
        }
    }

    @Override // ji.a, com.tplinkra.camera.network.MediaCollector
    public void f(MediaStreamResponse mediaStreamResponse) {
        super.f(mediaStreamResponse);
        P();
        C();
    }

    @Override // ji.a
    public void x(TextureView textureView) {
        super.x(textureView);
        P();
        C();
    }

    @Override // ji.a
    public void y(StreamType streamType, TextureView textureView) {
        super.y(streamType, textureView);
        P();
        C();
    }
}
