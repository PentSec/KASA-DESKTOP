package com.tplinkra.iot.config;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

/* JADX INFO: loaded from: classes7.dex */
@Root
public class SubscriptionConfig {

    @Element(name = "SystemCouponPrefix")
    private String systemCouponPrefix;

    public String getSystemCouponPrefix() {
        return this.systemCouponPrefix;
    }

    public void setSystemCouponPrefix(String str) {
        this.systemCouponPrefix = str;
    }
}
