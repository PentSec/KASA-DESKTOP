package com.tplink.hellotp.util;

import android.graphics.Color;
import androidx.core.view.ViewCompat;
import com.tplink.hellotp.ui.WhiteGradientView;
import com.tplinkra.common.color.ColorUtils;
import com.tplinkra.common.color.HSB;
import com.tplinkra.common.color.RGB;

/* JADX INFO: compiled from: ColorUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class h {
    public static int a(int i11, int i12, int i13) {
        int[] iArrB = b(i11 / 360.0f, i12 / 100.0f, i13 / 100.0f);
        return (iArrB[2] << 0) | (iArrB[0] << 16) | ViewCompat.MEASURED_STATE_MASK | (iArrB[1] << 8);
    }

    private static int[] b(float f11, float f12, float f13) {
        int i11;
        int i12;
        int i13;
        if (f12 != 0.0f) {
            float fFloor = (f11 - ((float) Math.floor(f11))) * 6.0f;
            float fFloor2 = fFloor - ((float) Math.floor(fFloor));
            float f14 = (1.0f - f12) * f13;
            float f15 = (1.0f - (f12 * fFloor2)) * f13;
            float f16 = (1.0f - (f12 * (1.0f - fFloor2))) * f13;
            int i14 = (int) fFloor;
            if (i14 == 0) {
                i11 = (int) ((f13 * 255.0f) + 0.5f);
                i12 = (int) ((f16 * 255.0f) + 0.5f);
            } else {
                if (i14 != 1) {
                    if (i14 != 2) {
                        if (i14 == 3) {
                            i11 = (int) ((f14 * 255.0f) + 0.5f);
                            i12 = (int) ((f15 * 255.0f) + 0.5f);
                        } else if (i14 == 4) {
                            i11 = (int) ((f16 * 255.0f) + 0.5f);
                            i12 = (int) ((f14 * 255.0f) + 0.5f);
                        } else if (i14 != 5) {
                            i11 = 0;
                        } else {
                            i11 = (int) ((f13 * 255.0f) + 0.5f);
                            i12 = (int) ((f14 * 255.0f) + 0.5f);
                            i13 = (int) ((f15 * 255.0f) + 0.5f);
                        }
                        i13 = (int) ((f13 * 255.0f) + 0.5f);
                    } else {
                        i11 = (int) ((f14 * 255.0f) + 0.5f);
                        i12 = (int) ((f13 * 255.0f) + 0.5f);
                        i13 = (int) ((f16 * 255.0f) + 0.5f);
                    }
                    return new int[]{i11, i12, i13};
                }
                i11 = (int) ((f15 * 255.0f) + 0.5f);
                i12 = (int) ((f13 * 255.0f) + 0.5f);
            }
            i13 = (int) ((f14 * 255.0f) + 0.5f);
            return new int[]{i11, i12, i13};
        }
        i11 = (int) ((f13 * 255.0f) + 0.5f);
        i12 = i11;
        i13 = i12;
        return new int[]{i11, i12, i13};
    }

    public static int c(String str) {
        RGB rgbB = ColorUtils.b(str);
        return Color.rgb(rgbB.getRed() != null ? rgbB.getRed().intValue() : 0, rgbB.getGreen() != null ? rgbB.getGreen().intValue() : 0, rgbB.getBlue() != null ? rgbB.getBlue().intValue() : 0);
    }

    public static HSB d(float[] fArr) {
        int[] iArrF = ColorUtils.f(fArr);
        return new HSB(Double.valueOf(iArrF[0]), Double.valueOf(iArrF[1]), Double.valueOf(iArrF[2]));
    }

    public static String e(int i11) {
        return String.format("#%06X", Integer.valueOf(i11 & 16777215));
    }

    public static int f(int i11) {
        return WhiteGradientView.c(com.tplink.hellotp.ui.d.a(i11 > 6500 || i11 < 2700), i11);
    }
}
