package com.tplinkra.smartplug.hsall;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.e;
import com.google.gson.j;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplinkra.common.exceptions.IOTRuntimeException;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.AccessPoint;
import com.tplinkra.iot.devices.common.AccessPointKeyType;
import com.tplinkra.iot.devices.common.Action;
import com.tplinkra.iot.devices.common.CreateScheduledEventRequest;
import com.tplinkra.iot.devices.common.CreateScheduledEventResponse;
import com.tplinkra.iot.devices.common.DeleteAllScheduledEventsRequest;
import com.tplinkra.iot.devices.common.DeleteAllScheduledEventsResponse;
import com.tplinkra.iot.devices.common.DeleteScheduledEventRequest;
import com.tplinkra.iot.devices.common.DeleteScheduledEventResponse;
import com.tplinkra.iot.devices.common.DeviceCategory;
import com.tplinkra.iot.devices.common.DeviceState;
import com.tplinkra.iot.devices.common.GetDeviceContextRequest;
import com.tplinkra.iot.devices.common.GetDeviceContextResponse;
import com.tplinkra.iot.devices.common.GetNextScheduledEventRequest;
import com.tplinkra.iot.devices.common.GetNextScheduledEventResponse;
import com.tplinkra.iot.devices.common.GetScheduleRequest;
import com.tplinkra.iot.devices.common.GetScheduleResponse;
import com.tplinkra.iot.devices.common.GetSystemInfoRequest;
import com.tplinkra.iot.devices.common.GetSystemInfoResponse;
import com.tplinkra.iot.devices.common.GetWiFiInfoRequest;
import com.tplinkra.iot.devices.common.GetWiFiInfoResponse;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.common.NextAction;
import com.tplinkra.iot.devices.common.ResetRequest;
import com.tplinkra.iot.devices.common.ResetResponse;
import com.tplinkra.iot.devices.common.Schedule;
import com.tplinkra.iot.devices.common.SetBrightnessRequest;
import com.tplinkra.iot.devices.common.SetBrightnessResponse;
import com.tplinkra.iot.devices.common.SetPreferredStateRequest;
import com.tplinkra.iot.devices.common.SetPreferredStateResponse;
import com.tplinkra.iot.devices.common.SetRelayStateRequest;
import com.tplinkra.iot.devices.common.SetRelayStateResponse;
import com.tplinkra.iot.devices.common.SetScheduleRequest;
import com.tplinkra.iot.devices.common.SetScheduleResponse;
import com.tplinkra.iot.devices.common.UpdateScheduledEventRequest;
import com.tplinkra.iot.devices.common.UpdateScheduledEventResponse;
import com.tplinkra.iot.devices.dimmablesmartswitch.AbstractDimmableSmartSwitch;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.CalibrateBrightnessRequest;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.CalibrateBrightnessResponse;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.DeviceCheckTestRequest;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.DeviceCheckTestResponse;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.GetDefaultBehaviorRequest;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.GetDefaultBehaviorResponse;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.GetDimmerParameterRequest;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.GetDimmerParameterResponse;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.ResetDimmerSettingsRequest;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.ResetDimmerSettingsResponse;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SetDoubleClickActionRequest;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SetDoubleClickActionResponse;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SetFadeTimeSettingsRequest;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SetFadeTimeSettingsResponse;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SetGentleOffTimeRequest;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SetGentleOffTimeResponse;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SetGentleOnTimeRequest;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SetGentleOnTimeResponse;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SetLongPressActionRequest;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SetLongPressActionResponse;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SmartDimmerDeviceState;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SmartDimmerGetSystemInfoResponse;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.TestDimmerCalibrationRequest;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.TestDimmerCalibrationResponse;
import com.tplinkra.iot.exceptions.InvalidRequestException;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.smartplug.hsall.api.TPDimmableSmartSwitchCommand;
import com.tplinkra.smartplug.hsall.api.TPDimmableSmartSwitchUtils;
import com.tplinkra.tpcommon.discovery.TPDiscoveryUtils;
import com.tplinkra.tpcommon.tpclient.TPDeviceResponse;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class TPDimmableSmartSwitch extends AbstractDimmableSmartSwitch<TPSmartPlugV2> {
    private static final Integer DEFAULT_TRANSITION_TIME = 1;
    private static final Integer DEFAULT_TRANSITION_TIME_FOR_RULES = 1000;

    class a implements Comparator<LightState> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(LightState lightState, LightState lightState2) {
            return lightState.getIndex().intValue() - lightState2.getIndex().intValue();
        }
    }

    public TPDimmableSmartSwitch(MessageBroker messageBroker) {
        super(messageBroker);
    }

    private List<LightState> getPreferredStates(e eVar) {
        ArrayList arrayList = new ArrayList();
        if (eVar != null) {
            for (int i11 = 0; i11 < eVar.size(); i11++) {
                LightState lightState = new LightState();
                j jVarF = eVar.s(i11).f();
                lightState.setIndex(Integer.valueOf(jVarF.s(FirebaseAnalytics.Param.INDEX).c()));
                lightState.setBrightness(Integer.valueOf(jVarF.s(DefaultStatesBean.KEY_BRIGHTNESS).c()));
                arrayList.add(lightState);
            }
            Collections.sort(arrayList, new a());
        }
        return arrayList;
    }

    @Override // com.tplinkra.iot.devices.dimmablesmartswitch.AbstractDimmableSmartSwitch, com.tplinkra.iot.devices.dimmablesmartswitch.DimmableSmartSwitch
    public IOTResponse<CalibrateBrightnessResponse> calibrateBrightness(IOTRequest<CalibrateBrightnessRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDimmableSmartSwitchCommand tPDimmableSmartSwitchCommandNewDimmerCommand = TPDimmableSmartSwitchUtils.newDimmerCommand(TPDimmableSmartSwitchCommand.Dimmer.CalibrateBrightness.class);
            tPDimmableSmartSwitchCommandNewDimmerCommand.dimmer.calibrate_brightness.minThreshold = ((CalibrateBrightnessRequest) iOTRequest.getData()).getMinThreshold();
            if (((CalibrateBrightnessRequest) iOTRequest.getData()).getMaxThreshold() != null) {
                tPDimmableSmartSwitchCommandNewDimmerCommand.dimmer.calibrate_brightness.maxThreshold = ((CalibrateBrightnessRequest) iOTRequest.getData()).getMaxThreshold();
            }
            TPDeviceResponse tPDeviceResponseSend = TPDimmableSmartSwitchUtils.getClient(iOTRequest, tPDimmableSmartSwitchCommandNewDimmerCommand).send();
            TPDimmableSmartSwitchCommand tPDimmableSmartSwitchResponse = TPDimmableSmartSwitchUtils.getTPDimmableSmartSwitchResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<CalibrateBrightnessResponse> iOTResponseCheckError = TPDimmableSmartSwitchUtils.checkError(iOTRequest, tPDeviceResponseSend, tPDimmableSmartSwitchResponse != null ? tPDimmableSmartSwitchResponse.dimmer.calibrate_brightness : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new CalibrateBrightnessResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.dimmablesmartswitch.AbstractDimmableSmartSwitch, com.tplinkra.iot.devices.dimmablesmartswitch.DimmableSmartSwitch
    public IOTResponse<CreateScheduledEventResponse> createScheduledEvent(IOTRequest<CreateScheduledEventRequest> iOTRequest) {
        IOTResponse iOTResponse;
        try {
            checkRequired(iOTRequest);
            CreateScheduledEventRequest createScheduledEventRequest = (CreateScheduledEventRequest) iOTRequest.getData();
            TPDimmableSmartSwitchCommand tPDimmableSmartSwitchCommandNewScheduleCommand = TPDimmableSmartSwitchUtils.newScheduleCommand(TPDimmableSmartSwitchCommand.Schedule.AddRule.class);
            Schedule schedule = createScheduledEventRequest.getSchedule();
            if (schedule == null) {
                return iOTRequest.clone(new InvalidRequestException("Mandatory parameter missing: schedule"));
            }
            populateBaseRule(tPDimmableSmartSwitchCommandNewScheduleCommand.schedule.add_rule, schedule);
            TPDeviceResponse tPDeviceResponseSend = TPDimmableSmartSwitchUtils.getClient(iOTRequest, tPDimmableSmartSwitchCommandNewScheduleCommand).send();
            TPDimmableSmartSwitchCommand tPDimmableSmartSwitchResponse = TPDimmableSmartSwitchUtils.getTPDimmableSmartSwitchResponse(tPDeviceResponseSend.getResponse());
            IOTResponse iOTResponseCheckError = TPDimmableSmartSwitchUtils.checkError(iOTRequest, tPDeviceResponseSend, tPDimmableSmartSwitchResponse != null ? tPDimmableSmartSwitchResponse.schedule.add_rule : null);
            CreateScheduledEventResponse createScheduledEventResponse = new CreateScheduledEventResponse();
            if (iOTResponseCheckError == null) {
                IOTResponse iOTResponseClone = iOTRequest.clone(IOTResponseStatus.SUCCESS, createScheduledEventResponse);
                String str = tPDimmableSmartSwitchResponse.schedule.add_rule.f73564id;
                if (str != null) {
                    createScheduledEventResponse.setId(str);
                }
                String str2 = tPDimmableSmartSwitchResponse.schedule.add_rule.conflict_id;
                iOTResponse = iOTResponseClone;
                if (str2 != null) {
                    createScheduledEventResponse.setConflictId(str2);
                    iOTResponse = iOTResponseClone;
                }
            } else {
                iOTResponseCheckError.setData(createScheduledEventResponse);
                iOTResponse = iOTResponseCheckError;
            }
            return iOTResponse;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.dimmablesmartswitch.AbstractDimmableSmartSwitch, com.tplinkra.iot.devices.dimmablesmartswitch.DimmableSmartSwitch
    public IOTResponse<DeleteAllScheduledEventsResponse> deleteAllScheduledEvents(IOTRequest<DeleteAllScheduledEventsRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = TPDimmableSmartSwitchUtils.getClient(iOTRequest, TPDimmableSmartSwitchUtils.newScheduleCommand(TPDimmableSmartSwitchCommand.Schedule.DeleteAllRules.class)).send();
            TPDimmableSmartSwitchCommand tPDimmableSmartSwitchResponse = TPDimmableSmartSwitchUtils.getTPDimmableSmartSwitchResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<DeleteAllScheduledEventsResponse> iOTResponseCheckError = TPDimmableSmartSwitchUtils.checkError(iOTRequest, tPDeviceResponseSend, tPDimmableSmartSwitchResponse != null ? tPDimmableSmartSwitchResponse.schedule.delete_all_rules : null);
            return iOTResponseCheckError == null ? iOTRequest.clone(IOTResponseStatus.SUCCESS, new DeleteAllScheduledEventsResponse()) : iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.dimmablesmartswitch.AbstractDimmableSmartSwitch, com.tplinkra.iot.devices.dimmablesmartswitch.DimmableSmartSwitch
    public IOTResponse<DeleteScheduledEventResponse> deleteScheduledEvent(IOTRequest<DeleteScheduledEventRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            DeleteScheduledEventRequest deleteScheduledEventRequest = (DeleteScheduledEventRequest) iOTRequest.getData();
            TPDimmableSmartSwitchCommand tPDimmableSmartSwitchCommandNewScheduleCommand = TPDimmableSmartSwitchUtils.newScheduleCommand(TPDimmableSmartSwitchCommand.Schedule.DeleteRule.class);
            tPDimmableSmartSwitchCommandNewScheduleCommand.schedule.delete_rule.f73565id = deleteScheduledEventRequest.getId();
            TPDeviceResponse tPDeviceResponseSend = TPDimmableSmartSwitchUtils.getClient(iOTRequest, tPDimmableSmartSwitchCommandNewScheduleCommand).send();
            TPDimmableSmartSwitchCommand tPDimmableSmartSwitchResponse = TPDimmableSmartSwitchUtils.getTPDimmableSmartSwitchResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<DeleteScheduledEventResponse> iOTResponseCheckError = TPDimmableSmartSwitchUtils.checkError(iOTRequest, tPDeviceResponseSend, tPDimmableSmartSwitchResponse != null ? tPDimmableSmartSwitchResponse.schedule.delete_rule : null);
            return iOTResponseCheckError == null ? iOTRequest.clone(IOTResponseStatus.SUCCESS, new DeleteScheduledEventResponse()) : iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.dimmablesmartswitch.AbstractDimmableSmartSwitch, com.tplinkra.iot.devices.dimmablesmartswitch.DimmableSmartSwitch
    public IOTResponse<DeviceCheckTestResponse> deviceCheckTest(IOTRequest<DeviceCheckTestRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            DeviceCheckTestRequest deviceCheckTestRequest = (DeviceCheckTestRequest) iOTRequest.getData();
            TPDimmableSmartSwitchCommand tPDimmableSmartSwitchCommandNewDimmerCommand = TPDimmableSmartSwitchUtils.newDimmerCommand(TPDimmableSmartSwitchCommand.Dimmer.DeviceCheckTest.class);
            tPDimmableSmartSwitchCommandNewDimmerCommand.dimmer.device_check_test.type = deviceCheckTestRequest.getType();
            TPDeviceResponse tPDeviceResponseSend = TPDimmableSmartSwitchUtils.getClient(iOTRequest, tPDimmableSmartSwitchCommandNewDimmerCommand).send();
            TPDimmableSmartSwitchCommand tPDimmableSmartSwitchResponse = TPDimmableSmartSwitchUtils.getTPDimmableSmartSwitchResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<DeviceCheckTestResponse> iOTResponseCheckError = TPDimmableSmartSwitchUtils.checkError(iOTRequest, tPDeviceResponseSend, tPDimmableSmartSwitchResponse != null ? tPDimmableSmartSwitchResponse.dimmer.device_check_test : null);
            return iOTResponseCheckError == null ? iOTRequest.clone(IOTResponseStatus.SUCCESS, new DeviceCheckTestResponse()) : iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.dimmablesmartswitch.AbstractDimmableSmartSwitch, com.tplinkra.iot.devices.dimmablesmartswitch.DimmableSmartSwitch
    public IOTResponse<GetDefaultBehaviorResponse> getDefaultBehavior(IOTRequest<GetDefaultBehaviorRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            iOTRequest.getIotContext();
            TPDeviceResponse tPDeviceResponseSend = TPDimmableSmartSwitchUtils.getClient(iOTRequest, TPDimmableSmartSwitchUtils.newDimmerCommand(TPDimmableSmartSwitchCommand.Dimmer.GetDefaultBehavior.class)).send();
            TPDimmableSmartSwitchCommand tPDimmableSmartSwitchResponse = TPDimmableSmartSwitchUtils.getTPDimmableSmartSwitchResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetDefaultBehaviorResponse> iOTResponseCheckError = TPDimmableSmartSwitchUtils.checkError(iOTRequest, tPDeviceResponseSend, tPDimmableSmartSwitchResponse != null ? tPDimmableSmartSwitchResponse.dimmer.get_default_behavior : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetDefaultBehaviorResponse getDefaultBehaviorResponse = new GetDefaultBehaviorResponse();
            TPDimmableSmartSwitchCommand.Dimmer.GetDefaultBehavior getDefaultBehavior = tPDimmableSmartSwitchResponse.dimmer.get_default_behavior;
            if (getDefaultBehavior.hard_on != null) {
                LightState lightState = new LightState();
                getDefaultBehaviorResponse.setHardOn(lightState);
                String str = getDefaultBehavior.hard_on.mode;
                if (str != null) {
                    lightState.setMode(LightMode.fromValue(str));
                }
                lightState.setIndex(getDefaultBehavior.hard_on.index);
                lightState.setBrightness(getDefaultBehavior.hard_on.brightness);
            }
            if (getDefaultBehavior.soft_on != null) {
                LightState lightState2 = new LightState();
                getDefaultBehaviorResponse.setSoftOn(lightState2);
                String str2 = getDefaultBehavior.soft_on.mode;
                if (str2 != null) {
                    lightState2.setMode(LightMode.fromValue(str2));
                }
                lightState2.setIndex(getDefaultBehavior.soft_on.index);
                lightState2.setBrightness(getDefaultBehavior.soft_on.brightness);
            }
            if (getDefaultBehavior.double_click != null) {
                LightState lightState3 = new LightState();
                getDefaultBehaviorResponse.setDoubleClick(lightState3);
                String str3 = getDefaultBehavior.double_click.mode;
                if (str3 != null) {
                    lightState3.setMode(LightMode.fromValue(str3));
                }
                lightState3.setIndex(getDefaultBehavior.double_click.index);
                lightState3.setBrightness(getDefaultBehavior.double_click.brightness);
            }
            if (getDefaultBehavior.long_press != null) {
                LightState lightState4 = new LightState();
                getDefaultBehaviorResponse.setLongPress(lightState4);
                String str4 = getDefaultBehavior.long_press.mode;
                if (str4 != null) {
                    lightState4.setMode(LightMode.fromValue(str4));
                }
                lightState4.setIndex(getDefaultBehavior.long_press.index);
                lightState4.setBrightness(getDefaultBehavior.long_press.brightness);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getDefaultBehaviorResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.SmartDevice
    public DeviceCategory getDeviceCategory() {
        return DeviceCategory.DEVICE_DIMMER_SWITCH;
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.Discoverable
    public DeviceContext getDeviceContext(String str) {
        j jVarS0 = Utils.s0(str);
        DeviceContextImpl deviceContext = TPDiscoveryUtils.toDeviceContext(jVarS0);
        if (deviceContext != null) {
            deviceContext.setDeviceState(getDeviceState(jVarS0));
        }
        return deviceContext;
    }

    protected DeviceState getDeviceState(j jVar) {
        j jVarU;
        j jVarU2;
        DeviceState deviceState = ((TPSmartPlugV2) this.smartDevice).getDeviceState(jVar);
        SmartDimmerDeviceState smartDimmerDeviceState = new SmartDimmerDeviceState();
        smartDimmerDeviceState.merge(deviceState);
        j jVarU3 = jVar.u("system");
        if (jVarU3 == null || (jVarU = jVarU3.u("get_sysinfo")) == null) {
            return smartDimmerDeviceState;
        }
        if (jVarU.v(DefaultStatesBean.KEY_BRIGHTNESS)) {
            smartDimmerDeviceState.setBrightness(Integer.valueOf(jVarU.s(DefaultStatesBean.KEY_BRIGHTNESS).c()));
        }
        if (jVarU.v("led_off")) {
            smartDimmerDeviceState.setLedStatus(Integer.valueOf(jVarU.s("led_off").c() == 0 ? 1 : 0));
        }
        if (jVarU.v("preferred_state")) {
            smartDimmerDeviceState.setPreferredStates(getPreferredStates(jVarU.t("preferred_state")));
        }
        j jVarU4 = jVarU.u("next_action");
        if (jVarU4 != null) {
            NextAction nextAction = new NextAction();
            nextAction.setId(Utils.W(jVarU4, "id"));
            nextAction.setScheduleTime(Utils.U(jVarU4, "schd_time"));
            nextAction.setType(Utils.U(jVarU4, "type"));
            nextAction.setAction(Utils.U(jVarU4, "action"));
            if (jVarU4.v("dimmer") && (jVarU2 = jVarU4.u("dimmer")) != null) {
                LightState lightState = new LightState();
                if (jVarU2.v("on_off")) {
                    lightState.setRelayState(Integer.valueOf(jVarU2.s("on_off").c()));
                }
                if (jVarU2.v(DefaultStatesBean.KEY_BRIGHTNESS)) {
                    lightState.setBrightness(Integer.valueOf(jVarU2.s(DefaultStatesBean.KEY_BRIGHTNESS).c()));
                }
                if (jVarU2.v("transition_period")) {
                    lightState.setTransitionPeriod(Integer.valueOf(jVarU2.s("transition_period").c()));
                }
                nextAction.setData(lightState);
            }
            smartDimmerDeviceState.setNextAction(nextAction);
        }
        return smartDimmerDeviceState;
    }

    @Override // com.tplinkra.iot.devices.SmartDevice
    public String getDeviceType() {
        return "IOT.SMARTPLUGSWITCH";
    }

    @Override // com.tplinkra.iot.devices.dimmablesmartswitch.DimmableSmartSwitch
    public IOTResponse<GetDimmerParameterResponse> getDimmerParameter(IOTRequest<GetDimmerParameterRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = TPDimmableSmartSwitchUtils.getClient(iOTRequest, TPDimmableSmartSwitchUtils.newDimmerCommand(TPDimmableSmartSwitchCommand.Dimmer.GetDimmerParameters.class)).send();
            TPDimmableSmartSwitchCommand tPDimmableSmartSwitchResponse = TPDimmableSmartSwitchUtils.getTPDimmableSmartSwitchResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetDimmerParameterResponse> iOTResponseCheckError = TPDimmableSmartSwitchUtils.checkError(iOTRequest, tPDeviceResponseSend, tPDimmableSmartSwitchResponse != null ? tPDimmableSmartSwitchResponse.dimmer.get_dimmer_parameters : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            TPDimmableSmartSwitchCommand.Dimmer.GetDimmerParameters getDimmerParameters = tPDimmableSmartSwitchResponse.dimmer.get_dimmer_parameters;
            GetDimmerParameterResponse getDimmerParameterResponse = new GetDimmerParameterResponse();
            getDimmerParameterResponse.setBulbType(getDimmerParameters.bulb_type);
            getDimmerParameterResponse.setFadeOffTime(getDimmerParameters.fadeOffTime);
            getDimmerParameterResponse.setFadeOnTime(getDimmerParameters.fadeOnTime);
            getDimmerParameterResponse.setGentleOffTime(getDimmerParameters.gentleOffTime);
            getDimmerParameterResponse.setGentleOnTime(getDimmerParameters.gentleOnTime);
            getDimmerParameterResponse.setMinimumThreshold(getDimmerParameters.minThreshold);
            getDimmerParameterResponse.setMaximumThreshold(getDimmerParameters.maxThreshold);
            getDimmerParameterResponse.setRampRate(getDimmerParameters.rampRate);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getDimmerParameterResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.dimmablesmartswitch.AbstractDimmableSmartSwitch
    public Class<TPSmartPlugV2> getGenericClass() {
        return TPSmartPlugV2.class;
    }

    @Override // com.tplinkra.iot.devices.dimmablesmartswitch.AbstractDimmableSmartSwitch, com.tplinkra.iot.devices.dimmablesmartswitch.DimmableSmartSwitch
    public IOTResponse<GetNextScheduledEventResponse> getNextScheduledEvent(IOTRequest<GetNextScheduledEventRequest> iOTRequest) {
        TPDimmableSmartSwitchCommand.Schedule.GetNextAction getNextAction;
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = TPDimmableSmartSwitchUtils.getClient(iOTRequest, TPDimmableSmartSwitchUtils.newScheduleCommand(TPDimmableSmartSwitchCommand.Schedule.GetNextAction.class)).send();
            TPDimmableSmartSwitchCommand tPDimmableSmartSwitchResponse = TPDimmableSmartSwitchUtils.getTPDimmableSmartSwitchResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetNextScheduledEventResponse> iOTResponseCheckError = TPDimmableSmartSwitchUtils.checkError(iOTRequest, tPDeviceResponseSend, tPDimmableSmartSwitchResponse != null ? tPDimmableSmartSwitchResponse.schedule.get_next_action : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetNextScheduledEventResponse getNextScheduledEventResponse = new GetNextScheduledEventResponse();
            if (tPDimmableSmartSwitchResponse != null && (getNextAction = tPDimmableSmartSwitchResponse.schedule.get_next_action) != null) {
                int iIntValue = getNextAction.err_code.intValue();
                if (iIntValue != 0) {
                    return iOTRequest.clone(iIntValue, tPDimmableSmartSwitchResponse.schedule.get_next_action.err_msg);
                }
                TPDimmableSmartSwitchCommand.Schedule.GetNextAction getNextAction2 = tPDimmableSmartSwitchResponse.schedule.get_next_action;
                NextAction nextAction = new NextAction();
                nextAction.setId(getNextAction2.f73566id);
                nextAction.setScheduleTime(getNextAction2.schd_time);
                nextAction.setType(getNextAction2.type);
                nextAction.setAction(getNextAction2.action);
                if (getNextAction2.dimmer != null) {
                    LightState lightState = new LightState();
                    lightState.setRelayState(getNextAction2.dimmer.on_off);
                    lightState.setBrightness(getNextAction2.dimmer.brightness);
                    lightState.setTransitionPeriod(getNextAction2.dimmer.transition_period);
                    nextAction.setData(lightState);
                }
                getNextScheduledEventResponse.setNextScheduledEvent(nextAction);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getNextScheduledEventResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.dimmablesmartswitch.AbstractDimmableSmartSwitch, com.tplinkra.iot.devices.dimmablesmartswitch.DimmableSmartSwitch
    public IOTResponse<GetScheduleResponse> getSchedule(IOTRequest<GetScheduleRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = TPDimmableSmartSwitchUtils.getClient(iOTRequest, TPDimmableSmartSwitchUtils.newScheduleCommand(TPDimmableSmartSwitchCommand.Schedule.GetRules.class)).send();
            TPDimmableSmartSwitchCommand tPDimmableSmartSwitchResponse = TPDimmableSmartSwitchUtils.getTPDimmableSmartSwitchResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetScheduleResponse> iOTResponseCheckError = TPDimmableSmartSwitchUtils.checkError(iOTRequest, tPDeviceResponseSend, tPDimmableSmartSwitchResponse != null ? tPDimmableSmartSwitchResponse.schedule.get_rules : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetScheduleResponse getScheduleResponse = new GetScheduleResponse();
            TPDimmableSmartSwitchCommand.Schedule schedule = tPDimmableSmartSwitchResponse.schedule;
            if (schedule != null) {
                TPDimmableSmartSwitchCommand.Schedule.GetRules getRules = schedule.get_rules;
                ArrayList arrayList = new ArrayList();
                Iterator<TPDimmableSmartSwitchCommand.Rule> it = getRules.rule_list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    TPDimmableSmartSwitchCommand.Rule next = it.next();
                    Schedule schedule2 = new Schedule();
                    arrayList.add(schedule2);
                    schedule2.setId(next.f73563id);
                    schedule2.setName(next.name);
                    schedule2.setEnabled(Boolean.valueOf(next.enable.intValue() == 1));
                    schedule2.setRepeating(Boolean.valueOf(next.repeat.intValue() == 1));
                    schedule2.setMin(next.smin);
                    schedule2.setSoffset(next.soffset);
                    Integer num = next.stime_opt;
                    if (num != null) {
                        schedule2.setTimeOption(Schedule.TimeOption.fromValue(num.intValue()));
                    }
                    Integer num2 = next.sact;
                    if (num2 != null) {
                        schedule2.setAction(Action.fromValue(num2.intValue()));
                    }
                    schedule2.setYear(next.year);
                    schedule2.setMonth(next.month);
                    schedule2.setDay(next.day);
                    List<Integer> list = next.wday;
                    if (list != null) {
                        schedule2.setWday(list);
                    }
                    if (next.s_dimmer != null) {
                        LightState lightState = new LightState();
                        schedule2.setLightState(lightState);
                        lightState.setRelayState(next.s_dimmer.on_off);
                        lightState.setBrightness(next.s_dimmer.brightness);
                        lightState.setTransitionPeriod(next.s_dimmer.transition_period);
                    }
                }
                getScheduleResponse.setScheduleList(arrayList);
                getScheduleResponse.setEnable(Boolean.valueOf(Utils.J(tPDimmableSmartSwitchResponse.schedule.get_rules.enable, 0) > 0));
                getScheduleResponse.setVersion(tPDimmableSmartSwitchResponse.schedule.get_rules.version);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getScheduleResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetSystemInfoResponse> getSystemInfo(IOTRequest<GetSystemInfoRequest> iOTRequest) {
        try {
            TPDeviceResponse tPDeviceResponseSend = TPDimmableSmartSwitchUtils.getClient(iOTRequest, TPDimmableSmartSwitchUtils.newSystemCommand(TPDimmableSmartSwitchCommand.System.GetSysInfo.class)).send();
            TPDimmableSmartSwitchCommand tPDimmableSmartSwitchResponse = TPDimmableSmartSwitchUtils.getTPDimmableSmartSwitchResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetSystemInfoResponse> iOTResponseCheckError = TPDimmableSmartSwitchUtils.checkError(iOTRequest, tPDeviceResponseSend, tPDimmableSmartSwitchResponse != null ? tPDimmableSmartSwitchResponse.system.get_sysinfo : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, TPDimmableSmartSwitchUtils.convert(tPDimmableSmartSwitchResponse.system.get_sysinfo));
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.dimmablesmartswitch.AbstractDimmableSmartSwitch, com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetWiFiInfoResponse> getWiFiInfo(IOTRequest<GetWiFiInfoRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = TPDimmableSmartSwitchUtils.getClient(iOTRequest, TPDimmableSmartSwitchUtils.newNetifCommand(TPDimmableSmartSwitchCommand.Netif.GetStaInfo.class)).send();
            TPDimmableSmartSwitchCommand tPDimmableSmartSwitchResponse = TPDimmableSmartSwitchUtils.getTPDimmableSmartSwitchResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetWiFiInfoResponse> iOTResponseCheckError = TPDimmableSmartSwitchUtils.checkError(iOTRequest, tPDeviceResponseSend, tPDimmableSmartSwitchResponse != null ? tPDimmableSmartSwitchResponse.netif.get_stainfo : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetWiFiInfoResponse getWiFiInfoResponse = new GetWiFiInfoResponse();
            ArrayList arrayList = new ArrayList();
            getWiFiInfoResponse.setWifiInfoList(arrayList);
            TPDimmableSmartSwitchCommand.Netif.GetStaInfo getStaInfo = tPDimmableSmartSwitchResponse.netif.get_stainfo;
            if (getStaInfo != null) {
                AccessPoint accessPoint = new AccessPoint();
                accessPoint.setSsid(getStaInfo.ssid);
                Integer num = getStaInfo.key_type;
                if (num != null) {
                    accessPoint.setKeyType(AccessPointKeyType.fromId(num));
                }
                Integer num2 = getStaInfo.rssi;
                if (num2 != null) {
                    accessPoint.setRssi(num2);
                } else {
                    IOTResponse<GetDeviceContextResponse> deviceContext = getDeviceContext(iOTRequest.clone(new GetDeviceContextRequest()));
                    IOTUtils.a(deviceContext);
                    DeviceContext deviceContext2 = deviceContext.getData().getDeviceContext();
                    accessPoint.setMacAddress(deviceContext2.getDeviceAddress());
                    accessPoint.setRssi(deviceContext2.getRSSI());
                }
                arrayList.add(accessPoint);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getWiFiInfoResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    public void populateBaseRule(TPDimmableSmartSwitchCommand.Schedule.BaseRuleMethod baseRuleMethod, Schedule schedule) {
        baseRuleMethod.f73564id = schedule.getId();
        baseRuleMethod.name = schedule.getName();
        baseRuleMethod.enable = Integer.valueOf(schedule.getEnabled().booleanValue() ? 1 : 0);
        baseRuleMethod.stime_opt = Integer.valueOf(schedule.getTimeOption().getValue());
        baseRuleMethod.smin = schedule.getMin();
        baseRuleMethod.sact = Integer.valueOf(schedule.getAction().getValue());
        baseRuleMethod.etime_opt = Integer.valueOf(Schedule.TimeOption.NONE.getValue());
        baseRuleMethod.emin = 0;
        baseRuleMethod.eact = Integer.valueOf(Action.NONE.getValue());
        baseRuleMethod.repeat = Integer.valueOf(schedule.getRepeating().booleanValue() ? 1 : 0);
        baseRuleMethod.year = schedule.getYear();
        baseRuleMethod.month = schedule.getMonth();
        baseRuleMethod.day = schedule.getDay();
        baseRuleMethod.eoffset = schedule.getEoffset();
        baseRuleMethod.soffset = schedule.getSoffset();
        if (schedule.getLightState() != null) {
            TPDimmableSmartSwitchCommand.DimmerState dimmerState = new TPDimmableSmartSwitchCommand.DimmerState();
            baseRuleMethod.s_dimmer = dimmerState;
            dimmerState.on_off = schedule.getLightState().getRelayState();
            baseRuleMethod.s_dimmer.brightness = schedule.getLightState().getBrightness();
            baseRuleMethod.s_dimmer.transition_period = schedule.getLightState().getTransitionPeriod();
            Integer num = baseRuleMethod.s_dimmer.transition_period;
            if (num == null || num.intValue() < DEFAULT_TRANSITION_TIME_FOR_RULES.intValue()) {
                baseRuleMethod.s_dimmer.transition_period = DEFAULT_TRANSITION_TIME_FOR_RULES;
            }
            if (baseRuleMethod.sact == null) {
                baseRuleMethod.sact = Integer.valueOf(Action.CUSTOM_DIMMER.getValue());
            }
        }
        baseRuleMethod.wday = schedule.getWday();
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<ResetResponse> reset(IOTRequest<ResetRequest> iOTRequest) {
        try {
            TPDimmableSmartSwitchCommand tPDimmableSmartSwitchCommandNewSystemCommand = TPDimmableSmartSwitchUtils.newSystemCommand(TPDimmableSmartSwitchCommand.System.Reset.class);
            tPDimmableSmartSwitchCommandNewSystemCommand.system.reset.delay = ((ResetRequest) iOTRequest.getData()).getDelay();
            tPDimmableSmartSwitchCommandNewSystemCommand.system.reset.no_reboot = ((ResetRequest) iOTRequest.getData()).getNoReboot();
            TPDeviceResponse tPDeviceResponseSend = TPDimmableSmartSwitchUtils.getClient(iOTRequest, tPDimmableSmartSwitchCommandNewSystemCommand).send();
            TPDimmableSmartSwitchCommand tPDimmableSmartSwitchResponse = TPDimmableSmartSwitchUtils.getTPDimmableSmartSwitchResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<ResetResponse> iOTResponseCheckError = TPDimmableSmartSwitchUtils.checkError(iOTRequest, tPDeviceResponseSend, tPDimmableSmartSwitchResponse != null ? tPDimmableSmartSwitchResponse.system.reset : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new ResetResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.dimmablesmartswitch.AbstractDimmableSmartSwitch, com.tplinkra.iot.devices.dimmablesmartswitch.DimmableSmartSwitch
    public IOTResponse<ResetDimmerSettingsResponse> resetDimmerSettings(IOTRequest<ResetDimmerSettingsRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = TPDimmableSmartSwitchUtils.getClient(iOTRequest, TPDimmableSmartSwitchUtils.newDimmerCommand(TPDimmableSmartSwitchCommand.Dimmer.ResetDimmerSettings.class)).send();
            TPDimmableSmartSwitchCommand tPDimmableSmartSwitchResponse = TPDimmableSmartSwitchUtils.getTPDimmableSmartSwitchResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<ResetDimmerSettingsResponse> iOTResponseCheckError = TPDimmableSmartSwitchUtils.checkError(iOTRequest, tPDeviceResponseSend, tPDimmableSmartSwitchResponse != null ? tPDimmableSmartSwitchResponse.dimmer.reset_dimmer_settings : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new ResetDimmerSettingsResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.dimmablesmartswitch.AbstractDimmableSmartSwitch, com.tplinkra.iot.devices.dimmablesmartswitch.DimmableSmartSwitch
    public IOTResponse<SetBrightnessResponse> setBrightness(IOTRequest<SetBrightnessRequest> iOTRequest) {
        Integer numValueOf;
        Integer numValueOf2;
        IOTResponse<SetBrightnessResponse> brightness;
        try {
            checkRequired(iOTRequest);
            SetBrightnessRequest setBrightnessRequest = (SetBrightnessRequest) iOTRequest.getData();
            IOTUtils.b(setBrightnessRequest, "data");
            int i11 = 1;
            IOTResponse<SetBrightnessResponse> iOTResponseCheckError = null;
            iOTResponseCheckError = null;
            if (setBrightnessRequest.getBrightness() != null) {
                numValueOf = Integer.valueOf(setBrightnessRequest.getBrightness().intValue() > 0 ? Math.min(100, setBrightnessRequest.getBrightness().intValue()) : 0);
                if (setBrightnessRequest.getTransitionPeriod() == null) {
                    TPDimmableSmartSwitchCommand tPDimmableSmartSwitchCommandNewDimmerCommand = TPDimmableSmartSwitchUtils.newDimmerCommand(TPDimmableSmartSwitchCommand.Dimmer.SetBrightness.class);
                    TPDimmableSmartSwitchCommand.Dimmer dimmer = tPDimmableSmartSwitchCommandNewDimmerCommand.dimmer;
                    dimmer.set_brightness.brightness = numValueOf;
                    dimmer.set_switch_state = new TPDimmableSmartSwitchCommand.Dimmer.SetSwitchState();
                    tPDimmableSmartSwitchCommandNewDimmerCommand.dimmer.set_switch_state.state = 1;
                    TPDeviceResponse tPDeviceResponseSend = TPDimmableSmartSwitchUtils.getClient(iOTRequest, tPDimmableSmartSwitchCommandNewDimmerCommand).send();
                    TPDimmableSmartSwitchCommand tPDimmableSmartSwitchResponse = TPDimmableSmartSwitchUtils.getTPDimmableSmartSwitchResponse(tPDeviceResponseSend.getResponse());
                    iOTResponseCheckError = TPDimmableSmartSwitchUtils.checkError(iOTRequest, tPDeviceResponseSend, tPDimmableSmartSwitchResponse != null ? tPDimmableSmartSwitchResponse.dimmer.set_brightness : null);
                } else {
                    numValueOf2 = !TextUtils.a(setBrightnessRequest.getMode()) ? Integer.valueOf(Utils.J(Integer.valueOf(Math.min(100, setBrightnessRequest.getBrightness().intValue())), 1)) : numValueOf;
                    brightness = setBrightness(numValueOf2.intValue(), setBrightnessRequest.getTransitionPeriod().intValue(), setBrightnessRequest.getMode(), iOTRequest);
                    numValueOf = numValueOf2;
                    iOTResponseCheckError = brightness;
                }
            } else if (setBrightnessRequest.getDelta() != null) {
                IOTResponse<GetDeviceContextResponse> deviceContext = getDeviceContext((IOTRequest<GetDeviceContextRequest>) iOTRequest.clone(new GetDeviceContextRequest()));
                IOTUtils.a(deviceContext);
                SmartDimmerDeviceState smartDimmerDeviceState = (SmartDimmerDeviceState) deviceContext.getData().getDeviceContext().getDeviceState();
                Integer brightness2 = smartDimmerDeviceState.getBrightness();
                Integer delta = setBrightnessRequest.getDelta();
                if (smartDimmerDeviceState.getRelayState().intValue() != 0 || delta.intValue() > 0) {
                    Integer numValueOf3 = Integer.valueOf(Math.min(100, Integer.valueOf(brightness2.intValue() + delta.intValue()).intValue()));
                    numValueOf2 = numValueOf3.intValue() <= 0 ? 1 : numValueOf3;
                    brightness = setBrightness(numValueOf2.intValue(), Utils.J(setBrightnessRequest.getTransitionPeriod(), DEFAULT_TRANSITION_TIME.intValue()), iOTRequest);
                    numValueOf = numValueOf2;
                    iOTResponseCheckError = brightness;
                } else {
                    i11 = 0;
                    numValueOf = brightness2;
                }
            } else {
                numValueOf = null;
            }
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            SetBrightnessResponse setBrightnessResponse = new SetBrightnessResponse();
            LightState lightState = new LightState();
            lightState.setBrightness(numValueOf);
            lightState.setRelayState(i11);
            setBrightnessResponse.setLightState(lightState);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, setBrightnessResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.dimmablesmartswitch.AbstractDimmableSmartSwitch, com.tplinkra.iot.devices.dimmablesmartswitch.DimmableSmartSwitch
    public IOTResponse<SetDoubleClickActionResponse> setDoubleClickAction(IOTRequest<SetDoubleClickActionRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetDoubleClickActionRequest setDoubleClickActionRequest = (SetDoubleClickActionRequest) iOTRequest.getData();
            TPDimmableSmartSwitchCommand tPDimmableSmartSwitchCommandNewDimmerCommand = TPDimmableSmartSwitchUtils.newDimmerCommand(TPDimmableSmartSwitchCommand.Dimmer.SetDoubleClickAction.class);
            tPDimmableSmartSwitchCommandNewDimmerCommand.dimmer.set_double_click_action.mode = setDoubleClickActionRequest.getMode();
            if (setDoubleClickActionRequest.getPresetIndex() != null) {
                tPDimmableSmartSwitchCommandNewDimmerCommand.dimmer.set_double_click_action.index = setDoubleClickActionRequest.getPresetIndex();
            }
            TPDeviceResponse tPDeviceResponseSend = TPDimmableSmartSwitchUtils.getClient(iOTRequest, tPDimmableSmartSwitchCommandNewDimmerCommand).send();
            TPDimmableSmartSwitchCommand tPDimmableSmartSwitchResponse = TPDimmableSmartSwitchUtils.getTPDimmableSmartSwitchResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetDoubleClickActionResponse> iOTResponseCheckError = TPDimmableSmartSwitchUtils.checkError(iOTRequest, tPDeviceResponseSend, tPDimmableSmartSwitchResponse != null ? tPDimmableSmartSwitchResponse.dimmer.set_double_click_action : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetDoubleClickActionResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.dimmablesmartswitch.AbstractDimmableSmartSwitch, com.tplinkra.iot.devices.dimmablesmartswitch.DimmableSmartSwitch
    public IOTResponse<SetFadeTimeSettingsResponse> setFadeTimeSettings(IOTRequest<SetFadeTimeSettingsRequest> iOTRequest) {
        IOTResponse<SetFadeTimeSettingsResponse> iOTResponseCheckError;
        try {
            checkRequired(iOTRequest);
            SetFadeTimeSettingsRequest setFadeTimeSettingsRequest = (SetFadeTimeSettingsRequest) iOTRequest.getData();
            SetFadeTimeSettingsRequest.Mode mode = setFadeTimeSettingsRequest.getMode();
            if (mode == null) {
                throw new InvalidRequestException("Invalid request");
            }
            SetFadeTimeSettingsRequest.Mode mode2 = SetFadeTimeSettingsRequest.Mode.FADE_ON;
            TPDimmableSmartSwitchCommand tPDimmableSmartSwitchCommandNewDimmerCommand = TPDimmableSmartSwitchUtils.newDimmerCommand(mode == mode2 ? TPDimmableSmartSwitchCommand.Dimmer.SetFadeOnTimeSettings.class : TPDimmableSmartSwitchCommand.Dimmer.SetFadeOffTimeSettings.class);
            if (mode == mode2) {
                tPDimmableSmartSwitchCommandNewDimmerCommand.dimmer.set_fade_on_time.fadeTime = setFadeTimeSettingsRequest.getFadeTime();
            } else {
                tPDimmableSmartSwitchCommandNewDimmerCommand.dimmer.set_fade_off_time.fadeTime = setFadeTimeSettingsRequest.getFadeTime();
            }
            TPDeviceResponse tPDeviceResponseSend = TPDimmableSmartSwitchUtils.getClient(iOTRequest, tPDimmableSmartSwitchCommandNewDimmerCommand).send();
            TPDimmableSmartSwitchCommand tPDimmableSmartSwitchResponse = TPDimmableSmartSwitchUtils.getTPDimmableSmartSwitchResponse(tPDeviceResponseSend.getResponse());
            if (mode == mode2) {
                iOTResponseCheckError = TPDimmableSmartSwitchUtils.checkError(iOTRequest, tPDeviceResponseSend, tPDimmableSmartSwitchResponse != null ? tPDimmableSmartSwitchResponse.dimmer.set_fade_on_time : null);
            } else {
                iOTResponseCheckError = TPDimmableSmartSwitchUtils.checkError(iOTRequest, tPDeviceResponseSend, tPDimmableSmartSwitchResponse != null ? tPDimmableSmartSwitchResponse.dimmer.set_fade_off_time : null);
            }
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetFadeTimeSettingsResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.dimmablesmartswitch.DimmableSmartSwitch
    public IOTResponse<SetGentleOffTimeResponse> setGentleOffTime(IOTRequest<SetGentleOffTimeRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetGentleOffTimeRequest setGentleOffTimeRequest = (SetGentleOffTimeRequest) iOTRequest.getData();
            TPDimmableSmartSwitchCommand tPDimmableSmartSwitchCommandNewDimmerCommand = TPDimmableSmartSwitchUtils.newDimmerCommand(TPDimmableSmartSwitchCommand.Dimmer.SetGentleOffTime.class);
            tPDimmableSmartSwitchCommandNewDimmerCommand.dimmer.set_gentle_off_time.duration = setGentleOffTimeRequest.getGentleOffTime();
            TPDeviceResponse tPDeviceResponseSend = TPDimmableSmartSwitchUtils.getClient(iOTRequest, tPDimmableSmartSwitchCommandNewDimmerCommand).send();
            TPDimmableSmartSwitchCommand tPDimmableSmartSwitchResponse = TPDimmableSmartSwitchUtils.getTPDimmableSmartSwitchResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetGentleOffTimeResponse> iOTResponseCheckError = TPDimmableSmartSwitchUtils.checkError(iOTRequest, tPDeviceResponseSend, tPDimmableSmartSwitchResponse != null ? tPDimmableSmartSwitchResponse.dimmer.set_gentle_off_time : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetGentleOffTimeResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.dimmablesmartswitch.DimmableSmartSwitch
    public IOTResponse<SetGentleOnTimeResponse> setGentleOnTime(IOTRequest<SetGentleOnTimeRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetGentleOnTimeRequest setGentleOnTimeRequest = (SetGentleOnTimeRequest) iOTRequest.getData();
            TPDimmableSmartSwitchCommand tPDimmableSmartSwitchCommandNewDimmerCommand = TPDimmableSmartSwitchUtils.newDimmerCommand(TPDimmableSmartSwitchCommand.Dimmer.SetGentleOnTime.class);
            tPDimmableSmartSwitchCommandNewDimmerCommand.dimmer.set_gentle_on_time.duration = setGentleOnTimeRequest.getGentleOnTime();
            TPDeviceResponse tPDeviceResponseSend = TPDimmableSmartSwitchUtils.getClient(iOTRequest, tPDimmableSmartSwitchCommandNewDimmerCommand).send();
            TPDimmableSmartSwitchCommand tPDimmableSmartSwitchResponse = TPDimmableSmartSwitchUtils.getTPDimmableSmartSwitchResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetGentleOnTimeResponse> iOTResponseCheckError = TPDimmableSmartSwitchUtils.checkError(iOTRequest, tPDeviceResponseSend, tPDimmableSmartSwitchResponse != null ? tPDimmableSmartSwitchResponse.dimmer.set_gentle_on_time : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetGentleOnTimeResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.dimmablesmartswitch.AbstractDimmableSmartSwitch, com.tplinkra.iot.devices.dimmablesmartswitch.DimmableSmartSwitch
    public IOTResponse<SetLongPressActionResponse> setLongPressAction(IOTRequest<SetLongPressActionRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetLongPressActionRequest setLongPressActionRequest = (SetLongPressActionRequest) iOTRequest.getData();
            TPDimmableSmartSwitchCommand tPDimmableSmartSwitchCommandNewDimmerCommand = TPDimmableSmartSwitchUtils.newDimmerCommand(TPDimmableSmartSwitchCommand.Dimmer.SetLongPressAction.class);
            tPDimmableSmartSwitchCommandNewDimmerCommand.dimmer.set_long_press_action.mode = setLongPressActionRequest.getMode();
            if (setLongPressActionRequest.getPresetIndex() != null) {
                tPDimmableSmartSwitchCommandNewDimmerCommand.dimmer.set_long_press_action.index = setLongPressActionRequest.getPresetIndex();
            }
            TPDeviceResponse tPDeviceResponseSend = TPDimmableSmartSwitchUtils.getClient(iOTRequest, tPDimmableSmartSwitchCommandNewDimmerCommand).send();
            TPDimmableSmartSwitchCommand tPDimmableSmartSwitchResponse = TPDimmableSmartSwitchUtils.getTPDimmableSmartSwitchResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetLongPressActionResponse> iOTResponseCheckError = TPDimmableSmartSwitchUtils.checkError(iOTRequest, tPDeviceResponseSend, tPDimmableSmartSwitchResponse != null ? tPDimmableSmartSwitchResponse.dimmer.set_long_press_action : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetLongPressActionResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.dimmablesmartswitch.AbstractDimmableSmartSwitch, com.tplinkra.iot.devices.dimmablesmartswitch.DimmableSmartSwitch
    public IOTResponse<SetPreferredStateResponse> setPreferredState(IOTRequest<SetPreferredStateRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            iOTRequest.getIotContext();
            SetPreferredStateRequest setPreferredStateRequest = (SetPreferredStateRequest) iOTRequest.getData();
            TPDimmableSmartSwitchCommand tPDimmableSmartSwitchCommandNewDimmerCommand = TPDimmableSmartSwitchUtils.newDimmerCommand(TPDimmableSmartSwitchCommand.Dimmer.SetPreferredState.class);
            LightState lightState = setPreferredStateRequest.getLightState();
            if (lightState == null) {
                return iOTRequest.clone(new InvalidRequestException("Mandatory parameter missing: lightstate"));
            }
            tPDimmableSmartSwitchCommandNewDimmerCommand.dimmer.set_preferred_state.index = lightState.getIndex();
            tPDimmableSmartSwitchCommandNewDimmerCommand.dimmer.set_preferred_state.brightness = Integer.valueOf(Utils.J(lightState.getBrightness(), 1));
            TPDeviceResponse tPDeviceResponseSend = TPDimmableSmartSwitchUtils.getClient(iOTRequest, tPDimmableSmartSwitchCommandNewDimmerCommand).send();
            TPDimmableSmartSwitchCommand tPDimmableSmartSwitchResponse = TPDimmableSmartSwitchUtils.getTPDimmableSmartSwitchResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetPreferredStateResponse> iOTResponseCheckError = TPDimmableSmartSwitchUtils.checkError(iOTRequest, tPDeviceResponseSend, tPDimmableSmartSwitchResponse != null ? tPDimmableSmartSwitchResponse.dimmer.set_preferred_state : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetPreferredStateResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.dimmablesmartswitch.AbstractDimmableSmartSwitch, com.tplinkra.iot.devices.dimmablesmartswitch.DimmableSmartSwitch
    public IOTResponse<SetRelayStateResponse> setRelayState(IOTRequest<SetRelayStateRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetRelayStateRequest setRelayStateRequest = (SetRelayStateRequest) iOTRequest.getData();
            TPDimmableSmartSwitchCommand tPDimmableSmartSwitchCommandNewDimmerCommand = TPDimmableSmartSwitchUtils.newDimmerCommand(TPDimmableSmartSwitchCommand.Dimmer.SetSwitchState.class);
            tPDimmableSmartSwitchCommandNewDimmerCommand.dimmer.set_switch_state.state = Integer.valueOf(Utils.J(setRelayStateRequest.getState(), 0));
            TPDeviceResponse tPDeviceResponseSend = TPDimmableSmartSwitchUtils.getClient(iOTRequest, tPDimmableSmartSwitchCommandNewDimmerCommand).send();
            TPDimmableSmartSwitchCommand tPDimmableSmartSwitchResponse = TPDimmableSmartSwitchUtils.getTPDimmableSmartSwitchResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetRelayStateResponse> iOTResponseCheckError = TPDimmableSmartSwitchUtils.checkError(iOTRequest, tPDeviceResponseSend, tPDimmableSmartSwitchResponse != null ? tPDimmableSmartSwitchResponse.dimmer.set_switch_state : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetRelayStateResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.dimmablesmartswitch.AbstractDimmableSmartSwitch, com.tplinkra.iot.devices.dimmablesmartswitch.DimmableSmartSwitch
    public IOTResponse<SetScheduleResponse> setSchedule(IOTRequest<SetScheduleRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDimmableSmartSwitchCommand tPDimmableSmartSwitchCommandNewScheduleCommand = TPDimmableSmartSwitchUtils.newScheduleCommand(TPDimmableSmartSwitchCommand.Schedule.SetOverallEnable.class);
            tPDimmableSmartSwitchCommandNewScheduleCommand.schedule.set_overall_enable.enable = ((SetScheduleRequest) iOTRequest.getData()).getEnable();
            TPDeviceResponse tPDeviceResponseSend = TPDimmableSmartSwitchUtils.getClient(iOTRequest, tPDimmableSmartSwitchCommandNewScheduleCommand).send();
            TPDimmableSmartSwitchCommand tPDimmableSmartSwitchResponse = TPDimmableSmartSwitchUtils.getTPDimmableSmartSwitchResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetScheduleResponse> iOTResponseCheckError = TPDimmableSmartSwitchUtils.checkError(iOTRequest, tPDeviceResponseSend, tPDimmableSmartSwitchResponse != null ? tPDimmableSmartSwitchResponse.schedule.set_overall_enable : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetScheduleResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.dimmablesmartswitch.AbstractDimmableSmartSwitch, com.tplinkra.iot.devices.dimmablesmartswitch.DimmableSmartSwitch
    public IOTResponse<TestDimmerCalibrationResponse> testDimmerCalibration(IOTRequest<TestDimmerCalibrationRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDimmableSmartSwitchCommand tPDimmableSmartSwitchCommandNewDimmerCommand = TPDimmableSmartSwitchUtils.newDimmerCommand(TPDimmableSmartSwitchCommand.Dimmer.TestDimmerCalibration.class);
            TestDimmerCalibrationRequest testDimmerCalibrationRequest = (TestDimmerCalibrationRequest) iOTRequest.getData();
            if (testDimmerCalibrationRequest != null) {
                tPDimmableSmartSwitchCommandNewDimmerCommand.dimmer.test_dimmer_calibration.delay = Integer.valueOf(Utils.J(testDimmerCalibrationRequest.getDelay(), 0));
                tPDimmableSmartSwitchCommandNewDimmerCommand.dimmer.test_dimmer_calibration.duration = Integer.valueOf(Utils.J(testDimmerCalibrationRequest.getDuration(), 0));
            }
            TPDeviceResponse tPDeviceResponseSend = TPDimmableSmartSwitchUtils.getClient(iOTRequest, tPDimmableSmartSwitchCommandNewDimmerCommand).send();
            TPDimmableSmartSwitchCommand tPDimmableSmartSwitchResponse = TPDimmableSmartSwitchUtils.getTPDimmableSmartSwitchResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<TestDimmerCalibrationResponse> iOTResponseCheckError = TPDimmableSmartSwitchUtils.checkError(iOTRequest, tPDeviceResponseSend, tPDimmableSmartSwitchResponse != null ? tPDimmableSmartSwitchResponse.dimmer.test_dimmer_calibration : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new CalibrateBrightnessResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.dimmablesmartswitch.AbstractDimmableSmartSwitch, com.tplinkra.iot.devices.dimmablesmartswitch.DimmableSmartSwitch
    public IOTResponse<UpdateScheduledEventResponse> updateScheduledEvent(IOTRequest<UpdateScheduledEventRequest> iOTRequest) {
        IOTResponse iOTResponse;
        try {
            checkRequired(iOTRequest);
            UpdateScheduledEventRequest updateScheduledEventRequest = (UpdateScheduledEventRequest) iOTRequest.getData();
            TPDimmableSmartSwitchCommand tPDimmableSmartSwitchCommandNewScheduleCommand = TPDimmableSmartSwitchUtils.newScheduleCommand(TPDimmableSmartSwitchCommand.Schedule.EditRule.class);
            Schedule schedule = updateScheduledEventRequest.getSchedule();
            IOTUtils.b(schedule, "schedule");
            populateBaseRule(tPDimmableSmartSwitchCommandNewScheduleCommand.schedule.edit_rule, schedule);
            TPDeviceResponse tPDeviceResponseSend = TPDimmableSmartSwitchUtils.getClient(iOTRequest, tPDimmableSmartSwitchCommandNewScheduleCommand).send();
            TPDimmableSmartSwitchCommand tPDimmableSmartSwitchResponse = TPDimmableSmartSwitchUtils.getTPDimmableSmartSwitchResponse(tPDeviceResponseSend.getResponse());
            IOTResponse iOTResponseCheckError = TPDimmableSmartSwitchUtils.checkError(iOTRequest, tPDeviceResponseSend, tPDimmableSmartSwitchResponse != null ? tPDimmableSmartSwitchResponse.schedule.edit_rule : null);
            UpdateScheduledEventResponse updateScheduledEventResponse = new UpdateScheduledEventResponse();
            if (iOTResponseCheckError == null) {
                IOTResponse iOTResponseClone = iOTRequest.clone(IOTResponseStatus.SUCCESS, updateScheduledEventResponse);
                String str = tPDimmableSmartSwitchResponse.schedule.edit_rule.conflict_id;
                iOTResponse = iOTResponseClone;
                if (str != null) {
                    updateScheduledEventResponse.setConflictId(str);
                    iOTResponse = iOTResponseClone;
                }
            } else {
                iOTResponseCheckError.setData(updateScheduledEventResponse);
                iOTResponse = iOTResponseCheckError;
            }
            return iOTResponse;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetDeviceContextResponse> getDeviceContext(IOTRequest<GetDeviceContextRequest> iOTRequest) {
        try {
            IOTResponse<GetSystemInfoResponse> systemInfo = getSystemInfo(iOTRequest.clone(new GetSystemInfoRequest()));
            IOTResponseStatus status = systemInfo.getStatus();
            IOTResponseStatus iOTResponseStatus = IOTResponseStatus.SUCCESS;
            if (status == iOTResponseStatus) {
                SmartDimmerGetSystemInfoResponse smartDimmerGetSystemInfoResponse = (SmartDimmerGetSystemInfoResponse) systemInfo.getData();
                GetDeviceContextResponse getDeviceContextResponse = new GetDeviceContextResponse();
                getDeviceContextResponse.setDeviceContext(smartDimmerGetSystemInfoResponse.getDeviceContext());
                return iOTRequest.clone(iOTResponseStatus, getDeviceContextResponse);
            }
            throw new IOTRuntimeException(systemInfo.getErrorCode(), systemInfo.getMsg());
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    private IOTResponse setBrightness(int i11, int i12, String str, IOTRequest<SetBrightnessRequest> iOTRequest) {
        TPDimmableSmartSwitchCommand tPDimmableSmartSwitchCommandNewDimmerCommand = TPDimmableSmartSwitchUtils.newDimmerCommand(TPDimmableSmartSwitchCommand.Dimmer.SetDimmerTransition.class);
        tPDimmableSmartSwitchCommandNewDimmerCommand.dimmer.set_dimmer_transition.brightness = Integer.valueOf(i11);
        tPDimmableSmartSwitchCommandNewDimmerCommand.dimmer.set_dimmer_transition.duration = Integer.valueOf(i12);
        if (!TextUtils.a(str)) {
            tPDimmableSmartSwitchCommandNewDimmerCommand.dimmer.set_dimmer_transition.mode = str;
        }
        TPDeviceResponse tPDeviceResponseSend = TPDimmableSmartSwitchUtils.getClient(iOTRequest, tPDimmableSmartSwitchCommandNewDimmerCommand).send();
        TPDimmableSmartSwitchCommand tPDimmableSmartSwitchResponse = TPDimmableSmartSwitchUtils.getTPDimmableSmartSwitchResponse(tPDeviceResponseSend.getResponse());
        return TPDimmableSmartSwitchUtils.checkError(iOTRequest, tPDeviceResponseSend, tPDimmableSmartSwitchResponse != null ? tPDimmableSmartSwitchResponse.dimmer.set_dimmer_transition : null);
    }

    private IOTResponse setBrightness(int i11, int i12, IOTRequest<SetBrightnessRequest> iOTRequest) {
        return setBrightness(i11, i12, null, iOTRequest);
    }
}
