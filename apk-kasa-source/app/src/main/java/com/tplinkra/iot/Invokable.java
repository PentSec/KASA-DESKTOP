package com.tplinkra.iot;

import com.tplinkra.network.response.ResponseHandler;

/* JADX INFO: loaded from: classes7.dex */
public interface Invokable {
    IOTResponse invoke(IOTRequest iOTRequest);

    void invoke(IOTRequest iOTRequest, ResponseHandler responseHandler);
}
