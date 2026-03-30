package com.tplinkra.iot;

import com.tplinkra.iot.devices.DeviceContext;

/* JADX INFO: loaded from: classes7.dex */
public interface IOTContext {
    UserContext getAdminContext();

    DeviceContext getDeviceContext();

    UserContext getUserContext();
}
