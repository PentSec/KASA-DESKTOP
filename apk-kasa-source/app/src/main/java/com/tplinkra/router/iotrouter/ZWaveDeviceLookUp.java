package com.tplinkra.router.iotrouter;

import com.google.gson.j;
import com.tplinkra.common.logging.SDKLogger;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes7.dex */
public class ZWaveDeviceLookUp {
    private static final SDKLogger logger = SDKLogger.v(ZWaveDeviceLookUp.class);
    private AtomicReference<Map<String, j>> lookUpTable = new AtomicReference<>();
}
