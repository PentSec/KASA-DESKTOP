package com.tplinkra.common.utils;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class EnvironmentUtils {
    public static String a(String str) {
        String strReplaceAll;
        HashMap map = new HashMap();
        b(map, "ENVIRONMENT");
        b(map, "REGION");
        b(map, "SERVER_NAME");
        b(map, "SERVER_VERSION");
        b(map, "SERVER_HOSTNAME");
        b(map, "SERVER_MODE");
        b(map, "SERVER_URL");
        if (map.size() > 0) {
            strReplaceAll = str;
            for (String str2 : map.keySet()) {
                strReplaceAll = strReplaceAll.replaceAll(String.format("${%s}", str2), (String) map.get(str2));
            }
        } else {
            strReplaceAll = null;
        }
        return strReplaceAll == null ? str : strReplaceAll;
    }

    private static void b(Map<String, String> map, String str) {
        String property = System.getProperty(str);
        if (Utils.h0(property)) {
            return;
        }
        map.put(str, property);
    }
}
