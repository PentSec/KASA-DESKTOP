package b4;

import com.google.gson.JsonIOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: UnsafeReflectionAccessor.java */
/* JADX INFO: loaded from: classes2.dex */
final class c extends b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Class f1001d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f1002b = d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Field f1003c = c();

    c() {
    }

    private static Field c() {
        try {
            return AccessibleObject.class.getDeclaredField("override");
        } catch (NoSuchFieldException unused) {
            return null;
        }
    }

    private static Object d() {
        try {
            Class<?> cls = Class.forName("sun.misc.Unsafe");
            f1001d = cls;
            Field declaredField = cls.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            return declaredField.get(null);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // b4.b
    public void b(AccessibleObject accessibleObject) {
        if (e(accessibleObject)) {
            return;
        }
        try {
            accessibleObject.setAccessible(true);
        } catch (SecurityException e11) {
            throw new JsonIOException("Gson couldn't modify fields for " + accessibleObject + "\nand sun.misc.Unsafe not found.\nEither write a custom type adapter, or make fields accessible, or include sun.misc.Unsafe.", e11);
        }
    }

    boolean e(AccessibleObject accessibleObject) {
        if (this.f1002b != null && this.f1003c != null) {
            try {
                f1001d.getMethod("putBoolean", Object.class, Long.TYPE, Boolean.TYPE).invoke(this.f1002b, accessibleObject, Long.valueOf(((Long) f1001d.getMethod("objectFieldOffset", Field.class).invoke(this.f1002b, this.f1003c)).longValue()), Boolean.TRUE);
                return true;
            } catch (Exception unused) {
            }
        }
        return false;
    }
}
