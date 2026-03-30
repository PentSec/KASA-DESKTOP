package c0;

import android.os.Process;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: GlideExecutor.java */
/* JADX INFO: loaded from: classes.dex */
public final class a implements ExecutorService {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f1528b = TimeUnit.SECONDS.toMillis(10);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile int f1529c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f1530a;

    /* JADX INFO: renamed from: c0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GlideExecutor.java */
    public static final class C0039a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f1531a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f1532b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f1533c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NonNull
        private c f1534d = c.f1545d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f1535e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f1536f;

        C0039a(boolean z11) {
            this.f1531a = z11;
        }

        public a a() {
            if (TextUtils.isEmpty(this.f1535e)) {
                throw new IllegalArgumentException("Name must be non-null and non-empty, but given: " + this.f1535e);
            }
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(this.f1532b, this.f1533c, this.f1536f, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new b(this.f1535e, this.f1534d, this.f1531a));
            if (this.f1536f != 0) {
                threadPoolExecutor.allowCoreThreadTimeOut(true);
            }
            return new a(threadPoolExecutor);
        }

        public C0039a b(String str) {
            this.f1535e = str;
            return this;
        }

        public C0039a c(@IntRange(from = 1) int i11) {
            this.f1532b = i11;
            this.f1533c = i11;
            return this;
        }
    }

    /* JADX INFO: compiled from: GlideExecutor.java */
    private static final class b implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f1537a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final c f1538b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final boolean f1539c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f1540d;

        /* JADX INFO: renamed from: c0.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: GlideExecutor.java */
        class C0040a extends Thread {
            C0040a(Runnable runnable, String str) {
                super(runnable, str);
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(9);
                if (b.this.f1539c) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    super.run();
                } catch (Throwable th2) {
                    b.this.f1538b.a(th2);
                }
            }
        }

        b(String str, c cVar, boolean z11) {
            this.f1537a = str;
            this.f1538b = cVar;
            this.f1539c = z11;
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(@NonNull Runnable runnable) {
            C0040a c0040a;
            c0040a = new C0040a(runnable, "glide-" + this.f1537a + "-thread-" + this.f1540d);
            this.f1540d = this.f1540d + 1;
            return c0040a;
        }
    }

    @VisibleForTesting
    a(ExecutorService executorService) {
        this.f1530a = executorService;
    }

    public static int a() {
        if (f1529c == 0) {
            f1529c = Math.min(4, c0.b.a());
        }
        return f1529c;
    }

    public static C0039a b() {
        return new C0039a(true).c(a() >= 4 ? 2 : 1).b("animation");
    }

    public static a c() {
        return b().a();
    }

    public static C0039a d() {
        return new C0039a(true).c(1).b("disk-cache");
    }

    public static a e() {
        return d().a();
    }

    public static C0039a f() {
        return new C0039a(false).c(a()).b("source");
    }

    public static a g() {
        return f().a();
    }

    public static a h() {
        return new a(new ThreadPoolExecutor(0, Integer.MAX_VALUE, f1528b, TimeUnit.MILLISECONDS, new SynchronousQueue(), new b("source-unlimited", c.f1545d, false)));
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j11, @NonNull TimeUnit timeUnit) throws InterruptedException {
        return this.f1530a.awaitTermination(j11, timeUnit);
    }

    @Override // java.util.concurrent.Executor
    public void execute(@NonNull Runnable runnable) {
        this.f1530a.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public <T> List<Future<T>> invokeAll(@NonNull Collection<? extends Callable<T>> collection) throws InterruptedException {
        return this.f1530a.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public <T> T invokeAny(@NonNull Collection<? extends Callable<T>> collection) throws ExecutionException, InterruptedException {
        return (T) this.f1530a.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f1530a.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f1530a.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        this.f1530a.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public List<Runnable> shutdownNow() {
        return this.f1530a.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public Future<?> submit(@NonNull Runnable runnable) {
        return this.f1530a.submit(runnable);
    }

    public String toString() {
        return this.f1530a.toString();
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public <T> List<Future<T>> invokeAll(@NonNull Collection<? extends Callable<T>> collection, long j11, @NonNull TimeUnit timeUnit) throws InterruptedException {
        return this.f1530a.invokeAll(collection, j11, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(@NonNull Collection<? extends Callable<T>> collection, long j11, @NonNull TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return (T) this.f1530a.invokeAny(collection, j11, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    @NonNull
    public <T> Future<T> submit(@NonNull Runnable runnable, T t11) {
        return this.f1530a.submit(runnable, t11);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(@NonNull Callable<T> callable) {
        return this.f1530a.submit(callable);
    }

    /* JADX INFO: compiled from: GlideExecutor.java */
    public interface c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f1542a = new C0041a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f1543b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f1544c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f1545d;

        /* JADX INFO: compiled from: GlideExecutor.java */
        class b implements c {
            b() {
            }

            @Override // c0.a.c
            public void a(Throwable th2) {
                if (th2 == null || !Log.isLoggable("GlideExecutor", 6)) {
                    return;
                }
                Log.e("GlideExecutor", "Request threw uncaught throwable", th2);
            }
        }

        /* JADX INFO: renamed from: c0.a$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: GlideExecutor.java */
        class C0042c implements c {
            C0042c() {
            }

            @Override // c0.a.c
            public void a(Throwable th2) {
                if (th2 != null) {
                    throw new RuntimeException("Request threw uncaught throwable", th2);
                }
            }
        }

        static {
            b bVar = new b();
            f1543b = bVar;
            f1544c = new C0042c();
            f1545d = bVar;
        }

        void a(Throwable th2);

        /* JADX INFO: renamed from: c0.a$c$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: GlideExecutor.java */
        class C0041a implements c {
            C0041a() {
            }

            @Override // c0.a.c
            public void a(Throwable th2) {
            }
        }
    }
}
