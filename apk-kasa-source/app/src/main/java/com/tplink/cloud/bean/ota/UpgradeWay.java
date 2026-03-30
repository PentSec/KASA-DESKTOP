package com.tplink.cloud.bean.ota;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes3.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface UpgradeWay {
    public static final String CHOOSE_UPDATE = "choose-update";
    public static final String CONFIRM_UPDATE = "confirm-update";
    public static final String SILENT_UPDATE = "silent-update";
}
