package pn;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: ActivityResultBus.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends ve0.c {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static b f86730u;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Handler f86731t = new Handler(Looper.getMainLooper());

    /* JADX INFO: compiled from: ActivityResultBus.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f86732a;

        a(Object obj) {
            this.f86732a = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.u().i(this.f86732a);
        }
    }

    public static b u() {
        if (f86730u == null) {
            f86730u = new b();
        }
        return f86730u;
    }

    public void v(Object obj) {
        this.f86731t.post(new a(obj));
    }
}
