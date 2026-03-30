package af0;

import df0.l;
import java.util.concurrent.Callable;
import ze0.w;

/* JADX INFO: compiled from: RxAndroidPlugins.java */
/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile l<Callable<w>, w> f417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile l<w, w> f418b;

    static <T, R> R a(l<T, R> lVar, T t11) {
        try {
            return lVar.apply(t11);
        } catch (Throwable th2) {
            throw io.reactivex.exceptions.a.a(th2);
        }
    }

    static w b(l<Callable<w>, w> lVar, Callable<w> callable) {
        w wVar = (w) a(lVar, callable);
        if (wVar != null) {
            return wVar;
        }
        throw new NullPointerException("Scheduler Callable returned null");
    }

    static w c(Callable<w> callable) {
        try {
            w wVarCall = callable.call();
            if (wVarCall != null) {
                return wVarCall;
            }
            throw new NullPointerException("Scheduler Callable returned null");
        } catch (Throwable th2) {
            throw io.reactivex.exceptions.a.a(th2);
        }
    }

    public static w d(Callable<w> callable) {
        if (callable == null) {
            throw new NullPointerException("scheduler == null");
        }
        l<Callable<w>, w> lVar = f417a;
        return lVar == null ? c(callable) : b(lVar, callable);
    }

    public static w e(w wVar) {
        if (wVar == null) {
            throw new NullPointerException("scheduler == null");
        }
        l<w, w> lVar = f418b;
        return lVar == null ? wVar : (w) a(lVar, wVar);
    }
}
