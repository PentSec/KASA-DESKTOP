package oa0;

import android.media.audiofx.AcousticEchoCanceler;
import android.media.audiofx.AutomaticGainControl;
import android.media.audiofx.NoiseSuppressor;
import androidx.annotation.NonNull;
import b50.c;
import com.tplink.libtpappcommonmedia.bean.renderer.AudioFrame;
import com.tplink.libtpaudioprocess.AudioProcessUtils;
import e50.a;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import v70.d;

/* JADX INFO: compiled from: TPRecordInputEngine.java */
/* JADX INFO: loaded from: classes6.dex */
public class a implements a.InterfaceC0463a, c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e50.a f84013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b50.c f84014b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f84015c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f84016d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f84017e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f84018f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f84019g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f84020h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f84021i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f84022j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f84023k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f84024l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f84025m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f84026n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private byte[] f84027o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f84028p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final LinkedBlockingQueue<AudioFrame> f84029q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final LinkedBlockingQueue<AudioFrame> f84030r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final AtomicBoolean f84031s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final c f84032t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final ExecutorService f84033u;

    /* JADX INFO: renamed from: oa0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TPRecordInputEngine.java */
    class ThreadFactoryC0634a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f84034a = new AtomicInteger(0);

        ThreadFactoryC0634a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable r11) {
            Thread thread = new Thread(r11);
            thread.setName("AudioPreProc-" + this.f84034a.incrementAndGet());
            return thread;
        }
    }

    /* JADX INFO: compiled from: TPRecordInputEngine.java */
    private class b implements Callable<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Future<Boolean> f84036a;

        private b() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call() throws Exception {
            while (a.this.f84016d) {
                AudioFrame audioFrame = (AudioFrame) a.this.f84030r.take();
                if (audioFrame.getRaw() != null && a.this.f84014b != null) {
                    a.this.f84014b.e(audioFrame);
                }
            }
            return Boolean.TRUE;
        }

        public void b(Future<Boolean> result) {
            this.f84036a = result;
        }

        public void c() {
            a.this.f84016d = false;
            a.this.f84030r.clear();
            a.this.f84030r.offer(new AudioFrame());
            Future<Boolean> future = this.f84036a;
            if (future != null) {
                future.cancel(true);
                this.f84036a = null;
            }
        }

        /* synthetic */ b(a aVar, ThreadFactoryC0634a threadFactoryC0634a) {
            this();
        }
    }

    /* JADX INFO: compiled from: TPRecordInputEngine.java */
    public interface c {
        void d(AudioFrame frame);
    }

    public a(int sampleRate, c callback) {
        this(false, sampleRate, callback);
    }

    private void j(AudioFrame audioFrame) {
        if (!this.f84031s.get()) {
            this.f84032t.d(audioFrame);
            return;
        }
        AudioFrame audioFrameM104clone = audioFrame.m104clone();
        audioFrameM104clone.setByteBuffer(ByteBuffer.wrap(this.f84027o));
        audioFrameM104clone.setWatermark(true);
        this.f84032t.d(audioFrameM104clone);
    }

    private byte[] s(short[] src) {
        int length = src.length;
        byte[] bArr = new byte[length << 1];
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = i11 * 2;
            short s11 = src[i11];
            bArr[i12] = (byte) s11;
            bArr[i12 + 1] = (byte) (s11 >> 8);
        }
        return bArr;
    }

    @Override // b50.c.a
    public void a(long updateTimeMs) {
        this.f84028p = updateTimeMs;
    }

    @Override // e50.a.InterfaceC0463a
    public void b(boolean disable) {
        b50.c cVar = this.f84014b;
        if (cVar != null) {
            cVar.b(disable);
        }
    }

    @Override // e50.a.InterfaceC0463a
    public void c(long recordTimeMs) {
        if (this.f84028p == 0) {
            this.f84028p = recordTimeMs;
        }
    }

    @Override // b50.c.a
    public void e(AudioFrame frame) {
        j(frame);
    }

    public void i(AudioFrame audioFrame) {
        long j11 = this.f84028p;
        if (j11 != 0 && this.f84017e && this.f84018f) {
            audioFrame.setTimestamp(j11);
            this.f84029q.offer(audioFrame);
            this.f84028p += (long) audioFrame.duration();
        }
    }

    public void k(float farValue) {
        b50.c cVar = this.f84014b;
        if (cVar != null) {
            cVar.g(farValue);
        }
    }

    public void l(boolean legacyDevice) {
        this.f84022j = legacyDevice;
    }

    public void m(boolean useAec) {
        this.f84018f = useAec;
    }

    public void n(boolean useHs) {
        this.f84020h = useHs;
    }

    public void o(boolean useNs) {
        this.f84019g = useNs;
    }

    public void p(boolean useMic) {
        this.f84021i = !useMic;
    }

    public void q() {
        if (this.f84016d) {
            return;
        }
        d.e("TPRecordInputEngine", "useSystemAlgo:" + this.f84021i);
        b50.c cVar = new b50.c(this.f84026n, this);
        this.f84014b = cVar;
        boolean z11 = true;
        if (this.f84017e && this.f84018f) {
            cVar.h(this.f84029q);
            this.f84014b.a(1);
        }
        if (!this.f84021i && this.f84019g) {
            this.f84014b.a(2);
        }
        if (this.f84021i && !this.f84025m) {
            this.f84014b.a(16);
        }
        if (this.f84022j) {
            this.f84014b.a(8);
            this.f84014b.c(1);
        } else if (this.f84017e && this.f84021i) {
            this.f84014b.a(4);
            this.f84014b.a(8);
            this.f84014b.d(0, true, true);
        } else if (this.f84020h) {
            this.f84014b.a(8);
        }
        this.f84014b.a(32);
        this.f84016d = true;
        b bVar = new b(this, null);
        this.f84015c = bVar;
        bVar.b(this.f84033u.submit(bVar));
        try {
            LinkedBlockingQueue<AudioFrame> linkedBlockingQueue = this.f84030r;
            if (this.f84021i) {
                z11 = false;
            }
            e50.a aVarL = e50.a.l(linkedBlockingQueue, z11, this);
            this.f84013a = aVarL;
            aVarL.n();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public void r() {
        e50.a aVar = this.f84013a;
        if (aVar != null) {
            aVar.o();
        }
        this.f84016d = false;
        b bVar = this.f84015c;
        if (bVar != null) {
            bVar.c();
        }
        b50.c cVar = this.f84014b;
        if (cVar != null) {
            cVar.f();
        }
    }

    public void t(boolean enable) {
        this.f84031s.set(enable);
    }

    public a(boolean isAecMode, int sampleRate, c callback) {
        this.f84018f = true;
        this.f84019g = true;
        this.f84020h = true;
        this.f84021i = false;
        this.f84022j = false;
        this.f84033u = Executors.newSingleThreadExecutor(new ThreadFactoryC0634a());
        this.f84017e = isAecMode;
        this.f84026n = sampleRate;
        this.f84032t = callback;
        short[] sArr = new short[512];
        Arrays.fill(sArr, (short) -1);
        this.f84027o = s(AudioProcessUtils.a(sArr, 512));
        this.f84031s = new AtomicBoolean(!isAecMode);
        this.f84028p = 0L;
        this.f84016d = false;
        this.f84029q = new LinkedBlockingQueue<>();
        this.f84030r = new LinkedBlockingQueue<>();
        boolean zIsAvailable = AcousticEchoCanceler.isAvailable();
        this.f84023k = zIsAvailable;
        boolean zIsAvailable2 = NoiseSuppressor.isAvailable();
        this.f84024l = zIsAvailable2;
        boolean zIsAvailable3 = AutomaticGainControl.isAvailable();
        this.f84025m = zIsAvailable3;
        d.e("TPRecordInputEngine", "systemAec: " + zIsAvailable + ", systemNs: " + zIsAvailable2 + ", systemAgc: " + zIsAvailable3);
    }
}
