package ve0;

import android.util.Log;
import de.greenrobot.event.EventBusException;
import de.greenrobot.event.ThreadMode;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: SubscriberMethodFinder.java */
/* JADX INFO: loaded from: classes7.dex */
class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<String, List<j>> f91461b = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, Class<?>> f91462a = new ConcurrentHashMap();

    k(List<Class<?>> list) {
        if (list != null) {
            for (Class<?> cls : list) {
                this.f91462a.put(cls, cls);
            }
        }
    }

    List<j> a(Class<?> cls) {
        List<j> list;
        ThreadMode threadMode;
        String name = cls.getName();
        Map<String, List<j>> map = f91461b;
        synchronized (map) {
            list = map.get(name);
        }
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        StringBuilder sb2 = new StringBuilder();
        for (Class<?> superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
            String name2 = superclass.getName();
            if (name2.startsWith("java.") || name2.startsWith("javax.") || name2.startsWith("android.")) {
                break;
            }
            for (Method method : superclass.getDeclaredMethods()) {
                String name3 = method.getName();
                if (name3.startsWith("onEvent")) {
                    int modifiers = method.getModifiers();
                    if ((modifiers & 1) != 0 && (modifiers & 5192) == 0) {
                        Class<?>[] parameterTypes = method.getParameterTypes();
                        if (parameterTypes.length == 1) {
                            String strSubstring = name3.substring(7);
                            if (strSubstring.length() == 0) {
                                threadMode = ThreadMode.PostThread;
                            } else if (strSubstring.equals("MainThread")) {
                                threadMode = ThreadMode.MainThread;
                            } else if (strSubstring.equals("BackgroundThread")) {
                                threadMode = ThreadMode.BackgroundThread;
                            } else if (strSubstring.equals("Async")) {
                                threadMode = ThreadMode.Async;
                            } else if (!this.f91462a.containsKey(superclass)) {
                                throw new EventBusException("Illegal onEvent method, check for typos: " + method);
                            }
                            Class<?> cls2 = parameterTypes[0];
                            sb2.setLength(0);
                            sb2.append(name3);
                            sb2.append('>');
                            sb2.append(cls2.getName());
                            if (hashSet.add(sb2.toString())) {
                                arrayList.add(new j(method, threadMode, cls2));
                            }
                        } else {
                            continue;
                        }
                    } else if (!this.f91462a.containsKey(superclass)) {
                        Log.d(c.f91405p, "Skipping method (not public, static or abstract): " + superclass + "." + name3);
                    }
                }
            }
        }
        if (!arrayList.isEmpty()) {
            Map<String, List<j>> map2 = f91461b;
            synchronized (map2) {
                map2.put(name, arrayList);
            }
            return arrayList;
        }
        throw new EventBusException("Subscriber " + cls + " has no public methods called onEvent");
    }
}
