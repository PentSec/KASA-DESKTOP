package bf0;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Callable;
import ze0.w;

/* JADX INFO: compiled from: AndroidSchedulers.java */
/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final w f1256a = af0.a.d(new CallableC0032a());

    /* JADX INFO: renamed from: bf0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AndroidSchedulers.java */
    static class CallableC0032a implements Callable<w> {
        CallableC0032a() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public w call() throws Exception {
            return b.f1257a;
        }
    }

    /* JADX INFO: compiled from: AndroidSchedulers.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final w f1257a = new bf0.b(new Handler(Looper.getMainLooper()), false);
    }

    public static w a() {
        return af0.a.e(f1256a);
    }
}
