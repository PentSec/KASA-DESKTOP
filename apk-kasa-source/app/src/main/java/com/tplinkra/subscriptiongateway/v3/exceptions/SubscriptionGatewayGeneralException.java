package com.tplinkra.subscriptiongateway.v3.exceptions;

/* JADX INFO: loaded from: classes7.dex */
public class SubscriptionGatewayGeneralException extends SubscriptionGatewayV3Exception {
    private static final int ERROR_CODE = -99500;

    public SubscriptionGatewayGeneralException(String str, Throwable th2) {
        super(-99500, str, th2);
    }

    public SubscriptionGatewayGeneralException(Throwable th2) {
        super((Integer) (-99500), th2);
    }

    public SubscriptionGatewayGeneralException(String str) {
        super((Integer) (-99500), str);
    }
}
