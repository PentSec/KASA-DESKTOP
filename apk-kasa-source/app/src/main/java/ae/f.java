package ae;

import android.util.Log;
import androidx.annotation.Nullable;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.common.Protocol;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SmartDimmerDeviceState;
import com.tplinkra.iot.devices.light.impl.LightDeviceState;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: LightStateUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f349a = "f";

    private static void A(DeviceContext deviceContext, LightState lightState) {
        LightDeviceState lightDeviceState = (LightDeviceState) td0.b.e(deviceContext, LightDeviceState.class);
        if (lightDeviceState == null || lightDeviceState.getPreferredState() == null || lightState.getIndex() == null) {
            return;
        }
        z(lightDeviceState.getPreferredState(), lightState, lightState.getIndex().intValue());
    }

    private static void B(DeviceContext deviceContext, LightState lightState) {
        SmartDimmerDeviceState smartDimmerDeviceState = (SmartDimmerDeviceState) td0.b.e(deviceContext, SmartDimmerDeviceState.class);
        if (smartDimmerDeviceState == null || smartDimmerDeviceState.getPreferredStates() == null || lightState.getIndex() == null) {
            return;
        }
        z(smartDimmerDeviceState.getPreferredStates(), lightState, lightState.getIndex().intValue());
    }

    public static boolean a(DeviceContext deviceContext, IOTResponse iOTResponse) {
        return deviceContext.getProtocol() != null && deviceContext.getProtocol() == Protocol.UDP && iOTResponse != null && "failed to resolve command".equalsIgnoreCase(iOTResponse.getMsg()) && iOTResponse.getErrorCode() == null && iOTResponse.getException() == null && iOTResponse.getStatus() != null && iOTResponse.getStatus() == IOTResponseStatus.FAILED;
    }

    public static void b(DeviceContext deviceContext, int i11) {
        if (deviceContext.getDeviceState() instanceof LightDeviceState) {
            d(deviceContext, i11);
        }
    }

    private static void c(List<LightState> list, int i11) {
        LightState lightState;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            try {
                if (i13 >= list.size()) {
                    lightState = null;
                    break;
                }
                lightState = list.get(i13);
                if (lightState.getIndex().intValue() == i11) {
                    i12 = i13;
                    break;
                }
                i13++;
            } catch (ClassCastException | IndexOutOfBoundsException e11) {
                r.b(f349a, Log.getStackTraceString(e11));
                return;
            }
        }
        if (lightState != null) {
            list.remove(i12);
        }
    }

    private static void d(DeviceContext deviceContext, int i11) {
        LightDeviceState lightDeviceState = (LightDeviceState) td0.b.e(deviceContext, LightDeviceState.class);
        if (lightDeviceState == null || lightDeviceState.getPreferredState() == null) {
            return;
        }
        c(lightDeviceState.getPreferredState(), i11);
    }

    @Nullable
    public static LightState e(DeviceContext deviceContext, LightState lightState, List<LightState> list) {
        if (list == null) {
            list = Collections.emptyList();
        }
        for (LightState lightState2 : list) {
            if (lightState2 != null) {
                if (d.e(lightState2)) {
                    String strB = d.b(lightState2);
                    String strB2 = d.b(lightState);
                    if (!TextUtils.a(strB) && strB.equals(strB2)) {
                        return lightState2;
                    }
                } else {
                    boolean z11 = Utils.J(lightState2.getBrightness(), 0) == Utils.J(lightState.getBrightness(), 0);
                    boolean z12 = Utils.J(lightState2.getColorTemperature(), 0) == Utils.J(lightState.getColorTemperature(), 0);
                    if (!td0.b.m(deviceContext, "traits.devices.ColorTemperature")) {
                        z12 = true;
                    }
                    boolean z13 = Utils.J(lightState2.getHue(), 0) == Utils.J(lightState.getHue(), 0);
                    boolean z14 = Utils.J(lightState2.getSaturation(), 0) == Utils.J(lightState.getSaturation(), 0);
                    if (z11 && z12 && z13 && z14) {
                        return lightState2;
                    }
                }
            }
        }
        return null;
    }

    public static boolean f(DeviceContext deviceContext) {
        return (!td0.b.m(deviceContext, "traits.devices.Brightness") || td0.b.m(deviceContext, "traits.devices.ColorTemperature") || td0.b.m(deviceContext, "traits.devices.ColorSpectrum")) ? false : true;
    }

    public static boolean g(LightState lightState) {
        return (lightState == null || lightState.getBrightness() == null || j(lightState) || p(lightState)) ? false : true;
    }

    public static boolean h(LightState lightState) {
        return (lightState == null || lightState.getMode() == null || lightState.getMode() != LightMode.CIRCADIAN) ? false : true;
    }

    public static boolean i(LightState lightState, LightState lightState2) {
        if (lightState == null && lightState2 == null) {
            return false;
        }
        return lightState == null || lightState2 == null || new c().compare(lightState, lightState2) != 0;
    }

    public static boolean j(LightState lightState) {
        return (lightState == null || lightState.getHue() == null || lightState.getHue().intValue() < 0 || lightState.getSaturation() == null || lightState.getSaturation().intValue() <= 0) ? false : true;
    }

    public static boolean k(DeviceContext deviceContext) {
        LightDeviceState lightDeviceState;
        return (deviceContext == null || !(deviceContext.getDeviceState() instanceof LightDeviceState) || (lightDeviceState = (LightDeviceState) td0.b.e(deviceContext, LightDeviceState.class)) == null || lightDeviceState.getIsSupportFadeOnOff() == null || lightDeviceState.getIsSupportFadeOnOff().intValue() < 1) ? false : true;
    }

    public static boolean l(DeviceContext deviceContext) {
        LightDeviceState lightDeviceState;
        return (deviceContext == null || !(deviceContext.getDeviceState() instanceof LightDeviceState) || (lightDeviceState = (LightDeviceState) td0.b.e(deviceContext, LightDeviceState.class)) == null || lightDeviceState.getIsSupportLightEffect() == null || lightDeviceState.getIsSupportLightEffect().intValue() != 1) ? false : true;
    }

    public static boolean m(DeviceContext deviceContext) {
        LightDeviceState lightDeviceState;
        return (deviceContext == null || !(deviceContext.getDeviceState() instanceof LightDeviceState) || (lightDeviceState = (LightDeviceState) td0.b.e(deviceContext, LightDeviceState.class)) == null || lightDeviceState.getIsSupportRePower() == null || lightDeviceState.getIsSupportRePower().intValue() < 1) ? false : true;
    }

    public static boolean n(DeviceContext deviceContext, LightState lightState) {
        return o(deviceContext) && lightState != null && lightState.getColorTemperature() != null && lightState.getColorTemperature().intValue() == 0 && lightState.getHue() != null && lightState.getHue().intValue() == 0 && lightState.getSaturation() != null && lightState.getSaturation().intValue() == 0;
    }

    private static boolean o(DeviceContext deviceContext) {
        return (deviceContext == null || deviceContext.getModel() == null || (!DeviceRegistry.Light.KL400L5.equals(deviceContext.getModel()) && !DeviceRegistry.Light.KL400L10.equals(deviceContext.getModel()) && !DeviceRegistry.Light.KL420L5.equals(deviceContext.getModel()))) ? false : true;
    }

    public static boolean p(LightState lightState) {
        return (lightState == null || lightState.getColorTemperature() == null || lightState.getColorTemperature().intValue() <= 0) ? false : true;
    }

    @Nullable
    public static LightState q(LightState lightState, LightState lightState2) {
        if (lightState == null) {
            return lightState2;
        }
        if (lightState2 == null) {
            return null;
        }
        if (p(lightState)) {
            lightState2.setHue(0);
            lightState2.setSaturation(0);
        } else if (j(lightState)) {
            lightState2.setColorTemperature(0);
        }
        if (!g(lightState) && !d.e(lightState)) {
            lightState2.setLightingEffectState(null);
        }
        lightState2.merge(lightState);
        return lightState2;
    }

    @Nullable
    public static List<LightState> r(DeviceContext deviceContext) {
        SmartDimmerDeviceState smartDimmerDeviceState;
        if (deviceContext == null) {
            return null;
        }
        if (deviceContext.getDeviceState() instanceof LightDeviceState) {
            LightDeviceState lightDeviceState = (LightDeviceState) td0.b.e(deviceContext, LightDeviceState.class);
            if (lightDeviceState == null) {
                return null;
            }
            return lightDeviceState.getPreferredState();
        }
        if (!(deviceContext.getDeviceState() instanceof SmartDimmerDeviceState) || (smartDimmerDeviceState = (SmartDimmerDeviceState) td0.b.e(deviceContext, SmartDimmerDeviceState.class)) == null) {
            return null;
        }
        return smartDimmerDeviceState.getPreferredStates();
    }

    @Nullable
    public static LightState s(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return null;
        }
        if (!(deviceContext.getDeviceState() instanceof LightDeviceState)) {
            if (deviceContext.getDeviceState() instanceof SmartDimmerDeviceState) {
                return b.d((SmartDimmerDeviceState) deviceContext.getDeviceState());
            }
            return null;
        }
        LightDeviceState lightDeviceState = (LightDeviceState) td0.b.e(deviceContext, LightDeviceState.class);
        if (lightDeviceState == null) {
            return null;
        }
        return lightDeviceState.getLightState();
    }

    @Nullable
    public static LightState t(DeviceContext deviceContext, LightState lightState) {
        if (deviceContext.getDeviceState() instanceof LightDeviceState) {
            return v(deviceContext, lightState);
        }
        if ((deviceContext.getDeviceState() instanceof SmartDimmerDeviceState) && lightState.getBrightness() != null) {
            x(deviceContext, lightState.getBrightness().intValue());
        }
        return lightState;
    }

    public static void u(DeviceContext deviceContext, int i11) {
        if (deviceContext.getDeviceState() instanceof LightDeviceState) {
            w(deviceContext, i11);
        } else if (deviceContext.getDeviceState() instanceof SmartDimmerDeviceState) {
            x(deviceContext, i11);
        }
    }

    private static LightState v(DeviceContext deviceContext, LightState lightState) {
        LightState lightState2;
        LightDeviceState lightDeviceState = (LightDeviceState) td0.b.e(deviceContext, LightDeviceState.class);
        return (lightDeviceState == null || (lightState2 = lightDeviceState.getLightState()) == null) ? lightState : q(lightState, lightState2);
    }

    private static void w(DeviceContext deviceContext, int i11) {
        LightState lightState;
        LightDeviceState lightDeviceState = (LightDeviceState) td0.b.e(deviceContext, LightDeviceState.class);
        if (lightDeviceState == null || (lightState = lightDeviceState.getLightState()) == null) {
            return;
        }
        lightState.setBrightness(Integer.valueOf(i11));
    }

    private static void x(DeviceContext deviceContext, int i11) {
        SmartDimmerDeviceState smartDimmerDeviceState = (SmartDimmerDeviceState) td0.b.e(deviceContext, SmartDimmerDeviceState.class);
        if (smartDimmerDeviceState != null) {
            smartDimmerDeviceState.setBrightness(Integer.valueOf(i11));
        }
    }

    public static void y(DeviceContext deviceContext, LightState lightState) {
        if (deviceContext.getDeviceState() instanceof LightDeviceState) {
            A(deviceContext, lightState);
        } else if (deviceContext.getDeviceState() instanceof SmartDimmerDeviceState) {
            B(deviceContext, lightState);
        }
    }

    private static void z(List<LightState> list, LightState lightState, int i11) {
        LightState lightState2;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            try {
                if (i13 >= list.size()) {
                    lightState2 = null;
                    break;
                }
                lightState2 = list.get(i13);
                if (lightState2.getIndex().intValue() == i11) {
                    i12 = i13;
                    break;
                }
                i13++;
            } catch (ClassCastException | IndexOutOfBoundsException e11) {
                r.b(f349a, Log.getStackTraceString(e11));
                return;
            }
        }
        if (lightState2 != null) {
            list.set(i12, lightState);
        } else {
            list.add(lightState);
        }
    }
}
