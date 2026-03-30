package g7;

import androidx.annotation.NonNull;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: DispatcherExecutors.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f76377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f76378b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f76379c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final BlockingQueue<Runnable> f76380d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final b f76381e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final RejectedExecutionHandler f76382f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ThreadPoolExecutor f76383g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final ExecutorService f76384h;

    /* JADX INFO: renamed from: g7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DispatcherExecutors.java */
    class RejectedExecutionHandlerC0497a implements RejectedExecutionHandler {
        RejectedExecutionHandlerC0497a() {
        }

        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            i7.a.b("DispatcherExecutors", "Rejected Execution: " + runnable.getClass().getSimpleName());
            Executors.newCachedThreadPool().execute(runnable);
        }
    }

    /* JADX INFO: compiled from: DispatcherExecutors.java */
    private static class b implements ThreadFactory {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final AtomicInteger f76385d = new AtomicInteger(1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ThreadGroup f76386a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AtomicInteger f76387b = new AtomicInteger(1);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f76388c;

        b() {
            SecurityManager securityManager = System.getSecurityManager();
            this.f76386a = securityManager != null ? securityManager.getThreadGroup() : Thread.currentThread().getThreadGroup();
            this.f76388c = "TaskDispatcherPool-" + f76385d.getAndIncrement() + "-Thread-";
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(this.f76386a, runnable, this.f76388c + this.f76387b.getAndIncrement(), 0L);
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            if (thread.getPriority() != 5) {
                thread.setPriority(5);
            }
            return thread;
        }
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f76377a = iAvailableProcessors;
        int i11 = iAvailableProcessors + 1;
        f76378b = i11;
        f76379c = i11;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        f76380d = linkedBlockingQueue;
        b bVar = new b();
        f76381e = bVar;
        RejectedExecutionHandlerC0497a rejectedExecutionHandlerC0497a = new RejectedExecutionHandlerC0497a();
        f76382f = rejectedExecutionHandlerC0497a;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i11, i11, 5L, TimeUnit.SECONDS, linkedBlockingQueue, bVar, rejectedExecutionHandlerC0497a);
        f76383g = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f76384h = Executors.newCachedThreadPool(bVar);
    }

    @NonNull
    public static ThreadPoolExecutor a() {
        return f76383g;
    }

    @NonNull
    public static ExecutorService b() {
        return f76384h;
    }
}
