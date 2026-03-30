package com.tplinkra.light.lball.api;

import com.google.android.gms.common.ConnectionResult;
import com.tplink.iab.beans.SubscriptionState;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.device.DeviceClient;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.Protocol;
import com.tplinkra.iot.exceptions.UnsupportedCapabilityException;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.light.lball.api.TPSmartBulbCommand;
import com.tplinkra.tpcommon.model.smartlife.iot.Method;
import com.tplinkra.tpcommon.model.smartlife.iot.Module;
import com.tplinkra.tpcommon.model.smartlife.iot.common.setupgradewarmodule.SetUpgradeWarModule;
import com.tplinkra.tpcommon.model.smartlife.iot.common.system.System;
import com.tplinkra.tpcommon.model.smartlife.iot.thirdpartyintegration.weave.Weave;
import com.tplinkra.tpcommon.tpclient.TPClientUtils;
import com.tplinkra.tpcommon.tpclient.TPCloudClient;
import com.tplinkra.tpcommon.tpclient.TPDeviceResponse;
import com.tplinkra.tpcommon.tpclient.TPHybridClient;
import com.tplinkra.tpcommon.tpclient.TPTCPClient;
import com.tplinkra.tpcommon.tpclient.TPUDPClient;
import com.tplinkra.tpcommon.tpclient.klap.TPKLAPClient;
import java.lang.reflect.InvocationTargetException;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes7.dex */
public class TPSmartBulbUtils extends TPClientUtils {
    private static final SDKLogger logger = SDKLogger.v(TPSmartBulbUtils.class);

    public static Integer decrementColorTemperature(DeviceContext deviceContext, Integer num) {
        Integer[] temperatureRange = getTemperatureRange(deviceContext);
        Integer num2 = temperatureRange[0];
        Integer num3 = temperatureRange[1];
        if (num.intValue() == 0) {
            num = 4000;
        }
        if (num.intValue() <= num2.intValue()) {
            return num2;
        }
        Integer numValueOf = num.intValue() >= num3.intValue() ? Integer.valueOf(num3.intValue() - 1500) : num.intValue() >= 4500 ? Integer.valueOf(num.intValue() - 1500) : (num.intValue() < 3000 || num.intValue() >= 4500) ? Integer.valueOf(num.intValue() + SubscriptionState.ACKNOWLEDGEMENT_ERROR) : Integer.valueOf(num.intValue() - 600);
        return numValueOf.intValue() < num2.intValue() ? num2 : numValueOf;
    }

    public static DeviceClient<TPDeviceResponse> getClient(IOTRequest iOTRequest, TPSmartBulbCommand tPSmartBulbCommand) {
        return getClient(iOTRequest, tPSmartBulbCommand, true);
    }

    public static TPSmartBulbCommand getTPSmartBulbResponse(String str) {
        if (str != null) {
            return (TPSmartBulbCommand) Utils.C(str, TPSmartBulbCommand.class);
        }
        return null;
    }

    public static Integer[] getTemperatureRange(DeviceContext deviceContext) {
        int i11;
        int i12;
        IOTUtils.b(deviceContext, "deviceContext");
        String model = deviceContext.getModel();
        model.hashCode();
        switch (model) {
            case "KL130B":
            case "KL130":
            case "KL135":
            case "KL430":
            case "LB130":
            case "LB230":
                i11 = 2500;
                i12 = 9000;
                break;
            case "KL120":
                i11 = 2700;
                i12 = 5000;
                break;
            case "KL125":
                i11 = 2500;
                i12 = 6500;
                break;
            case "LB120":
                i11 = 2700;
                i12 = 6500;
                break;
            default:
                throw new UnsupportedCapabilityException("capability not supported for deviceModel: " + deviceContext.getModel());
        }
        return new Integer[]{i11, i12};
    }

    public static Integer incrementColorTemperature(DeviceContext deviceContext, Integer num) {
        Integer[] temperatureRange = getTemperatureRange(deviceContext);
        Integer num2 = temperatureRange[0];
        Integer num3 = temperatureRange[1];
        if (num.intValue() >= num3.intValue()) {
            return num3;
        }
        if (num.intValue() == 0) {
            num = 4000;
        }
        Integer numValueOf = num.intValue() < num2.intValue() ? Integer.valueOf(num2.intValue() + 300) : num.intValue() < 3000 ? Integer.valueOf(num.intValue() + 300) : (num.intValue() < 3000 || num.intValue() >= 4500) ? Integer.valueOf(num.intValue() + ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED) : Integer.valueOf(num.intValue() + 600);
        return numValueOf.intValue() > num3.intValue() ? num3 : numValueOf;
    }

