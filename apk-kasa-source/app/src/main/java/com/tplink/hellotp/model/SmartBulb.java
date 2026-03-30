package com.tplink.hellotp.model;

import android.content.Context;
import cn.f;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.tplink.hellotp.model.BaseDevice;
import com.tplink.hellotp.ui.ColorGradientView;
import com.tplink.smarthome.model.SmartDevice;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.RePowerState;
import com.tplinkra.iot.devices.light.impl.LightDeviceState;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class SmartBulb extends SmartDevice {
    public static final int COLOR_CAPACITY_NOT_SUPPORT = 0;
    public static final int COLOR_CAPACITY_SUPPORT = 1;
    public static final String DEVICE_TYPE = "IOT.SMARTBULB";
    public static final int IGNORE_FALSE = 0;
    public static final int IGNORE_TRUE = 1;
    public static final String STATE_LIGHT_MODE_CIRCADIAN = "circadian";
    public static final String STATE_LIGHT_MODE_NORMAL = "normal";
    public static final int STATE_OFF = 0;
    public static final int STATE_ON = 1;
    private static final String TAG = "SmartBulb";
    private static final long serialVersionUID = -4917187530646522177L;
    public int lightCapacityIsColor;
    public int lightCapacityIsDimmable;
    public int lightCapacityIsTempColor;
    public LightState lightDefaultBehaviorApp;
    public LightState lightDefaultBehaviorPower;
    public ArrayList<LightPreferredState> lightPreferredState;
    public LightState lightState;
    public RePowerState rePowerState;

    public enum ColorCapacity {
        COLOR,
        VARIABLE_TEMP,
        DIMMABLE,
        NONE
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f21732a;

        static {
            int[] iArr = new int[ColorCapacity.values().length];
            f21732a = iArr;
            try {
                iArr[ColorCapacity.COLOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21732a[ColorCapacity.VARIABLE_TEMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f21732a[ColorCapacity.DIMMABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public SmartBulb() {
        setType("IOT.SMARTBULB");
        this.typeOrder = BaseDevice.TypeOrder.SMART_BULB.ordinal();
        this.lightPreferredState = new ArrayList<>();
        this.lightState = new LightState();
        this.lightDefaultBehaviorApp = new LightState();
        this.lightDefaultBehaviorPower = new LightState();
    }

    @JsonIgnore
    public static String HSBTToName(Context context, int i11, int i12, int i13, int i14) {
        return i14 == 0 ? ColorGradientView.c(context, i11, i12) : ae.a.d(context, i14);
    }

    @JsonIgnore
    public static void cloneSmartBulbField(SmartBulb smartBulb, SmartBulb smartBulb2) {
        smartBulb2.setLightCapacityIsColor(smartBulb.getLightCapacityIsColor());
        smartBulb2.setLightCapacityIsTempColor(smartBulb.getLightCapacityIsTempColor());
        smartBulb2.setLightCapacityIsDimmable(smartBulb.getLightCapacityIsDimmable());
        smartBulb2.setLightStatusMode(smartBulb.getLightStatusMode());
        smartBulb2.setLightStatusOnOff(smartBulb.getLightStatusOnOff());
        smartBulb2.setLightStatusHue(smartBulb.getLightStatusHue());
        smartBulb2.setLightStatusSaturation(smartBulb.getLightStatusSaturation());
        smartBulb2.setLightStatusBrightness(smartBulb.getLightStatusBrightness());
        smartBulb2.setLightStatusColorTemp(smartBulb.getLightStatusColorTemp());
        smartBulb2.setLightPreferredState(smartBulb.getLightPreferredState());
    }

    @JsonIgnore
    public static boolean isSmartBulb(String str) {
        return "IOT.SMARTBULB".equalsIgnoreCase(str);
    }

    @JsonIgnore
    public ColorCapacity getColorCapacity() {
        return this.lightCapacityIsColor == 1 ? ColorCapacity.COLOR : this.lightCapacityIsTempColor == 1 ? ColorCapacity.VARIABLE_TEMP : this.lightCapacityIsDimmable == 1 ? ColorCapacity.DIMMABLE : ColorCapacity.NONE;
    }

    public int getLightCapacityIsColor() {
        return this.lightCapacityIsColor;
    }

    public int getLightCapacityIsDimmable() {
        return this.lightCapacityIsDimmable;
    }

    public int getLightCapacityIsTempColor() {
        return this.lightCapacityIsTempColor;
    }

    public LightState getLightDefaultBehaviorApp() {
        return this.lightDefaultBehaviorApp;
    }

    public LightState getLightDefaultBehaviorPower() {
        return this.lightDefaultBehaviorPower;
    }

    public ArrayList<LightPreferredState> getLightPreferredState() {
        return this.lightPreferredState;
    }

    @JsonIgnore
    public int getLightStatusBrightness() {
        return this.lightState.getBrightness();
    }

    @JsonIgnore
    public int getLightStatusColorTemp() {
        return getColorCapacity() == ColorCapacity.DIMMABLE ? f.f2111v.intValue() : this.lightState.getColorTemp();
    }

    @JsonIgnore
    public int getLightStatusHue() {
        return this.lightState.getHue();
    }

    @JsonIgnore
    public String getLightStatusMode() {
        return this.lightState.getMode();
    }

    @JsonIgnore
    public int getLightStatusOnOff() {
        return this.lightState.getOnOff();
    }

    @JsonIgnore
    public int getLightStatusSaturation() {
        return this.lightState.getSaturation();
    }

    public RePowerState getRePowerState() {
        return this.rePowerState;
    }

    @JsonIgnore
    public boolean isPowerOn() {
        return getLightStatusOnOff() == 1;
    }

    @JsonIgnore
    public boolean isSupportCircadianMode() {
        int i11 = a.f21732a[getColorCapacity().ordinal()];
        return i11 == 1 || i11 == 2;
    }

    public void setLightCapacityIsColor(int i11) {
        this.lightCapacityIsColor = i11;
        DeviceContextImpl deviceContextImpl = this.deviceContext;
        if (deviceContextImpl == null || !"IOT.SMARTBULB".equalsIgnoreCase(deviceContextImpl.getDeviceType())) {
            return;
        }
        LightDeviceState lightDeviceState = (LightDeviceState) this.deviceContext.getDeviceState();
        if (lightDeviceState == null) {
            lightDeviceState = new LightDeviceState();
            this.deviceContext.setDeviceState(lightDeviceState);
        }
        lightDeviceState.setIsColor(Integer.valueOf(i11));
    }

    public void setLightCapacityIsDimmable(int i11) {
        this.lightCapacityIsDimmable = i11;
        DeviceContextImpl deviceContextImpl = this.deviceContext;
        if (deviceContextImpl == null || !"IOT.SMARTBULB".equalsIgnoreCase(deviceContextImpl.getDeviceType())) {
            return;
        }
        LightDeviceState lightDeviceState = (LightDeviceState) this.deviceContext.getDeviceState();
        if (lightDeviceState == null) {
            lightDeviceState = new LightDeviceState();
            this.deviceContext.setDeviceState(lightDeviceState);
        }
        lightDeviceState.setIsDimmable(Integer.valueOf(i11));
    }

    public void setLightCapacityIsTempColor(int i11) {
        this.lightCapacityIsTempColor = i11;
        DeviceContextImpl deviceContextImpl = this.deviceContext;
        if (deviceContextImpl == null || !"IOT.SMARTBULB".equalsIgnoreCase(deviceContextImpl.getDeviceType())) {
            return;
        }
        LightDeviceState lightDeviceState = (LightDeviceState) this.deviceContext.getDeviceState();
        if (lightDeviceState == null) {
            lightDeviceState = new LightDeviceState();
            this.deviceContext.setDeviceState(lightDeviceState);
        }
        lightDeviceState.setIsVariableColorTemp(Integer.valueOf(i11));
    }

    public void setLightDefaultBehaviorApp(LightState lightState) {
        this.lightDefaultBehaviorApp = lightState;
        DeviceContextImpl deviceContextImpl = this.deviceContext;
        if (deviceContextImpl == null || !"IOT.SMARTBULB".equalsIgnoreCase(deviceContextImpl.getDeviceType())) {
            return;
        }
        LightDeviceState lightDeviceState = (LightDeviceState) this.deviceContext.getDeviceState();
        if (lightDeviceState == null) {
            lightDeviceState = new LightDeviceState();
            this.deviceContext.setDeviceState(lightDeviceState);
        }
        lightDeviceState.setDefaultLightStateApp(lightState.getSDKLightState());
    }

    public void setLightDefaultBehaviorPower(LightState lightState) {
        this.lightDefaultBehaviorPower = lightState;
        DeviceContextImpl deviceContextImpl = this.deviceContext;
        if (deviceContextImpl == null || !"IOT.SMARTBULB".equalsIgnoreCase(deviceContextImpl.getDeviceType())) {
            return;
        }
        LightDeviceState lightDeviceState = (LightDeviceState) this.deviceContext.getDeviceState();
        if (lightDeviceState == null) {
            lightDeviceState = new LightDeviceState();
            this.deviceContext.setDeviceState(lightDeviceState);
        }
        lightDeviceState.setDefaultLightStatePower(lightState.getSDKLightState());
    }

    public void setLightPreferredState(ArrayList<LightPreferredState> arrayList) {
        this.lightPreferredState = arrayList;
        DeviceContextImpl deviceContextImpl = this.deviceContext;
        if (deviceContextImpl == null || !"IOT.SMARTBULB".equalsIgnoreCase(deviceContextImpl.getDeviceType())) {
            return;
        }
        LightDeviceState lightDeviceState = (LightDeviceState) this.deviceContext.getDeviceState();
        if (lightDeviceState == null) {
            lightDeviceState = new LightDeviceState();
            this.deviceContext.setDeviceState(lightDeviceState);
        }
        if (lightDeviceState.getLightState() == null) {
            lightDeviceState.setLightState(new com.tplinkra.iot.devices.common.LightState());
        }
        List<com.tplinkra.iot.devices.common.LightState> preferredState = lightDeviceState.getPreferredState();
        if (preferredState == null) {
            preferredState = new ArrayList<>();
        }
        preferredState.clear();
        for (LightPreferredState lightPreferredState : getLightPreferredState()) {
            com.tplinkra.iot.devices.common.LightState lightState = new com.tplinkra.iot.devices.common.LightState();
            preferredState.add(lightPreferredState.getIndex(), lightState);
            lightState.setIndex(Integer.valueOf(lightPreferredState.getIndex()));
            lightState.setHue(Integer.valueOf(lightPreferredState.getHue()));
            lightState.setSaturation(Integer.valueOf(lightPreferredState.getSaturation()));
            lightState.setBrightness(Integer.valueOf(lightPreferredState.getBrightness()));
            lightState.setColorTemperature(Integer.valueOf(lightPreferredState.getColorTemp()));
        }
    }

    @JsonIgnore
    public void setLightPreferredStateAtIndex(LightPreferredState lightPreferredState) {
        this.lightPreferredState.get(lightPreferredState.getIndex()).clonePreset(lightPreferredState);
    }

    @JsonIgnore
    public void setLightStatusBrightness(int i11) {
        this.lightState.setBrightness(i11);
        DeviceContextImpl deviceContextImpl = this.deviceContext;
        if (deviceContextImpl == null || !"IOT.SMARTBULB".equalsIgnoreCase(deviceContextImpl.getDeviceType())) {
            return;
        }
        LightDeviceState lightDeviceState = (LightDeviceState) this.deviceContext.getDeviceState();
        if (lightDeviceState == null) {
            lightDeviceState = new LightDeviceState();
            this.deviceContext.setDeviceState(lightDeviceState);
        }
        com.tplinkra.iot.devices.common.LightState lightState = lightDeviceState.getLightState();
        if (lightState == null) {
            lightState = new com.tplinkra.iot.devices.common.LightState();
            lightDeviceState.setLightState(lightState);
        }
        lightState.setBrightness(Integer.valueOf(i11));
    }

    @JsonIgnore
    public void setLightStatusColorTemp(int i11) {
        this.lightState.setColorTemp(i11);
        DeviceContextImpl deviceContextImpl = this.deviceContext;
        if (deviceContextImpl == null || !"IOT.SMARTBULB".equalsIgnoreCase(deviceContextImpl.getDeviceType())) {
            return;
        }
        LightDeviceState lightDeviceState = (LightDeviceState) this.deviceContext.getDeviceState();
        if (lightDeviceState == null) {
            lightDeviceState = new LightDeviceState();
            this.deviceContext.setDeviceState(lightDeviceState);
        }
        com.tplinkra.iot.devices.common.LightState lightState = lightDeviceState.getLightState();
        if (lightState == null) {
            lightState = new com.tplinkra.iot.devices.common.LightState();
            lightDeviceState.setLightState(lightState);
        }
        lightState.setColorTemperature(Integer.valueOf(i11));
    }

    @JsonIgnore
    public void setLightStatusHue(int i11) {
        this.lightState.setHue(i11);
        DeviceContextImpl deviceContextImpl = this.deviceContext;
        if (deviceContextImpl == null || !"IOT.SMARTBULB".equalsIgnoreCase(deviceContextImpl.getDeviceType())) {
            return;
        }
        LightDeviceState lightDeviceState = (LightDeviceState) this.deviceContext.getDeviceState();
        if (lightDeviceState == null) {
            lightDeviceState = new LightDeviceState();
            this.deviceContext.setDeviceState(lightDeviceState);
        }
        com.tplinkra.iot.devices.common.LightState lightState = lightDeviceState.getLightState();
        if (lightState == null) {
            lightState = new com.tplinkra.iot.devices.common.LightState();
            lightDeviceState.setLightState(lightState);
        }
        lightState.setHue(Integer.valueOf(i11));
    }

    @JsonIgnore
    public void setLightStatusMode(String str) {
        this.lightState.setMode(str);
        DeviceContextImpl deviceContextImpl = this.deviceContext;
        if (deviceContextImpl == null || !"IOT.SMARTBULB".equalsIgnoreCase(deviceContextImpl.getDeviceType())) {
            return;
        }
        LightDeviceState lightDeviceState = (LightDeviceState) this.deviceContext.getDeviceState();
        if (lightDeviceState == null) {
            lightDeviceState = new LightDeviceState();
            this.deviceContext.setDeviceState(lightDeviceState);
        }
        com.tplinkra.iot.devices.common.LightState lightState = lightDeviceState.getLightState();
        if (lightState == null) {
            lightState = new com.tplinkra.iot.devices.common.LightState();
            lightDeviceState.setLightState(lightState);
        }
        lightState.setMode(LightMode.fromValue(str));
    }

    @JsonIgnore
    public void setLightStatusOnOff(int i11) {
        this.lightState.setOnOff(i11);
    }

    @JsonIgnore
    public void setLightStatusSaturation(int i11) {
        this.lightState.setSaturation(i11);
        DeviceContextImpl deviceContextImpl = this.deviceContext;
        if (deviceContextImpl == null || !"IOT.SMARTBULB".equalsIgnoreCase(deviceContextImpl.getDeviceType())) {
            return;
        }
        LightDeviceState lightDeviceState = (LightDeviceState) this.deviceContext.getDeviceState();
        if (lightDeviceState == null) {
            lightDeviceState = new LightDeviceState();
            this.deviceContext.setDeviceState(lightDeviceState);
        }
        com.tplinkra.iot.devices.common.LightState lightState = lightDeviceState.getLightState();
        if (lightState == null) {
            lightState = new com.tplinkra.iot.devices.common.LightState();
            lightDeviceState.setLightState(lightState);
        }
        lightState.setSaturation(Integer.valueOf(i11));
    }

    public void setRePowerState(RePowerState rePowerState) {
        this.rePowerState = rePowerState;
        DeviceContextImpl deviceContextImpl = this.deviceContext;
        if (deviceContextImpl == null || !"IOT.SMARTBULB".equalsIgnoreCase(deviceContextImpl.getDeviceType())) {
            return;
        }
        LightDeviceState lightDeviceState = (LightDeviceState) this.deviceContext.getDeviceState();
        if (lightDeviceState == null) {
            lightDeviceState = new LightDeviceState();
            this.deviceContext.setDeviceState(lightDeviceState);
        }
        lightDeviceState.setDefaultRePowerState(rePowerState);
    }

    @JsonIgnore
    public LightPreferredState getLightPreferredState(int i11) {
        return this.lightPreferredState.get(i11);
    }
}
