package com.tplink.cloud.bean.mfa;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes3.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface MfaType {
    public static final int EMAIL = 2;
    public static final int PHONE = 4;
    public static final int PUSH = 1;
    public static final int TOTP = 3;
}
