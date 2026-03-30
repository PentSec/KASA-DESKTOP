package com.tplink.hellotp.features.devicesettings.smartdimmer.gentleoff;

/* JADX INFO: loaded from: classes3.dex */
public enum GentleOffTime {
    THREE_SECONDS,
    TEN_SECONDS,
    THIRTY_SECONDS,
    ONE_MINUTE,
    FIVE_MINUTES,
    CUSTOM;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f17303a;

        static {
            int[] iArr = new int[GentleOffTime.values().length];
            f17303a = iArr;
            try {
                iArr[GentleOffTime.THREE_SECONDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17303a[GentleOffTime.TEN_SECONDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17303a[GentleOffTime.THIRTY_SECONDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17303a[GentleOffTime.ONE_MINUTE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f17303a[GentleOffTime.FIVE_MINUTES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static GentleOffTime fromValue(int i11) {
        return i11 != 3000 ? i11 != 10000 ? i11 != 30000 ? i11 != 60000 ? i11 != 300000 ? CUSTOM : FIVE_MINUTES : ONE_MINUTE : THIRTY_SECONDS : TEN_SECONDS : THREE_SECONDS;
    }

    public static int resolveGentleOffTime(GentleOffTime gentleOffTime) {
        int i11 = a.f17303a[gentleOffTime.ordinal()];
        if (i11 == 1) {
            return 3000;
        }
        if (i11 == 2) {
            return 10000;
        }
        if (i11 == 3) {
            return 30000;
        }
        if (i11 != 4) {
            return i11 != 5 ? -1 : 300000;
        }
        return 60000;
    }
}
