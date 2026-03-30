package com.tplink.libtpcontrols.tpthermostat;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public enum ThermostatHvacMode {
    HVAC_MODE_HEAT(0, "heat"),
    HVAC_MODE_COOL(1, "cool"),
    HVAC_MODE_HEAT_COOL(2, "heat_cool"),
    HVAC_MODE_ECO(3, "eco"),
    HVAC_MODE_OFF(4, "off");

    private static Map<String, ThermostatHvacMode> stringToEnum = new HashMap();
    private String name;
    private int value;

    static {
        for (ThermostatHvacMode thermostatHvacMode : values()) {
            stringToEnum.put(thermostatHvacMode.toString(), thermostatHvacMode);
        }
    }

    ThermostatHvacMode(int i11, String str) {
        this.value = i11;
        this.name = str;
    }

    public static ThermostatHvacMode fromString(String str) {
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
