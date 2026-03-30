package com.tplinkra.smartplug.hsall.api;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.common.Response;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.device.DeviceClient;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.NextAction;
import com.tplinkra.iot.devices.common.Protocol;
import com.tplinkra.iot.devices.smartplug.impl.GetLightSensorConfigResponse;
import com.tplinkra.iot.devices.smartplug.impl.SmartPlugSystemInfoResponse;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.smartplug.hsall.api.TPSmartPlugCommand;
import com.tplinkra.tpcommon.tpclient.TPBLEClient;
import com.tplinkra.tpcommon.tpclient.TPClientUtils;
import com.tplinkra.tpcommon.tpclient.TPCloudClient;
import com.tplinkra.tpcommon.tpclient.TPDeviceResponse;
import com.tplinkra.tpcommon.tpclient.TPHybridClient;
import com.tplinkra.tpcommon.tpclient.TPTCPClient;
import com.tplinkra.tpcommon.tpclient.TPUDPClient;
import com.tplinkra.tpcommon.tpclient.klap.TPKLAPClient;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class TPSmartPlugUtils extends TPClientUtils {
    public static final String NOT_SUPPORT_FLOATING = "not_support_floating";
    public static final String SUPPORT_FLOATING = "support_floating";
    private static final SDKLogger logger = SDKLogger.v(TPSmartPlugUtils.class);

    public static IOTResponse checkError(IOTRequest iOTRequest, TPSmartPlugCommand.Method method) {
        if (method == null) {
            IOTResponse iOTResponseClone = iOTRequest.clone(IOTResponseStatus.FAILED, (Response) null);
            iOTResponseClone.setMsg("failed to resolve command");
            return iOTResponseClone;
        }
        if (method.err_code.intValue() != 0) {
            return iOTRequest.clone(method.err_code.intValue(), method.err_msg);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.tplinkra.iot.devices.smartplug.impl.SmartPlugSystemInfoResponse convert(com.tplinkra.smartplug.hsall.api.TPSmartPlugCommand.System.GetSysInfo r5, java.lang.String r6) {
        /*
            Method dump skipped, instruction units count: 209
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplinkra.smartplug.hsall.api.TPSmartPlugUtils.convert(com.tplinkra.smartplug.hsall.api.TPSmartPlugCommand$System$GetSysInfo, java.lang.String):com.tplinkra.iot.devices.smartplug.impl.SmartPlugSystemInfoResponse");
    }

    private static SmartPlugSystemInfoResponse convertChild(TPSmartPlugCommand.System.GetSysInfo getSysInfo, TPSmartPlugCommand.Child child) {
        SmartPlugSystemInfoResponse smartPlugSystemInfoResponseConvert = convert(getSysInfo, NOT_SUPPORT_FLOATING);
        smartPlugSystemInfoResponseConvert.setAlias(child.alias);
        smartPlugSystemInfoResponseConvert.setRelayState(child.state);
        smartPlugSystemInfoResponseConvert.setOnTime(child.on_time);
        if (child.next_action != null) {
            NextAction nextAction = new NextAction();
            smartPlugSystemInfoResponseConvert.setNextAction(nextAction);
            nextAction.setId(child.next_action.f73578id);
            nextAction.setType(child.next_action.type);
            nextAction.setAction(child.next_action.action);
            nextAction.setScheduleTime(child.next_action.schd_time);
        }
        String str = child.f73571id;
        if (str == null || str.length() <= 2) {
            smartPlugSystemInfoResponseConvert.setDeviceId(getSysInfo.deviceId + child.f73571id);
        } else {
            smartPlugSystemInfoResponseConvert.setDeviceId(child.f73571id);
        }
        return smartPlugSystemInfoResponseConvert;
    }

    public static SmartPlugSystemInfoResponse convertWithChildren(TPSmartPlugCommand.System.GetSysInfo getSysInfo) {
        SmartPlugSystemInfoResponse smartPlugSystemInfoResponseConvert = convert(getSysInfo, NOT_SUPPORT_FLOATING);
        smartPlugSystemInfoResponseConvert.setNumChildren(getSysInfo.child_num);
        if (getSysInfo.children != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<TPSmartPlugCommand.Child> it = getSysInfo.children.iterator();
            while (it.hasNext()) {
                arrayList.add(convertChild(getSysInfo, it.next()));
            }
            smartPlugSystemInfoResponseConvert.setChildSystemInfoResponses(arrayList);
        }
        return smartPlugSystemInfoResponseConvert;
    }

    private static List<GetLightSensorConfigResponse.Dev> copyDevsFrom(List<TPSmartPlugCommand.LightSensor.GetConfig.Dev> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (TPSmartPlugCommand.LightSensor.GetConfig.Dev dev : list) {
                GetLightSensorConfigResponse.Dev dev2 = new GetLightSensorConfigResponse.Dev();
                dev2.setEnable(dev.enable);
                dev2.setDarkIndex(dev.dark_index);
                dev2.setHwId(dev.hw_id);
                dev2.setMaxAdc(dev.max_adc);
                dev2.setMinAdc(dev.min_adc);
                dev2.setLevelArray(copyLightsFrom(dev.level_array));
                arrayList.add(dev2);
            }
        }
        return arrayList;
    }

    private static List<GetLightSensorConfigResponse.Dev.LightLevel> copyLightsFrom(List<TPSmartPlugCommand.LightSensor.GetConfig.Dev.LightLevel> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (TPSmartPlugCommand.LightSensor.GetConfig.Dev.LightLevel lightLevel : list) {
                GetLightSensorConfigResponse.Dev.LightLevel lightLevel2 = new GetLightSensorConfigResponse.Dev.LightLevel();
                lightLevel2.setAdc(lightLevel.adc);
                lightLevel2.setName(lightLevel.name);
                lightLevel2.setValue(lightLevel.value);
                arrayList.add(lightLevel2);
            }
        }
        return arrayList;
    }

    public static DeviceClient<TPDeviceResponse> getClient(IOTRequest iOTRequest, TPSmartPlugCommand tPSmartPlugCommand) {
        return getClient(iOTRequest, tPSmartPlugCommand, true);
    }

    public static TPSmartPlugCommand getTPSmartPlugResponse(String str) {
        if (str != null) {
            return (TPSmartPlugCommand) Utils.C(str, TPSmartPlugCommand.class);
        }
        return null;
    }

    public static TPSmartPlugCommand newAntiTheftCommand(Class cls) {
        try {
            return newCommand(cls, TPSmartPlugCommand.AntiTheft.class);
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return null;
        }
    }

    public static TPSmartPlugCommand newCloudCommand(Class cls) {
        try {
            return newCommand(cls, TPSmartPlugCommand.CnCloud.class);
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static TPSmartPlugCommand newCommand(Class cls, Class cls2) throws Exception {
        return new TPSmartPlugCommand((TPSmartPlugCommand.Module) cls2.getConstructor(cls).newInstance((TPSmartPlugCommand.Method) cls.getConstructor(new Class[0]).newInstance(new Object[0])));
    }

    public static TPSmartPlugCommand newCountDownCommand(Class cls) {
        try {
            return newCommand(cls, TPSmartPlugCommand.CountDown.class);
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return null;
        }
    }

    public static TPSmartPlugCommand newEMeterCommand(Class cls) {
        try {
            return newCommand(cls, TPSmartPlugCommand.EMeter.class);
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return null;
        }
    }

    public static TPSmartPlugCommand newHomeKitCommand(Class cls) {
        try {
            return newCommand(cls, TPSmartPlugCommand.HomeKit.class);
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return null;
        }
    }

    public static TPSmartPlugCommand newLASCommand(Class cls) {
        try {
            return newCommand(cls, TPSmartPlugCommand.LightSensor.class);
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return null;
        }
    }

    public static TPSmartPlugCommand newManageCommand(Class cls) {
        try {
            return newCommand(cls, TPSmartPlugCommand.Manage.class);
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return null;
        }
    }

    public static TPSmartPlugCommand newNetIfCommand(Class cls) {
        try {
            return newCommand(cls, TPSmartPlugCommand.NetIf.class);
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return null;
        }
    }

    public static TPSmartPlugCommand newPIRCommand(Class cls) {
        try {
            return newCommand(cls, TPSmartPlugCommand.MotionSensor.class);
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return null;
        }
    }

    public static TPSmartPlugCommand newPeerOnboardCommand(Class cls) {
        try {
            return newCommand(cls, TPSmartPlugCommand.PeerOnboard.class);
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return null;
        }
    }

    public static TPSmartPlugCommand newScheduleCommand(Class cls) {
        try {
            return newCommand(cls, TPSmartPlugCommand.Schedule.class);
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return null;
        }
    }

    public static TPSmartPlugCommand newSensorTriggerCommand(Class cls) {
        try {
            return newCommand(cls, TPSmartPlugCommand.SensorTrigger.class);
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return null;
        }
    }

    public static TPSmartPlugCommand newSetUpgradeWarCommand(Class cls) {
        try {
            return newCommand(cls, TPSmartPlugCommand.SetUpgradeWarModule.class);
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return null;
        }
    }

    public static TPSmartPlugCommand newSystemCommand(Class cls) {
        try {
            return newCommand(cls, TPSmartPlugCommand.System.class);
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return null;
        }
    }

    public static TPSmartPlugCommand newTimeCommand(Class cls) {
        try {
            return newCommand(cls, TPSmartPlugCommand.Time.class);
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return null;
        }
    }

    public static TPSmartPlugCommand newWeaveCommand(Class cls) {
        try {
            return newCommand(cls, TPSmartPlugCommand.Weave.class);
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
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

    public static void setContext(IOTRequest iOTRequest, TPSmartPlugCommand tPSmartPlugCommand, boolean z11) {
        DeviceContext deviceContextT = IOTUtils.t(iOTRequest);
        boolean z12 = z11 && DeviceFactory.deviceUsesTerminalID(deviceContextT.getDeviceType(), deviceContextT.getDeviceModel());
        String contextSource = TPClientUtils.getContextSource(iOTRequest);
        String contextTerminalId = TPClientUtils.getContextTerminalId(iOTRequest);
        if (z12 && !TextUtils.a(contextSource) && !TextUtils.a(contextTerminalId)) {
            tPSmartPlugCommand.setContext(contextSource, contextTerminalId);
        } else {
            if (TextUtils.a(contextSource)) {
                return;
            }
            tPSmartPlugCommand.setContext(contextSource);
        }
    }

    public static void setContextForChild(IOTRequest iOTRequest, TPSmartPlugCommand tPSmartPlugCommand) {
        String contextSource = TPClientUtils.getContextSource(iOTRequest);
        ArrayList arrayList = new ArrayList();
        arrayList.add(iOTRequest.getIotContext().getDeviceContext().getDeviceId());
        tPSmartPlugCommand.setContext(contextSource, arrayList);
    }

    public static DeviceClient<TPDeviceResponse> getClient(IOTRequest iOTRequest, TPSmartPlugCommand tPSmartPlugCommand, boolean z11) {
        setContext(iOTRequest, tPSmartPlugCommand, z11);
        IOTContextImpl iotContext = iOTRequest.getIotContext();
        return (Configuration.getConfig().getTest() == null || Configuration.getConfig().getTest().getStubType() == null) ? Utils.O(iotContext.getDeviceContext().isLocal(), false) ? Utils.O(iotContext.getDeviceContext().getKlap(), false) ? new TPKLAPClient(iOTRequest, tPSmartPlugCommand) : (iotContext.getDeviceContext().getProtocol() == null || iotContext.getDeviceContext().getProtocol() == Protocol.TCP) ? new TPTCPClient(iOTRequest, tPSmartPlugCommand) : iotContext.getDeviceContext().getProtocol() == Protocol.TCP_UDP_HYBRID ? new TPHybridClient(iOTRequest, tPSmartPlugCommand) : new TPUDPClient(iOTRequest, tPSmartPlugCommand) : iotContext.getDeviceContext().getProtocol() == Protocol.BLE ? new TPBLEClient(iOTRequest, tPSmartPlugCommand, iotContext.getDeviceContext().getIOTRequestSendHelper()) : new TPCloudClient(iOTRequest, tPSmartPlugCommand) : new TPSmartPlugStubClient(iOTRequest, tPSmartPlugCommand);
    }

    public static IOTResponse checkError(IOTRequest iOTRequest, TPDeviceResponse tPDeviceResponse, TPSmartPlugCommand.Method method) {
        IOTResponse iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponse);
        return iOTResponseCheckError == null ? checkError(iOTRequest, method) : iOTResponseCheckError;
    }

    public static GetLightSensorConfigResponse convert(TPSmartPlugCommand.LightSensor.GetConfig getConfig) {
        GetLightSensorConfigResponse getLightSensorConfigResponse = new GetLightSensorConfigResponse();
        getLightSensorConfigResponse.setVer(getConfig.ver);
        getLightSensorConfigResponse.setDevs(copyDevsFrom(getConfig.devs));
        return getLightSensorConfigResponse;
    }
}
