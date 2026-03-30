package com.tplinkra.iot.device;

import com.tplinkra.network.transport.Transport;

/* JADX INFO: loaded from: classes7.dex */
public interface DeviceClient<T> extends Transport {
    T send();
}
