package com.mchange.v2.cfg;

import com.mchange.v2.cfg.DelayedLogItem;
import com.mchange.v2.cfg.h;
import com.tplink.libtpmediastatistics.SSLClient;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: compiled from: BasicMultiPropertiesConfig.java */
/* JADX INFO: loaded from: classes3.dex */
final class a extends g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final a f10092f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String[] f10093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Map f10094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Map f10095c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    List f10096d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Properties f10097e;

    /* JADX INFO: renamed from: com.mchange.v2.cfg.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BasicMultiPropertiesConfig.java */
    static final class C0180a implements h {
        C0180a() {
        }

        @Override // com.mchange.v2.cfg.h
        public h.a a(String str) throws Exception {
            if (MqttTopic.TOPIC_LEVEL_SEPARATOR.equals(str)) {
                return new h.a((Properties) System.getProperties().clone(), Collections.emptyList());
            }
            throw new Exception(String.format("Unexpected identifier for System properties: '%s'", str));
        }
    }

    a(String[] strArr, List list) {
        n(strArr, list);
        m(list);
    }

    private static h f(String str) throws Exception {
        boolean zO = o(str);
        if (!zO && !str.startsWith(MqttTopic.TOPIC_LEVEL_SEPARATOR)) {
            throw new IllegalArgumentException(String.format("Resource identifier '%s' is neither an absolute resource path nor a HOCON path. (Resource paths should be specified beginning with '/' or 'hocon:/')", str));
        }
        if (!zO) {
            return MqttTopic.TOPIC_LEVEL_SEPARATOR.equals(str) ? new C0180a() : new b();
        }
        try {
            Class.forName("com.typesafe.config.Config");
            return new com.mchange.v3.hocon.a();
        } catch (ClassNotFoundException e11) {
            int iLastIndexOf = str.lastIndexOf(35);
            String strSubstring = iLastIndexOf > 0 ? str.substring(6, iLastIndexOf) : str.substring(6);
            if (a.class.getResource(strSubstring) == null) {
                throw new FileNotFoundException(String.format("HOCON lib (typesafe-config) is not available. Also, no resource available at '%s' for HOCON identifier '%s'.", strSubstring, str));
            }
            throw new Exception(String.format("Could not decode HOCON resource '%s', even though the resource exists, because HOCON lib (typesafe-config) is not available.", str), e11);
        }
    }

    private static void h(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            System.err.println(it.next());
        }
    }

    private static String i(String str) {
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf >= 0) {
            return str.substring(0, iLastIndexOf);
        }
        if ("".equals(str)) {
            return null;
        }
        return "";
    }

    private static Map j(String[] strArr, Map map, List list) {
        HashMap map2 = new HashMap();
        for (String str : strArr) {
            Properties propertiesL = l(str, map);
            if (propertiesL == null) {
                list.add(new DelayedLogItem(DelayedLogItem.Level.WARNING, a.class.getName() + ".extractPrefixMapFromRsrcPathMap(): Could not find loaded properties for resource path: " + str));
            } else {
                for (Object obj : propertiesL.keySet()) {
                    if (obj instanceof String) {
                        String str2 = (String) obj;
                        for (String strI = i(str2); strI != null; strI = i(strI)) {
                            Properties properties = (Properties) map2.get(strI);
                            if (properties == null) {
                                properties = new Properties();
                                map2.put(strI, properties);
                            }
                            properties.put(str2, propertiesL.get(str2));
                        }
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(a.class.getName());
                        sb2.append(": ");
                        sb2.append("Properties object found at resource path ");
                        sb2.append(MqttTopic.TOPIC_LEVEL_SEPARATOR.equals(str) ? "[system properties]" : "'" + str + "'");
                        sb2.append("' contains a key that is not a String: ");
                        sb2.append(obj);
                        sb2.append("; Skipping...");
                        list.add(new DelayedLogItem(DelayedLogItem.Level.WARNING, sb2.toString()));
                    }
                }
            }
        }
        return map2;
    }

    private static Properties k(String[] strArr, Map map, List list) {
        String[] strArr2 = strArr;
        Properties properties = new Properties();
        int length = strArr2.length;
        int i11 = 0;
        while (i11 < length) {
            String str = strArr2[i11];
            Properties propertiesL = l(str, map);
            if (propertiesL == null) {
                list.add(new DelayedLogItem(DelayedLogItem.Level.WARNING, a.class.getName() + ".extractPropsByKey(): Could not find loaded properties for resource path: " + str));
            } else {
                for (Object obj : propertiesL.keySet()) {
                    int i12 = length;
                    if (obj instanceof String) {
                        Object obj2 = propertiesL.get(obj);
                        if (obj2 == null || (obj2 instanceof String)) {
                            properties.put((String) obj, (String) obj2);
                        } else {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(a.class.getName());
                            sb2.append(": ");
                            sb2.append("Properties object found at resource path ");
                            sb2.append(MqttTopic.TOPIC_LEVEL_SEPARATOR.equals(str) ? "[system properties]" : "'" + str + "'");
                            sb2.append(" contains a value that is not a String: ");
                            sb2.append(obj2);
                            sb2.append("; Skipping...");
                            list.add(new DelayedLogItem(DelayedLogItem.Level.WARNING, sb2.toString()));
                        }
                    } else {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(a.class.getName());
                        sb3.append(": ");
                        sb3.append("Properties object found at resource path ");
                        sb3.append(MqttTopic.TOPIC_LEVEL_SEPARATOR.equals(str) ? "[system properties]" : "'" + str + "'");
                        sb3.append("' contains a key that is not a String: ");
                        sb3.append(obj);
                        sb3.append("; Skipping...");
                        list.add(new DelayedLogItem(DelayedLogItem.Level.WARNING, sb3.toString()));
                    }
                    length = i12;
                }
            }
            i11++;
            strArr2 = strArr;
            length = length;
        }
        return properties;
    }

    private static Properties l(String str, Map map) {
        return (Properties) map.get(str);
    }

    private void m(List list) {
        boolean z11;
        if (list == null) {
            list = new ArrayList();
            z11 = true;
        } else {
            z11 = false;
        }
        this.f10095c = Collections.unmodifiableMap(j(this.f10093a, this.f10094b, list));
        this.f10097e = k(this.f10093a, this.f10094b, list);
        if (z11) {
            h(list);
        }
    }

    private void n(String[] strArr, List list) {
        boolean z11;
        if (list == null) {
            list = new ArrayList();
            z11 = true;
        } else {
            z11 = false;
        }
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            try {
                h.a aVarA = f(str).a(str);
                map.put(str, aVarA.b());
                arrayList.add(str);
                list.addAll(aVarA.a());
            } catch (FileNotFoundException unused) {
                list.add(new DelayedLogItem(DelayedLogItem.Level.FINE, String.format("The configuration file for resource identifier '%s' could not be found. Skipping.", str)));
            } catch (Exception e11) {
                list.add(new DelayedLogItem(DelayedLogItem.Level.WARNING, String.format("An Exception occurred while trying to read configuration data at resource identifier '%s'.", str), e11));
            }
        }
        this.f10093a = (String[]) arrayList.toArray(new String[arrayList.size()]);
        this.f10094b = Collections.unmodifiableMap(map);
        this.f10096d = Collections.unmodifiableList(list);
        if (z11) {
            h(list);
        }
    }

    static boolean o(String str) {
        return str.length() > 6 && str.substring(0, 6).toLowerCase().equals("hocon:");
    }

    @Override // com.mchange.v2.cfg.g
    public List a() {
        return this.f10096d;
    }

    @Override // com.mchange.v2.cfg.g
    public Properties b(String str) {
        Properties properties = (Properties) this.f10095c.get(str);
        return properties == null ? new Properties() : properties;
    }

    @Override // com.mchange.v2.cfg.g
    public Properties c(String str) {
        Properties properties = (Properties) this.f10094b.get(str);
        return properties == null ? new Properties() : properties;
    }

    @Override // com.mchange.v2.cfg.g
    public String[] d() {
        return (String[]) this.f10093a.clone();
    }

    @Override // com.mchange.v2.cfg.g
    public String e(String str) {
        return this.f10097e.getProperty(str);
    }

    public String g() {
        return String.format("[ propertiesByResourcePaths -> %s, propertiesByPrefixes -> %s ]", this.f10094b, this.f10095c);
    }

    public String toString() {
        return super.toString() + SSLClient.WHITE_SPACE + g();
    }

    a(String[] strArr, Map map, List list) {
        this.f10093a = strArr;
        this.f10094b = map;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(list);
        m(arrayList);
        this.f10096d = arrayList;
    }

    private a() {
        this.f10093a = new String[0];
        Collections.emptyMap();
        Collections.emptyMap();
        Collections.emptyList();
        new Properties();
    }
}
