package ve0;

import android.os.Looper;
import android.util.Log;
import de.greenrobot.event.EventBusException;
import de.greenrobot.event.ThreadMode;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: EventBus.java */
/* JADX INFO: loaded from: classes7.dex */
public class c {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static String f91405p = "Event";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static volatile c f91406q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final d f91407r = new d();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final Map<Class<?>, List<Class<?>>> f91408s = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, CopyOnWriteArrayList<l>> f91409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Object, List<Class<?>>> f91410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Class<?>, Object> f91411c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ThreadLocal<C0769c> f91412d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e f91413e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ve0.b f91414f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ve0.a f91415g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final k f91416h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ExecutorService f91417i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f91418j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f91419k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f91420l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f91421m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f91422n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f91423o;

    /* JADX INFO: compiled from: EventBus.java */
    class a extends ThreadLocal<C0769c> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C0769c initialValue() {
            return new C0769c();
        }
    }

    /* JADX INFO: compiled from: EventBus.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f91425a;

        static {
            int[] iArr = new int[ThreadMode.values().length];
            f91425a = iArr;
            try {
                iArr[ThreadMode.PostThread.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f91425a[ThreadMode.MainThread.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f91425a[ThreadMode.BackgroundThread.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f91425a[ThreadMode.Async.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: ve0.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EventBus.java */
    static final class C0769c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List<Object> f91426a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f91427b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f91428c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        l f91429d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f91430e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f91431f;

        C0769c() {
        }
    }

    public c() {
        this(f91407r);
    }

    static void a(List<Class<?>> list, Class<?>[] clsArr) {
        for (Class<?> cls : clsArr) {
            if (!list.contains(cls)) {
                list.add(cls);
                a(list, cls.getInterfaces());
            }
        }
    }

    public static c b() {
        if (f91406q == null) {
            synchronized (c.class) {
                if (f91406q == null) {
                    f91406q = new c();
                }
            }
        }
        return f91406q;
    }

    private void d(l lVar, Object obj, Throwable th2) {
        if (!(obj instanceof i)) {
            if (this.f91418j) {
                throw new EventBusException("Invoking subscriber failed", th2);
            }
            if (this.f91419k) {
                Log.e(f91405p, "Could not dispatch event: " + obj.getClass() + " to subscribing class " + lVar.f91463a.getClass(), th2);
            }
            if (this.f91421m) {
                i(new i(this, th2, obj, lVar.f91463a));
                return;
            }
            return;
        }
        if (this.f91419k) {
            Log.e(f91405p, "SubscriberExceptionEvent subscriber " + lVar.f91463a.getClass() + " threw an exception", th2);
            i iVar = (i) obj;
            Log.e(f91405p, "Initial event " + iVar.f91455c + " caused exception in " + iVar.f91456d, iVar.f91454b);
        }
    }

    private List<Class<?>> h(Class<?> cls) {
        List<Class<?>> arrayList;
        Map<Class<?>, List<Class<?>>> map = f91408s;
        synchronized (map) {
            arrayList = map.get(cls);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                for (Class<?> superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
                    arrayList.add(superclass);
                    a(arrayList, superclass.getInterfaces());
                }
                f91408s.put(cls, arrayList);
            }
        }
        return arrayList;
    }

    private void j(Object obj, C0769c c0769c) throws Error {
        boolean zK;
        Class<?> cls = obj.getClass();
        if (this.f91423o) {
            List<Class<?>> listH = h(cls);
            int size = listH.size();
            zK = false;
            for (int i11 = 0; i11 < size; i11++) {
                zK |= k(obj, c0769c, listH.get(i11));
            }
        } else {
            zK = k(obj, c0769c, cls);
        }
        if (zK) {
            return;
        }
        if (this.f91420l) {
            Log.d(f91405p, "No subscribers registered for event " + cls);
        }
        if (!this.f91422n || cls == f.class || cls == i.class) {
            return;
        }
        i(new f(this, obj));
    }

    private boolean k(Object obj, C0769c c0769c, Class<?> cls) {
        CopyOnWriteArrayList<l> copyOnWriteArrayList;
        synchronized (this) {
            copyOnWriteArrayList = this.f91409a.get(cls);
        }
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        for (l lVar : copyOnWriteArrayList) {
            c0769c.f91430e = obj;
            c0769c.f91429d = lVar;
            try {
                m(lVar, obj, c0769c.f91428c);
                if (c0769c.f91431f) {
                    return true;
                }
            } finally {
                c0769c.f91430e = null;
                c0769c.f91429d = null;
                c0769c.f91431f = false;
            }
        }
        return true;
    }

    private void m(l lVar, Object obj, boolean z11) {
        int i11 = b.f91425a[lVar.f91464b.f91458b.ordinal()];
        if (i11 == 1) {
            f(lVar, obj);
            return;
        }
        if (i11 == 2) {
            if (z11) {
                f(lVar, obj);
                return;
            } else {
                this.f91413e.a(lVar, obj);
                return;
            }
        }
        if (i11 == 3) {
            if (z11) {
                this.f91414f.a(lVar, obj);
                return;
            } else {
                f(lVar, obj);
                return;
            }
        }
        if (i11 == 4) {
            this.f91415g.a(lVar, obj);
            return;
        }
        throw new IllegalStateException("Unknown thread mode: " + lVar.f91464b.f91458b);
    }

    private synchronized void o(Object obj, boolean z11, int i11) {
        Iterator<j> it = this.f91416h.a(obj.getClass()).iterator();
        while (it.hasNext()) {
            r(obj, it.next(), z11, i11);
        }
    }

    private void r(Object obj, j jVar, boolean z11, int i11) {
        Object obj2;
        Class<?> cls = jVar.f91459c;
        CopyOnWriteArrayList<l> copyOnWriteArrayList = this.f91409a.get(cls);
        l lVar = new l(obj, jVar, i11);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            this.f91409a.put(cls, copyOnWriteArrayList);
        } else if (copyOnWriteArrayList.contains(lVar)) {
            throw new EventBusException("Subscriber " + obj.getClass() + " already registered to event " + cls);
        }
        int size = copyOnWriteArrayList.size();
        for (int i12 = 0; i12 <= size; i12++) {
            if (i12 == size || lVar.f91465c > copyOnWriteArrayList.get(i12).f91465c) {
                copyOnWriteArrayList.add(i12, lVar);
                break;
            }
        }
        List<Class<?>> arrayList = this.f91410b.get(obj);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.f91410b.put(obj, arrayList);
        }
        arrayList.add(cls);
        if (z11) {
            synchronized (this.f91411c) {
                obj2 = this.f91411c.get(cls);
            }
            if (obj2 != null) {
                m(lVar, obj2, Looper.getMainLooper() == Looper.myLooper());
            }
        }
    }

    private void t(Object obj, Class<?> cls) {
        CopyOnWriteArrayList<l> copyOnWriteArrayList = this.f91409a.get(cls);
        if (copyOnWriteArrayList != null) {
            int size = copyOnWriteArrayList.size();
            int i11 = 0;
            while (i11 < size) {
                l lVar = copyOnWriteArrayList.get(i11);
                if (lVar.f91463a == obj) {
                    lVar.f91466d = false;
                    copyOnWriteArrayList.remove(i11);
                    i11--;
                    size--;
                }
                i11++;
            }
        }
    }

    ExecutorService c() {
        return this.f91417i;
    }

    void e(g gVar) {
        Object obj = gVar.f91448a;
        l lVar = gVar.f91449b;
        g.b(gVar);
        if (lVar.f91466d) {
            f(lVar, obj);
        }
    }

    void f(l lVar, Object obj) {
        try {
            lVar.f91464b.f91457a.invoke(lVar.f91463a, obj);
        } catch (IllegalAccessException e11) {
            throw new IllegalStateException("Unexpected exception", e11);
        } catch (InvocationTargetException e12) {
            d(lVar, obj, e12.getCause());
        }
    }

    public synchronized boolean g(Object obj) {
        return this.f91410b.containsKey(obj);
    }

    public void i(Object obj) {
        C0769c c0769c = this.f91412d.get();
        List<Object> list = c0769c.f91426a;
        list.add(obj);
        if (c0769c.f91427b) {
            return;
        }
        c0769c.f91428c = Looper.getMainLooper() == Looper.myLooper();
        c0769c.f91427b = true;
        if (c0769c.f91431f) {
            throw new EventBusException("Internal error. Abort state was not reset");
        }
        while (!list.isEmpty()) {
            try {
                j(list.remove(0), c0769c);
            } finally {
                c0769c.f91427b = false;
                c0769c.f91428c = false;
            }
        }
    }

    public void l(Object obj) {
        synchronized (this.f91411c) {
            this.f91411c.put(obj.getClass(), obj);
        }
        i(obj);
    }

    public void n(Object obj) {
        o(obj, false, 0);
    }

    public void p(Object obj) {
        o(obj, true, 0);
    }

    public <T> T q(Class<T> cls) {
        T tCast;
        synchronized (this.f91411c) {
            tCast = cls.cast(this.f91411c.remove(cls));
        }
        return tCast;
    }

    public synchronized void s(Object obj) {
        List<Class<?>> list = this.f91410b.get(obj);
        if (list != null) {
            Iterator<Class<?>> it = list.iterator();
            while (it.hasNext()) {
                t(obj, it.next());
            }
            this.f91410b.remove(obj);
        } else {
            Log.w(f91405p, "Subscriber to unregister was not registered before: " + obj.getClass());
        }
    }

    c(d dVar) {
        this.f91412d = new a();
        this.f91409a = new HashMap();
        this.f91410b = new HashMap();
        this.f91411c = new ConcurrentHashMap();
        this.f91413e = new e(this, Looper.getMainLooper(), 10);
        this.f91414f = new ve0.b(this);
        this.f91415g = new ve0.a(this);
        this.f91416h = new k(dVar.f91440h);
        this.f91419k = dVar.f91433a;
        this.f91420l = dVar.f91434b;
        this.f91421m = dVar.f91435c;
        this.f91422n = dVar.f91436d;
        this.f91418j = dVar.f91437e;
        this.f91423o = dVar.f91438f;
        this.f91417i = dVar.f91439g;
    }
}
