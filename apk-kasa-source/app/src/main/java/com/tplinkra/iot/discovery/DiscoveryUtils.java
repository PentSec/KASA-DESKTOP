package com.tplinkra.iot.discovery;

import ch0.d;
import com.google.gson.e;
import com.google.gson.h;
import com.google.gson.j;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.smartplug.AbstractSmartPlug;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class DiscoveryUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final SDKLogger f72870a = SDKLogger.v(DiscoveryUtils.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Map<String, String> f72871b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Map<DeviceMappingKey, String> f72872c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f72873d = "sdk.discovery";

    static {
        try {
            InputStream resourceAsStream = DiscoveryUtils.class.getClassLoader().getResourceAsStream("discovery_mapping.json");
            j jVarS0 = Utils.s0(d.j(resourceAsStream));
            resourceAsStream.close();
            Iterator<Map.Entry<String, h>> it = jVarS0.u("deviceTypes").entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<String, h> next = it.next();
                String key = next.getKey();
                e eVarE = next.getValue().e();
                for (int i11 = 0; i11 < eVarE.size(); i11++) {
                    f72871b.put(eVarE.s(i11).j().trim().toUpperCase(), key);
                }
            }
            for (Map.Entry<String, h> entry : jVarS0.u("models").entrySet()) {
                String key2 = entry.getKey();
                e eVarE2 = entry.getValue().e();
                for (int i12 = 0; i12 < eVarE2.size(); i12++) {
                    f72872c.put(new DeviceMappingKey(eVarE2.s(i12).e().s(0).j(), eVarE2.s(i12).e().s(1).j()), key2);
                }
            }
        } catch (Exception e11) {
            f72870a.n(e11.getMessage(), e11);
        }
    }

    public static String a(String str, String str2) {
        String strF = f(str);
        if (strF == null) {
            return null;
        }
        if (Utils.h0(str2)) {
            return e(strF);
        }
        String str3 = f72872c.get(new DeviceMappingKey(strF, str2.trim()));
        if (!Utils.h0(str3)) {
            return str3;
        }
        String strE = e(strF);
        return Utils.h0(strE) ? strF : strE;
    }

    public static String b(String str) {
        if (Utils.h0(str)) {
            return null;
        }
        String strTrim = str.trim();
        if (Utils.h0(strTrim)) {
            return null;
        }
        String upperCase = strTrim.trim().toUpperCase();
        String str2 = f72871b.get(upperCase);
        if (!Utils.h0(str2)) {
            return str2;
        }
        if ("IoTRouter".equalsIgnoreCase(upperCase)) {
            str2 = "IOT.ROUTER";
        } else if ("Wi-Fi Smart Plug With Energy Monitoring".equalsIgnoreCase(upperCase) || "smartlightswitch".equalsIgnoreCase(upperCase) || "Wi-Fi Smart Light Switch".equalsIgnoreCase(upperCase) || AbstractSmartPlug.MODULE.equalsIgnoreCase(upperCase) || "smartswitch".equalsIgnoreCase(upperCase)) {
            str2 = "IOT.SMARTPLUGSWITCH";
        } else if ("Range Extender".equalsIgnoreCase(upperCase)) {
            str2 = "IOT.RANGEEXTENDER";
        }
        return Utils.h0(str2) ? strTrim : str2;
    }

    public static String c() {
        return Utils.H("sdk.discovery");
    }

    public static String d(String str) {
        return f72873d + " ." + str;
    }

    public static String e(String str) {
        String strF = f(str);
        if (strF == null) {
            return null;
        }
        return strF.matches(".*\\(.*\\)$") ? strF.substring(0, strF.indexOf("(")) : strF;
    }

    public static String f(String str) {
        if (Utils.h0(str)) {
            return null;
        }
        return str.trim().toUpperCase();
    }
}
