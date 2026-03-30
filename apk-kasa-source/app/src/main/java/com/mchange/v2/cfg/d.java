package com.mchange.v2.cfg;

import com.mchange.v2.cfg.DelayedLogItem;
import com.tplink.libtpmediastatistics.SSLClient;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: compiled from: ConfigUtils.java */
/* JADX INFO: loaded from: classes3.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f10101a = {"/com/mchange/v2/cfg/vmConfigResourcePaths.txt", "/mchange-config-resource-paths.txt"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f10102b = {"/mchange-commons.properties", "hocon:/reference,/application,/", MqttTopic.TOPIC_LEVEL_SEPARATOR};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String[] f10103c = new String[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static g f10104d = null;

    public static g a(g[] gVarArr) {
        return new c(gVarArr).g();
    }

    private static List b(String[][] strArr) {
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        int length = strArr.length;
        while (true) {
            length--;
            if (length < 0) {
                Collections.reverse(arrayList);
                return arrayList;
            }
            int length2 = strArr[length].length;
            while (true) {
                length2--;
                if (length2 >= 0) {
                    String str = strArr[length][length2];
                    if (!hashSet.contains(str)) {
                        hashSet.add(str);
                        arrayList.add(str);
                    }
                }
            }
        }
    }

    private static List<String> c(List<String> list) {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (str.toLowerCase().startsWith("hocon:")) {
                String[] strArrSplit = str.substring(6).split("\\s*,\\s*");
                int length = strArrSplit.length;
                for (int i11 = 0; i11 < length; i11++) {
                    strArrSplit[i11] = e(strArrSplit[i11]);
                }
                map.put(str, Arrays.asList(strArrSplit));
                for (String str2 : strArrSplit) {
                    f(map2, str2, str);
                    if (str2.indexOf(46) < 0 && !MqttTopic.TOPIC_LEVEL_SEPARATOR.equals(str2)) {
                        f(map2, str2 + ".conf", str);
                        f(map2, str2 + ".properties", str);
                        f(map2, str2 + ".json", str);
                    }
                }
            }
        }
        for (String str3 : list) {
            if (str3.toLowerCase().startsWith("hocon:")) {
                List<String> list2 = (List) map.get(str3);
                HashSet hashSet = new HashSet();
                for (String str4 : list2) {
                    if (!MqttTopic.TOPIC_LEVEL_SEPARATOR.equals(str4)) {
                        hashSet.addAll((Collection) map2.get(str4));
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (String str5 : list) {
                    if (str3.toLowerCase().startsWith("hocon:") && str5 != str3 && hashSet.contains(str5)) {
                        arrayList2.addAll((Collection) map.get(str5));
                    }
                }
                arrayList2.addAll((Collection) map.get(str3));
                arrayList.add(d(arrayList2));
            } else {
                arrayList.add(str3);
            }
        }
        return arrayList;
    }

    private static String d(List<String> list) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("hocon:");
        boolean z11 = true;
        for (String str : list) {
            if (z11) {
                z11 = false;
            } else {
                sb2.append(SSLClient.COMMA);
            }
            sb2.append(str);
        }
        return sb2.toString();
    }

    private static String e(String str) {
        if (str.indexOf(SSLClient.COLON) >= 0 || str.charAt(0) == '/') {
            return str;
        }
        return '/' + str;
    }

    private static void f(Map<String, Set<String>> map, String str, String str2) {
        Set<String> hashSet = map.get(str);
        if (hashSet == null) {
            hashSet = new HashSet<>();
            map.put(str, hashSet);
        }
        hashSet.add(str2);
    }

    static g g(String[] strArr, List list) {
        return new a(strArr, list);
    }

    private static List h(String str, List list) throws Throwable {
        InputStream resourceAsStream;
        ArrayList arrayList = new ArrayList();
        BufferedReader bufferedReader = null;
        try {
            try {
                try {
                    resourceAsStream = g.class.getResourceAsStream(str);
                } catch (IOException e11) {
                    e11.printStackTrace();
                }
            } catch (IOException e12) {
                e = e12;
            }
            if (resourceAsStream != null) {
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(resourceAsStream, "8859_1"));
                while (true) {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            break;
                        }
                        String strTrim = line.trim();
                        if (!"".equals(strTrim) && !strTrim.startsWith("#")) {
                            arrayList.add(strTrim);
                        }
                    } catch (IOException e13) {
                        e = e13;
                        bufferedReader = bufferedReader2;
                        e.printStackTrace();
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        return arrayList;
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e14) {
                                e14.printStackTrace();
                            }
                        }
                        throw th;
                    }
                    return arrayList;
                }
                if (list != null) {
                    list.add(new DelayedLogItem(DelayedLogItem.Level.FINEST, String.format("Added paths from resource path text file at '%s'", str)));
                }
                bufferedReader = bufferedReader2;
            } else if (list != null) {
                list.add(new DelayedLogItem(DelayedLogItem.Level.FINEST, String.format("Could not find resource path text file for path '%s'. Skipping.", str)));
            }
            if (bufferedReader != null) {
                bufferedReader.close();
            }
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private static List i(String[] strArr, List list) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.addAll(h(str, list));
        }
        return arrayList;
    }

    public static g j(String[] strArr, String[] strArr2, List list) {
        if (strArr == null) {
            strArr = f10103c;
        }
        if (strArr2 == null) {
            strArr2 = f10103c;
        }
        List listL = l(strArr, strArr2, list);
        if (list != null) {
            list.add(new DelayedLogItem(DelayedLogItem.Level.FINER, "Reading VM config for path list " + k(listL)));
        }
        return g((String[]) listL.toArray(new String[listL.size()]), list);
    }

    static String k(List list) {
        StringBuffer stringBuffer = new StringBuffer(2048);
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (i11 != 0) {
                stringBuffer.append(", ");
            }
            stringBuffer.append(list.get(i11));
        }
        return stringBuffer.toString();
    }

    static List l(String[] strArr, String[] strArr2, List list) {
        return c(b(new String[][]{strArr, n(list), strArr2}));
    }

    private static List m(List list) {
        List listI = i(f10101a, list);
        return listI.size() > 0 ? listI : Arrays.asList(f10102b);
    }

    private static String[] n(List list) {
        List listM = m(list);
        return (String[]) listM.toArray(new String[listM.size()]);
    }
}
