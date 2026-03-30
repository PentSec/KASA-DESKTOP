package b6;

import i6.g;
import java.beans.IntrospectionException;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: compiled from: C3P0Config.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f1021c = 18;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f1022d = 19;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int f1023e = 15;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final g f1024f = i6.d.e(a.class);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static com.mchange.v2.cfg.g f1025g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static a f1026h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final Class[] f1027i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final Collection f1028j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    f f1029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    HashMap f1030b;

    static {
        x(h());
        y(g(false));
        z(a());
        f1027i = new Class[]{String.class};
        f1028j = Arrays.asList("loginTimeout", "properties");
    }

    a(f fVar, HashMap map) {
        this.f1029a = fVar;
        this.f1030b = map;
    }

    private static void A(f fVar) {
        B(fVar.f1041a);
        Iterator it = fVar.f1042b.values().iterator();
        while (it.hasNext()) {
            B((Map) it.next());
        }
    }

    private static void B(Map map) {
        for (String str : map.keySet()) {
            if (!com.mchange.v2.c3p0.impl.d.u(str)) {
                g gVar = f1024f;
                i6.c cVar = i6.c.f77867l;
                if (gVar.f(cVar)) {
                    gVar.h(cVar, "Unknown c3p0-config property: " + str);
                }
            }
        }
    }

    private static synchronized a a() {
        return f1026h;
    }

    private static synchronized com.mchange.v2.cfg.g b() {
        return f1025g;
    }

    public static void c(Object obj, String str, boolean z11) throws IntrospectionException {
        Map mapO = o(str);
        Map mapL = l(str);
        HashMap map = new HashMap();
        map.putAll(mapO);
        map.put("extensions", mapL);
        a6.a.d(map, obj, false, f1028j, true, i6.c.f77863h, i6.c.f77867l, false);
        if (z11) {
            try {
                e(obj, str);
            } catch (NoSuchMethodException e11) {
                e11.printStackTrace();
            } catch (Exception e12) {
                if (f1024f.f(i6.c.f77867l)) {
                    f1024f.i(i6.c.f77867l, "An exception occurred while trying to bind user overrides for named config '" + str + "'. Only default user configs will be used.", e12);
                }
            }
        }
    }

    public static void d(Object obj, String str) throws Exception {
        obj.getClass().getMethod("setUserOverridesAsString", f1027i).invoke(obj, str);
    }

    public static void e(Object obj, String str) throws Exception {
        d(obj, r(str));
    }

    static Properties f() {
        Properties propertiesB = b().b("c3p0");
        Iterator it = propertiesB.keySet().iterator();
        while (it.hasNext()) {
            if (((String) it.next()).lastIndexOf(46) > 4) {
                it.remove();
            }
        }
        return propertiesB;
    }

    private static a g(boolean z11) {
        a aVarA;
        String strE = b().e("com.mchange.v2.c3p0.cfg.finder");
        b eVar = null;
        if (strE != null) {
            try {
                eVar = (b) Class.forName(strE).newInstance();
            } catch (Exception e11) {
                g gVar = f1024f;
                i6.c cVar = i6.c.f77867l;
                if (gVar.f(cVar)) {
                    gVar.i(cVar, "Could not load specified C3P0ConfigFinder class'" + strE + "'.", e11);
                }
            }
        }
        if (eVar == null) {
            try {
                String str = d.f1034b;
                eVar = new e(z11);
            } catch (Exception e12) {
                g gVar2 = f1024f;
                i6.c cVar2 = i6.c.f77867l;
                if (gVar2.f(cVar2)) {
                    gVar2.i(cVar2, "XML configuration disabled! Verify that standard XML libs are available.", e12);
                }
                HashMap mapD = c.d();
                mapD.putAll(c.c());
                aVarA = c.a(mapD);
            }
        }
        aVarA = eVar.a();
        HashMap mapJ = j();
        HashMap map = aVarA.f1030b;
        HashMap map2 = new HashMap();
        HashSet<String> hashSet = new HashSet(map.keySet());
        hashSet.addAll(mapJ.keySet());
        for (String str2 : hashSet) {
            f fVar = (f) map.get(str2);
            f fVar2 = (f) mapJ.get(str2);
            if (fVar != null && fVar2 != null) {
                map2.put(str2, fVar.c(fVar2));
            } else if (fVar != null && fVar2 == null) {
                map2.put(str2, fVar);
            } else {
                if (fVar != null || fVar2 == null) {
                    throw new AssertionError("Huh? allConfigNames is the union, every name should be in one of the two maps.");
                }
                map2.put(str2, fVar2);
            }
        }
        HashMap mapK = k();
        HashMap mapI = i();
        f fVar3 = aVarA.f1029a;
        return new a(new f(fVar3.f1041a, f.b(fVar3.f1042b, mapK), f.a(aVarA.f1029a.f1043c, mapI)), map2);
    }

    private static com.mchange.v2.cfg.g h() {
        return com.mchange.v2.cfg.e.f(new String[]{"/mchange-commons.properties", "/mchange-log.properties"}, new String[]{"hocon:/reference,/application,/c3p0,/", "/c3p0.properties", MqttTopic.TOPIC_LEVEL_SEPARATOR});
    }

    static HashMap i() {
        HashMap map = new HashMap();
        Properties propertiesB = b().b("c3p0.extensions");
        for (String str : propertiesB.keySet()) {
            map.put(str.substring(f1023e + 1), propertiesB.get(str));
        }
        return map;
    }

    static HashMap j() {
        HashMap map = new HashMap();
        Properties propertiesB = b().b("c3p0.named-configs");
        for (String str : propertiesB.keySet()) {
            String strSubstring = str.substring(f1021c + 1);
            int iIndexOf = strSubstring.indexOf(46);
            if (iIndexOf < 0) {
                g gVar = f1024f;
                i6.c cVar = i6.c.f77867l;
                if (gVar.f(cVar)) {
                    gVar.h(cVar, "Bad specification of named config property '" + str + "', propfile key should look like 'c3p0.named-configs.<cfgname>.<property>' or 'c3p0.named-configs.<cfgname>.user-overrides.<user>.<property>'. Ignoring.");
                }
            } else {
                String strSubstring2 = strSubstring.substring(0, iIndexOf);
                String strSubstring3 = strSubstring.substring(iIndexOf + 1);
                f fVar = (f) map.get(strSubstring2);
                if (fVar == null) {
                    fVar = new f();
                    map.put(strSubstring2, fVar);
                }
                int iIndexOf2 = strSubstring3.indexOf(46);
                if (iIndexOf2 < 0) {
                    fVar.f1041a.put(strSubstring3, propertiesB.get(str));
                } else if (strSubstring3.startsWith("user-overrides")) {
                    int i11 = iIndexOf2 + 1;
                    int iIndexOf3 = strSubstring3.substring(i11).indexOf(46);
                    if (iIndexOf3 < 0) {
                        g gVar2 = f1024f;
                        i6.c cVar2 = i6.c.f77867l;
                        if (gVar2.f(cVar2)) {
                            gVar2.h(cVar2, "Misformatted user-override property; missing user or property name: " + strSubstring3);
                        }
                    }
                    String strSubstring4 = strSubstring3.substring(i11, iIndexOf3);
                    String strSubstring5 = strSubstring3.substring(iIndexOf3 + 1);
                    HashMap map2 = (HashMap) fVar.f1042b.get(strSubstring4);
                    if (map2 == null) {
                        map2 = new HashMap();
                        fVar.f1042b.put(strSubstring4, map2);
                    }
                    map2.put(strSubstring5, propertiesB.get(str));
                } else if (strSubstring3.startsWith("extensions")) {
                    fVar.f1043c.put(strSubstring3.substring(iIndexOf2 + 1), propertiesB.get(str));
                } else {
                    g gVar3 = f1024f;
                    i6.c cVar3 = i6.c.f77867l;
                    if (gVar3.f(cVar3)) {
                        gVar3.h(cVar3, "Unexpected compound property, ignored: " + strSubstring3);
                    }
                }
            }
        }
        return map;
    }

    static HashMap k() {
        HashMap map = new HashMap();
        Properties propertiesB = b().b("c3p0.user-overrides");
        for (String str : propertiesB.keySet()) {
            String strSubstring = str.substring(f1022d + 1);
            int iIndexOf = strSubstring.indexOf(46);
            if (iIndexOf < 0) {
                g gVar = f1024f;
                i6.c cVar = i6.c.f77867l;
                if (gVar.f(cVar)) {
                    gVar.h(cVar, "Bad specification of user-override property '" + str + "', propfile key should look like 'c3p0.user-overrides.<user>.<property>'. Ignoring.");
                }
            } else {
                String strSubstring2 = strSubstring.substring(0, iIndexOf);
                String strSubstring3 = strSubstring.substring(iIndexOf + 1);
                HashMap map2 = (HashMap) map.get(strSubstring2);
                if (map2 == null) {
                    map2 = new HashMap();
                    map.put(strSubstring2, map2);
                }
                map2.put(strSubstring3, propertiesB.get(str));
            }
        }
        return map;
    }

    public static Map l(String str) {
        HashMap map = a().f1029a.f1043c;
        if (str != null) {
            f fVar = (f) a().f1030b.get(str);
            if (fVar != null) {
                map = fVar.f1043c;
            } else {
                f1024f.a("named-config with name '" + str + "' does not exist. Using default-config extensions.");
            }
        }
        return Collections.unmodifiableMap(map);
    }

    public static com.mchange.v2.cfg.g m() {
        return b();
    }

    public static String n(String str) {
        return b().e(str);
    }

    public static Map o(String str) {
        HashMap map = new HashMap();
        map.putAll(a().f1029a.f1041a);
        if (str != null) {
            f fVar = (f) a().f1030b.get(str);
            if (fVar != null) {
                map.putAll(fVar.f1041a);
            } else {
                f1024f.a("named-config with name '" + str + "' does not exist. Using default-config.");
            }
        }
        return map;
    }

    public static String p(String str, String str2) {
        String str3;
        if (str2 == null) {
            return (String) a().f1029a.f1041a.get(str);
        }
        f fVar = (f) a().f1030b.get(str2);
        if (fVar != null) {
            str3 = (String) fVar.f1041a.get(str);
        } else {
            f1024f.a("named-config with name '" + str2 + "' does not exist. Using default-config for property '" + str + "'.");
            str3 = null;
        }
        return str3 == null ? (String) a().f1029a.f1041a.get(str) : str3;
    }

    public static Map q(String str) {
        HashMap map = new HashMap();
        f fVar = str != null ? (f) a().f1030b.get(str) : null;
        map.putAll(a().f1029a.f1042b);
        if (fVar != null) {
            map.putAll(fVar.f1042b);
        }
        if (map.isEmpty()) {
            return null;
        }
        return map;
    }

    public static String r(String str) throws IOException {
        Map mapQ = q(str);
        if (mapQ == null) {
            return null;
        }
        return com.mchange.v2.c3p0.impl.e.c(mapQ).intern();
    }

    public static boolean s(String str, boolean z11) {
        boolean zA;
        boolean z12;
        String strP = p(str, null);
        if (strP != null) {
            try {
                zA = com.mchange.v1.lang.a.a(strP.trim());
                z12 = true;
            } catch (IllegalArgumentException unused) {
                f1024f.info("'" + strP + "' is not a legal value for property '" + str + "'. Using default value: " + z11);
                zA = false;
                z12 = false;
            }
        } else {
            zA = false;
            z12 = false;
        }
        return !z12 ? z11 : zA;
    }

    public static Map t() {
        return l(null);
    }

    public static int u(String str, int i11) {
        int i12;
        boolean z11;
        String strP = p(str, null);
        if (strP != null) {
            try {
                i12 = Integer.parseInt(strP.trim());
                z11 = true;
            } catch (NumberFormatException unused) {
                f1024f.info("'" + strP + "' is not a legal value for property '" + str + "'. Using default value: " + i11);
                z11 = false;
                i12 = -1;
            }
        } else {
            z11 = false;
            i12 = -1;
        }
        return !z11 ? i11 : i12;
    }

    public static String v(String str, String str2) {
        String strP = p(str, null);
        return strP == null ? str2 : strP;
    }

    public static String w() {
        try {
            return r(null);
        } catch (Exception e11) {
            if (f1024f.f(i6.c.f77867l)) {
                f1024f.i(i6.c.f77867l, "Error initializing default user overrides. User overrides may be ignored.", e11);
            }
            return null;
        }
    }

    private static synchronized void x(com.mchange.v2.cfg.g gVar) {
        f1025g = gVar;
    }

    public static synchronized void y(a aVar) {
        f1026h = aVar;
    }

    private static void z(a aVar) {
        A(aVar.f1029a);
        Iterator it = aVar.f1030b.values().iterator();
        while (it.hasNext()) {
            A((f) it.next());
        }
    }
}
