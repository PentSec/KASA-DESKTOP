package r6;

import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: PropertyValuesHolder.java */
/* JADX INFO: loaded from: classes3.dex */
public class i implements Cloneable {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final j f87694p = new d();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final j f87695q = new r6.b();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static Class[] f87696r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static Class[] f87697s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static Class[] f87698v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final HashMap<Class, HashMap<String, Method>> f87699w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final HashMap<Class, HashMap<String, Method>> f87700x;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f87701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected s6.c f87702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Method f87703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Method f87704d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Class f87705e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    f f87706f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final ReentrantReadWriteLock f87707g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final Object[] f87708i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private j f87709k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Object f87710o;

    static {
        Class cls = Float.TYPE;
        Class cls2 = Double.TYPE;
        Class cls3 = Integer.TYPE;
        f87696r = new Class[]{cls, Float.class, cls2, cls3, Double.class, Integer.class};
        f87697s = new Class[]{cls3, Integer.class, cls, cls2, Float.class, Double.class};
        f87698v = new Class[]{cls2, Double.class, cls, cls3, Float.class, Integer.class};
        f87699w = new HashMap<>();
        f87700x = new HashMap<>();
    }

    static String g(String str, String str2) {
        if (str2 == null || str2.length() == 0) {
            return str;
        }
        return str + Character.toUpperCase(str2.charAt(0)) + str2.substring(1);
    }

    private Method h(Class cls, String str, Class cls2) {
        String strG = g(str, this.f87701a);
        Method declaredMethod = null;
        if (cls2 == null) {
            try {
                return cls.getMethod(strG, null);
            } catch (NoSuchMethodException e11) {
                try {
                    declaredMethod = cls.getDeclaredMethod(strG, null);
                    declaredMethod.setAccessible(true);
                } catch (NoSuchMethodException unused) {
                    Log.e("PropertyValuesHolder", "Couldn't find no-arg method for property " + this.f87701a + ": " + e11);
                }
            }
        } else {
            Class<?>[] clsArr = new Class[1];
            for (Class<?> cls3 : this.f87705e.equals(Float.class) ? f87696r : this.f87705e.equals(Integer.class) ? f87697s : this.f87705e.equals(Double.class) ? f87698v : new Class[]{this.f87705e}) {
                clsArr[0] = cls3;
                try {
                    try {
                        Method method = cls.getMethod(strG, clsArr);
                        this.f87705e = cls3;
                        return method;
                    } catch (NoSuchMethodException unused2) {
                    }
                } catch (NoSuchMethodException unused3) {
                    declaredMethod = cls.getDeclaredMethod(strG, clsArr);
                    declaredMethod.setAccessible(true);
                    this.f87705e = cls3;
                    return declaredMethod;
                }
            }
            Log.e("PropertyValuesHolder", "Couldn't find setter/getter for property " + this.f87701a + " with value type " + this.f87705e);
        }
        return declaredMethod;
    }

    public static i m(String str, float... fArr) {
        return new b(str, fArr);
    }

    public static i n(s6.c<?, Float> cVar, float... fArr) {
        return new b(cVar, fArr);
    }

    private void v(Class cls) {
        this.f87704d = y(cls, f87700x, "get", null);
    }

    private Method y(Class cls, HashMap<Class, HashMap<String, Method>> map, String str, Class cls2) {
        try {
            this.f87707g.writeLock().lock();
            HashMap<String, Method> map2 = map.get(cls);
            Method methodH = map2 != null ? map2.get(this.f87701a) : null;
            if (methodH == null) {
                methodH = h(cls, str, cls2);
                if (map2 == null) {
                    map2 = new HashMap<>();
                    map.put(cls, map2);
                }
                map2.put(this.f87701a, methodH);
            }
            return methodH;
        } finally {
            this.f87707g.writeLock().unlock();
        }
    }

    void d(float f11) {
        this.f87710o = this.f87706f.b(f11);
    }

