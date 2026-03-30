package hl0;

import android.graphics.drawable.Drawable;
import androidx.core.graphics.drawable.WrappedDrawable;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: SkinCompatVersionUtils.java */
/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Class<?> f77459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Method f77460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Method f77461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Class<?> f77462d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Method f77463e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Method f77464f;

    static {
        try {
            f77462d = WrappedDrawable.class;
        } catch (ClassNotFoundException unused) {
            if (c.f77465a) {
                c.a("SkinCompatUtils", "hasWrappedDrawable = false");
            }
        }
        try {
            f77459a = Class.forName("androidx.core.graphics.drawable.DrawableWrapper");
        } catch (ClassNotFoundException unused2) {
            if (c.f77465a) {
                c.a("SkinCompatUtils", "hasDrawableWrapper = false");
            }
        }
    }

    public static Drawable a(Drawable drawable) {
        Class<?> cls = f77459a;
        if (cls != null) {
            if (f77460b == null) {
                try {
                    Method declaredMethod = cls.getDeclaredMethod("getWrappedDrawable", new Class[0]);
                    f77460b = declaredMethod;
                    declaredMethod.setAccessible(true);
                } catch (Exception unused) {
                    if (c.f77465a) {
                        c.a("SkinCompatUtils", "getV4DrawableWrapperWrappedDrawable No Such Method");
                    }
                }
            }
            Method method = f77460b;
            if (method != null) {
                try {
                    return (Drawable) method.invoke(drawable, new Object[0]);
                } catch (Exception e11) {
                    if (c.f77465a) {
                        c.a("SkinCompatUtils", "getV4DrawableWrapperWrappedDrawable invoke error: " + e11);
                    }
                }
            }
        }
        return drawable;
    }

    public static Drawable b(Drawable drawable) {
        Class<?> cls = f77462d;
        if (cls != null) {
            if (f77463e == null) {
                try {
                    Method declaredMethod = cls.getDeclaredMethod("getWrappedDrawable", new Class[0]);
                    f77463e = declaredMethod;
                    declaredMethod.setAccessible(true);
                } catch (Exception unused) {
                    if (c.f77465a) {
                        c.a("SkinCompatUtils", "getV4WrappedDrawableWrappedDrawable No Such Method");
                    }
                }
            }
            Method method = f77463e;
            if (method != null) {
                try {
                    return (Drawable) method.invoke(drawable, new Object[0]);
                } catch (Exception e11) {
                    if (c.f77465a) {
                        c.a("SkinCompatUtils", "getV4WrappedDrawableWrappedDrawable invoke error: " + e11);
                    }
                }
            }
        }
        return drawable;
    }

    public static boolean c(Drawable drawable) {
        Class<?> cls = f77459a;
        return cls != null && cls.isAssignableFrom(drawable.getClass());
    }

    public static boolean d(Drawable drawable) {
        Class<?> cls = f77462d;
        return cls != null && cls.isAssignableFrom(drawable.getClass());
    }

    public static void e(Drawable drawable, Drawable drawable2) {
        Class<?> cls = f77459a;
        if (cls != null) {
            if (f77461c == null) {
                try {
                    Method declaredMethod = cls.getDeclaredMethod("setWrappedDrawable", Drawable.class);
                    f77461c = declaredMethod;
                    declaredMethod.setAccessible(true);
                } catch (Exception unused) {
                    if (c.f77465a) {
                        c.a("SkinCompatUtils", "setV4DrawableWrapperWrappedDrawable No Such Method");
                    }
                }
            }
            Method method = f77461c;
            if (method != null) {
                try {
                    method.invoke(drawable, drawable2);
                } catch (Exception e11) {
                    if (c.f77465a) {
                        c.a("SkinCompatUtils", "setV4DrawableWrapperWrappedDrawable invoke error: " + e11);
                    }
                }
            }
        }
    }

    public static void f(Drawable drawable, Drawable drawable2) {
        Class<?> cls = f77462d;
        if (cls != null) {
            if (f77464f == null) {
                try {
                    Method declaredMethod = cls.getDeclaredMethod("setWrappedDrawable", Drawable.class);
                    f77464f = declaredMethod;
                    declaredMethod.setAccessible(true);
                } catch (Exception unused) {
                    if (c.f77465a) {
                        c.a("SkinCompatUtils", "setV4WrappedDrawableWrappedDrawable No Such Method");
                    }
                }
            }
            Method method = f77464f;
            if (method != null) {
                try {
                    method.invoke(drawable, drawable2);
                } catch (Exception e11) {
                    if (c.f77465a) {
                        c.a("SkinCompatUtils", "setV4WrappedDrawableWrappedDrawable invoke error: " + e11);
                    }
                }
            }
        }
    }
}
