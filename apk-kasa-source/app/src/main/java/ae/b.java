package ae;

import com.tplink.hellotp.model.LightPreferredState;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SmartDimmerDeviceState;

/* JADX INFO: compiled from: LightStateBuilder.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {
    public static LightState a(int i11, int i12, int i13, int i14) {
        LightState lightState = new LightState();
        lightState.setHue(Integer.valueOf(i11));
        lightState.setSaturation(Integer.valueOf(i12));
        lightState.setBrightness(Integer.valueOf(i13));
        lightState.setColorTemperature(Integer.valueOf(i14));
        return lightState;
    }

    public static LightState b(g gVar) {
        LightState lightState = new LightState();
        lightState.setHue(gVar.e());
        lightState.setSaturation(gVar.i());
        lightState.setBrightness(gVar.c());
        lightState.setColorTemperature(gVar.d());
        lightState.setMode(gVar.g());
        lightState.setRelayState(gVar.h());
        lightState.setIndex(gVar.f());
        return lightState;
    }

    public static LightState c(LightPreferredState lightPreferredState) {
        LightState lightState = new LightState();
        lightState.setHue(Integer.valueOf(lightPreferredState.getHue()));
        lightState.setSaturation(Integer.valueOf(lightPreferredState.getSaturation()));
        lightState.setBrightness(Integer.valueOf(lightPreferredState.getBrightness()));
        lightState.setColorTemperature(Integer.valueOf(lightPreferredState.getColorTemp()));
        lightState.setIndex(Integer.valueOf(lightPreferredState.getIndex()));
        return lightState;
    }

    public static LightState d(SmartDimmerDeviceState smartDimmerDeviceState) {
        LightState lightState = new LightState();
        if (smartDimmerDeviceState == null) {
            return lightState;
        }
        lightState.setBrightness(smartDimmerDeviceState.getBrightness());
        lightState.setRelayState(smartDimmerDeviceState.getRelayState());
        lightState.setMode(LightMode.NORMAL);
        return lightState;
    }
}
