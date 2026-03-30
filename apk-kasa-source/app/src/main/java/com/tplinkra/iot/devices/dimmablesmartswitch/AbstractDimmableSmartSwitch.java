package com.tplinkra.iot.devices.dimmablesmartswitch;

import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.common.CreateScheduledEventRequest;
import com.tplinkra.iot.devices.common.CreateScheduledEventResponse;
import com.tplinkra.iot.devices.common.DeleteAllScheduledEventsRequest;
import com.tplinkra.iot.devices.common.DeleteAllScheduledEventsResponse;
import com.tplinkra.iot.devices.common.DeleteScheduledEventRequest;
import com.tplinkra.iot.devices.common.DeleteScheduledEventResponse;
import com.tplinkra.iot.devices.common.GetDeviceContextRequest;
import com.tplinkra.iot.devices.common.GetNextScheduledEventRequest;
import com.tplinkra.iot.devices.common.GetNextScheduledEventResponse;
import com.tplinkra.iot.devices.common.GetPreferredStateRequest;
import com.tplinkra.iot.devices.common.GetPreferredStateResponse;
import com.tplinkra.iot.devices.common.GetScheduleRequest;
import com.tplinkra.iot.devices.common.GetScheduleResponse;
import com.tplinkra.iot.devices.common.GetWiFiInfoRequest;
import com.tplinkra.iot.devices.common.GetWiFiInfoResponse;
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
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.ResetDimmerSettingsRequest;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.ResetDimmerSettingsResponse;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SetDimmerTransitionRequest;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SetDimmerTransitionResponse;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SetDoubleClickActionRequest;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SetDoubleClickActionResponse;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SetFadeTimeSettingsRequest;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SetFadeTimeSettingsResponse;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SetLongPressActionRequest;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SetLongPressActionResponse;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.TestDimmerCalibrationRequest;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.TestDimmerCalibrationResponse;
import com.tplinkra.iot.exceptions.InvalidRequestException;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractDimmableSmartSwitch<T extends AbstractSmartDevice> extends AbstractSmartDevice implements DimmableSmartSwitch {
    public static final String MODULE = "dimmable-switch";
    public static final String calibrateBrightness = "calibrateBrightness";
    public static final String createScheduledEvent = "createScheduledEvent";
    public static final String deleteAllScheduledEvents = "deleteAllScheduledEvents";
    public static final String deleteScheduledEvent = "deleteScheduledEvent";
    public static final String deviceCheckTest = "deviceCheckTest";
    public static final String getDefaultBehavior = "getDefaultBehavior";
    public static final String getDimmerParameter = "getDimmerParameter";
    public static final String getNextScheduledEvent = "getNextScheduledEvent";
    public static final String getPreferredState = "getPreferredState";
    public static final String getSchedule = "getSchedule";
    public static final String getSystemInfo = "getSystemInfo";
    public static final String resetDimmerSettings = "resetDimmerSettings";
    public static final String setBrightness = "setBrightness";
    public static final String setDimmerTransition = "setDimmerTransition";
    public static final String setDoubleClickAction = "setDoubleClickAction";
    public static final String setFadeTimeSettings = "setFadeTimeSettings";
    public static final String setGentleOffTime = "setGentleOffTime";
    public static final String setGentleOnTime = "setGentleOnTime";
    public static final String setLongPressAction = "setLongPressAction";
    public static final String setPreferredState = "setPreferredState";
    public static final String setRelayState = "setRelayState";
    public static final String setSchedule = "setSchedule";
    public static final String testDimmerCalibration = "testDimmerCalibration";
    public static final String updateScheduledEvent = "updateScheduledEvent";
    protected T smartDevice;

    public AbstractDimmableSmartSwitch(MessageBroker messageBroker) {
        super(messageBroker);
        RequestFactory.d(new DimmableSmartSwitchRequestFactory());
        try {
            this.smartDevice = getGenericClass().getDeclaredConstructor(MessageBroker.class).newInstance(messageBroker);
        } catch (Exception e11) {
            throw new RuntimeException(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.dimmablesmartswitch.DimmableSmartSwitch
    public IOTResponse<CalibrateBrightnessResponse> calibrateBrightness(IOTRequest<CalibrateBrightnessRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.dimmablesmartswitch.DimmableSmartSwitch
    public IOTResponse<CreateScheduledEventResponse> createScheduledEvent(IOTRequest<CreateScheduledEventRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.dimmablesmartswitch.DimmableSmartSwitch
    public IOTResponse<DeleteAllScheduledEventsResponse> deleteAllScheduledEvents(IOTRequest<DeleteAllScheduledEventsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.dimmablesmartswitch.DimmableSmartSwitch
    public IOTResponse<DeleteScheduledEventResponse> deleteScheduledEvent(IOTRequest<DeleteScheduledEventRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.dimmablesmartswitch.DimmableSmartSwitch
    public IOTResponse<DeviceCheckTestResponse> deviceCheckTest(IOTRequest<DeviceCheckTestRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.dimmablesmartswitch.DimmableSmartSwitch
    public IOTResponse<GetDefaultBehaviorResponse> getDefaultBehavior(IOTRequest<GetDefaultBehaviorRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public abstract Class<T> getGenericClass();

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return MODULE;
    }

    @Override // com.tplinkra.iot.devices.dimmablesmartswitch.DimmableSmartSwitch
    public IOTResponse<GetNextScheduledEventResponse> getNextScheduledEvent(IOTRequest<GetNextScheduledEventRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.dimmablesmartswitch.DimmableSmartSwitch
    public IOTResponse<GetPreferredStateResponse> getPreferredState(IOTRequest<GetPreferredStateRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.dimmablesmartswitch.DimmableSmartSwitch
    public IOTResponse<GetScheduleResponse> getSchedule(IOTRequest<GetScheduleRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetWiFiInfoResponse> getWiFiInfo(IOTRequest<GetWiFiInfoRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.Base
    public IOTResponse invoke(IOTRequest iOTRequest) {
        if (!isValidRequest(iOTRequest)) {
            return iOTRequest.clone(new InvalidRequestException("invalid request"));
        }
        String method = iOTRequest.getMethod();
        method.hashCode();
        byte b11 = -1;
        switch (method.hashCode()) {
            case -1980920496:
                if (method.equals("deleteAllScheduledEvents")) {
                    b11 = 0;
                }
                break;
            case -1977008762:
                if (method.equals("getPreferredState")) {
                    b11 = 1;
                }
                break;
            case -1960487619:
                if (method.equals(setGentleOffTime)) {
                    b11 = 2;
                }
                break;
            case -1284784445:
                if (method.equals(AbstractSmartDevice.getDeviceContext)) {
                    b11 = 3;
                }
                break;
            case -1249317507:
                if (method.equals("getDefaultBehavior")) {
                    b11 = 4;
                }
                break;
            case -1219937866:
                if (method.equals("getNextScheduledEvent")) {
                    b11 = 5;
                }
                break;
            case -1057908970:
                if (method.equals("updateScheduledEvent")) {
                    b11 = 6;
                }
                break;
            case -1019376008:
                if (method.equals(calibrateBrightness)) {
                    b11 = 7;
                }
                break;
            case -753492988:
                if (method.equals(deviceCheckTest)) {
                    b11 = 8;
                }
                break;
            case -749105973:
                if (method.equals(setGentleOnTime)) {
                    b11 = 9;
                }
                break;
            case -680056311:
                if (method.equals("createScheduledEvent")) {
                    b11 = 10;
                }
                break;
            case -379851455:
                if (method.equals(getDimmerParameter)) {
                    b11 = 11;
                }
                break;
            case -266948488:
                if (method.equals("deleteScheduledEvent")) {
                    b11 = 12;
                }
                break;
            case -179167495:
                if (method.equals(AbstractSmartDevice.getWiFiInfo)) {
                    b11 = 13;
                }
                break;
            case 2401070:
                if (method.equals(setFadeTimeSettings)) {
                    b11 = 14;
                }
                break;
            case 108404047:
                if (method.equals(AbstractSmartDevice.reset)) {
                    b11 = BinaryMemcacheOpcodes.PREPEND;
                }
                break;
            case 344806259:
                if (method.equals("getSystemInfo")) {
                    b11 = 16;
                }
                break;
            case 362203778:
                if (method.equals("setRelayState")) {
                    b11 = 17;
                }
                break;
            case 747222982:
                if (method.equals(testDimmerCalibration)) {
                    b11 = BinaryMemcacheOpcodes.ADDQ;
                }
                break;
            case 957233019:
                if (method.equals(setLongPressAction)) {
                    b11 = BinaryMemcacheOpcodes.REPLACEQ;
                }
                break;
            case 1124545107:
                if (method.equals("setBrightness")) {
                    b11 = BinaryMemcacheOpcodes.DELETEQ;
                }
                break;
            case 1136381195:
                if (method.equals(setDoubleClickAction)) {
                    b11 = BinaryMemcacheOpcodes.INCREMENTQ;
                }
                break;
            case 1291399449:
                if (method.equals("setSchedule")) {
                    b11 = BinaryMemcacheOpcodes.DECREMENTQ;
                }
                break;
            case 1377805714:
                if (method.equals("setPreferredState")) {
                    b11 = BinaryMemcacheOpcodes.QUITQ;
                }
                break;
            case 1379979277:
                if (method.equals("getSchedule")) {
                    b11 = BinaryMemcacheOpcodes.FLUSHQ;
                }
                break;
            case 1429214660:
                if (method.equals(resetDimmerSettings)) {
                    b11 = BinaryMemcacheOpcodes.APPENDQ;
                }
                break;
            case 1677851593:
                if (method.equals(setDimmerTransition)) {
                    b11 = BinaryMemcacheOpcodes.PREPENDQ;
                }
                break;
        }
        switch (b11) {
            case 0:
                return deleteAllScheduledEvents(iOTRequest);
            case 1:
                return getPreferredState(iOTRequest);
            case 2:
                return setGentleOffTime(iOTRequest);
            case 3:
                return getDeviceContext((IOTRequest<GetDeviceContextRequest>) iOTRequest);
            case 4:
                return getDefaultBehavior(iOTRequest);
            case 5:
                return getNextScheduledEvent(iOTRequest);
            case 6:
                return updateScheduledEvent(iOTRequest);
            case 7:
                return calibrateBrightness(iOTRequest);
            case 8:
                return deviceCheckTest(iOTRequest);
            case 9:
                return setGentleOnTime(iOTRequest);
            case 10:
                return createScheduledEvent(iOTRequest);
            case 11:
                return getDimmerParameter(iOTRequest);
            case 12:
                return deleteScheduledEvent(iOTRequest);
            case 13:
                return getWiFiInfo(iOTRequest);
            case 14:
                return setFadeTimeSettings(iOTRequest);
            case 15:
                return reset(iOTRequest);
            case 16:
                return getSystemInfo(iOTRequest);
            case 17:
                return setRelayState(iOTRequest);
            case 18:
                return testDimmerCalibration(iOTRequest);
            case 19:
                return setLongPressAction(iOTRequest);
            case 20:
                return setBrightness(iOTRequest);
            case 21:
                return setDoubleClickAction(iOTRequest);
            case 22:
                return setSchedule(iOTRequest);
            case 23:
                return setPreferredState(iOTRequest);
            case 24:
                return getSchedule(iOTRequest);
            case 25:
                return resetDimmerSettings(iOTRequest);
            case 26:
                return setDimmerTransition(iOTRequest);
            default:
                return this.smartDevice.invoke(iOTRequest);
        }
    }

    @Override // com.tplinkra.iot.devices.dimmablesmartswitch.DimmableSmartSwitch
    public IOTResponse<ResetDimmerSettingsResponse> resetDimmerSettings(IOTRequest<ResetDimmerSettingsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.dimmablesmartswitch.DimmableSmartSwitch
    public IOTResponse<SetBrightnessResponse> setBrightness(IOTRequest<SetBrightnessRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.dimmablesmartswitch.DimmableSmartSwitch
    public IOTResponse<SetDimmerTransitionResponse> setDimmerTransition(IOTRequest<SetDimmerTransitionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.dimmablesmartswitch.DimmableSmartSwitch
    public IOTResponse<SetDoubleClickActionResponse> setDoubleClickAction(IOTRequest<SetDoubleClickActionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.dimmablesmartswitch.DimmableSmartSwitch
    public IOTResponse<SetFadeTimeSettingsResponse> setFadeTimeSettings(IOTRequest<SetFadeTimeSettingsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.dimmablesmartswitch.DimmableSmartSwitch
    public IOTResponse<SetLongPressActionResponse> setLongPressAction(IOTRequest<SetLongPressActionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.dimmablesmartswitch.DimmableSmartSwitch
    public IOTResponse<SetPreferredStateResponse> setPreferredState(IOTRequest<SetPreferredStateRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.dimmablesmartswitch.DimmableSmartSwitch
    public IOTResponse<SetRelayStateResponse> setRelayState(IOTRequest<SetRelayStateRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.dimmablesmartswitch.DimmableSmartSwitch
    public IOTResponse<SetScheduleResponse> setSchedule(IOTRequest<SetScheduleRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.dimmablesmartswitch.DimmableSmartSwitch
    public IOTResponse<TestDimmerCalibrationResponse> testDimmerCalibration(IOTRequest<TestDimmerCalibrationRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.dimmablesmartswitch.DimmableSmartSwitch
    public IOTResponse<UpdateScheduledEventResponse> updateScheduledEvent(IOTRequest<UpdateScheduledEventRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }
}
