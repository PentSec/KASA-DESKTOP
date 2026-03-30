package h6;

import i6.g;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: ThreadUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g f77046a = i6.d.e(d.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Method f77047b;

    static {
        Method method;
        try {
            method = Thread.class.getMethod("holdsLock", Object.class);
        } catch (NoSuchMethodException unused) {
            method = null;
        }
        f77047b = method;
    }

    private d() {
    }

    public static Boolean a(Object obj) {
        try {
            Method method = f77047b;
            if (method == null) {
                return null;
            }
            return (Boolean) method.invoke(null, obj);
        } catch (Exception e11) {
            g gVar = f77046a;
            i6.c cVar = i6.c.f77862g;
            if (gVar.f(cVar)) {
                gVar.i(cVar, "An Exception occurred while trying to call Thread.holdsLock( ... ) reflectively.", e11);
            }
            return null;
        }
    }
}
