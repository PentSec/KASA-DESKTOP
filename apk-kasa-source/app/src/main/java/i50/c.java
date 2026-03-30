package i50;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.work.PeriodicWorkRequest;
import com.tplink.libtpappcommonmedia.bean.renderer.AudioFrame;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: AudioSyncImpl.java */
/* JADX INFO: loaded from: classes6.dex */
public class c implements g50.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f77833a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private h50.a f77834b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d f77835c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f77836d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f77837e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f77838f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f77839g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final LinkedBlockingQueue<AudioFrame> f77840h = new LinkedBlockingQueue<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private j50.a f77841i;

    private void g(Queue<AudioFrame> list, long ptsUs) {
        AudioFrame audioFramePeek = list.peek();
        while (audioFramePeek != null && audioFramePeek.getPtsUs() < ptsUs) {
            list.poll();
            audioFramePeek = list.peek();
        }
    }

    private long i() {
        h50.a aVar = this.f77834b;
        if (aVar == null || aVar.b() <= 0) {
            return 0L;
        }
        return this.f77834b.b();
    }

    private long k() {
        h50.a aVar = this.f77834b;
        if (aVar == null || aVar.g() <= 0) {
            return 0L;
        }
        return this.f77834b.g();
    }

    private long l(long timeNs) {
        return timeNs / 1000000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m() {
        g(this.f77840h, i());
        while (!Thread.interrupted()) {
            try {
                o();
                d dVar = this.f77835c;
                if (dVar != null) {
                    dVar.a();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                return;
            }
        }
    }

    private void n(AudioFrame frame) {
        this.f77837e = frame.getPtsUs();
        this.f77838f = ((long) frame.duration()) * 1000;
        j50.a aVar = this.f77841i;
        if (aVar != null) {
            aVar.i(frame);
        }
        this.f77839g = SystemClock.elapsedRealtimeNanos();
    }

    private void o() throws InterruptedException {
        e("======= audio sync start =======");
        int size = this.f77840h.size();
        AudioFrame audioFrameTake = this.f77840h.take();
        long ptsUs = audioFrameTake.getPtsUs();
        long jK = k();
        long j11 = jK - ptsUs;
        if (j11 >= 0) {
            if (!this.f77833a) {
                e("非直播, 直接输出, clockUs = " + jK + " currentPtsUs " + ptsUs + " diff = " + j11);
                n(audioFrameTake);
                return;
            }
            if (j11 < 500000) {
                e("直播, 直接输出, clockUs = " + jK + " currentPtsUs = " + ptsUs + " diff = " + j11);
                n(audioFrameTake);
                return;
            }
            e("直播, 丢帧加速播放, clockUs = " + jK + " currentPtsUs = " + ptsUs + " diff = " + j11);
            int i11 = this.f77836d + 1;
            this.f77836d = i11;
            if (i11 == 3) {
                this.f77836d = 0;
                if (size >= 10) {
                    return;
                }
            }
            n(audioFrameTake);
            return;
        }
        if ((ptsUs - this.f77837e) - this.f77838f < 20000) {
            e("与上一帧近乎连续, 在 clockUs = " + jK + " 直接输出 currentPtsUs = " + ptsUs + " diff = " + j11);
            n(audioFrameTake);
            return;
        }
        e("音频帧不连续 currentPtsUs = " + ptsUs + ", LastPtsUs = " + this.f77837e + ", LastDurationUs = " + this.f77838f + ", diff = " + (ptsUs - this.f77837e));
        long jK2 = k();
        if (jK2 <= 0) {
            e("音频需要重新初始化, 当前同步时钟pts为：" + jK2);
            n(audioFrameTake);
            return;
        }
        long j12 = ptsUs - jK2;
        if (j12 > PeriodicWorkRequest.MIN_PERIODIC_FLEX_MILLIS) {
            j12 = 0;
        }
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        if (this.f77839g == 0) {
            this.f77839g = jElapsedRealtimeNanos;
        }
        long jMax = Math.max(0L, ((j12 * 1000) - (jElapsedRealtimeNanos - this.f77839g)) - 100000000);
        e("AudioSync 当前音频帧pts为:" + ptsUs + ",同步时钟pts为:" + jK2 + ",所以这一帧要延后" + j12 + ",实际延后" + (jMax / 1000));
        StringBuilder sb2 = new StringBuilder();
        sb2.append("AudioSync 休眠");
        sb2.append(l(jMax));
        sb2.append("毫秒");
        e(sb2.toString());
        if (jMax > 0) {
            long j13 = jMax / 1000000;
            Thread.sleep(j13, (int) (jMax - (1000000 * j13)));
        }
        e("输出音频帧,其pts为:" + audioFrameTake.getPtsUs());
        n(audioFrameTake);
    }

    @Override // g50.b
    public void a() {
        d dVar = this.f77835c;
        if (dVar != null) {
            dVar.d();
        }
    }

    @Override // g50.b
    public void c(boolean isRealTime) {
        this.f77833a = isRealTime;
    }

    @Override // g50.b
    public void d(h50.a clock) {
        this.f77834b = clock;
    }

    @Override // g50.b
    public void f(@NonNull AudioFrame frame) {
        if (frame.getRaw() == null) {
            return;
        }
        this.f77840h.offer(frame);
    }

    @Override // g50.b
    public void h(j50.a callback) {
        this.f77841i = callback;
    }

    @Override // g50.b
    public void pause() {
        d dVar = this.f77835c;
        if (dVar != null) {
            dVar.c();
        }
    }

    @Override // g50.b
    public void reset() {
        this.f77840h.clear();
        d dVar = this.f77835c;
        if (dVar != null) {
            dVar.interrupt();
            this.f77835c = null;
        }
        this.f77839g = 0L;
        this.f77836d = 0;
        this.f77837e = 0L;
        this.f77838f = 0L;
    }

    @Override // g50.b
    public void start() {
        d dVar = this.f77835c;
        if (dVar == null || !dVar.isAlive()) {
            d dVar2 = new d(new Runnable() { // from class: i50.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.f77832a.m();
                }
            }, "FFPlayAudioSync");
            this.f77835c = dVar2;
            dVar2.start();
        }
    }

    private void e(String message) {
    }
}
