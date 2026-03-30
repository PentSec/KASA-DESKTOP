package com.tplink.libwidgetui.enumerate;

import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import com.google.firebase.analytics.FirebaseAnalytics;

/* JADX INFO: loaded from: classes6.dex */
public enum EnumActionState {
    PROGRESS(NotificationCompat.CATEGORY_PROGRESS),
    SUCCESS(FirebaseAnalytics.Param.SUCCESS),
    FAILURE("failure"),
    INITIAL("initial");

    private String value;

    EnumActionState(String str) {
        this.value = str;
    }

    @Nullable
    public static EnumActionState fromValue(String str) {
        for (EnumActionState enumActionState : values()) {
            if (enumActionState.getValue().equalsIgnoreCase(str)) {
                return enumActionState;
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
