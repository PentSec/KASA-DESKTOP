package com.tplinkra.iot.devices.lock;

import com.tplinkra.iot.devices.SmartDeviceRequestFactory;
import com.tplinkra.iot.devices.lock.impl.SetLockStateRequest;
import com.tplinkra.iot.devices.lock.impl.SetLockStateResponse;

/* JADX INFO: loaded from: classes7.dex */
public class LockRequestFactory extends SmartDeviceRequestFactory {
    public LockRequestFactory() {
        super(AbstractLock.MODULE);
    }

    @Override // com.tplinkra.iot.devices.SmartDeviceRequestFactory, com.tplinkra.iot.AbstractRequestFactory
    protected void initialize() {
        this.requestClzMap.put(AbstractLock.setLockState, SetLockStateRequest.class);
        this.responseClzMap.put(AbstractLock.setLockState, SetLockStateResponse.class);
    }
}
