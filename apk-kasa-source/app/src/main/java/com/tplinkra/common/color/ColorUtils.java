package com.tplinkra.common.color;

import org.apache.commons.lang.e;

/* JADX INFO: loaded from: classes7.dex */
public class ColorUtils {
    public static float[] a(String str) {
        return e(b(str));
    }

    public static RGB b(String str) {
        String strG = e.g(str, 6, '0');
        if (!strG.startsWith("#")) {
            strG = "#" + strG;
        }
        return new RGB(Integer.valueOf(strG.substring(1, 3), 16), Integer.valueOf(strG.substring(3, 5), 16), Integer.valueOf(strG.substring(5, 7), 16));
    }

    public static int[] c(float f11, float f12, float f13) {
        float fFloor = (f11 - ((float) Math.floor(f11))) * 6.0f;
        int i11 = (int) fFloor;
        float f14 = fFloor - i11;
        float f15 = (1.0f - f12) * f13;
        float f16 = (1.0f - (f14 * f12)) * f13;
        float f17 = (1.0f - ((1.0f - f14) * f12)) * f13;
        if (i11 == 0) {
            return h(f13, f17, f15);
        }
        if (i11 == 1) {
            return h(f16, f13, f15);
        }
        if (i11 == 2) {
            return h(f15, f13, f17);
        }
        if (i11 == 3) {
            return h(f15, f16, f13);
        }
        if (i11 == 4) {
            return h(f17, f15, f13);
        }
        if (i11 != 5) {
            return null;
        }
        return h(f13, f15, f16);
    }

    public static float[] d(int i11, int i12, int i13) {
        int i14 = i11 > i12 ? i11 : i12;
        if (i13 > i14) {
            i14 = i13;
        }
        int i15 = i11 < i12 ? i11 : i12;
        if (i13 < i15) {
            i15 = i13;
        }
        float f11 = i14;
        float f12 = f11 / 255.0f;
        float f13 = 0.0f;
        float f14 = i14 != 0 ? (i14 - i15) / f11 : 0.0f;
        if (f14 != 0.0f) {
            float f15 = i14 - i15;
            float f16 = (i14 - i11) / f15;
            float f17 = (i14 - i12) / f15;
            float f18 = (i14 - i13) / f15;
            float f19 = (i11 == i14 ? f18 - f17 : i12 == i14 ? (f16 + 2.0f) - f18 : (f17 + 4.0f) - f16) / 6.0f;
            f13 = f19 < 0.0f ? f19 + 1.0f : f19;
        }
        return new float[]{f13, f14, f12};
    }

    public static float[] e(RGB rgb) {
        return d(rgb.getRed().intValue(), rgb.getGreen().intValue(), rgb.getBlue().intValue());
    }

    public static int[] f(float[] fArr) {
        return new int[]{Integer.valueOf(new Float(fArr[0] * 360.0f).intValue()).intValue(), Integer.valueOf(new Float(fArr[1] * 100.0f).intValue()).intValue(), Integer.valueOf(new Float(fArr[2] * 100.0f).intValue()).intValue()};
    }

    public static int[] g(String str) {
        return f(a(str));
    }

    private static int[] h(float f11, float f12, float f13) {
        return new int[]{(int) (((double) (f11 * 255.0f)) + 0.5d), (int) (((double) (f12 * 255.0f)) + 0.5d), (int) (((double) (f13 * 255.0f)) + 0.5d)};
    }
}
