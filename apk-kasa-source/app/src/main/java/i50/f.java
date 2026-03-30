package i50;

import android.os.Looper;
import android.os.SystemClock;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkRequest;
import com.tplink.libtpappcommonmedia.bean.renderer.YUVBuffer;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: VideoSyncImpl.java */
/* JADX INFO: loaded from: classes6.dex */
public class f implements g50.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f77845a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private h50.a f77846b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d f77847c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f77848d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f77849e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f77850f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f77851g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final LinkedBlockingQueue<YUVBuffer> f77852h = new LinkedBlockingQueue<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AtomicBoolean f77853i = new AtomicBoolean(false);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private j50.b f77854j;

    private long k() {
        h50.a aVar = this.f77846b;
        if (aVar == null || aVar.g() <= 0) {
            return 0L;
        }
        return this.f77846b.g();
    }

    private long l(long timeNs) {
        return timeNs / 1000000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m() {
        if (Looper.myLooper() == null) {
            Looper.prepare();
            h("Looper is prepared");
        }
        while (!Thread.interrupted()) {
            try {
                o();
                d dVar = this.f77847c;
                if (dVar != null) {
                    dVar.a();
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                return;
            }
        }
    }

    private void n(YUVBuffer data) {
        j50.b bVar = this.f77854j;
        if (bVar != null) {
            bVar.v(data);
        }
        this.f77850f = SystemClock.elapsedRealtimeNanos();
    }

    private void o() throws InterruptedException {
        YUVBuffer yUVBufferTake = this.f77852h.take();
        if (yUVBufferTake.outputIndex < 0) {
            return;
        }
        h("======= video sync start =======");
        long j11 = yUVBufferTake.presentationTimeUs;
        long j12 = j11 - this.f77848d;
        h("当前视频帧pts为:" + j11 + ",上一视频帧pts为:" + this.f77848d + ",所以上一视频帧的显示时长为:" + j12);
        if (j12 <= 0 || j12 >= 1000000) {
            if (j12 <= 0) {
                h("这一帧pts比上一帧早,所以继续显示上一帧");
            } else {
                h("这一帧pts比上一帧晚1秒以上,所以继续显示上一帧");
            }
            j12 = this.f77849e;
        }
        long jMax = Math.max(WorkRequest.MIN_BACKOFF_MILLIS, Math.min(100000L, j12));
        h("同步阈值为:" + jMax);
        long jK = k();
        h("同步时钟值为:" + jK);
        long j13 = j11 - jK;
        if (j13 > PeriodicWorkRequest.MIN_PERIODIC_FLEX_MILLIS) {
            h("视频比同步时钟快:" + j13);
        } else {
            h("视频比同步时钟慢:" + j13);
        }
        if (Math.abs(j13) >= 1000000000) {
            h("不进行同步");
        } else if (j13 <= (-jMax)) {
            long jMax2 = Math.max(0L, j13 + j12);
            h("由于视频比同步时钟慢,上一帧视频的显示时长由 " + j12 + " 提前为 " + jMax2);
            if (!this.f77845a) {
                p(yUVBufferTake.presentationTimeUs);
            }
            j12 = jMax2;
        } else if (j13 >= jMax && j12 > 100000) {
            j12 += j13;
            h("视频比同步时钟快,差距过大, delayUs = " + j12);
        } else if (j13 >= jMax) {
            j12 *= 2;
            h("视频比同步时钟快, 加倍延迟, delayUs = " + j12);
        }
        this.f77849e = j12;
        this.f77848d = j11;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        if (this.f77850f == 0) {
            this.f77850f = jElapsedRealtimeNanos;
        }
        long jMax3 = Math.max(0L, (j12 * 1000) - (jElapsedRealtimeNanos - this.f77850f));
        int i11 = this.f77851g;
        if (i11 > 1) {
            jMax3 *= (long) i11;
        }
        if (jMax3 > 0) {
            h("休眠" + l(jMax3) + "毫秒");
            long j14 = jMax3 / 1000000;
            Thread.sleep(j14, (int) (jMax3 - (j14 * 1000000)));
        } else {
            h("不休眠，直接渲染");
        }
        h("输出视频帧,其pts为:" + yUVBufferTake.presentationTimeUs);
        n(yUVBufferTake);
    }

    private void p(long ptsUs) {
        h50.a aVar = this.f77846b;
        if (aVar != null) {
            aVar.c(ptsUs);
            start();
        }
    }

    @Override // g50.c, g50.b
    public void a() {
        d dVar = this.f77847c;
        if (dVar != null) {
            dVar.d();
        }
    }

    @Override // g50.c
    public int b() {
        return this.f77852h.size();
    }

    @Override // g50.c, g50.b
    public void c(boolean isRealTime) {
        this.f77845a = isRealTime;
    }

    @Override // g50.c, g50.b
    public void d(h50.a clock) {
        this.f77846b = clock;
    }

    @Override // g50.c
    public void e(int ratio) {
        this.f77851g = ratio;
    }

    @Override // g50.c
    public void g(YUVBuffer buffer) {
        if (!this.f77853i.get()) {
            this.f77852h.offer(buffer);
            return;
        }
        j50.b bVar = this.f77854j;
        if (bVar != null) {
            bVar.a(buffer);
        }
    }

    @Override // g50.c
    public void i(j50.b callback) {
        this.f77854j = callback;
    }

    @Override // g50.c, g50.b
    public void pause() {
        d dVar = this.f77847c;
        if (dVar != null) {
            dVar.c();
        }
    }

    @Override // g50.c, g50.b
    public void reset() {
        this.f77853i.set(true);
        if (this.f77854j != null) {
            for (YUVBuffer yUVBuffer : this.f77852h) {
                if (yUVBuffer.outputIndex >= 0) {
                    this.f77854j.a(yUVBuffer);
                }
            }
        }
        this.f77852h.clear();
        this.f77852h.offer(new YUVBuffer(-1));
        d dVar = this.f77847c;
        if (dVar != null) {
            dVar.interrupt();
            this.f77847c = null;
        }
        this.f77853i.set(false);
        this.f77848d = 0L;
        this.f77849e = 0L;
        this.f77850f = 0L;
    }

    @Override // g50.c, g50.b
    public void start() {
        d dVar = this.f77847c;
        if (dVar == null || !dVar.isAlive()) {
            d dVar2 = new d(new Runnable() { // from class: i50.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f77844a.m();
                }
            }, "FFPlayVideoSync");
            this.f77847c = dVar2;
            dVar2.start();
        }
    }

    private void h(String message) {
    }
}
