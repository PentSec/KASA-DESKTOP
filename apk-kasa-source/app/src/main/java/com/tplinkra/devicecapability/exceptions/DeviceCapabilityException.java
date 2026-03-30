package com.tplinkra.devicecapability.exceptions;

import com.tplinkra.common.exceptions.IOTRuntimeException;

/* JADX INFO: loaded from: classes7.dex */
public class DeviceCapabilityException extends IOTRuntimeException {
    public DeviceCapabilityException(Integer num, String str, Throwable th2) {
        super(num, str, th2);
    }

    public DeviceCapabilityException(Integer num, Throwable th2) {
        super(num, th2);
    }

    public DeviceCapabilityException(Integer num, String str) {
        super(num, str);
    }

    public DeviceCapabilityException(Integer num, String str, String str2) {
        super(num, str, str2);
    }
}
