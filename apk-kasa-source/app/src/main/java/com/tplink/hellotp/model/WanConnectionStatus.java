package com.tplink.hellotp.model;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public enum WanConnectionStatus {
    CONNECTED("connected"),
    NOT_CONNECTED("not_connected"),
    POORLY_CONNECTED("poorly_connected"),
    CONNECTING("connecting"),
    UNPLUGGED("unplugged");

    private static final Map<String, WanConnectionStatus> ENUM_MAP = new HashMap();
    private String value;

    static {
        for (WanConnectionStatus wanConnectionStatus : values()) {
            ENUM_MAP.put(wanConnectionStatus.getValue(), wanConnectionStatus);
        }
    }

    WanConnectionStatus(String str) {
        this.value = str;
    }

    @Nullable
    public static WanConnectionStatus fromValue(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return ENUM_MAP.get(str.toLowerCase());
    }

    public String getValue() {
        return this.value;
    }

    public void setValue(String str) {
        this.value = str;
    }
}
