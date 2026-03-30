package com.tplinkra.common.json;

import com.tplinkra.db.android.model.Device;
import com.tplinkra.db.android.model.Scene;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class PIIExclusionKeys {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static List<String> f72392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Map<String, Boolean> f72393b;

    static {
        HashMap map = new HashMap();
        f72393b = map;
        String lowerCase = "lng".toLowerCase();
        Boolean bool = Boolean.TRUE;
        map.put(lowerCase, bool);
        f72393b.put("lat".toLowerCase(), bool);
        f72393b.put("dtk".toLowerCase(), bool);
        f72393b.put("pdtk".toLowerCase(), bool);
        f72393b.put("email".toLowerCase(), bool);
        f72393b.put("token".toLowerCase(), bool);
        f72393b.put("phone".toLowerCase(), bool);
        f72393b.put(Device.USERNAME.toLowerCase(), bool);
        f72393b.put("password".toLowerCase(), bool);
        f72393b.put("newEmail".toLowerCase(), bool);
        f72393b.put("latitude".toLowerCase(), bool);
        f72393b.put("longitude".toLowerCase(), bool);
        f72393b.put("userEmail".toLowerCase(), bool);
        f72393b.put("boundEmail".toLowerCase(), bool);
        f72393b.put(Scene.OWNER_EMAIL.toLowerCase(), bool);
        f72393b.put("deviceToken".toLowerCase(), bool);
        f72393b.put("accountToken".toLowerCase(), bool);
        f72393b.put("refreshToken".toLowerCase(), bool);
        f72393b.put("clientSecret".toLowerCase(), bool);
        f72393b.put("cloudUserName".toLowerCase(), bool);
        f72393b.put("cloudPassword".toLowerCase(), bool);
        b();
    }

    public static boolean a(String str) {
        Boolean bool;
        if (str == null || (bool = f72393b.get(str.toLowerCase())) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    private static void b() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, Boolean> entry : f72393b.entrySet()) {
            if (entry.getValue().booleanValue()) {
                arrayList.add(entry.getKey());
            }
        }
        f72392a = Collections.unmodifiableList(arrayList);
    }

    public static List<String> getPiiKeys() {
        return f72392a;
    }
}
