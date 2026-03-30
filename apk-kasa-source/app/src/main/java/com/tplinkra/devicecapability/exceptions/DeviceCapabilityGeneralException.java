package com.tplinkra.devicecapability.exceptions;

/* JADX INFO: loaded from: classes7.dex */
public class DeviceCapabilityGeneralException extends DeviceCapabilityException {
    private static final int ERROR_CODE = -99200;

    public DeviceCapabilityGeneralException(String str, Throwable th2) {
        super((Integer) (-99200), str, th2);
    }

    public DeviceCapabilityGeneralException(Throwable th2) {
        super((Integer) (-99200), th2);
    }

    public DeviceCapabilityGeneralException(String str) {
        super((Integer) (-99200), str);
    }
}
