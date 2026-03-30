package com.tplink.libtpgoogleassistant.config;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public enum AppType {
    TAPO(com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppType.TAPO),
    KASA(com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppType.KASA);

    private String value;

    AppType(String str) {
        this.value = str;
    }

    @Nullable
    public static AppType fromValue(String str) {
        for (AppType appType : values()) {
            if (appType.getValue().equalsIgnoreCase(str)) {
                return appType;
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
