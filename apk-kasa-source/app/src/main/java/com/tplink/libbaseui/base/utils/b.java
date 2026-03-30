package com.tplink.libbaseui.base.utils;

import android.content.Context;
import android.graphics.Color;
import androidx.annotation.Nullable;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.bean.bulb.IoTBulbDevice;
import com.tplink.libtapoiotnetwork.bean.colorbulb.AutoLightBean;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.bean.lightstrip.IoTLightStripDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.bulb.DesiredStatesBean;
import java.util.Locale;

/* JADX INFO: compiled from: ColorBulbUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {
    public static int a(int i11, int i12) {
        return Color.HSVToColor(new float[]{(float) (((double) i11) * 1.0d), (float) ((((double) i12) * 1.0d) / 100.0d), 1.0f});
    }

    public static String b(Context context, String str) {
        return context.getString(AutoLightBean.MODE_LIGHT_TRACK.equals(str) ? rz.i.light_track : AutoLightBean.MODE_LIGHT_COMPENSATE.equals(str) ? rz.i.light_compensate : rz.i.light_circadian);
    }

    public static int c(int i11, int i12, int i13) {
        if (i11 == 0) {
            return a(i12, i13);
        }
        return -1;
    }

    public static int d(LightStateBean lightStateBean) {
        if (lightStateBean == null) {
            return -1;
        }
        return c(lightStateBean.getColorTemp(), lightStateBean.getHue(), lightStateBean.getSaturation());
    }

    public static String e(int i11) {
        return i11 == 0 ? "" : String.format("%s%d%s", "(", Integer.valueOf(i11), "K)");
    }

    public static String f(int i11) {
        return i11 == 0 ? "" : String.format("%s%d%s", "(K", Integer.valueOf(i11), ")");
    }

    @Nullable
    public static int[] g(@Nullable BaseALIoTDevice baseALIoTDevice) {
        if (baseALIoTDevice == null) {
            return null;
        }
        Object localIoTDevice = baseALIoTDevice.getLocalIoTDevice();
        if (localIoTDevice instanceof IoTBulbDevice) {
            return ((IoTBulbDevice) localIoTDevice).getColorTempRange();
        }
        return null;
    }

    public static int h(DesiredStatesBean desiredStatesBean) {
        if (desiredStatesBean == null) {
            return 0;
        }
        if (desiredStatesBean.isOn() && desiredStatesBean.isAuto()) {
            return 0;
        }
        if (!desiredStatesBean.isOn()) {
            return Color.parseColor("#D4E2EE");
        }
        if (desiredStatesBean.getColorTemp() != 0) {
            return -2147483647;
        }
        return a(desiredStatesBean.getHue(), desiredStatesBean.getSaturation());
    }

    public static boolean i(@Nullable int[] iArr) {
        return iArr != null && iArr.length == 2 && iArr[0] <= iArr[1];
    }

    public static int j(String str, int i11) {
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(str);
        if (baseALIoTDeviceW0 == null || !(baseALIoTDeviceW0.getLocalIoTDevice() instanceof LocalIoTBaseDevice)) {
            return -657931;
        }
        LocalIoTBaseDevice localIoTBaseDevice = (LocalIoTBaseDevice) baseALIoTDeviceW0.getLocalIoTDevice();
        if (localIoTBaseDevice instanceof IoTLightStripDevice) {
            return k(((IoTLightStripDevice) localIoTBaseDevice).getColorTempRange(), i11);
        }
        if (localIoTBaseDevice instanceof IoTBulbDevice) {
            return k(((IoTBulbDevice) localIoTBaseDevice).getColorTempRange(), i11);
        }
        return -657931;
    }

    public static int k(@Nullable int[] iArr, int i11) {
        int i12;
        int i13;
        if (iArr == null || iArr.length != 2 || (i12 = iArr[0]) == (i13 = iArr[1]) || i12 > i13) {
            return -657931;
        }
        int[] iArr2 = {255, 245, 116};
        int[] iArr3 = {BR.ssid, 245, BR.step};
        int[] iArr4 = {51, 245, 255};
        float f11 = Float.parseFloat(String.format(Locale.ENGLISH, "%.2f", Float.valueOf((i11 - i12) / ((i13 - i12) + 0.0f))));
        if (f11 == 0.5f) {
            return -657931;
        }
        if (f11 < 0.5f) {
            float f12 = f11 * 2.0f;
            float f13 = 1.0f - f12;
            return Color.rgb((int) ((iArr2[1] * f12) + (iArr2[0] * f13)), (int) ((iArr3[1] * f12) + (iArr3[0] * f13)), (int) ((iArr4[1] * f12) + (iArr4[0] * f13)));
        }
        float f14 = (f11 - 0.5f) * 2.0f;
        float f15 = 1.0f - f14;
        return Color.rgb((int) ((iArr2[2] * f14) + (iArr2[1] * f15)), (int) ((iArr3[2] * f14) + (iArr3[1] * f15)), (int) ((iArr4[2] * f14) + (iArr4[1] * f15)));
    }

    public static String l(int i11) {
        String upperCase = Integer.toHexString(i11 & 16777215).toUpperCase();
        int length = upperCase.length();
        StringBuilder sb2 = new StringBuilder();
        int i12 = 6 - length;
        for (int i13 = 0; i13 < i12; i13++) {
            sb2.append("0");
        }
        sb2.append(upperCase);
        return sb2.toString();
    }
}
