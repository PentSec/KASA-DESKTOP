package com.tplink.libtpnetwork.enumerate;

import android.text.TextUtils;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public enum EnumSubDeviceCategory {
    SUBG_TRIGGER("subg.trigger"),
    SUBG_PLUGSWITCH("subg.plugswitch"),
    SUBG_TRV("subg.trv"),
    IPCAMERA("ipcamera"),
    DOORBELL("doorbell");

    private final String deviceCategory;

    EnumSubDeviceCategory(String str) {
        this.deviceCategory = str;
    }

    @Nullable
    public static EnumSubDeviceCategory fromString(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (EnumSubDeviceCategory enumSubDeviceCategory : values()) {
            if (enumSubDeviceCategory.deviceCategory.equalsIgnoreCase(str)) {
                return enumSubDeviceCategory;
            }
        }
        return null;
    }

    public String getCategory() {
        return this.deviceCategory;
    }

    public boolean isCameraKind() {
        return this == IPCAMERA || this == DOORBELL;
    }
}
