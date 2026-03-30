package com.tplink.hellotp.model;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public enum WanConnectionType {
    DHCP("DHCP"),
    STATIC("STATIC"),
    PPPOE("PPPOE"),
    L2TP("L2TP"),
    PPTP("PPTP"),
    NONE("NONE"),
    UNPLUGGED("UNPLUGGED");

    private static final Map<String, WanConnectionType> ENUM_MAP = new HashMap();
    private String value;

    static {
        for (WanConnectionType wanConnectionType : values()) {
            ENUM_MAP.put(wanConnectionType.getValue(), wanConnectionType);
        }
    }

    WanConnectionType(String str) {
        this.value = str;
    }

    @Nullable
    public static WanConnectionType fromValue(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return ENUM_MAP.get(str.toUpperCase());
    }

    public String getValue() {
        return this.value;
    }

    public void setValue(String str) {
        this.value = str;
    }
}
