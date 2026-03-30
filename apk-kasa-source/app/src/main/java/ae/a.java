package ae;

import android.content.Context;
import android.graphics.Color;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.core.graphics.ColorUtils;
import com.tplink.hellotp.features.device.b;
import com.tplink.hellotp.features.device.detail.light.picker.grid.ColorGridPickerRegistry;
import com.tplink.hellotp.features.device.light.LightType;
import com.tplink.hellotp.model.LightPreferredState;
import com.tplink.hellotp.ui.ColorGradientView;
import com.tplink.hellotp.ui.WhiteGradientView;
import com.tplink.hellotp.util.h;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.common.LightState;
import u7.p;

/* JADX INFO: compiled from: LightColorResolver.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {
    public static int a(int i11, float f11) {
        return Color.argb(Math.round(Color.alpha(i11) * f11), Color.red(i11), Color.green(i11), Color.blue(i11));
    }

    private static String b(Context context, int i11, int i12) {
        return ColorGradientView.c(context, i11, i12);
    }

    public static String c(Context context, int i11, int i12, int i13) {
        return !j(Integer.valueOf(i13)) ? b(context, i11, i12) : d(context, i13);
    }

    public static String d(Context context, int i11) {
        if (i11 == 2000) {
            return context.getString(p.bulb_warm_amber);
        }
        return WhiteGradientView.b(context, com.tplink.hellotp.ui.d.a(i11 > 6500 || i11 < 2700), i11);
    }

    public static int e(DeviceContext deviceContext, g gVar) {
        return g(deviceContext, b.b(gVar));
    }

    public static int f(DeviceContext deviceContext, LightPreferredState lightPreferredState) {
        return g(deviceContext, b.c(lightPreferredState));
    }

    public static int g(DeviceContext deviceContext, @NonNull LightState lightState) {
        return h(deviceContext) ? l(lightState) : j(lightState.getColorTemperature()) ? u(deviceContext) ? q(deviceContext, lightState.getColorTemperature()) : p(deviceContext, lightState.getColorTemperature()) : (k(lightState) || f.n(deviceContext, lightState)) ? u(deviceContext) ? o(lightState) : n(lightState) : u(deviceContext) ? q(deviceContext, 2700) : p(deviceContext, 2700);
    }

    private static boolean h(DeviceContext deviceContext) {
        return f.f(deviceContext);
    }

    public static boolean i(@ColorInt int i11) {
        return ColorUtils.calculateLuminance(i11) < 0.5d;
    }

    private static boolean j(Integer num) {
        return (num == null || num.intValue() == 0) ? false : true;
    }

    private static boolean k(LightState lightState) {
        return f.j(lightState);
    }

    @ColorInt
    private static int l(@NonNull LightState lightState) {
        return ColorUtils.HSLToColor(new float[]{48.0f, Utils.J(lightState.getBrightness(), 1) / 100.0f, 0.77f});
    }

    @ColorInt
    public static int m(@NonNull Integer num) {
        return ColorUtils.HSLToColor(new float[]{48.0f, Utils.J(num, 1) / 100.0f, 0.77f});
    }

    private static int n(LightState lightState) {
        int[] iArrC = com.tplinkra.common.color.ColorUtils.c(Utils.J(lightState.getHue(), 0) / 360.0f, Utils.J(lightState.getSaturation(), 0) / 100.0f, 1.0f);
        return Color.rgb(iArrC[0], iArrC[1], iArrC[2]);
    }

    @Deprecated
    private static int o(LightState lightState) {
        return ColorGradientView.a(Utils.J(lightState.getHue(), 0), Utils.J(lightState.getSaturation(), 0), Utils.J(lightState.getBrightness(), 0));
    }

    private static int p(DeviceContext deviceContext, Integer num) {
        ColorGridPickerRegistry.b bVarD;
        if (t(deviceContext)) {
            ColorGridPickerRegistry.Type type = ColorGridPickerRegistry.Type.WHITE_LIGHT_LINEAR_EXPANDED;
            bVarD = ColorGridPickerRegistry.d(type, ColorGridPickerRegistry.b(type));
        } else if (s(deviceContext)) {
            bVarD = ColorGridPickerRegistry.d(ColorGridPickerRegistry.Type.WHITE_LIGHT_LINEAR_EFFICIENT, ColorGridPickerRegistry.b(ColorGridPickerRegistry.Type.WHITE_LIGHT_EFFICIENT));
        } else {
            ColorGridPickerRegistry.Type type2 = ColorGridPickerRegistry.Type.WHITE_LIGHT_LINEAR;
            bVarD = ColorGridPickerRegistry.d(type2, ColorGridPickerRegistry.b(type2));
        }
        return h.c(bVarD.a(bVarD.b(Integer.valueOf(Utils.J(num, 0)))));
    }

    @Deprecated
    private static int q(DeviceContext deviceContext, Integer num) {
        return WhiteGradientView.c(com.tplink.hellotp.ui.d.a(t(deviceContext)), num.intValue());
    }

    @NonNull
    public static LightType r(DeviceContext deviceContext) {
        return deviceContext == null ? LightType.WHITE_LIGHT : DeviceRegistry.Light.KL125.equalsIgnoreCase(deviceContext.getModel()) ? LightType.WHITE_LIGHT_KL125 : (DeviceRegistry.Light.KL135.equalsIgnoreCase(deviceContext.getModel()) || t(deviceContext)) ? LightType.WHITE_LIGHT_EXPANDED : s(deviceContext) ? LightType.WHITE_LIGHT_EFFICIENT : LightType.WHITE_LIGHT;
    }

    private static boolean s(DeviceContext deviceContext) {
        return nb.b.a(deviceContext).a(deviceContext, "SUPPORTS_EFFICIENT_WHITE_LIGHT_ONLY");
    }

    private static boolean t(DeviceContext deviceContext) {
        com.tplink.hellotp.features.device.b bVar = new com.tplink.hellotp.features.device.b();
        bVar.c();
        b.C0246b c0246bA = bVar.a(deviceContext);
        return c0246bA != null && (c0246bA instanceof b.d);
    }

    private static boolean u(DeviceContext deviceContext) {
        return !nb.b.a(deviceContext).a(deviceContext, "SUPPORTS_NEW_UI");
    }
}
