package com.tplinkra.iotclient;

import com.tplinkra.iot.Invokable;

/* JADX INFO: loaded from: classes7.dex */
public interface CloudClient extends Invokable {
    String getModule();

    Invoker invoker();

    void setEnableBasicAuthentication(boolean z11);
}
