package com.tplink.hellotp.util;

import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iotclient.ClientFactory;

/* JADX INFO: compiled from: CloudConnectivityUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class g {
    public static void a(c cVar) {
        ClientFactory.getHealthCheckClient().invoke(IOTRequest.builder().build(), cVar);
    }
}
