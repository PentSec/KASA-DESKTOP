package l70;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import ze0.w;

/* JADX INFO: compiled from: AndroidScheduler.java */
/* JADX INFO: loaded from: classes6.dex */
public class b implements Executor {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static b f81739c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f81741b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w f81740a = jf0.a.b(this);

    private b() {
    }

    public static synchronized w a() {
        if (f81739c == null) {
            f81739c = new b();
        }
        return f81739c.f81740a;
    }

    @Override // java.util.concurrent.Executor
    public void execute(@NonNull Runnable runnable) {
        this.f81741b.post(runnable);
    }
}
