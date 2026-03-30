package com.tplinkra.camera.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes4.dex */
public class IsFreeCloudStorageSupportedRequest extends Request {
    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "isFreeCloudStorageSupported";
    }
}
