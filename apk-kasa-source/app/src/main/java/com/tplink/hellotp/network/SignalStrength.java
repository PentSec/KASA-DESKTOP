package com.tplink.hellotp.network;

import u7.h;

/* JADX INFO: loaded from: classes3.dex */
public class SignalStrength {

    public enum Quality {
        WEAK("weak"),
        MODERATE("moderate"),
        STRONG("strong");

        private String value;

        Quality(String str) {
            this.value = str;
        }

        public static Quality fromValue(String str) {
            for (Quality quality : values()) {
                if (quality.getValue().equalsIgnoreCase(str)) {
                    return quality;
                }
            }
            return null;
        }

        public String getValue() {
            return this.value;
        }

        public void setValue(String str) {
            this.value = str;
        }
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f21789a;

        static {
            int[] iArr = new int[Quality.values().length];
            f21789a = iArr;
            try {
                iArr[Quality.WEAK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21789a[Quality.MODERATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f21789a[Quality.STRONG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static Quality a(int i11) {
        return b(i11) < 30 ? Quality.WEAK : b(i11) > 80 ? Quality.STRONG : Quality.MODERATE;
    }

    private static int b(int i11) {
        int i12 = (i11 + 90) * 2;
        if (i12 > 100) {
            return 100;
        }
        if (i12 < 0) {
            return 0;
        }
        return i12;
    }

    public static int c(int i11) {
        int i12 = a.f21789a[a(i11).ordinal()];
        if (i12 == 1) {
            return h.ic_wi_fi_fair;
        }
        if (i12 == 2) {
            return h.ic_wi_fi_good;
        }
        if (i12 != 3) {
            return 0;
        }
        return h.ic_wi_fi_great;
    }
}
