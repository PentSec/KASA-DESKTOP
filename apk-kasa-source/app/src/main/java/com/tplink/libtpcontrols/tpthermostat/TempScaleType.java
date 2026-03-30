package com.tplink.libtpcontrols.tpthermostat;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public enum TempScaleType {
    SCALE_TYPE_C(0, "C"),
    SCALE_TYPE_F(1, "F");

    private static Map<String, TempScaleType> stringToEnum = new HashMap();
    private String name;
    private int value;

    static {
        for (TempScaleType tempScaleType : values()) {
            stringToEnum.put(tempScaleType.toString(), tempScaleType);
        }
    }

    TempScaleType(int i11, String str) {
        this.value = i11;
        this.name = str;
    }

    public static TempScaleType fromString(String str) {
        return stringToEnum.get(str);
    }

    public String getName() {
        return this.name;
    }

    public int getValue() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        return getName();
    }
}
