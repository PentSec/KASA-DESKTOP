package org.apache.commons.lang.exception;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;
import org.apache.commons.lang.f;

/* JADX INFO: compiled from: ExceptionUtils.java */
/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f84621a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String[] f84622b = {"getCause", "getNextException", "getTargetException", "getException", "getSourceException", "getRootCause", "getCausedByException", "getNested", "getLinkedException", "getNestedException", "getLinkedCause", "getThrowable"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Method f84623c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Method f84624d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static /* synthetic */ Class f84625e;

    static {
        Method method;
        Method method2 = null;
        try {
            Class clsA = f84625e;
            if (clsA == null) {
                clsA = a("java.lang.Throwable");
                f84625e = clsA;
            }
            method = clsA.getMethod("getCause", null);
        } catch (Exception unused) {
            method = null;
        }
        f84623c = method;
        try {
            Class clsA2 = f84625e;
            if (clsA2 == null) {
                clsA2 = a("java.lang.Throwable");
                f84625e = clsA2;
            }
            Class<?>[] clsArr = new Class[1];
            Class<?> clsA3 = f84625e;
            if (clsA3 == null) {
                clsA3 = a("java.lang.Throwable");
                f84625e = clsA3;
            }
            clsArr[0] = clsA3;
            method2 = clsA2.getMethod("initCause", clsArr);
        } catch (Exception unused2) {
        }
        f84624d = method2;
    }

    static /* synthetic */ Class a(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e11) {
            throw new NoClassDefFoundError(e11.getMessage());
        }
    }

    public static Throwable b(Throwable th2) {
        Throwable thC;
        synchronized (f84621a) {
            thC = c(th2, f84622b);
        }
        return thC;
    }

    public static Throwable c(Throwable th2, String[] strArr) {
        String str;
        if (th2 == null) {
            return null;
        }
        Throwable thF = f(th2);
        if (thF != null) {
            return thF;
        }
        if (strArr == null) {
            synchronized (f84621a) {
                strArr = f84622b;
            }
        }
        for (int i11 = 0; i11 < strArr.length && ((str = strArr[i11]) == null || (thF = e(th2, str)) == null); i11++) {
        }
        return thF == null ? d(th2, "detail") : thF;
    }

    private static Throwable d(Throwable th2, String str) {
        Field field;
        try {
            field = th2.getClass().getField(str);
        } catch (NoSuchFieldException | SecurityException unused) {
            field = null;
        }
        if (field != null) {
            Class clsA = f84625e;
            if (clsA == null) {
                clsA = a("java.lang.Throwable");
                f84625e = clsA;
            }
            if (clsA.isAssignableFrom(field.getType())) {
                try {
                    return (Throwable) field.get(th2);
                } catch (IllegalAccessException | IllegalArgumentException unused2) {
                }
            }
        }
        return null;
    }

    private static Throwable e(Throwable th2, String str) {
        Method method;
        try {
            method = th2.getClass().getMethod(str, null);
        } catch (NoSuchMethodException | SecurityException unused) {
            method = null;
        }
        if (method != null) {
            Class clsA = f84625e;
            if (clsA == null) {
                clsA = a("java.lang.Throwable");
                f84625e = clsA;
            }
            if (clsA.isAssignableFrom(method.getReturnType())) {
                try {
                    return (Throwable) method.invoke(th2, org.apache.commons.lang.a.f84579a);
                } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused2) {
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static Throwable f(Throwable th2) {
        if (th2 instanceof b) {
            return ((b) th2).getCause();
        }
        if (th2 instanceof SQLException) {
            return ((SQLException) th2).getNextException();
        }
        if (th2 instanceof InvocationTargetException) {
            return ((InvocationTargetException) th2).getTargetException();
        }
        return null;
    }

    static String[] g(String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, f.F);
        ArrayList arrayList = new ArrayList();
        while (stringTokenizer.hasMoreTokens()) {
            arrayList.add(stringTokenizer.nextToken());
        }
        return m(arrayList);
    }

    public static int h(Throwable th2) {
        return i(th2).size();
    }

    public static List i(Throwable th2) {
        ArrayList arrayList = new ArrayList();
        while (th2 != null && !arrayList.contains(th2)) {
            arrayList.add(th2);
            th2 = b(th2);
        }
        return arrayList;
    }

    public static Throwable[] j(Throwable th2) {
        List listI = i(th2);
        return (Throwable[]) listI.toArray(new Throwable[listI.size()]);
    }

    public static boolean k() {
        return f84623c != null;
    }

    public static void l(List list, List list2) {
        if (list == null || list2 == null) {
            throw new IllegalArgumentException("The List must not be null");
        }
        int size = list.size() - 1;
        for (int size2 = list2.size() - 1; size >= 0 && size2 >= 0; size2--) {
            if (((String) list.get(size)).equals((String) list2.get(size2))) {
                list.remove(size);
            }
            size--;
        }
    }

    private static String[] m(List list) {
        return (String[]) list.toArray(new String[list.size()]);
    }
}
