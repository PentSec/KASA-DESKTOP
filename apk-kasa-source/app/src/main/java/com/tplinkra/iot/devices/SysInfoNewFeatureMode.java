package com.tplinkra.iot.devices;

/* JADX INFO: loaded from: classes7.dex */
public enum SysInfoNewFeatureMode {
    SD_CARD_ENCRYPTION(1),
    FULL_DUPLEX_AUDIO(2),
    OSD(3),
    MICROPHONE_ADJUSTMENT(4),
    P2P(5),
    WIFI_CONNECT_STATUS(6),
    UPNP(7),
    DETECTION_SUPPORT_ACTIVITY_ZONE(9),
    MOTOR_RECTIFY(10);

    private int value;

    SysInfoNewFeatureMode(int i11) {
        this.value = i11;
    }

    public static SysInfoNewFeatureMode fromValue(int i11) {
        for (SysInfoNewFeatureMode sysInfoNewFeatureMode : values()) {
            if (sysInfoNewFeatureMode.getValue() == i11) {
                return sysInfoNewFeatureMode;
            }
        }
        return null;
    }

    public int getValue() {
        return this.value;
    }

    public void setValue(int i11) {
        this.value = i11;
    }
}
