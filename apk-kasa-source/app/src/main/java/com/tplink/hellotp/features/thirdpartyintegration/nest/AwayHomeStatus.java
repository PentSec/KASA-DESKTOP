package com.tplink.hellotp.features.thirdpartyintegration.nest;

import android.text.TextUtils;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public enum AwayHomeStatus {
    HOME("home"),
    AWAY("away");

    private String value;

    AwayHomeStatus(String str) {
        this.value = str;
    }

    @Nullable
    public static AwayHomeStatus fromValue(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (AwayHomeStatus awayHomeStatus : values()) {
            if (awayHomeStatus.getValue().equalsIgnoreCase(str)) {
                return awayHomeStatus;
            }
        }
        return null;
    }

    public String getValue() {
        return this.value;
    }
}