    @Override // 
    public i e() {
        try {
            i iVar = (i) super.clone();
            iVar.f87701a = this.f87701a;
            iVar.f87702b = this.f87702b;
            iVar.f87706f = this.f87706f.clone();
            iVar.f87709k = this.f87709k;
            return iVar;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    Object f() {
        return this.f87710o;
    }

    public String j() {
        return this.f87701a;
    }

    void k() {
        if (this.f87709k == null) {
            Class cls = this.f87705e;
            this.f87709k = cls == Integer.class ? f87694p : cls == Float.class ? f87695q : null;
        }
        j jVar = this.f87709k;
        if (jVar != null) {
            this.f87706f.d(jVar);
        }
    }

    void o(Object obj) {
        s6.c cVar = this.f87702b;
        if (cVar != null) {
            cVar.c(obj, f());
        }
        if (this.f87703c != null) {
            try {
                this.f87708i[0] = f();
                this.f87703c.invoke(obj, this.f87708i);
            } catch (IllegalAccessException e11) {
                Log.e("PropertyValuesHolder", e11.toString());
            } catch (InvocationTargetException e12) {
                Log.e("PropertyValuesHolder", e12.toString());
            }
        }
    }

    public void r(float... fArr) {
        this.f87705e = Float.TYPE;
        this.f87706f = f.c(fArr);
    }

    public void s(s6.c cVar) {
        this.f87702b = cVar;
    }

    public String toString() {
        return this.f87701a + ": " + this.f87706f.toString();
    }

    public void u(String str) {
        this.f87701a = str;
    }

    void w(Class cls) {
        this.f87703c = y(cls, f87699w, "set", this.f87705e);
    }

    void x(Object obj) {
        s6.c cVar = this.f87702b;
        if (cVar != null) {
            try {
                cVar.a(obj);
                for (e eVar : this.f87706f.f87675e) {
                    if (!eVar.h()) {
                        eVar.n(this.f87702b.a(obj));
                    }
                }
                return;
            } catch (ClassCastException unused) {
                Log.e("PropertyValuesHolder", "No such property (" + this.f87702b.b() + ") on target object " + obj + ". Trying reflection instead");
                this.f87702b = null;
            }
        }
        Class<?> cls = obj.getClass();
        if (this.f87703c == null) {
            w(cls);
        }
        for (e eVar2 : this.f87706f.f87675e) {
            if (!eVar2.h()) {
                if (this.f87704d == null) {
                    v(cls);
                }
                try {
                    eVar2.n(this.f87704d.invoke(obj, new Object[0]));
                } catch (IllegalAccessException e11) {
                    Log.e("PropertyValuesHolder", e11.toString());
                } catch (InvocationTargetException e12) {
                    Log.e("PropertyValuesHolder", e12.toString());
                }
            }
        }
    }

    /* JADX INFO: compiled from: PropertyValuesHolder.java */
    static class b extends i {
        float A;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private s6.a f87711y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        c f87712z;

        public b(String str, float... fArr) {
            super(str);
            r(fArr);
        }

        @Override // r6.i
        void d(float f11) {
            this.A = this.f87712z.f(f11);
        }

        @Override // r6.i
        Object f() {
            return Float.valueOf(this.A);
        }

        @Override // r6.i
        void o(Object obj) {
            s6.a aVar = this.f87711y;
            if (aVar != null) {
                aVar.e(obj, this.A);
                return;
            }
            s6.c cVar = this.f87702b;
            if (cVar != null) {
                cVar.c(obj, Float.valueOf(this.A));
                return;
            }
            if (this.f87703c != null) {
                try {
                    this.f87708i[0] = Float.valueOf(this.A);
                    this.f87703c.invoke(obj, this.f87708i);
                } catch (IllegalAccessException e11) {
                    Log.e("PropertyValuesHolder", e11.toString());
                } catch (InvocationTargetException e12) {
                    Log.e("PropertyValuesHolder", e12.toString());
                }
            }
        }

        @Override // r6.i
        public void r(float... fArr) {
            super.r(fArr);
            this.f87712z = (c) this.f87706f;
        }

        @Override // r6.i
        void w(Class cls) {
            if (this.f87702b != null) {
                return;
            }
            super.w(cls);
        }

        @Override // r6.i
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public b e() {
            b bVar = (b) super.e();
            bVar.f87712z = (c) bVar.f87706f;
            return bVar;
        }

        public b(s6.c cVar, float... fArr) {
            super(cVar);
            r(fArr);
            if (cVar instanceof s6.a) {
                this.f87711y = (s6.a) this.f87702b;
            }
        }
    }

    private i(String str) {
        this.f87703c = null;
        this.f87704d = null;
        this.f87706f = null;
        this.f87707g = new ReentrantReadWriteLock();
        this.f87708i = new Object[1];
        this.f87701a = str;
    }

    private i(s6.c cVar) {
        this.f87703c = null;
        this.f87704d = null;
        this.f87706f = null;
        this.f87707g = new ReentrantReadWriteLock();
        this.f87708i = new Object[1];
        this.f87702b = cVar;
        if (cVar != null) {
            this.f87701a = cVar.b();
        }
    }
}
