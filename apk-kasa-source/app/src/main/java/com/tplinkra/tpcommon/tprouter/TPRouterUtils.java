package com.tplinkra.tpcommon.tprouter;

import com.tplinkra.common.color.ColorUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.common.SetRelayStateRequest;
import com.tplinkra.iot.devices.light.impl.TransitionLightStateRequest;
import com.tplinkra.iot.devices.router.impl.ControlCategory;
import com.tplinkra.iot.devices.router.impl.DeviceControl;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.lang.e;

/* JADX INFO: loaded from: classes7.dex */
public class TPRouterUtils {
    public static List<DeviceControl> a(Request request) {
        ArrayList arrayList = new ArrayList();
        if (request instanceof SetRelayStateRequest) {
            DeviceControl deviceControl = new DeviceControl();
            deviceControl.setControlCategory(ControlCategory.CONTROL_ON_OFF);
            deviceControl.setConfig(((SetRelayStateRequest) request).getState());
            arrayList.add(deviceControl);
        } else if (request instanceof TransitionLightStateRequest) {
            TransitionLightStateRequest transitionLightStateRequest = (TransitionLightStateRequest) request;
            DeviceControl deviceControl2 = new DeviceControl();
            deviceControl2.setControlCategory(ControlCategory.CONTROL_ON_OFF);
            deviceControl2.setConfig(Integer.valueOf(Utils.J(transitionLightStateRequest.getRelayState(), 1)));
            arrayList.add(deviceControl2);
            if (transitionLightStateRequest.getBrightness() != null) {
                DeviceControl deviceControl3 = new DeviceControl();
                arrayList.add(deviceControl3);
                deviceControl3.setControlCategory(ControlCategory.CONTROL_LEVEL);
                deviceControl3.setConfig(transitionLightStateRequest.getBrightness());
            }
            if (transitionLightStateRequest.getColorTemperature() != null && transitionLightStateRequest.getColorTemperature().intValue() > 0) {
                DeviceControl deviceControl4 = new DeviceControl();
                arrayList.add(deviceControl4);
                deviceControl4.setControlCategory(ControlCategory.CONTROL_ID_COLOR_TEMP);
                deviceControl4.setConfig(transitionLightStateRequest.getColorTemperature());
            } else if (!Utils.h0(transitionLightStateRequest.getHex())) {
                DeviceControl deviceControl5 = new DeviceControl();
                arrayList.add(deviceControl5);
                deviceControl5.setControlCategory(ControlCategory.CONTROL_COLOR);
                DeviceControl deviceControl6 = new DeviceControl();
                arrayList.add(deviceControl6);
                deviceControl6.setControlCategory(ControlCategory.CONTROL_LEVEL);
                int[] iArrD = d(transitionLightStateRequest.getHex());
                deviceControl5.setConfig(Integer.valueOf(iArrD[0]));
                deviceControl6.setConfig(Integer.valueOf(iArrD[1]));
            } else if (transitionLightStateRequest.getHue() != null && transitionLightStateRequest.getSaturation() != null) {
                DeviceControl deviceControl7 = new DeviceControl();
                arrayList.add(deviceControl7);
                deviceControl7.setControlCategory(ControlCategory.CONTROL_COLOR);
                deviceControl7.setConfig(Integer.valueOf(b(transitionLightStateRequest.getHue().intValue(), transitionLightStateRequest.getSaturation().intValue())));
            }
        }
        return arrayList;
    }

    public static int b(int i11, int i12) {
        return Integer.parseInt(e.h(Integer.toHexString(i12), 4, "0") + e.h(Integer.toHexString(i11), 4, "0"), 16);
    }

    public static int[] c(int i11, int i12, int i13) {
        return new int[]{b(i11, i12), i13};
    }

    public static int[] d(String str) {
        int[] iArrG = ColorUtils.g(str);
        return c(iArrG[0], iArrG[1], iArrG[2]);
    }

    public static int e(int i11) {
        return Integer.valueOf(e.h(Integer.toHexString(i11), 8, "0").substring(4, 8), 16).intValue();
    }

    public static int f(int i11) {
        return Integer.valueOf(e.h(Integer.toHexString(i11), 8, "0").substring(0, 4), 16).intValue();
    }
}
