package ki;

import com.tplink.hellotp.util.r;
import com.tplinkra.iot.devices.camera.impl.MediaData;
import com.tplinkra.iot.devices.camera.impl.StreamType;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: CVRMediaBuffer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 \u00032\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u001c\u0010\u001dJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\u0016\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007J\u0010\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u0007J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u0007J\u0006\u0010\f\u001a\u00020\u0002R\u0017\u0010\u0011\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0013R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00198\u0002X\u0082D¢\u0006\u0006\n\u0004\b\t\u0010\u001a¨\u0006\u001e"}, d2 = {"Lki/d;", "", "Lpf0/j;", "f", "b", "Lcom/tplinkra/iot/devices/camera/impl/MediaData;", "mediaData", "Lcom/tplinkra/iot/devices/camera/impl/StreamType;", "streamType", "e", "d", "c", "a", "Lki/e;", "Lki/e;", "getDelegate", "()Lki/e;", "delegate", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "videoDataQueue", "audioDataQueue", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "needToRefillBuffer", "", "I", "bufferSize", "<init>", "(Lki/e;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final e delegate;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ConcurrentLinkedQueue<MediaData> videoDataQueue;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final ConcurrentLinkedQueue<MediaData> audioDataQueue;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final AtomicBoolean needToRefillBuffer;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final int bufferSize;

    /* JADX INFO: compiled from: CVRMediaBuffer.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f80848a;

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
            f80848a = iArr;
        }
    }

    public d(e delegate) {
        j.h(delegate, "delegate");
        this.delegate = delegate;
        this.videoDataQueue = new ConcurrentLinkedQueue<>();
        this.audioDataQueue = new ConcurrentLinkedQueue<>();
        this.needToRefillBuffer = new AtomicBoolean(false);
        this.bufferSize = 1800;
    }

    private final void b() {
        if (this.needToRefillBuffer.get()) {
            return;
        }
        r.a("CVRMediaBuffer", "Pause buffering data");
        this.delegate.k0();
        this.needToRefillBuffer.getAndSet(true);
    }

    private final void f() {
        Object obj = this.videoDataQueue.toArray()[this.videoDataQueue.size() - 1];
        MediaData mediaData = obj instanceof MediaData ? (MediaData) obj : null;
        if (mediaData != null) {
            r.a("CVRMediaBuffer", "Resume buffering data");
            this.needToRefillBuffer.getAndSet(false);
            e eVar = this.delegate;
            Long currentFrameTimeMs = mediaData.getCurrentFrameTimeMs();
            j.g(currentFrameTimeMs, "it.currentFrameTimeMs");
            eVar.K4(currentFrameTimeMs.longValue());
        }
    }

    public final void a() {
        this.videoDataQueue.clear();
        this.audioDataQueue.clear();
        this.needToRefillBuffer.getAndSet(false);
    }

    public final MediaData c(StreamType streamType) {
        j.h(streamType, "streamType");
        int i11 = b.f80848a[streamType.ordinal()];
        if (i11 == 1) {
            return this.videoDataQueue.peek();
        }
        if (i11 != 2) {
            return null;
        }
        return this.audioDataQueue.peek();
    }

    public final MediaData d(StreamType streamType) {
        j.h(streamType, "streamType");
        if (this.videoDataQueue.size() < this.bufferSize / 3 && this.needToRefillBuffer.get()) {
            f();
        }
        int i11 = b.f80848a[streamType.ordinal()];
        if (i11 == 1) {
            return this.videoDataQueue.poll();
        }
        if (i11 != 2) {
            return null;
        }
        return this.audioDataQueue.poll();
    }

    public final void e(MediaData mediaData, StreamType streamType) {
        j.h(mediaData, "mediaData");
        j.h(streamType, "streamType");
        if (streamType == StreamType.VIDEO) {
            this.videoDataQueue.offer(mediaData);
        } else if (streamType == StreamType.AUDIO) {
            this.audioDataQueue.offer(mediaData);
        }
        if (this.videoDataQueue.size() >= this.bufferSize) {
            b();
        }
    }
}
