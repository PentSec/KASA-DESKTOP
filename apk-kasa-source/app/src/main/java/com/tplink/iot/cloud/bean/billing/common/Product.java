package com.tplink.iot.cloud.bean.billing.common;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes4.dex */
public class Product {
    private String productId;
    private int productType;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ProductType {
        public static final int AUTO_RENEW_SUBSCRIPTION = 4;
        public static final int CONSUMABLE_PRODUCT = 1;
        public static final int NON_AUTO_RENEW_SUBSCRIPTION = 3;
        public static final int NON_CONSUMABLE_PRODUCT = 2;
    }

    public String getProductId() {
        return this.productId;
    }

    public int getProductType() {
        return this.productType;
    }

    public void setProductId(String str) {
        this.productId = str;
    }

    public void setProductType(int i11) {
        this.productType = i11;
    }
}
