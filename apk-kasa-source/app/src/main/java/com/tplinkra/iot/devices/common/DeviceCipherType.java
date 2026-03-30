package com.tplinkra.iot.devices.common;

import com.tplinkra.common.schema.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public enum DeviceCipherType {
    BASE64(0),
    MD5(1);

    private int value;

    DeviceCipherType(int i11) {
        this.value = i11;
    }

    @Nullable
    public static DeviceCipherType fromValue(int i11) {
        for (DeviceCipherType deviceCipherType : values()) {
            if (deviceCipherType.value == i11) {
                return deviceCipherType;
            }
        }
        return null;
    }

    public int getValue() {
        return this.value;
    }
}
