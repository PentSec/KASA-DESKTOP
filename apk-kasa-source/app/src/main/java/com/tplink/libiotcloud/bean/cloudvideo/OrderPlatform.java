package com.tplink.libiotcloud.bean.cloudvideo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes6.dex */
@Retention(RetentionPolicy.SOURCE)
public @interface OrderPlatform {
    public static final String ANDROID_IAP = "android_iap";
    public static final String IOS_IAP = "ios_iap";
    public static final String PAY_PAL = "PayPal";
    public static final String REDEEM_CODE = "redeem_code";
    public static final String STRIPE = "Stripe";
}
