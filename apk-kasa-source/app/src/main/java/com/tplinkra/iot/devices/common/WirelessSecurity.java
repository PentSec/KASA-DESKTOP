package com.tplinkra.iot.devices.common;

/* JADX INFO: loaded from: classes7.dex */
public enum WirelessSecurity {
    WPA2_PSK("WPA2_PSK"),
    WPA2_ENT("WPA2_ENT"),
    WPA_PSK("WPA_PSK"),
    WPA_ENT("WPA_ENT"),
    WPA_AUTO("WPA_AUTO"),
    NONE("NONE");

    private final String mSecurityType;

    WirelessSecurity(String str) {
        this.mSecurityType = str;
    }

    public static WirelessSecurity getOBWirelessSecurity(String str) {
        return str.equals("PSK2") ? WPA2_PSK : str.equals("ENT2") ? WPA2_ENT : str.equals("PSK") ? WPA_PSK : str.equals("ENT") ? WPA_ENT : str.equals("PSK_AUTO") ? WPA_AUTO : NONE;
    }

    public static WirelessSecurity getWirelessSecurity(String str) {
        try {
            return valueOf(str.toUpperCase().replace('-', '_'));
        } catch (Exception unused) {
            return NONE;
        }
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.mSecurityType;
    }
}
