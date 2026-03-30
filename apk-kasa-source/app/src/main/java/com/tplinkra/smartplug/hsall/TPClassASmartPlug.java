package com.tplinkra.smartplug.hsall;

import com.google.gson.e;
import com.google.gson.j;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplinkra.common.schema.Nullable;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.ClassADeviceState;
import com.tplinkra.iot.devices.common.DeviceCategory;
import com.tplinkra.iot.devices.common.DeviceState;
import com.tplinkra.iot.devices.common.GetDeviceContextRequest;
import com.tplinkra.iot.devices.common.GetDeviceContextResponse;
import com.tplinkra.iot.devices.common.GetSystemInfoRequest;
import com.tplinkra.iot.devices.common.GetSystemInfoResponse;
import com.tplinkra.iot.devices.common.NextAction;
import com.tplinkra.iot.devices.slot.Slots;
import com.tplinkra.iot.devices.slot.impl.GetSlotsInfoRequest;
import com.tplinkra.iot.devices.slot.impl.GetSlotsInfoResponse;
import com.tplinkra.iot.devices.slot.impl.SetSlotsInfoRequest;
import com.tplinkra.iot.devices.slot.impl.SetSlotsInfoResponse;
import com.tplinkra.iot.devices.smartplug.impl.SmartPlugDeviceState;
import com.tplinkra.iot.devices.smartplug.impl.SmartPlugSystemInfoResponse;
import com.tplinkra.iot.exceptions.InvalidRequestException;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.smartplug.hsall.api.TPSmartPlugCommand;
import com.tplinkra.smartplug.hsall.api.TPSmartPlugUtils;
import com.tplinkra.tpcommon.discovery.TPDiscoveryUtils;
import com.tplinkra.tpcommon.tpclient.TPDeviceResponse;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public class TPClassASmartPlug extends TPSmartPlugV2 implements Slots {
    private Slots slotsDevice;

    public TPClassASmartPlug(MessageBroker messageBroker) {
        super(messageBroker);
        this.slotsDevice = new SlotsDevice();
    }

    @Nullable
    private DeviceContextImpl getChildDeviceContext(j jVar, DeviceContext deviceContext) {
        if (jVar == null) {
            return null;
        }
        DeviceContextImpl deviceContextImplMergeFrom = new DeviceContextImpl().mergeFrom((DeviceContextImpl) deviceContext);
        deviceContextImplMergeFrom.setParentDeviceContext(deviceContext);
        deviceContextImplMergeFrom.setChildDevices(null);
        deviceContextImplMergeFrom.setIsParent(Boolean.FALSE);
        deviceContextImplMergeFrom.setDeviceState(getChildDeviceState(jVar));
        if (jVar.v("id")) {
            String strW = Utils.W(jVar, "id");
            if (!TextUtils.a(strW)) {
                if (strW.length() > 2) {
                    deviceContextImplMergeFrom.setDeviceId(strW);
                } else {
                    deviceContextImplMergeFrom.setDeviceId(deviceContext.getDeviceId() + strW);
                }
            }
        }
        if (jVar.v("alias")) {
            deviceContextImplMergeFrom.setDeviceAlias(Utils.W(jVar, "alias"));
        }
        return deviceContextImplMergeFrom;
    }

    private DeviceState getChildDeviceState(j jVar) {
        SmartPlugDeviceState smartPlugDeviceState = new SmartPlugDeviceState();
        smartPlugDeviceState.setOnTime(Utils.U(jVar, "on_time"));
        smartPlugDeviceState.setRelayState(Utils.U(jVar, DefaultStatesBean.KEY_STATE));
        j jVarU = jVar.u("next_action");
        if (jVarU != null) {
            NextAction nextAction = new NextAction();
            nextAction.setId(Utils.W(jVarU, "id"));
            nextAction.setScheduleTime(Utils.U(jVarU, "schd_sec"));
            nextAction.setType(Utils.U(jVarU, "type"));
            nextAction.setAction(Utils.U(jVarU, "action"));
            smartPlugDeviceState.setNextAction(nextAction);
        }
        return smartPlugDeviceState;
    }

    @Override // com.tplinkra.smartplug.hsall.TPSmartPlug, com.tplinkra.iot.devices.SmartDevice
    public DeviceCategory getDeviceCategory() {
        return DeviceCategory.DEVICE_SWITCH;
    }

    @Override // com.tplinkra.smartplug.hsall.TPSmartPlug, com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.Discoverable
    public DeviceContext getDeviceContext(String str) {
        j jVarS0 = Utils.s0(str);
        DeviceContextImpl deviceContext = TPDiscoveryUtils.toDeviceContext(jVarS0);
        HashMap map = new HashMap();
        e children = TPDiscoveryUtils.parseChildren(jVarS0);
        if (children != null) {
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < children.size(); i11++) {
                DeviceContextImpl childDeviceContext = getChildDeviceContext(children.s(i11).f(), deviceContext);
                if (childDeviceContext != null) {
                    arrayList.add(childDeviceContext);
                    map.put(childDeviceContext.getDeviceId(), Integer.valueOf(i11));
                }
            }
            deviceContext.setChildDevices(arrayList);
        }
        DeviceState deviceState = getDeviceState(jVarS0);
        if (deviceState instanceof ClassADeviceState) {
            ((ClassADeviceState) deviceState).setChildSlotsInfo(map);
        }
        deviceContext.setDeviceState(deviceState);
        return deviceContext;
    }

    @Override // com.tplinkra.smartplug.hsall.TPSmartPlug
    protected DeviceState getDeviceState(j jVar) {
        j jVarU;
        j jVarU2 = jVar.u("system");
        if (jVarU2 == null || (jVarU = jVarU2.u("get_sysinfo")) == null) {
            return null;
        }
        ClassADeviceState classADeviceState = new ClassADeviceState();
        classADeviceState.setNumChildren(Integer.valueOf(jVarU.s("child_num").c()));
        return classADeviceState;
    }

    @Override // com.tplinkra.smartplug.hsall.TPSmartPlug, com.tplinkra.iot.devices.SmartDevice
    public String getDeviceType() {
        return "IOT.SMARTPLUGSWITCH";
    }

    @Override // com.tplinkra.iot.devices.slot.Slots
    public IOTResponse<GetSlotsInfoResponse> getSlotsInfo(IOTRequest<GetSlotsInfoRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            return this.slotsDevice.getSlotsInfo(iOTRequest);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.smartplug.hsall.TPSmartPlugV2, com.tplinkra.smartplug.hsall.TPSmartPlug, com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetSystemInfoResponse> getSystemInfo(IOTRequest<GetSystemInfoRequest> iOTRequest) {
        try {
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient((IOTRequest) iOTRequest, TPSmartPlugUtils.newSystemCommand(TPSmartPlugCommand.System.GetSysInfo.class), false).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetSystemInfoResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.system.get_sysinfo : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, TPSmartPlugUtils.convertWithChildren(tPSmartPlugResponse.system.get_sysinfo));
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.AbstractSmartPlug, com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.Base
    public IOTResponse invoke(IOTRequest iOTRequest) {
        if (!isValidRequest(iOTRequest)) {
            return iOTRequest.clone(new InvalidRequestException("Mandatory parameter missing: method"));
        }
        String method = iOTRequest.getMethod();
        method.hashCode();
        return !method.equals(Slots.setSlotsInfo) ? !method.equals(Slots.getSlotsInfo) ? super.invoke(iOTRequest) : getSlotsInfo(iOTRequest) : setSlotsInfo(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.slot.Slots
    public IOTResponse<SetSlotsInfoResponse> setSlotsInfo(IOTRequest<SetSlotsInfoRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            return this.slotsDevice.setSlotsInfo(iOTRequest);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.smartplug.hsall.TPSmartPlug, com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetDeviceContextResponse> getDeviceContext(IOTRequest<GetDeviceContextRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = TPSmartPlugUtils.getClient(iOTRequest, TPSmartPlugUtils.newSystemCommand(TPSmartPlugCommand.System.GetSysInfo.class)).send();
            TPSmartPlugCommand tPSmartPlugResponse = TPSmartPlugUtils.getTPSmartPlugResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetDeviceContextResponse> iOTResponseCheckError = TPSmartPlugUtils.checkError(iOTRequest, tPDeviceResponseSend, tPSmartPlugResponse != null ? tPSmartPlugResponse.system.get_sysinfo : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            SmartPlugSystemInfoResponse smartPlugSystemInfoResponseConvertWithChildren = TPSmartPlugUtils.convertWithChildren(tPSmartPlugResponse.system.get_sysinfo);
            DeviceContextImpl deviceContextImpl = (DeviceContextImpl) smartPlugSystemInfoResponseConvertWithChildren.getDeviceContext();
            deviceContextImpl.setIsParent(Boolean.TRUE);
            if (IOTUtils.R(iOTRequest)) {
                SmartPlugSystemInfoResponse childSystemInfoResponsesById = smartPlugSystemInfoResponseConvertWithChildren.getChildSystemInfoResponsesById(iOTRequest.getIotContext().getDeviceContext().getDeviceId());
                smartPlugSystemInfoResponseConvertWithChildren.setChildSystemInfoResponses(null);
                if (childSystemInfoResponsesById != null) {
                    deviceContextImpl = (DeviceContextImpl) childSystemInfoResponsesById.getDeviceContext();
                    deviceContextImpl.setParentDeviceContext(smartPlugSystemInfoResponseConvertWithChildren.getDeviceContext());
                }
            }
            GetDeviceContextResponse getDeviceContextResponse = new GetDeviceContextResponse();
            getDeviceContextResponse.setDeviceContext(deviceContextImpl);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getDeviceContextResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }
}
