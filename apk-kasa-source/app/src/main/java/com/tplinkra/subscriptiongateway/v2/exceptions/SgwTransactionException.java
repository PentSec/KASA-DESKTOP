package com.tplinkra.subscriptiongateway.v2.exceptions;

import com.tplinkra.subscriptiongateway.v2.model.GatewayError;

/* JADX INFO: loaded from: classes7.dex */
public class SgwTransactionException extends SgwException {
    private GatewayError gatewayError;

    public SgwTransactionException(Integer num, String str, Throwable th2) {
        super(num, str, th2);
    }

    public GatewayError getGatewayError() {
        return this.gatewayError;
    }

    public void setGatewayError(GatewayError gatewayError) {
        this.gatewayError = gatewayError;
    }

    public SgwTransactionException(Integer num, Throwable th2) {
        super(num, th2);
    }

    public SgwTransactionException(Integer num, String str) {
        super(num, str);
    }
}
