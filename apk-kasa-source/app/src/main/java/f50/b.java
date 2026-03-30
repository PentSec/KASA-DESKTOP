package f50;

import android.media.AudioTrack;
import android.os.SystemClock;
import com.tplink.libtpappcommonmedia.bean.renderer.AudioFrame;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import java.util.LinkedList;
import java.util.Queue;
import kotlin.Metadata;
import pf0.j;
import yf0.l;

/* JADX INFO: compiled from: AudioSyncPlayer.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u00012\u00020\u0002:\u0001:B\u001f\u0012\u0006\u00105\u001a\u00020\u0015\u0012\u0006\u00106\u001a\u00020\u0015\u0012\u0006\u00107\u001a\u00020\u0015¢\u0006\u0004\b8\u00109J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\u000b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016R\u001c\u0010\u0010\u001a\n \r*\u0004\u0018\u00010\f0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u0017R\u0016\u0010!\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u0017R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R0\u0010,\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0003\u0018\u00010&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b\u0012\u0010+R*\u00104\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103¨\u0006;"}, d2 = {"Lf50/b;", "Lf50/a;", "Landroid/media/AudioTrack$OnPlaybackPositionUpdateListener;", "Lpf0/j;", "h", "Lcom/tplink/libtpappcommonmedia/bean/renderer/AudioFrame;", "audioFrame", "e", "Landroid/media/AudioTrack;", FFmpegMediaMetadataRetriever.METADATA_KEY_TRACK, "onMarkerReached", "onPeriodicNotification", "", "kotlin.jvm.PlatformType", "i", "Ljava/lang/String;", "tag", "", "k", "J", "mAudioStartTime", "", "o", "I", "mSamplesPerNotificationPeriod", "Ljava/util/Queue;", "Lf50/b$a;", "p", "Ljava/util/Queue;", "mPTSQueue", "q", "mSamplesConsumed", "r", "mBufferedSamples", "", "s", "Ljava/lang/Object;", "mBufferedSamplesLock", "Lkotlin/Function1;", "v", "Lyf0/l;", "getPtsUpdateListener", "()Lyf0/l;", "(Lyf0/l;)V", "ptsUpdateListener", "Lkotlin/Function0;", "w", "Lyf0/a;", "getDeviceIdDelegate", "()Lyf0/a;", "j", "(Lyf0/a;)V", "deviceIdDelegate", "frequencyIndex", "channelModel", "encodingBit", "<init>", "(III)V", "a", "libtpaudiorender_release"}, k = 1, mv = {1, 4, 2})
public final class b extends f50.a implements AudioTrack.OnPlaybackPositionUpdateListener {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final String tag;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private long mAudioStartTime;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private int mSamplesPerNotificationPeriod;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final Queue<a> mPTSQueue;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private int mSamplesConsumed;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private int mBufferedSamples;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final Object mBufferedSamplesLock;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private l<? super Long, j> ptsUpdateListener;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private yf0.a<String> deviceIdDelegate;

    /* JADX INFO: compiled from: AudioSyncPlayer.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\u0010\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0016\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0003\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lf50/b$a;", "", "", "a", "J", "c", "()J", "f", "(J)V", "ptsMs", "", "b", "I", "()I", "e", "(I)V", "numberSamples", "Lcom/tplink/libtpappcommonmedia/bean/renderer/AudioFrame;", "Lcom/tplink/libtpappcommonmedia/bean/renderer/AudioFrame;", "()Lcom/tplink/libtpappcommonmedia/bean/renderer/AudioFrame;", "d", "(Lcom/tplink/libtpappcommonmedia/bean/renderer/AudioFrame;)V", "audioFrame", "<init>", "()V", "libtpaudiorender_release"}, k = 1, mv = {1, 4, 2})
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private long ptsMs;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private int numberSamples;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private AudioFrame audioFrame;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final AudioFrame getAudioFrame() {
            return this.audioFrame;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getNumberSamples() {
            return this.numberSamples;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final long getPtsMs() {
            return this.ptsMs;
        }

        public final void d(AudioFrame audioFrame) {
            this.audioFrame = audioFrame;
        }

        public final void e(int i11) {
            this.numberSamples = i11;
        }

        public final void f(long j11) {
            this.ptsMs = j11;
        }
    }

    public b(int i11, int i12, int i13) {
        super(i11, i12, i13);
        this.tag = b.class.getSimpleName();
        this.mPTSQueue = new LinkedList();
        this.mBufferedSamplesLock = new Object();
    }

    @Override // f50.a
    public void e(AudioFrame audioFrame) {
        if (audioFrame == null) {
            return;
        }
        super.e(audioFrame);
        a aVar = new a();
        aVar.f(audioFrame.getPtsUs() / ((long) 1000));
        aVar.e((audioFrame.duration() * this.f75681f) / 1000);
        aVar.d(audioFrame);
        synchronized (this.mBufferedSamplesLock) {
            this.mPTSQueue.offer(aVar);
            this.mBufferedSamples += aVar.getNumberSamples();
            j jVar = j.f86523a;
        }
    }

    @Override // f50.a
    public void h() {
        this.f75676a.setPlaybackPositionUpdateListener(this);
        this.mSamplesPerNotificationPeriod = this.f75681f / 100;
        AudioTrack audioTrack = this.f75676a;
        kotlin.jvm.internal.j.g(audioTrack, "audioTrack");
        audioTrack.setPositionNotificationPeriod(this.mSamplesPerNotificationPeriod);
        super.h();
    }

    public final void j(yf0.a<String> aVar) {
        this.deviceIdDelegate = aVar;
    }

    public final void k(l<? super Long, j> lVar) {
        this.ptsUpdateListener = lVar;
    }

    @Override // android.media.AudioTrack.OnPlaybackPositionUpdateListener
    public void onPeriodicNotification(AudioTrack audioTrack) {
        AudioFrame audioFrame;
        if (this.mAudioStartTime == 0) {
            this.mAudioStartTime = SystemClock.elapsedRealtime() - ((long) ((this.mSamplesPerNotificationPeriod * 1000) / this.f75681f));
        }
        this.mSamplesConsumed += this.mSamplesPerNotificationPeriod;
        while (true) {
            a aVarPeek = this.mPTSQueue.peek();
            if (aVarPeek == null) {
                return;
            }
            int numberSamples = this.mSamplesConsumed - aVarPeek.getNumberSamples();
            this.mSamplesConsumed = numberSamples;
            if (numberSamples < 0) {
                this.mSamplesConsumed = numberSamples + aVarPeek.getNumberSamples();
                l<? super Long, j> lVar = this.ptsUpdateListener;
                if (lVar != null) {
                    lVar.invoke(Long.valueOf((aVarPeek.getPtsMs() + ((((long) this.mSamplesConsumed) * 1000) / ((long) this.f75681f))) * ((long) 1000)));
                    return;
                }
                return;
            }
            synchronized (this.mBufferedSamplesLock) {
                this.mPTSQueue.poll();
                this.mBufferedSamples -= aVarPeek.getNumberSamples();
                if (this.f75680e <= 0.0f && (audioFrame = aVarPeek.getAudioFrame()) != null) {
                    audioFrame.fillData((byte) 0);
                }
                AudioFrame audioFrame2 = aVarPeek.getAudioFrame();
                if ((audioFrame2 != null ? audioFrame2.getByteBuffer() : null) != null) {
                    yf0.a<String> aVar = this.deviceIdDelegate;
                    if ((aVar != null ? aVar.invoke() : null) != null) {
                        x40.b bVarA = x40.b.a();
                        yf0.a<String> aVar2 = this.deviceIdDelegate;
                        String strInvoke = aVar2 != null ? aVar2.invoke() : null;
                        AudioFrame audioFrame3 = aVarPeek.getAudioFrame();
                        kotlin.jvm.internal.j.e(audioFrame3);
                        bVarA.b(strInvoke, audioFrame3.getByteBuffer());
                    }
                }
                j jVar = j.f86523a;
            }
        }
    }

    @Override // android.media.AudioTrack.OnPlaybackPositionUpdateListener
    public void onMarkerReached(AudioTrack audioTrack) {
    }
}
