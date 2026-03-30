package com.tplinkra.subscriptiongateway.v3.exceptions;

import com.tplinkra.subscriptiongateway.v3.model.SGWGatewayError;

/* JADX INFO: loaded from: classes7.dex */
public class SubscriptionGatewayV3TransactionException extends SubscriptionGatewayV3Exception {
    private SGWGatewayError gatewayError;

    public SubscriptionGatewayV3TransactionException(Integer num, String str, Throwable th2) {
        super(num, str, th2);
    }

    public SGWGatewayError getGatewayError() {
        return this.gatewayError;
    }

    public void setGatewayError(SGWGatewayError sGWGatewayError) {
        this.gatewayError = sGWGatewayError;
    }

    public SubscriptionGatewayV3TransactionException(Integer num, Throwable th2) {
        super(num, th2);
    }

    public SubscriptionGatewayV3TransactionException(Integer num, String str) {
        super(num, str);
    }
}
