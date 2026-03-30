package com.tplinkra.iot.devices.dimmablesmartswitch;

import com.tplinkra.iot.devices.SmartDeviceRequestFactory;
import com.tplinkra.iot.devices.common.CreateScheduledEventRequest;
import com.tplinkra.iot.devices.common.CreateScheduledEventResponse;
import com.tplinkra.iot.devices.common.DeleteAllScheduledEventsRequest;
import com.tplinkra.iot.devices.common.DeleteAllScheduledEventsResponse;
import com.tplinkra.iot.devices.common.DeleteScheduledEventRequest;
import com.tplinkra.iot.devices.common.DeleteScheduledEventResponse;
import com.tplinkra.iot.devices.common.GetNextScheduledEventRequest;
import com.tplinkra.iot.devices.common.GetNextScheduledEventResponse;
import com.tplinkra.iot.devices.common.GetPreferredStateRequest;
import com.tplinkra.iot.devices.common.GetPreferredStateResponse;
import com.tplinkra.iot.devices.common.GetScheduleRequest;
import com.tplinkra.iot.devices.common.GetScheduleResponse;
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
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.CalibrateBrightnessRequest;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.CalibrateBrightnessResponse;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.DeviceCheckTestRequest;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.DeviceCheckTestResponse;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.GetDefaultBehaviorRequest;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.GetDefaultBehaviorResponse;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.GetDimmerParameterRequest;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.GetDimmerParameterResponse;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SetDimmerTransitionRequest;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SetDimmerTransitionResponse;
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
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.TestDimmerCalibrationRequest;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.TestDimmerCalibrationResponse;

/* JADX INFO: loaded from: classes7.dex */
public class DimmableSmartSwitchRequestFactory extends SmartDeviceRequestFactory {
    public DimmableSmartSwitchRequestFactory() {
        super(AbstractDimmableSmartSwitch.MODULE);
    }

    @Override // com.tplinkra.iot.devices.SmartDeviceRequestFactory, com.tplinkra.iot.AbstractRequestFactory
    protected void initialize() {
        super.initialize();
        this.requestClzMap.put(AbstractDimmableSmartSwitch.calibrateBrightness, CalibrateBrightnessRequest.class);
        this.responseClzMap.put(AbstractDimmableSmartSwitch.calibrateBrightness, CalibrateBrightnessResponse.class);
        this.requestClzMap.put(AbstractDimmableSmartSwitch.testDimmerCalibration, TestDimmerCalibrationRequest.class);
        this.responseClzMap.put(AbstractDimmableSmartSwitch.testDimmerCalibration, TestDimmerCalibrationResponse.class);
        this.requestClzMap.put("setRelayState", SetRelayStateRequest.class);
        this.responseClzMap.put("setRelayState", SetRelayStateResponse.class);
        this.requestClzMap.put("setBrightness", SetBrightnessRequest.class);
        this.responseClzMap.put("setBrightness", SetBrightnessResponse.class);
        this.requestClzMap.put(AbstractDimmableSmartSwitch.setDimmerTransition, SetDimmerTransitionRequest.class);
        this.responseClzMap.put(AbstractDimmableSmartSwitch.setDimmerTransition, SetDimmerTransitionResponse.class);
        this.requestClzMap.put("getPreferredState", GetPreferredStateRequest.class);
        this.responseClzMap.put("getPreferredState", GetPreferredStateResponse.class);
        this.requestClzMap.put("setPreferredState", SetPreferredStateRequest.class);
        this.responseClzMap.put("setPreferredState", SetPreferredStateResponse.class);
        this.requestClzMap.put(AbstractDimmableSmartSwitch.getDimmerParameter, GetDimmerParameterRequest.class);
        this.responseClzMap.put(AbstractDimmableSmartSwitch.getDimmerParameter, GetDimmerParameterResponse.class);
        this.requestClzMap.put(AbstractDimmableSmartSwitch.setGentleOffTime, SetGentleOffTimeRequest.class);
        this.responseClzMap.put(AbstractDimmableSmartSwitch.setGentleOffTime, SetGentleOffTimeResponse.class);
        this.requestClzMap.put(AbstractDimmableSmartSwitch.setGentleOnTime, SetGentleOnTimeRequest.class);
        this.responseClzMap.put(AbstractDimmableSmartSwitch.setGentleOnTime, SetGentleOnTimeResponse.class);
        this.requestClzMap.put("getDefaultBehavior", GetDefaultBehaviorRequest.class);
        this.responseClzMap.put("getDefaultBehavior", GetDefaultBehaviorResponse.class);
        this.requestClzMap.put(AbstractDimmableSmartSwitch.setFadeTimeSettings, SetFadeTimeSettingsRequest.class);
        this.responseClzMap.put(AbstractDimmableSmartSwitch.setFadeTimeSettings, SetFadeTimeSettingsResponse.class);
        this.requestClzMap.put(AbstractDimmableSmartSwitch.setDoubleClickAction, SetDoubleClickActionRequest.class);
        this.responseClzMap.put(AbstractDimmableSmartSwitch.setDoubleClickAction, SetDoubleClickActionResponse.class);
        this.requestClzMap.put(AbstractDimmableSmartSwitch.setLongPressAction, SetLongPressActionRequest.class);
        this.responseClzMap.put(AbstractDimmableSmartSwitch.setLongPressAction, SetLongPressActionResponse.class);
        this.requestClzMap.put("getSchedule", GetScheduleRequest.class);
        this.responseClzMap.put("getSchedule", GetScheduleResponse.class);
        this.requestClzMap.put("setSchedule", SetScheduleRequest.class);
        this.responseClzMap.put("setSchedule", SetScheduleResponse.class);
        this.requestClzMap.put("createScheduledEvent", CreateScheduledEventRequest.class);
        this.responseClzMap.put("createScheduledEvent", CreateScheduledEventResponse.class);
        this.requestClzMap.put("updateScheduledEvent", UpdateScheduledEventRequest.class);
        this.responseClzMap.put("updateScheduledEvent", UpdateScheduledEventResponse.class);
        this.requestClzMap.put("getNextScheduledEvent", GetNextScheduledEventRequest.class);
        this.responseClzMap.put("getNextScheduledEvent", GetNextScheduledEventResponse.class);
        this.requestClzMap.put("deleteScheduledEvent", DeleteScheduledEventRequest.class);
        this.responseClzMap.put("deleteScheduledEvent", DeleteScheduledEventResponse.class);
        this.requestClzMap.put("deleteAllScheduledEvents", DeleteAllScheduledEventsRequest.class);
        this.responseClzMap.put("deleteAllScheduledEvents", DeleteAllScheduledEventsResponse.class);
        this.requestClzMap.put(AbstractDimmableSmartSwitch.deviceCheckTest, DeviceCheckTestRequest.class);
        this.responseClzMap.put(AbstractDimmableSmartSwitch.deviceCheckTest, DeviceCheckTestResponse.class);
    }
}