    public static TPSmartBulbCommand newCloudCommand(Class cls) {
        try {
            return newCommand(cls, TPSmartBulbCommand.Cloud.class);
        } catch (Exception e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static TPSmartBulbCommand newCommand(Class cls, Class cls2) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        return new TPSmartBulbCommand((Module) cls2.getConstructor(cls).newInstance((Method) cls.getConstructor(new Class[0]).newInstance(new Object[0])));
    }

    public static TPSmartBulbCommand newCountDownCommand(Class cls) {
        try {
            return newCommand(cls, TPSmartBulbCommand.CountDown.class);
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return null;
        }
    }

    public static TPSmartBulbCommand newEmeterCommand(Class cls) {
        try {
            return newCommand(cls, TPSmartBulbCommand.Emeter.class);
        } catch (Exception e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            return null;
        }
    }

    public static TPSmartBulbCommand newLightingServiceCommand(Class cls) {
        try {
            return newCommand(cls, TPSmartBulbCommand.LightingService.class);
        } catch (Exception e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            return null;
        }
    }

    public static TPSmartBulbCommand newScheduleCommand(Class cls) {
        try {
            return newCommand(cls, TPSmartBulbCommand.Schedule.class);
        } catch (Exception e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            return null;
        }
    }

    public static TPSmartBulbCommand newSetFirmwareWarCommand(Class cls) {
        try {
            return newCommand(cls, SetUpgradeWarModule.class);
        } catch (Exception e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            return null;
        }
    }

    public static TPSmartBulbCommand newSoftAPOnboardingCommand(Class cls) {
        try {
            return newCommand(cls, TPSmartBulbCommand.SoftAPOnboarding.class);
        } catch (Exception e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            return null;
        }
    }

    public static TPSmartBulbCommand newSysInfoCommand(Class cls) {
        try {
            return newCommand(cls, TPSmartBulbCommand.SysInfo.class);
        } catch (Exception e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            return null;
        }
    }

    public static TPSmartBulbCommand newSystemCommand(Class cls) {
        try {
            return newCommand(cls, System.class);
        } catch (Exception e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            return null;
        }
    }

    public static TPSmartBulbCommand newTimeSettingCommand(Class cls) {
        try {
            return newCommand(cls, TPSmartBulbCommand.TimeSetting.class);
        } catch (Exception e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            return null;
        }
    }

    public static TPSmartBulbCommand newWeaveCommand(Class cls) {
        try {
            return newCommand(cls, Weave.class);
        } catch (Exception e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            return null;
        }
    }

    public static String resolveFwUpdateErrorCode(Integer num) {
        if (num == null) {
            return "OTA_UPGRADE_STATE_UNKNOWN ";
        }
        switch (num.intValue()) {
        }
        return "OTA_UPGRADE_STATE_UNKNOWN ";
    }

    public static DeviceClient<TPDeviceResponse> getClient(IOTRequest iOTRequest, TPSmartBulbCommand tPSmartBulbCommand, boolean z11) {
        TPClientUtils.setContext(iOTRequest, tPSmartBulbCommand, z11);
        IOTContextImpl iotContext = iOTRequest.getIotContext();
        return (Configuration.getConfig().getTest() == null || Configuration.getConfig().getTest().getStubType() == null) ? Utils.O(iotContext.getDeviceContext().isLocal(), false) ? Utils.O(iotContext.getDeviceContext().getKlap(), false) ? new TPKLAPClient(iOTRequest, tPSmartBulbCommand) : (iotContext.getDeviceContext().getProtocol() == null || iotContext.getDeviceContext().getProtocol() == Protocol.TCP) ? new TPTCPClient(iOTRequest, tPSmartBulbCommand) : iotContext.getDeviceContext().getProtocol() == Protocol.TCP_UDP_HYBRID ? new TPHybridClient(iOTRequest, tPSmartBulbCommand) : new TPUDPClient(iOTRequest, tPSmartBulbCommand) : new TPCloudClient(iOTRequest, tPSmartBulbCommand) : new TPSmartBulbStubClient(iOTRequest, tPSmartBulbCommand);
    }
}
