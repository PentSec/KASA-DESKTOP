package com.tplinkra.smartplug.hsall.api;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.common.Response;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.device.DeviceClient;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.common.Protocol;
import com.tplinkra.smartplug.hsall.api.TPDimmableSmartSwitchCommand;
import com.tplinkra.tpcommon.tpclient.TPBLEClient;
import com.tplinkra.tpcommon.tpclient.TPClientUtils;
import com.tplinkra.tpcommon.tpclient.TPCloudClient;
import com.tplinkra.tpcommon.tpclient.TPDeviceResponse;
import com.tplinkra.tpcommon.tpclient.TPHybridClient;
import com.tplinkra.tpcommon.tpclient.TPTCPClient;
import com.tplinkra.tpcommon.tpclient.TPUDPClient;
import com.tplinkra.tpcommon.tpclient.klap.TPKLAPClient;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes7.dex */
public class TPDimmableSmartSwitchUtils extends TPClientUtils {
    private static final SDKLogger logger = SDKLogger.v(TPDimmableSmartSwitchUtils.class);

    public static IOTResponse checkError(IOTRequest iOTRequest, TPDimmableSmartSwitchCommand.Method method) {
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.tplinkra.iot.devices.dimmablesmartswitch.impl.SmartDimmerGetSystemInfoResponse convert(com.tplinkra.smartplug.hsall.api.TPDimmableSmartSwitchCommand.System.GetSysInfo r5) {
        /*
            Method dump skipped, instruction units count: 284
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplinkra.smartplug.hsall.api.TPDimmableSmartSwitchUtils.convert(com.tplinkra.smartplug.hsall.api.TPDimmableSmartSwitchCommand$System$GetSysInfo):com.tplinkra.iot.devices.dimmablesmartswitch.impl.SmartDimmerGetSystemInfoResponse");
    }

    private static List<LightState> copyFrom(List<TPDimmableSmartSwitchCommand.PreferredState> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (TPDimmableSmartSwitchCommand.PreferredState preferredState : list) {
                if (preferredState != null) {
                    LightState lightState = new LightState();
                    lightState.setIndex(preferredState.index);
                    lightState.setBrightness(preferredState.brightness);
                    arrayList.add(lightState);
                }
            }
        }
        return arrayList;
    }

    public static DeviceClient<TPDeviceResponse> getClient(IOTRequest iOTRequest, TPDimmableSmartSwitchCommand tPDimmableSmartSwitchCommand) {
        IOTContextImpl iotContext = iOTRequest.getIotContext();
        setContextSource(iOTRequest, tPDimmableSmartSwitchCommand);
        return (Configuration.getConfig().getTest() == null || Configuration.getConfig().getTest().getStubType() == null) ? Utils.O(iotContext.getDeviceContext().isLocal(), false) ? Utils.O(iotContext.getDeviceContext().getKlap(), false) ? new TPKLAPClient(iOTRequest, tPDimmableSmartSwitchCommand) : (iotContext.getDeviceContext().getProtocol() == null || iotContext.getDeviceContext().getProtocol() == Protocol.TCP) ? new TPTCPClient(iOTRequest, tPDimmableSmartSwitchCommand) : iotContext.getDeviceContext().getProtocol() == Protocol.TCP_UDP_HYBRID ? new TPHybridClient(iOTRequest, tPDimmableSmartSwitchCommand) : new TPUDPClient(iOTRequest, tPDimmableSmartSwitchCommand) : iotContext.getDeviceContext().getProtocol() == Protocol.BLE ? new TPBLEClient(iOTRequest, tPDimmableSmartSwitchCommand, iotContext.getDeviceContext().getIOTRequestSendHelper()) : new TPCloudClient(iOTRequest, tPDimmableSmartSwitchCommand) : new TPSmartPlugStubClient(iOTRequest, tPDimmableSmartSwitchCommand);
    }

    public static TPDimmableSmartSwitchCommand getTPDimmableSmartSwitchResponse(String str) {
        if (str != null) {
            return (TPDimmableSmartSwitchCommand) Utils.C(str, TPDimmableSmartSwitchCommand.class);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static TPDimmableSmartSwitchCommand newCommand(Class cls, Class cls2) throws Exception {
        return new TPDimmableSmartSwitchCommand((TPDimmableSmartSwitchCommand.Module) cls2.getConstructor(cls).newInstance((TPDimmableSmartSwitchCommand.Method) cls.getConstructor(new Class[0]).newInstance(new Object[0])));
    }

    public static TPDimmableSmartSwitchCommand newDimmerCommand(Class cls) {
        try {
            return newCommand(cls, TPDimmableSmartSwitchCommand.Dimmer.class);
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return null;
        }
    }

    public static TPDimmableSmartSwitchCommand newNetifCommand(Class cls) {
        try {
            return newCommand(cls, TPDimmableSmartSwitchCommand.Netif.class);
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return null;
        }
    }

    public static TPDimmableSmartSwitchCommand newScheduleCommand(Class cls) {
        try {
            return newCommand(cls, TPDimmableSmartSwitchCommand.Schedule.class);
        } catch (Exception e11) {
            logger.log(Level.SEVERE, e11.getMessage(), (Throwable) e11);
            return null;
        }
    }

    public static TPDimmableSmartSwitchCommand newSystemCommand(Class cls) {
        try {
            return newCommand(cls, TPDimmableSmartSwitchCommand.System.class);
        } catch (Exception e11) {
            logger.n(e11.getMessage(), e11);
            return null;
        }
    }

    private static void setContextSource(IOTRequest iOTRequest, TPDimmableSmartSwitchCommand tPDimmableSmartSwitchCommand) {
        String contextSource = TPClientUtils.getContextSource(iOTRequest);
        if (TextUtils.a(contextSource)) {
            return;
        }
        tPDimmableSmartSwitchCommand.setContext(contextSource);
    }

    public static IOTResponse checkError(IOTRequest iOTRequest, TPDeviceResponse tPDeviceResponse, TPDimmableSmartSwitchCommand.Method method) {
        IOTResponse iOTResponseCheckError = TPClientUtils.checkError(iOTRequest, tPDeviceResponse);
        return iOTResponseCheckError == null ? checkError(iOTRequest, method) : iOTResponseCheckError;
    }
}
