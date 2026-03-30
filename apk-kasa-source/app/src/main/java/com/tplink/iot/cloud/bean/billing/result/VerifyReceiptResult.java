package com.tplink.iot.cloud.bean.billing.result;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes4.dex */
public class VerifyReceiptResult {
    private String orderId;
    private int status;

    @Retention(RetentionPolicy.SOURCE)
    public @interface VerifyStatus {
        public static final int OK = 0;
        public static final int RECEIPT_INVALID = -10100;
        public static final int RECEIPT_NOT_MATCH = -10102;
        public static final int RECEIPT_SERVER_ERROR = -10103;
        public static final int RECEIPT_SYSTEM_ERROR = -10104;
        public static final int RECEIPT_UNRESOLVED = -10101;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public int getStatus() {
        return this.status;
    }

    public void setOrderId(String str) {
        this.orderId = str;
    }

    public void setStatus(int i11) {
        this.status = i11;
    }
}
