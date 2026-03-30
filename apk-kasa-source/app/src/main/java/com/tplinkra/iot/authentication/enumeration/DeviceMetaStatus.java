package com.tplinkra.iot.authentication.enumeration;

import androidx.exifinterface.media.ExifInterface;

/* JADX INFO: loaded from: classes7.dex */
public enum DeviceMetaStatus {
    unknown("-1"),
    undefined("0"),
    android("1"),
    iphoneWithBing(ExifInterface.GPS_MEASUREMENT_2D),
    iphoneNoBing(ExifInterface.GPS_MEASUREMENT_3D),
    ipad("4");

    private final String value;

    DeviceMetaStatus(String str) {
        this.value = str;
    }

    public String getValue() {
        return this.value;
    }
}
