package b4;

import java.lang.reflect.AccessibleObject;

/* JADX INFO: compiled from: ReflectionAccessor.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final b f1000a;

    static {
        f1000a = com.google.gson.internal.c.c() < 9 ? new a() : new c();
    }

    public static b a() {
        return f1000a;
    }

    public abstract void b(AccessibleObject accessibleObject);
}
