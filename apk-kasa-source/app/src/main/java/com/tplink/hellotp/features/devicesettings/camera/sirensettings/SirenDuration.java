package com.tplink.hellotp.features.devicesettings.camera.sirensettings;

/* JADX INFO: loaded from: classes3.dex */
public enum SirenDuration {
    LONGEST(300),
    LONG(120),
    SHORT(30);

    private int sirenDurationInSeconds;

    SirenDuration(int i11) {
        this.sirenDurationInSeconds = i11;
    }

    public static SirenDuration fromValue(int i11) {
        return i11 != 30 ? i11 != 120 ? i11 != 300 ? SHORT : LONGEST : LONG : SHORT;
    }

    public static int resolveSirenDurationTime(SirenDuration sirenDuration) {
        if (sirenDuration == null) {
            return 30;
        }
        return sirenDuration.getValue();
    }

    public int getValue() {
        return this.sirenDurationInSeconds;
    }
}
