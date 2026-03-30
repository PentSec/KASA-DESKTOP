package if0;

import df0.c;
import df0.e;
import df0.g;
import df0.l;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.exceptions.OnErrorNotImplementedException;
import io.reactivex.exceptions.UndeliverableException;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.Callable;
import uk0.b;
import ze0.h;
import ze0.m;
import ze0.n;
import ze0.q;
import ze0.v;
import ze0.w;
import ze0.x;
import ze0.z;

/* JADX INFO: compiled from: RxJavaPlugins.java */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static volatile g<? super Throwable> f78265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static volatile l<? super Runnable, ? extends Runnable> f78266b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static volatile l<? super Callable<w>, ? extends w> f78267c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static volatile l<? super Callable<w>, ? extends w> f78268d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static volatile l<? super Callable<w>, ? extends w> f78269e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static volatile l<? super Callable<w>, ? extends w> f78270f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static volatile l<? super w, ? extends w> f78271g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static volatile l<? super w, ? extends w> f78272h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static volatile l<? super w, ? extends w> f78273i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static volatile l<? super w, ? extends w> f78274j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static volatile l<? super h, ? extends h> f78275k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static volatile l<? super q, ? extends q> f78276l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static volatile l<? super m, ? extends m> f78277m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static volatile l<? super x, ? extends x> f78278n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static volatile l<? super ze0.a, ? extends ze0.a> f78279o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static volatile c<? super h, ? super b, ? extends b> f78280p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static volatile c<? super m, ? super n, ? extends n> f78281q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static volatile c<? super q, ? super v, ? extends v> f78282r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static volatile c<? super x, ? super z, ? extends z> f78283s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static volatile c<? super ze0.a, ? super ze0.c, ? extends ze0.c> f78284t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static volatile e f78285u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static volatile boolean f78286v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static volatile boolean f78287w;

    public static <T> z<? super T> A(x<T> xVar, z<? super T> zVar) {
        c<? super x, ? super z, ? extends z> cVar = f78283s;
        return cVar != null ? (z) a(cVar, xVar, zVar) : zVar;
    }

    public static void B(g<? super Throwable> gVar) {
        if (f78286v) {
            throw new IllegalStateException("Plugins can't be changed anymore");
        }
        f78265a = gVar;
    }

    static void C(Throwable th2) {
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th2);
    }

    static <T, U, R> R a(c<T, U, R> cVar, T t11, U u11) {
        try {
            return cVar.apply(t11, u11);
        } catch (Throwable th2) {
            throw ExceptionHelper.e(th2);
        }
    }

    static <T, R> R b(l<T, R> lVar, T t11) {
        try {
            return lVar.apply(t11);
        } catch (Throwable th2) {
            throw ExceptionHelper.e(th2);
        }
    }

    static w c(l<? super Callable<w>, ? extends w> lVar, Callable<w> callable) {
        return (w) ff0.a.e(b(lVar, callable), "Scheduler Callable result can't be null");
    }

    static w d(Callable<w> callable) {
        try {
            return (w) ff0.a.e(callable.call(), "Scheduler Callable result can't be null");
        } catch (Throwable th2) {
            throw ExceptionHelper.e(th2);
        }
    }

    public static w e(Callable<w> callable) {
        ff0.a.e(callable, "Scheduler Callable can't be null");
        l<? super Callable<w>, ? extends w> lVar = f78267c;
        return lVar == null ? d(callable) : c(lVar, callable);
    }

    public static w f(Callable<w> callable) {
        ff0.a.e(callable, "Scheduler Callable can't be null");
        l<? super Callable<w>, ? extends w> lVar = f78269e;
        return lVar == null ? d(callable) : c(lVar, callable);
    }

    public static w g(Callable<w> callable) {
        ff0.a.e(callable, "Scheduler Callable can't be null");
        l<? super Callable<w>, ? extends w> lVar = f78270f;
        return lVar == null ? d(callable) : c(lVar, callable);
    }

    public static w h(Callable<w> callable) {
        ff0.a.e(callable, "Scheduler Callable can't be null");
        l<? super Callable<w>, ? extends w> lVar = f78268d;
        return lVar == null ? d(callable) : c(lVar, callable);
    }

    static boolean i(Throwable th2) {
        return (th2 instanceof OnErrorNotImplementedException) || (th2 instanceof MissingBackpressureException) || (th2 instanceof IllegalStateException) || (th2 instanceof NullPointerException) || (th2 instanceof IllegalArgumentException) || (th2 instanceof CompositeException);
    }

    public static boolean j() {
        return f78287w;
    }

    public static ze0.a k(ze0.a aVar) {
        l<? super ze0.a, ? extends ze0.a> lVar = f78279o;
        return lVar != null ? (ze0.a) b(lVar, aVar) : aVar;
    }

    public static <T> h<T> l(h<T> hVar) {
        l<? super h, ? extends h> lVar = f78275k;
        return lVar != null ? (h) b(lVar, hVar) : hVar;
    }

    public static <T> m<T> m(m<T> mVar) {
        l<? super m, ? extends m> lVar = f78277m;
        return lVar != null ? (m) b(lVar, mVar) : mVar;
    }

    public static <T> q<T> n(q<T> qVar) {
        l<? super q, ? extends q> lVar = f78276l;
        return lVar != null ? (q) b(lVar, qVar) : qVar;
    }

    public static <T> x<T> o(x<T> xVar) {
        l<? super x, ? extends x> lVar = f78278n;
        return lVar != null ? (x) b(lVar, xVar) : xVar;
    }

    public static boolean p() {
        e eVar = f78285u;
        if (eVar == null) {
            return false;
        }
        try {
            return eVar.a();
        } catch (Throwable th2) {
            throw ExceptionHelper.e(th2);
        }
    }

    public static w q(w wVar) {
        l<? super w, ? extends w> lVar = f78271g;
        return lVar == null ? wVar : (w) b(lVar, wVar);
    }

    public static void r(Throwable th2) {
        g<? super Throwable> gVar = f78265a;
        if (th2 == null) {
            th2 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        } else if (!i(th2)) {
            th2 = new UndeliverableException(th2);
        }
        if (gVar != null) {
            try {
                gVar.accept(th2);
                return;
            } catch (Throwable th3) {
                th3.printStackTrace();
                C(th3);
            }
        }
        th2.printStackTrace();
        C(th2);
    }

    public static w s(w wVar) {
        l<? super w, ? extends w> lVar = f78273i;
        return lVar == null ? wVar : (w) b(lVar, wVar);
    }

    public static w t(w wVar) {
        l<? super w, ? extends w> lVar = f78274j;
        return lVar == null ? wVar : (w) b(lVar, wVar);
    }

    public static Runnable u(Runnable runnable) {
        ff0.a.e(runnable, "run is null");
        l<? super Runnable, ? extends Runnable> lVar = f78266b;
        return lVar == null ? runnable : (Runnable) b(lVar, runnable);
    }

    public static w v(w wVar) {
        l<? super w, ? extends w> lVar = f78272h;
        return lVar == null ? wVar : (w) b(lVar, wVar);
    }

    public static <T> b<? super T> w(h<T> hVar, b<? super T> bVar) {
        c<? super h, ? super b, ? extends b> cVar = f78280p;
        return cVar != null ? (b) a(cVar, hVar, bVar) : bVar;
    }

    public static ze0.c x(ze0.a aVar, ze0.c cVar) {
        c<? super ze0.a, ? super ze0.c, ? extends ze0.c> cVar2 = f78284t;
        return cVar2 != null ? (ze0.c) a(cVar2, aVar, cVar) : cVar;
    }

    public static <T> n<? super T> y(m<T> mVar, n<? super T> nVar) {
        c<? super m, ? super n, ? extends n> cVar = f78281q;
        return cVar != null ? (n) a(cVar, mVar, nVar) : nVar;
    }

    public static <T> v<? super T> z(q<T> qVar, v<? super T> vVar) {
        c<? super q, ? super v, ? extends v> cVar = f78282r;
        return cVar != null ? (v) a(cVar, qVar, vVar) : vVar;
    }
}
