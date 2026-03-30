package com.tplinkra.iot.server;

import com.tplinkra.iot.IOTRequest;

/* JADX INFO: loaded from: classes7.dex */
public class MockDistributedLock implements DistributedLock {
    @Override // com.tplinkra.iot.server.DistributedLock
    public boolean b(IOTRequest iOTRequest, String str, String str2, Integer num) {
        return true;
    }

    @Override // com.tplinkra.iot.server.DistributedLock
    public boolean c(IOTRequest iOTRequest, String str, String str2) {
        return true;
    }
}
