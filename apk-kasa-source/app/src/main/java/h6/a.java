package h6;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: Coerce.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Set f77043a;

    static {
        Class[] clsArr = {Byte.TYPE, Boolean.TYPE, Character.TYPE, Short.TYPE, Integer.TYPE, Long.TYPE, Float.TYPE, Double.TYPE, String.class, Byte.class, Boolean.class, Character.class, Short.class, Integer.class, Long.class, Float.class, Double.class};
        HashSet hashSet = new HashSet();
        hashSet.addAll(Arrays.asList(clsArr));
        f77043a = Collections.unmodifiableSet(hashSet);
    }

    public static boolean a(Class cls) {
        return f77043a.contains(cls);
    }

    public static boolean b(Object obj) {
        return a(obj.getClass());
    }

    public static byte c(String str) {
        return (byte) e(str);
    }

    public static char d(String str) {
        String strTrim = str.trim();
        return strTrim.length() == 1 ? strTrim.charAt(0) : (char) e(strTrim);
    }

    public static int e(String str) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return (int) Double.parseDouble(str);
        }
    }

    public static Object f(String str, Class cls) {
        if (cls == Byte.TYPE) {
            cls = Byte.class;
        } else if (cls == Boolean.TYPE) {
            cls = Boolean.class;
        } else if (cls == Character.TYPE) {
            cls = Character.class;
        } else if (cls == Short.TYPE) {
            cls = Short.class;
        } else if (cls == Integer.TYPE) {
            cls = Integer.class;
        } else if (cls == Long.TYPE) {
            cls = Long.class;
        } else if (cls == Float.TYPE) {
            cls = Float.class;
        } else if (cls == Double.TYPE) {
            cls = Double.class;
        }
        if (cls == String.class) {
            return str;
        }
        if (cls == Byte.class) {
            return new Byte(c(str));
        }
        if (cls == Boolean.class) {
            return Boolean.valueOf(str);
        }
        if (cls == Character.class) {
            return new Character(d(str));
        }
        if (cls == Short.class) {
            return new Short(g(str));
        }
        if (cls == Integer.class) {
            return new Integer(str);
        }
        if (cls == Long.class) {
            return new Long(str);
        }
        if (cls == Float.class) {
            return new Float(str);
        }
        if (cls == Double.class) {
            return new Double(str);
        }
        throw new IllegalArgumentException("Cannot coerce to type: " + cls.getName());
    }

    public static short g(String str) {
        return (short) e(str);
    }
}
