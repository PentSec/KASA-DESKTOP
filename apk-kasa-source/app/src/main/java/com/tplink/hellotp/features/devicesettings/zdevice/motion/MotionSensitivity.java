package com.tplink.hellotp.features.devicesettings.zdevice.motion;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public enum MotionSensitivity {
    HIGH(100, "high"),
    NORMAL(700, "normal"),
    LOW(1400, "low");

    private String name;
    private int sensitivityLevel;

    MotionSensitivity(int i11, String str) {
        this.sensitivityLevel = i11;
        this.name = str;
    }

    @Nullable
    public static MotionSensitivity fromValue(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (MotionSensitivity motionSensitivity : values()) {
            if (motionSensitivity.getName().equals(str)) {
                return motionSensitivity;
            }
        }
        return null;
    }

    public String getName() {
        return this.name;
    }

    public int getSensitivityLevel() {
        return this.sensitivityLevel;
    }

    @NonNull
    public static MotionSensitivity fromValue(Integer num) {
        if (num == null) {
            return NORMAL;
        }
        int iIntValue = num.intValue();
        MotionSensitivity motionSensitivity = HIGH;
        if (iIntValue <= motionSensitivity.getSensitivityLevel()) {
            return motionSensitivity;
        }
        if (num.intValue() > motionSensitivity.getSensitivityLevel()) {
            int iIntValue2 = num.intValue();
            MotionSensitivity motionSensitivity2 = NORMAL;
            if (iIntValue2 <= motionSensitivity2.getSensitivityLevel()) {
                return motionSensitivity2;
            }
        }
        int iIntValue3 = num.intValue();
        MotionSensitivity motionSensitivity3 = NORMAL;
        return iIntValue3 > motionSensitivity3.getSensitivityLevel() ? LOW : motionSensitivity3;
    }
}
