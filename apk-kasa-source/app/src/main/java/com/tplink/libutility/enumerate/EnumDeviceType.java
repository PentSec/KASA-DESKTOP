package com.tplink.libutility.enumerate;

import androidx.annotation.NonNull;
import com.tplinkra.iot.devices.DeviceRegistry;

/* JADX INFO: loaded from: classes6.dex */
public enum EnumDeviceType {
    UNKNOWN("unknown"),
    TAPO_BULB("SMART.TAPOBULB"),
    TAPO_PLUG("SMART.TAPOPLUG"),
    TAPO_CAMERA("SMART.IPCAMERA"),
    TAPO_HUB("SMART.TAPOHUB"),
    TAPO_SENSOR("SMART.TAPOSENSOR"),
    TAPO_SWITCH("SMART.TAPOSWITCH"),
    TAPO_ENERGY("SMART.TAPOENERGY"),
    ROBOVAC("SMART.TAPOROBOVAC"),
    TAPO_DOORBELL("SMART.TAPODOORBELL"),
    KASA_PLUG("IOT.SMARTPLUGSWITCH"),
    KASA_BULB("IOT.SMARTBULB"),
    KASA_CAMERA(DeviceRegistry.IOT_CAMERA),
    KASA_HUB(DeviceRegistry.IOT_HUB),
    KASA_RANGE_EXTENDER("IOT.RANGEEXTENDER"),
    KASA_RE_PLUG("IOT.RANGEEXTENDER.SMARTPLUG"),
    KASA_SMART_ROUTER("IOT.ROUTER"),
    TAPO_REMODEL_KASA_HUB("SMART.KASAHUB"),
    TAPO_REMODEL_KASA_ENERGY("SMART.KASAENERGY"),
    TAPO_REMODEL_KASA_PLUG("SMART.KASAPLUG"),
    TAPO_REMODEL_KASA_SWITCH("SMART.KASASWITCH");

    private String deviceType;

    EnumDeviceType(String str) {
        this.deviceType = str;
    }

    @NonNull
    public static EnumDeviceType fromType(String str) {
        for (EnumDeviceType enumDeviceType : values()) {
            if (enumDeviceType.getDeviceType().equals(str)) {
                return enumDeviceType;
            }
        }
        return UNKNOWN;
    }

    public String getDeviceType() {
        return this.deviceType;
    }

    public boolean isKasa() {
        return this == KASA_PLUG || this == KASA_BULB || this == KASA_CAMERA || this == KASA_HUB || this == KASA_RANGE_EXTENDER || this == KASA_RE_PLUG || this == KASA_SMART_ROUTER;
    }

    public boolean isKasaIoT() {
        return this == KASA_PLUG || this == KASA_BULB;
    }

    public boolean isTapoRemodelKasaType() {
        return this == TAPO_REMODEL_KASA_HUB || this == TAPO_REMODEL_KASA_ENERGY || this == TAPO_REMODEL_KASA_PLUG || this == TAPO_REMODEL_KASA_SWITCH;
    }
}
