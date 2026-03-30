package com.tplink.libtapocameranetwork.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public enum SDCardFormatStatus {
    SUCCESS(FirebaseAnalytics.Param.SUCCESS),
    WAITING("waiting"),
    FAILED("failed");

    private static Map<String, SDCardFormatStatus> map = new HashMap();
    private String value;

    static {
        for (SDCardFormatStatus sDCardFormatStatus : values()) {
            map.put(sDCardFormatStatus.getValue(), sDCardFormatStatus);
        }
    }

    SDCardFormatStatus(String str) {
        this.value = str;
    }

    public static SDCardFormatStatus fromString(String str) {
        if (str != null) {
            return map.get(str);
        }
        return null;
    }

    public String getValue() {
        return this.value;
    }
}
