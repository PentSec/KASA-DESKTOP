package com.tplink.libtpp2pcommon.enumpkg;

/* JADX INFO: loaded from: classes6.dex */
public enum Resolution {
    NONE(-1, "null"),
    HD(0, "HD"),
    VGA(1, "VGA");

    private int key;
    private String value;

    Resolution(int value, String resolution) {
        this.key = value;
        this.value = resolution;
    }

    public static Resolution fromKey(int key) {
        for (Resolution resolution : values()) {
            if (resolution.key == key) {
                return resolution;
            }
        }
        return NONE;
    }

    public int getKey() {
        return this.key;
    }

    public String getValue() {
        return this.value;
    }
}
