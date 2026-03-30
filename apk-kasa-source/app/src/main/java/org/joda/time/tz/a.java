package org.joda.time.tz;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: DefaultNameProvider.java */
/* JADX INFO: loaded from: classes8.dex */
public class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashMap<Locale, Map<String, Map<String, Object>>> f85788a = c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HashMap<Locale, Map<String, Map<Boolean, Object>>> f85789b = c();

    private HashMap c() {
        return new HashMap(7);
    }

    private synchronized String[] e(Locale locale, String str, String str2) {
        String[] strArr;
        Object[] objArr = null;
        if (locale == null || str == null || str2 == null) {
            return null;
        }
        Map map = this.f85788a.get(locale);
        if (map == null) {
            HashMap<Locale, Map<String, Map<String, Object>>> map2 = this.f85788a;
            HashMap mapC = c();
            map2.put(locale, mapC);
            map = mapC;
        }
        Map mapC2 = (Map) map.get(str);
        if (mapC2 == null) {
            mapC2 = c();
            map.put(str, mapC2);
            String[][] zoneStrings = org.joda.time.c.d(Locale.ENGLISH).getZoneStrings();
            int length = zoneStrings.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    strArr = null;
                    break;
                }
                strArr = zoneStrings[i11];
                if (strArr != null && strArr.length >= 5 && str.equals(strArr[0])) {
                    break;
                }
                i11++;
            }
            Object[][] zoneStrings2 = org.joda.time.c.d(locale).getZoneStrings();
            int length2 = zoneStrings2.length;
            int i12 = 0;
            while (true) {
                if (i12 < length2) {
                    Object[] objArr2 = zoneStrings2[i12];
                    if (objArr2 != null && objArr2.length >= 5 && str.equals(objArr2[0])) {
                        objArr = objArr2;
                        break;
                    }
                    i12++;
                } else {
                    break;
                }
            }
            if (strArr != null && objArr != null) {
                mapC2.put(strArr[2], new String[]{objArr[2], objArr[1]});
                if (strArr[2].equals(strArr[4])) {
                    mapC2.put(strArr[4] + "-Summer", new String[]{objArr[4], objArr[3]});
                } else {
                    mapC2.put(strArr[4], new String[]{objArr[4], objArr[3]});
                }
            }
        }
        return (String[]) mapC2.get(str2);
    }

    private synchronized String[] f(Locale locale, String str, String str2, boolean z11) {
        String[] strArr;
        String[] strArr2 = null;
        if (locale == null || str == null || str2 == null) {
            return null;
        }
        if (str.startsWith("Etc/")) {
            str = str.substring(4);
        }
        Map map = this.f85789b.get(locale);
        if (map == null) {
            HashMap<Locale, Map<String, Map<Boolean, Object>>> map2 = this.f85789b;
            HashMap mapC = c();
            map2.put(locale, mapC);
            map = mapC;
        }
        Map mapC2 = (Map) map.get(str);
        if (mapC2 == null) {
            mapC2 = c();
            map.put(str, mapC2);
            String[][] zoneStrings = org.joda.time.c.d(Locale.ENGLISH).getZoneStrings();
            int length = zoneStrings.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    strArr = null;
                    break;
                }
                strArr = zoneStrings[i11];
                if (strArr != null && strArr.length >= 5 && str.equals(strArr[0])) {
                    break;
                }
                i11++;
            }
            String[][] zoneStrings2 = org.joda.time.c.d(locale).getZoneStrings();
            int length2 = zoneStrings2.length;
            int i12 = 0;
            while (true) {
                if (i12 < length2) {
                    String[] strArr3 = zoneStrings2[i12];
                    if (strArr3 != null && strArr3.length >= 5 && str.equals(strArr3[0])) {
                        strArr2 = strArr3;
                        break;
                    }
                    i12++;
                } else {
                    break;
                }
            }
            if (strArr != null && strArr2 != null) {
                mapC2.put(Boolean.TRUE, new String[]{strArr2[2], strArr2[1]});
                mapC2.put(Boolean.FALSE, new String[]{strArr2[4], strArr2[3]});
            }
        }
        return (String[]) mapC2.get(Boolean.valueOf(z11));
    }

    @Override // org.joda.time.tz.b
    public String a(Locale locale, String str, String str2) {
        String[] strArrE = e(locale, str, str2);
        if (strArrE == null) {
            return null;
        }
        return strArrE[0];
    }

    @Override // org.joda.time.tz.b
    public String b(Locale locale, String str, String str2) {
        String[] strArrE = e(locale, str, str2);
        if (strArrE == null) {
            return null;
        }
        return strArrE[1];
    }

    public String d(Locale locale, String str, String str2, boolean z11) {
        String[] strArrF = f(locale, str, str2, z11);
        if (strArrF == null) {
            return null;
        }
        return strArrF[1];
    }

    public String g(Locale locale, String str, String str2, boolean z11) {
        String[] strArrF = f(locale, str, str2, z11);
        if (strArrF == null) {
            return null;
        }
        return strArrF[0];
    }
}
