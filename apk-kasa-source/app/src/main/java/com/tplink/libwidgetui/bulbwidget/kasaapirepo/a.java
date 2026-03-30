package com.tplink.libwidgetui.bulbwidget.kasaapirepo;

import android.graphics.Color;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import com.tplink.libwidgetui.bulbwidget.kasaapirepo.ColorGridPickerRegistry;
import com.tplinkra.common.color.ColorUtils;
import com.tplinkra.common.color.RGB;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.common.LightState;

/* JADX INFO: compiled from: LightColorResolver.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {
    public static int a(String str) {
        RGB rgbB = ColorUtils.b(str);
        return Color.rgb(rgbB.getRed() != null ? rgbB.getRed().intValue() : 0, rgbB.getGreen() != null ? rgbB.getGreen().intValue() : 0, rgbB.getBlue() != null ? rgbB.getBlue().intValue() : 0);
    }

    public static int b(@NonNull LightState lightState, boolean z11) {
        if (z11) {
            qb0.a.d("getDisplayColorInRGB", "shouldUseLegacyMode=false");
            return (lightState.getColorTemperature() == null || lightState.getColorTemperature().intValue() == 0) ? d(lightState) : e(lightState.getColorTemperature());
        }
        qb0.a.d("getDisplayColorInRGB", "hasColorSupported=true");
        return c(lightState);
    }

    @ColorInt
    private static int c(@NonNull LightState lightState) {
        return androidx.core.graphics.ColorUtils.HSLToColor(new float[]{48.0f, Utils.J(lightState.getBrightness(), 1) / 100.0f, 0.77f});
    }

    private static int d(LightState lightState) {
        int[] iArrC = ColorUtils.c(Utils.J(lightState.getHue(), 0) / 360.0f, Utils.J(lightState.getSaturation(), 0) / 100.0f, 1.0f);
        return Color.rgb(iArrC[0], iArrC[1], iArrC[2]);
    }

    private static int e(Integer num) {
        ColorGridPickerRegistry.Type type = ColorGridPickerRegistry.Type.WHITE_LIGHT_LINEAR;
        ColorGridPickerRegistry.b bVarB = ColorGridPickerRegistry.b(type, ColorGridPickerRegistry.a(type));
        return a(bVarB.a(bVarB.b(Integer.valueOf(Utils.J(num, 0)))));
    }
}
