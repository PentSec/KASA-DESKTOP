package db0;

import android.util.Log;
import androidx.annotation.NonNull;
import com.tplink.libtpappcommonmedia.bean.DeviceModel;
import com.tplink.libtpstreampreconnect.bean.BaseConnection;
import fb0.e;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: ConnectionManager.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ExecutorService f74585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ExecutorService f74586b;

    /* JADX INFO: renamed from: db0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ConnectionManager.java */
    class ThreadFactoryC0445a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f74587a = new AtomicInteger(0);

        ThreadFactoryC0445a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable r11) {
            Thread thread = new Thread(r11);
            thread.setName("pool-createConn-" + this.f74587a.incrementAndGet());
            return thread;
        }
    }

    /* JADX INFO: compiled from: ConnectionManager.java */
    class b implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f74589a = new AtomicInteger(0);

        b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(@NonNull Runnable r11) {
            Thread thread = new Thread(r11);
            thread.setName("pool-destroyConn-" + this.f74589a.incrementAndGet());
            return thread;
        }
    }

    /* JADX INFO: compiled from: ConnectionManager.java */
    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f74591a;

        c(final int val$connectionPortId) {
            this.f74591a = val$connectionPortId;
        }

        @Override // java.lang.Runnable
        public void run() {
            v70.d.e("ConnectionManager", "destroy " + this.f74591a);
            db0.d.d(this.f74591a);
        }
    }

    /* JADX INFO: compiled from: ConnectionManager.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static a f74593a = new a(null);
    }

    /* synthetic */ a(ThreadFactoryC0445a threadFactoryC0445a) {
        this();
    }

    public static a d() {
        return d.f74593a;
    }

    public void a(BaseConnection connection, eb0.a callback) {
        try {
            this.f74585a.submit(connection.isRelayPreConnection() ? new fb0.d(connection, callback) : connection.getConnectionType() == 256 ? new fb0.c(connection, callback) : connection.getConnectionType() == 17 ? new e(connection, callback) : new fb0.d(connection, callback));
        } catch (OutOfMemoryError e11) {
            if (connection.isRelayPreConnection()) {
                callback.b(null);
            }
            v70.d.e("ConnectionManager", Log.getStackTraceString(e11));
        }
    }

    public void b(final int connectionPortId, final DeviceModel deviceModel) {
        if (connectionPortId >= 0) {
            this.f74586b.submit(new c(connectionPortId));
        }
    }

    public int c(int connectionPortId) {
        return db0.d.e(connectionPortId);
    }

    public void e(int connectionPortId, o90.a callback) {
        db0.d.x(connectionPortId, callback);
    }

    private a() {
        this.f74585a = Executors.newCachedThreadPool(new ThreadFactoryC0445a());
        this.f74586b = Executors.newCachedThreadPool(new b());
    }
}
