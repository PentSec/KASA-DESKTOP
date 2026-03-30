package na0;

import androidx.annotation.NonNull;
import androidx.work.WorkRequest;
import com.tplink.libtpappcommonmedia.bean.renderer.YUVBuffer;
import com.tplink.libtppanorama.PanoramaWrapper;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: PanoramaImpl.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f83265d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private double[] f83266e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private double[] f83267f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private e f83275n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private d f83277p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f83280s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Timer f83281t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Timer f83282u;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final AtomicBoolean f83276o = new AtomicBoolean(false);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f83278q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f83279r = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Long, Integer> f83262a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f83263b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f83264c = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f83268g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f83269h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f83270i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f83271j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final LinkedBlockingQueue<na0.b> f83272k = new LinkedBlockingQueue<>();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final PanoramaWrapper f83273l = new PanoramaWrapper();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final ExecutorService f83274m = Executors.newFixedThreadPool(1, new ThreadFactoryC0618a());

    /* JADX INFO: renamed from: na0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PanoramaImpl.java */
    class ThreadFactoryC0618a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f83283a = new AtomicInteger(0);

        ThreadFactoryC0618a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable r11) {
            Thread thread = new Thread(r11);
            thread.setName("Panorama-" + this.f83283a.incrementAndGet());
            return thread;
        }
    }

    /* JADX INFO: compiled from: PanoramaImpl.java */
    class b extends TimerTask {
        b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            a.this.x(-2, "panorama index timeout");
        }
    }

    /* JADX INFO: compiled from: PanoramaImpl.java */
    class c extends TimerTask {
        c() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            a.this.x(-1, "init timeout");
        }
    }

    /* JADX INFO: compiled from: PanoramaImpl.java */
    public interface d {
        void a(int errorCode, String msg);

        void b(int width, int height, int stride, float progress);

        void c(String imagePath, int angle, int width, int height, boolean isCapture);
    }

    /* JADX INFO: compiled from: PanoramaImpl.java */
    private class e implements Callable<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f83287a = true;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f83288b = false;

        public e() {
        }

        /* JADX WARN: Removed duplicated region for block: B:53:0x00fd A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:58:0x0000 A[SYNTHETIC] */
        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public java.lang.Boolean call() throws java.lang.Exception {
            /*
                Method dump skipped, instruction units count: 538
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: na0.a.e.call():java.lang.Boolean");
        }

        public void b() {
            this.f83288b = true;
            a.this.f83272k.offer(new na0.b(-1, null));
        }

        public void c() {
            this.f83287a = false;
            a.this.f83272k.offer(new na0.b(-1, null));
        }
    }

    private void F() {
        Timer timer = this.f83281t;
        if (timer != null) {
            timer.cancel();
            this.f83281t = null;
        }
        Timer timer2 = new Timer();
        this.f83281t = timer2;
        timer2.schedule(new c(), 60000L);
    }

    private void G() {
        Timer timer = this.f83282u;
        if (timer != null) {
            timer.cancel();
            this.f83282u = null;
        }
        Timer timer2 = new Timer();
        this.f83282u = timer2;
        timer2.schedule(new b(), WorkRequest.MIN_BACKOFF_MILLIS);
    }

    private void I() {
        Timer timer = this.f83281t;
        if (timer != null) {
            timer.cancel();
            this.f83281t = null;
        }
    }

    private void J() {
        Timer timer = this.f83282u;
        if (timer != null) {
            timer.cancel();
            this.f83282u = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t() {
        Iterator<na0.b> it = this.f83272k.iterator();
        while (it.hasNext()) {
            it.next().c();
        }
        this.f83272k.clear();
        this.f83263b = 0;
        this.f83264c = 0;
        this.f83271j = false;
        this.f83280s = null;
        this.f83262a.clear();
        this.f83273l.g();
        J();
    }

    public static void u(String srcPath, int dstHeight, String dstPath) {
        PanoramaWrapper.a(srcPath, dstHeight, dstPath);
    }

    private void v() {
        e eVar;
        if (this.f83276o.get() && (eVar = this.f83275n) != null) {
            eVar.b();
            this.f83275n = null;
        }
        this.f83276o.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float w(int index, int number) {
        if (number <= 0) {
            return 0.0f;
        }
        float f11 = ((index + 1) * 1.0f) / number;
        if (f11 >= 1.0f) {
            return 0.99f;
        }
        return f11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(int errorCode, String msg) {
        H();
        d dVar = this.f83277p;
        if (dVar != null) {
            dVar.a(errorCode, msg);
        }
    }

    public static float z(int angle, int x11, int width) {
        return PanoramaWrapper.e(angle, x11, width);
    }

    public void A(d callback) {
        this.f83277p = callback;
    }

    public void B(boolean capturePanoramic) {
        this.f83278q = capturePanoramic;
    }

    public void C(int panoramaNum, int angle, float fov, double[] k11, double[] d11, boolean legacyMode) {
        this.f83263b = panoramaNum;
        this.f83264c = angle;
        this.f83265d = fov;
        this.f83266e = k11;
        this.f83267f = d11;
        this.f83271j = legacyMode;
        this.f83268g = 0;
        this.f83269h = 0;
        this.f83270i = 0;
    }

    public void D(boolean enable) {
        this.f83279r = enable;
    }

    public void E() {
        if (!this.f83276o.get() || this.f83274m.isShutdown()) {
            this.f83276o.set(true);
            if (this.f83275n == null) {
                e eVar = new e();
                this.f83275n = eVar;
                this.f83274m.submit(eVar);
            }
            F();
        }
    }

    public void H() {
        e eVar;
        if (this.f83276o.get() && (eVar = this.f83275n) != null) {
            eVar.c();
            this.f83275n = null;
        }
        this.f83276o.set(false);
        I();
    }

    public void K(int index, long ptsUs) {
        if (this.f83276o.get()) {
            v70.d.c("PanoramaImpl", "store, index: " + index + ", ptsUs: " + ptsUs);
            this.f83262a.put(Long.valueOf(ptsUs), Integer.valueOf(index));
        }
    }

    public void s(YUVBuffer yuvBuffer) {
        Integer numRemove;
        if (this.f83276o.get() && (numRemove = this.f83262a.remove(Long.valueOf(yuvBuffer.presentationTimeUs))) != null) {
            I();
            if (this.f83263b <= 0 || this.f83264c <= 0 || this.f83266e == null || this.f83267f == null) {
                J();
                x(-1, "param is not init");
                return;
            }
            v70.d.c("PanoramaImpl", "prepare, index: " + numRemove + ", presentationTimeUs: " + yuvBuffer.presentationTimeUs);
            if (yuvBuffer.data != null && yuvBuffer.yuvStrides != null) {
                if (!this.f83273l.d() && !this.f83273l.c(this.f83265d, this.f83266e, this.f83267f, this.f83264c, this.f83263b, yuvBuffer.width, yuvBuffer.height, yuvBuffer.yuvStrides[0], yuvBuffer.frameFormat, this.f83271j)) {
                    J();
                    x(-1, "init failed");
                    return;
                } else {
                    ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(yuvBuffer.data.capacity());
                    PanoramaWrapper.b(yuvBuffer.data, byteBufferAllocateDirect);
                    this.f83272k.offer(new na0.b(numRemove.intValue(), byteBufferAllocateDirect));
                }
            }
            if (numRemove.intValue() != this.f83263b - 1) {
                G();
                return;
            }
            v70.d.c("PanoramaImpl", "start to flush index: " + numRemove + " number: " + this.f83263b);
            J();
            v();
        }
    }

    public boolean y() {
        return this.f83276o.get();
    }
}
