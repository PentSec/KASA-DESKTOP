package com.tplinkra.iot.devices.common;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public enum UpnpStatus {
    SUCCESS(FirebaseAnalytics.Param.SUCCESS),
    FAILED("failed"),
    UNKNOWN("unknown");

    private static Map<String, UpnpStatus> dist = new HashMap();
    private String value;

    static {
        for (UpnpStatus upnpStatus : values()) {
            dist.put(upnpStatus.value, upnpStatus);
        }
    }

    UpnpStatus(String str) {
        this.value = str;
    }

    public static UpnpStatus parseValue(String str) {
        return dist.get(str);
    }

    public String getValue() {
        return this.value;
    }
}
