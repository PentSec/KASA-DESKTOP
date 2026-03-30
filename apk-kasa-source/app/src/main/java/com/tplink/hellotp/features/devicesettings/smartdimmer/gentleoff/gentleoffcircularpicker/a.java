package com.tplink.hellotp.features.devicesettings.smartdimmer.gentleoff.gentleoffcircularpicker;

/* JADX INFO: compiled from: GentleOffUtils.java */
/* JADX INFO: loaded from: classes3.dex */
class a {
    public static int a(int i11) {
        if (i11 > 600) {
            i11 = 600;
        }
        if (i11 < 60) {
            i11 = 60;
        }
        return ((i11 - 60) * 100) / 540;
    }

    public static int b(int i11) {
        return Math.round((i11 * 18) / 100.0f);
    }

    public static int c(int i11) {
        return (b(i11) * 100) / 18;
    }

    public static int d(int i11) {
        return (b(i11) * 30) + 60;
    }
}
