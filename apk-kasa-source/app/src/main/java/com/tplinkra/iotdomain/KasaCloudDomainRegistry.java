package com.tplinkra.iotdomain;

import com.tplinkra.common.utils.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class KasaCloudDomainRegistry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f73035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static List<String> f73036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Map<String, String> f73037c;

    static {
        String str = b() ? "https://api.tplinkra.com" : "https://api-staging.tplinkra.com";
        f73035a = str;
        ArrayList arrayList = new ArrayList();
        f73036b = arrayList;
        arrayList.add(str);
        HashMap map = new HashMap();
        f73037c = map;
        map.put(str, "iot.kasa.api");
    }

    public static String a(String str) {
        return f73037c.containsKey(str) ? f73037c.get(str) : str;
    }

    private static boolean b() {
        return true;
    }

    public static boolean c(String str) {
        if (TextUtils.a(str)) {
            return false;
        }
        return f73036b.contains(str);
    }
}
