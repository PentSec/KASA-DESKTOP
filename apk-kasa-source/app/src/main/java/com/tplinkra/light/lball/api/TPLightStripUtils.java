package com.tplinkra.light.lball.api;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.iot.device.DeviceClient;
import com.tplinkra.iot.devices.lightingeffects.DeviceLightingEffectsHelper;
import com.tplinkra.iot.devices.lightingeffects.model.DeviceLightingEffect;
import com.tplinkra.light.lball.api.TPLightStripCommand;
import com.tplinkra.tpcommon.model.smartlife.iot.Method;
import com.tplinkra.tpcommon.model.smartlife.iot.Module;
import com.tplinkra.tpcommon.model.smartlife.iot.smartbulb.lightingservice.methods.LightingEffectData;
import com.tplinkra.tpcommon.tpclient.TPClientUtils;
import com.tplinkra.tpcommon.tpclient.TPDeviceResponse;
import java.lang.reflect.InvocationTargetException;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes7.dex */
public class TPLightStripUtils extends TPClientUtils {
    private static final SDKLogger logger = SDKLogger.v(TPLightStripUtils.class);
    private static DeviceLightingEffectsHelper helper = new DeviceLightingEffectsHelper();

    public static <T extends LightingEffectData> T convert(T t11, DeviceLightingEffect deviceLightingEffect) {
        return (T) TPLightingEffectUtils.convert(t11, deviceLightingEffect);
    }

    public static DeviceClient<TPDeviceResponse> getClient(IOTRequest iOTRequest, TPLightStripCommand tPLightStripCommand) {
        return getClient(iOTRequest, tPLightStripCommand, true);
    }

    public static TPLightStripCommand.Preset getPresetResponse(String str) {
        if (str != null) {
            return (TPLightStripCommand.Preset) Utils.C(str, TPLightStripCommand.Preset.class);
        }
        return null;
    }

    public static TPLightStripCommand getTPLightStripResponse(String str) {
        if (str != null) {
            return (TPLightStripCommand) Utils.C(str, TPLightStripCommand.class);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static TPLightStripCommand newCommand(Class cls, Class cls2) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        return new TPLightStripCommand((Module) cls2.getConstructor(cls).newInstance((Method) cls.getConstructor(new Class[0]).newInstance(new Object[0])));
    }

    public static TPLightStripCommand newLightStrip(Class cls) {
        try {
            return newCommand(cls, TPLightStripCommand.LightStrip.class);
        } catch (Exception e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            return null;
        }
    }

    public static TPLightStripCommand newLightingEffect(Class cls) {
        try {
            return newCommand(cls, TPLightStripCommand.LightingEffect.class);
        } catch (Exception e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            return null;
        }
    }

    public static TPLightStripCommand newSysInfoCommand(Class cls) {
        try {
            return newCommand(cls, TPLightStripCommand.SysInfo.class);
        } catch (Exception e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            return null;
        }
    }

    public static <T extends LightingEffectData> DeviceLightingEffect convert(T t11) {
        return TPLightingEffectUtils.convert(t11);
    }

    public static DeviceClient<TPDeviceResponse> getClient(IOTRequest iOTRequest, TPLightStripCommand tPLightStripCommand, boolean z11) {
        return (Configuration.getConfig().getTest() == null || Configuration.getConfig().getTest().getStubType() == null) ? TPClientUtils.getClient(iOTRequest, tPLightStripCommand, z11) : new TPSmartBulbStubClient(iOTRequest, tPLightStripCommand);
    }
}
