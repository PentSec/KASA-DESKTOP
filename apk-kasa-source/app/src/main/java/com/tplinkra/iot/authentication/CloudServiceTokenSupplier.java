package com.tplinkra.iot.authentication;

import com.tplinkra.iot.IOTRequest;

/* JADX INFO: loaded from: classes7.dex */
public interface CloudServiceTokenSupplier {
    String getCloudServiceToken(IOTRequest iOTRequest, Long l11);

    String getCloudServiceToken(IOTRequest iOTRequest, String str);
}
