package org.apache.commons.lang;

import androidx.exifinterface.media.ExifInterface;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: ClassUtils.java */
/* JADX INFO: loaded from: classes8.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f84599a = String.valueOf('.');

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f84600b = String.valueOf('$');

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f84601c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map f84602d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map f84603e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Map f84604f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static /* synthetic */ Class f84605g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static /* synthetic */ Class f84606h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static /* synthetic */ Class f84607i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static /* synthetic */ Class f84608j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static /* synthetic */ Class f84609k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static /* synthetic */ Class f84610l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static /* synthetic */ Class f84611m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static /* synthetic */ Class f84612n;

    static {
        HashMap map = new HashMap();
        f84601c = map;
        Class cls = Boolean.TYPE;
        Class clsB = f84605g;
        if (clsB == null) {
            clsB = b("java.lang.Boolean");
            f84605g = clsB;
        }
        map.put(cls, clsB);
        Class cls2 = Byte.TYPE;
        Class clsB2 = f84606h;
        if (clsB2 == null) {
            clsB2 = b("java.lang.Byte");
            f84606h = clsB2;
        }
        map.put(cls2, clsB2);
        Class cls3 = Character.TYPE;
        Class clsB3 = f84607i;
        if (clsB3 == null) {
            clsB3 = b("java.lang.Character");
            f84607i = clsB3;
        }
        map.put(cls3, clsB3);
        Class cls4 = Short.TYPE;
        Class clsB4 = f84608j;
        if (clsB4 == null) {
            clsB4 = b("java.lang.Short");
            f84608j = clsB4;
        }
        map.put(cls4, clsB4);
        Class cls5 = Integer.TYPE;
        Class clsB5 = f84609k;
        if (clsB5 == null) {
            clsB5 = b("java.lang.Integer");
            f84609k = clsB5;
        }
        map.put(cls5, clsB5);
        Class cls6 = Long.TYPE;
        Class clsB6 = f84610l;
        if (clsB6 == null) {
            clsB6 = b("java.lang.Long");
            f84610l = clsB6;
        }
        map.put(cls6, clsB6);
        Class cls7 = Double.TYPE;
        Class clsB7 = f84611m;
        if (clsB7 == null) {
            clsB7 = b("java.lang.Double");
            f84611m = clsB7;
        }
        map.put(cls7, clsB7);
        Class cls8 = Float.TYPE;
        Class clsB8 = f84612n;
        if (clsB8 == null) {
            clsB8 = b("java.lang.Float");
            f84612n = clsB8;
        }
        map.put(cls8, clsB8);
        Class cls9 = Void.TYPE;
        map.put(cls9, cls9);
        f84602d = new HashMap();
        for (Class cls10 : map.keySet()) {
            Class cls11 = (Class) f84601c.get(cls10);
            if (!cls10.equals(cls11)) {
                f84602d.put(cls11, cls10);
            }
        }
        f84603e = new HashMap();
        f84604f = new HashMap();
        a("int", "I");
        a("boolean", "Z");
        a("float", "F");
        a("long", "J");
        a("short", ExifInterface.LATITUDE_SOUTH);
        a("byte", "B");
        a("double", "D");
        a("char", "C");
    }

    private static void a(String str, String str2) {
        f84603e.put(str, str2);
        f84604f.put(str2, str);
    }

    static /* synthetic */ Class b(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e11) {
            throw new NoClassDefFoundError(e11.getMessage());
        }
    }

    public static String c(Class cls) {
        return cls == null ? "" : d(cls.getName());
    }

    public static String d(String str) {
        if (str == null || str.length() == 0) {
            return "";
        }
        fh0.b bVar = new fh0.b();
        if (str.startsWith("[")) {
            while (str.charAt(0) == '[') {
                str = str.substring(1);
                bVar.j("[]");
            }
            if (str.charAt(0) == 'L' && str.charAt(str.length() - 1) == ';') {
                str = str.substring(1, str.length() - 1);
            }
        }
        Map map = f84604f;
        if (map.containsKey(str)) {
            str = (String) map.get(str);
        }
        int iLastIndexOf = str.lastIndexOf(46);
        int iIndexOf = str.indexOf(36, iLastIndexOf != -1 ? iLastIndexOf + 1 : 0);
        String strSubstring = str.substring(iLastIndexOf + 1);
        if (iIndexOf != -1) {
            strSubstring = strSubstring.replace('$', '.');
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(strSubstring);
        stringBuffer.append(bVar);
        return stringBuffer.toString();
    }
}
