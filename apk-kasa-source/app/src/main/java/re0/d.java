package re0;

import android.os.IBinder;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: FlashlightManager.java */
/* JADX INFO: loaded from: classes4.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f88041a = "d";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f88042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Method f88043c;

    static {
        String simpleName = d.class.getSimpleName();
        Object objB = b();
        f88042b = objB;
        f88043c = c(objB);
        if (objB == null) {
            Log.v(simpleName, "This device does supports control of a flashlight");
        } else {
            Log.v(simpleName, "This device does not support control of a flashlight");
        }
    }

    private d() {
    }

    static void a() {
        g(false);
    }

    private static Object b() {
        Method methodF;
        Object objD;
        Class<?> clsE;
        Method methodF2;
        Class<?> clsE2 = e("android.os.ServiceManager");
        if (clsE2 == null || (methodF = f(clsE2, "getService", String.class)) == null || (objD = d(methodF, null, "hardware")) == null || (clsE = e("android.os.IHardwareService$Stub")) == null || (methodF2 = f(clsE, "asInterface", IBinder.class)) == null) {
            return null;
        }
        return d(methodF2, null, objD);
    }

    private static Method c(Object obj) {
        if (obj == null) {
            return null;
        }
        return f(obj.getClass(), "setFlashlightEnabled", Boolean.TYPE);
    }

    private static Object d(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e11) {
            Log.w(f88041a, "Unexpected error while invoking " + method, e11);
            return null;
        } catch (RuntimeException e12) {
            Log.w(f88041a, "Unexpected error while invoking " + method, e12);
            return null;
        } catch (InvocationTargetException e13) {
            Log.w(f88041a, "Unexpected error while invoking " + method, e13.getCause());
            return null;
        }
    }

    private static Class<?> e(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (RuntimeException e11) {
            Log.w(f88041a, "Unexpected error while finding class " + str, e11);
            return null;
        }
    }

    private static Method f(Class<?> cls, String str, Class<?>... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException unused) {
            return null;
        } catch (RuntimeException e11) {
            Log.w(f88041a, "Unexpected error while finding method " + str, e11);
            return null;
        }
    }

    private static void g(boolean z11) {
        Object obj = f88042b;
        if (obj != null) {
            d(f88043c, obj, Boolean.valueOf(z11));
        }
    }
}
