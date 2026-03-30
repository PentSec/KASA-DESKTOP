package com.tplinkra.subscriptiongateway.v3.model;

import com.google.firebase.analytics.FirebaseAnalytics;

/* JADX INFO: loaded from: classes7.dex */
public enum SGWTransactionStatus {
    PENDING("pending"),
    SCHEDULED("scheduled"),
    PROCESSING("processing"),
    SUCCESS(FirebaseAnalytics.Param.SUCCESS),
    VOID("void"),
    DECLINED("declined"),
    ERROR("error"),
    CHARGEBACK("chargeback");

    private String value;

    SGWTransactionStatus(String str) {
        this.value = str;
    }

    public static SGWTransactionStatus getEnum(String str) {
        for (SGWTransactionStatus sGWTransactionStatus : values()) {
            if (sGWTransactionStatus.getValue().equals(str)) {
                return sGWTransactionStatus;
            }
        }
        return null;
    }

    public String getValue() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        return getValue();
    }
}
