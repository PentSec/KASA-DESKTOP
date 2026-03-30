package com.tplink.libtapocameraapi.firmware;

import androidx.exifinterface.media.ExifInterface;

/* JADX INFO: loaded from: classes6.dex */
public enum FirmwareUpdateLevel {
    LEVEL1("1"),
    LEVEL2(ExifInterface.GPS_MEASUREMENT_2D),
    LEVEL3(ExifInterface.GPS_MEASUREMENT_3D),
    LEVEL4("4");

    private String level;

    FirmwareUpdateLevel(String str) {
        this.level = str;
    }

    public static FirmwareUpdateLevel makeFirmwareUpdateLevel(int i11) {
        if (i11 == 1) {
            return LEVEL1;
        }
        if (i11 == 2) {
            return LEVEL2;
        }
        if (i11 == 3) {
            return LEVEL3;
        }
        if (i11 != 4) {
            return null;
        }
        return LEVEL4;
    }
}
