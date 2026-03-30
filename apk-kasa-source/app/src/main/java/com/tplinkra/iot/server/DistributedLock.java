package com.tplinkra.iot.server;

import com.tplinkra.iot.IOTRequest;

/* JADX INFO: loaded from: classes7.dex */
public interface DistributedLock {
    boolean b(IOTRequest iOTRequest, String str, String str2, Integer num);

    boolean c(IOTRequest iOTRequest, String str, String str2);
}
