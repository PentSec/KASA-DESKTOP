package sg0;

import java.util.HashMap;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: BeansAccessConfig.java */
/* JADX INFO: loaded from: classes8.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static HashMap<Class<?>, LinkedHashSet<Class<?>>> f88958a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static HashMap<Class<?>, HashMap<String, String>> f88959b = new HashMap<>();

    static {
        a(Object.class, h.class);
        a(Object.class, g.class);
    }

    public static void a(Class<?> cls, Class<?> cls2) {
        synchronized (f88958a) {
            LinkedHashSet<Class<?>> linkedHashSet = f88958a.get(cls);
            if (linkedHashSet == null) {
                linkedHashSet = new LinkedHashSet<>();
                f88958a.put(cls, linkedHashSet);
            }
            linkedHashSet.add(cls2);
        }
    }
}
