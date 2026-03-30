package q;

import android.app.Application;
import android.content.Context;
import com.alibaba.android.arouter.exception.InitException;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.callback.NavigationCallback;
import com.alibaba.android.arouter.facade.template.ILogger;

/* JADX INFO: compiled from: ARouter.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile a f86819a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile boolean f86820b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static ILogger f86821c;

    private a() {
    }

    public static boolean b() {
        return b.h();
    }

    public static a d() {
        if (!f86820b) {
            throw new InitException("ARouter::Init::Invoke init(context) first!");
        }
        if (f86819a == null) {
            synchronized (a.class) {
                if (f86819a == null) {
                    f86819a = new a();
                }
            }
        }
        return f86819a;
    }

    public static void e(Application application) {
        if (f86820b) {
            return;
        }
        ILogger iLogger = b.f86822a;
        f86821c = iLogger;
        iLogger.info(ILogger.defaultTag, "ARouter init start.");
        f86820b = b.l(application);
        if (f86820b) {
            b.e();
        }
        b.f86822a.info(ILogger.defaultTag, "ARouter init over.");
    }

    public static synchronized void h() {
        b.o();
    }

    public static synchronized void i() {
        b.p();
    }

    public Postcard a(String str) {
        return b.k().f(str);
    }

    public synchronized void c() {
        b.i();
        f86820b = false;
    }

    public Object f(Context context, Postcard postcard, int i11, NavigationCallback navigationCallback) {
        return b.k().m(context, postcard, i11, navigationCallback);
    }

    public <T> T g(Class<? extends T> cls) {
        return (T) b.k().n(cls);
    }
}
