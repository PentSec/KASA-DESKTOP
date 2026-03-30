package b6;

import i6.g;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/* JADX INFO: compiled from: C3P0ConfigUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f1031a = {"/c3pO", "/c3po", "/C3P0", "/C3PO"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final g f1032b;

    static {
        g gVarE = i6.d.e(c.class);
        f1032b = gVarE;
        if (!gVarE.f(i6.c.f77867l) || c.class.getResource("/c3p0.properties") != null) {
            return;
        }
        int i11 = 0;
        while (true) {
            String[] strArr = f1031a;
            if (i11 >= strArr.length) {
                return;
            }
            String str = strArr[i11];
            if (c.class.getResource(strArr[i11] + ".properties") != null) {
                f1032b.a("POSSIBLY MISSPELLED c3p0.properties CONFIG RESOURCE FOUND. Please ensure the file name is c3p0.properties, all lower case, with the digit 0 (NOT the letter O) in c3p0. It should be placed  in the top level of c3p0's effective classpath.");
                return;
            }
            i11++;
        }
    }

    private c() {
    }

    public static a a(HashMap map) {
        f fVar = new f();
        fVar.f1041a.putAll(map);
        return new a(fVar, new HashMap());
    }

    public static Boolean b(String str, String str2, Map map) {
        Object objF = f(str, str2, map);
        if (objF == null || (objF instanceof Boolean)) {
            return (Boolean) objF;
        }
        if (objF instanceof String) {
            return Boolean.valueOf((String) objF);
        }
        throw new ClassCastException("Parameter '" + str + "' as overridden for user '" + str2 + "' is " + objF + ", which cannot be converted to Boolean.");
    }

    public static HashMap c() {
        HashMap map = new HashMap();
        Properties propertiesH = h();
        for (String str : propertiesH.keySet()) {
            String str2 = (String) propertiesH.get(str);
            if (str.startsWith("c3p0.")) {
                map.put(str.substring(5).trim(), str2.trim());
            }
        }
        return map;
    }

    public static HashMap d() {
        return e(true);
    }

    public static HashMap e(boolean z11) {
        Object objInvoke;
        HashMap map = new HashMap();
        try {
            for (Method method : com.mchange.v2.c3p0.impl.d.class.getMethods()) {
                int modifiers = method.getModifiers();
                if ((modifiers & 1) != 0 && (modifiers & 8) != 0 && method.getParameterTypes().length == 0 && (objInvoke = method.invoke(null, null)) != null) {
                    String name = method.getName();
                    if (z11 && h6.a.b(objInvoke)) {
                        objInvoke = String.valueOf(objInvoke);
                    }
                    map.put(name, objInvoke);
                }
            }
        } catch (Exception e11) {
            f1032b.i(i6.c.f77867l, "Failed to extract hardcoded default config!?", e11);
        }
        return map;
    }

    public static Object f(String str, String str2, Map map) {
        Map map2 = (Map) map.get(str2);
        if (map2 != null) {
            return map2.get(str);
        }
        return null;
    }

    static Properties g() {
        Properties properties = new Properties();
        try {
            for (String str : com.mchange.v2.c3p0.impl.d.r(null)) {
                String property = System.getProperty("c3p0." + str);
                if (property != null && property.trim().length() > 0) {
                    properties.put(str, property);
                }
            }
        } catch (SecurityException e11) {
            g gVar = f1032b;
            i6.c cVar = i6.c.f77867l;
            if (gVar.f(cVar)) {
                gVar.i(cVar, "A SecurityException occurred while trying to read c3p0 System properties. c3p0 configuration set via System properties may be ignored!", e11);
            }
        }
        return properties;
    }

    private static Properties h() {
        return a.f();
    }

    public static String i(String str) {
        return a.n(str);
    }
}
