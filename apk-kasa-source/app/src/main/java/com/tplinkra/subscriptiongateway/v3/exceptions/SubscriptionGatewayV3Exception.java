package com.tplinkra.subscriptiongateway.v3.exceptions;

import com.tplinkra.common.exceptions.IOTRuntimeException;

/* JADX INFO: loaded from: classes7.dex */
public class SubscriptionGatewayV3Exception extends IOTRuntimeException {
    public SubscriptionGatewayV3Exception(Integer num, String str, Throwable th2) {
        super(num, str, th2);
    }

    public SubscriptionGatewayV3Exception(Integer num, Throwable th2) {
        super(num, th2);
    }

    public SubscriptionGatewayV3Exception(Integer num, String str) {
        super(num, str);
    }
}
