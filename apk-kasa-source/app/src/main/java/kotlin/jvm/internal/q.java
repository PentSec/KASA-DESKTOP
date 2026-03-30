package kotlin.jvm.internal;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import yf0.r;
import yf0.s;
import yf0.t;
import yf0.u;
import yf0.v;
import yf0.w;

/* JADX INFO: compiled from: TypeIntrinsics.java */
/* JADX INFO: loaded from: classes8.dex */
public class q {
    public static Collection a(Object obj) {
        if ((obj instanceof zf0.a) && !(obj instanceof zf0.b)) {
            n(obj, "kotlin.collections.MutableCollection");
        }
        return f(obj);
    }

    public static Iterable b(Object obj) {
        if ((obj instanceof zf0.a) && !(obj instanceof zf0.c)) {
            n(obj, "kotlin.collections.MutableIterable");
        }
        return g(obj);
    }

    public static List c(Object obj) {
        if ((obj instanceof zf0.a) && !(obj instanceof zf0.d)) {
            n(obj, "kotlin.collections.MutableList");
        }
        return h(obj);
    }

    public static Map d(Object obj) {
        if ((obj instanceof zf0.a) && !(obj instanceof zf0.e)) {
            n(obj, "kotlin.collections.MutableMap");
        }
        return i(obj);
    }

    public static Object e(Object obj, int i11) {
        if (obj != null && !k(obj, i11)) {
            n(obj, "kotlin.jvm.functions.Function" + i11);
        }
        return obj;
    }

    public static Collection f(Object obj) {
        try {
            return (Collection) obj;
        } catch (ClassCastException e11) {
            throw m(e11);
        }
    }

    public static Iterable g(Object obj) {
        try {
            return (Iterable) obj;
        } catch (ClassCastException e11) {
            throw m(e11);
        }
    }

    public static List h(Object obj) {
        try {
            return (List) obj;
        } catch (ClassCastException e11) {
            throw m(e11);
        }
    }

    public static Map i(Object obj) {
        try {
            return (Map) obj;
        } catch (ClassCastException e11) {
            throw m(e11);
        }
    }

    public static int j(Object obj) {
        if (obj instanceof h) {
            return ((h) obj).getArity();
        }
        if (obj instanceof yf0.a) {
            return 0;
        }
        if (obj instanceof yf0.l) {
            return 1;
        }
        if (obj instanceof yf0.p) {
            return 2;
        }
        if (obj instanceof yf0.q) {
            return 3;
        }
        if (obj instanceof r) {
            return 4;
        }
        if (obj instanceof s) {
            return 5;
        }
        if (obj instanceof t) {
            return 6;
        }
        if (obj instanceof u) {
            return 7;
        }
        if (obj instanceof v) {
            return 8;
        }
        if (obj instanceof w) {
            return 9;
        }
        if (obj instanceof yf0.b) {
            return 10;
        }
        if (obj instanceof yf0.c) {
            return 11;
        }
        if (obj instanceof yf0.d) {
            return 12;
        }
        if (obj instanceof yf0.e) {
            return 13;
        }
        if (obj instanceof yf0.f) {
            return 14;
        }
        if (obj instanceof yf0.g) {
            return 15;
        }
        if (obj instanceof yf0.h) {
            return 16;
        }
        if (obj instanceof yf0.i) {
            return 17;
        }
        if (obj instanceof yf0.j) {
            return 18;
        }
        if (obj instanceof yf0.k) {
            return 19;
        }
        if (obj instanceof yf0.m) {
            return 20;
        }
        if (obj instanceof yf0.n) {
            return 21;
        }
        return obj instanceof yf0.o ? 22 : -1;
    }

    public static boolean k(Object obj, int i11) {
        return (obj instanceof pf0.c) && j(obj) == i11;
    }

    private static <T extends Throwable> T l(T t11) {
        return (T) j.o(t11, q.class.getName());
    }

    public static ClassCastException m(ClassCastException classCastException) {
        throw ((ClassCastException) l(classCastException));
    }

    public static void n(Object obj, String str) {
        o((obj == null ? "null" : obj.getClass().getName()) + " cannot be cast to " + str);
    }

    public static void o(String str) {
        throw m(new ClassCastException(str));
    }
}
