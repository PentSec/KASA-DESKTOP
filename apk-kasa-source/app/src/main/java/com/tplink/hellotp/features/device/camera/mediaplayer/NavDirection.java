package com.tplink.hellotp.features.device.camera.mediaplayer;

import android.text.TextUtils;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public enum NavDirection {
    PREV("prev"),
    NEXT("next");

    private String value;

    NavDirection(String str) {
        this.value = str;
    }

    @Nullable
    public static NavDirection fromValue(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (NavDirection navDirection : values()) {
            if (navDirection.getValue().equalsIgnoreCase(str)) {
                return navDirection;
            }
        }
        return null;
    }

    public String getValue() {
        return this.value;
    }

    public void setValue(String str) {
        this.value = str;
    }
}
