package com.tplinkra.iot.devices.smartplug;

import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.common.CreateAwayModeScheduledEventRequest;
import com.tplinkra.iot.devices.common.CreateAwayModeScheduledEventResponse;
import com.tplinkra.iot.devices.common.CreateScheduledEventRequest;
import com.tplinkra.iot.devices.common.CreateScheduledEventResponse;
import com.tplinkra.iot.devices.common.CreateTimerRequest;
import com.tplinkra.iot.devices.common.CreateTimerResponse;
import com.tplinkra.iot.devices.common.DeleteAllAwayModeScheduledEventsRequest;
import com.tplinkra.iot.devices.common.DeleteAllAwayModeScheduledEventsResponse;
import com.tplinkra.iot.devices.common.DeleteAllScheduledEventsRequest;
import com.tplinkra.iot.devices.common.DeleteAllScheduledEventsResponse;
import com.tplinkra.iot.devices.common.DeleteAllTimersRequest;
import com.tplinkra.iot.devices.common.DeleteAllTimersResponse;
import com.tplinkra.iot.devices.common.DeleteAwayModeScheduledEventRequest;
import com.tplinkra.iot.devices.common.DeleteAwayModeScheduledEventResponse;
import com.tplinkra.iot.devices.common.DeleteScheduledEventRequest;
import com.tplinkra.iot.devices.common.DeleteScheduledEventResponse;
import com.tplinkra.iot.devices.common.DeleteTimerRequest;
import com.tplinkra.iot.devices.common.DeleteTimerResponse;
import com.tplinkra.iot.devices.common.EraseRuntimeStatsRequest;
import com.tplinkra.iot.devices.common.EraseRuntimeStatsResponse;
import com.tplinkra.iot.devices.common.GetAwayModeScheduleRequest;
import com.tplinkra.iot.devices.common.GetAwayModeScheduleResponse;
import com.tplinkra.iot.devices.common.GetLedRequest;
import com.tplinkra.iot.devices.common.GetLedResponse;
import com.tplinkra.iot.devices.common.GetNextScheduledEventRequest;
import com.tplinkra.iot.devices.common.GetNextScheduledEventResponse;
import com.tplinkra.iot.devices.common.GetRuntimeDailyStatsRequest;
import com.tplinkra.iot.devices.common.GetRuntimeDailyStatsResponse;
import com.tplinkra.iot.devices.common.GetRuntimeMonthlyStatsRequest;
import com.tplinkra.iot.devices.common.GetRuntimeMonthlyStatsResponse;
import com.tplinkra.iot.devices.common.GetScheduleRequest;
import com.tplinkra.iot.devices.common.GetScheduleResponse;
import com.tplinkra.iot.devices.common.GetTimersRequest;
import com.tplinkra.iot.devices.common.GetTimersResponse;
import com.tplinkra.iot.devices.common.SetAwayModeRequest;
import com.tplinkra.iot.devices.common.SetAwayModeResponse;
import com.tplinkra.iot.devices.common.SetLedRequest;
import com.tplinkra.iot.devices.common.SetLedResponse;
import com.tplinkra.iot.devices.common.SetRelayStateRequest;
import com.tplinkra.iot.devices.common.SetRelayStateResponse;
import com.tplinkra.iot.devices.common.SetScheduleRequest;
import com.tplinkra.iot.devices.common.SetScheduleResponse;
import com.tplinkra.iot.devices.common.UpdateAwayModeScheduledEventRequest;
import com.tplinkra.iot.devices.common.UpdateAwayModeScheduledEventResponse;
import com.tplinkra.iot.devices.common.UpdateScheduledEventRequest;
import com.tplinkra.iot.devices.common.UpdateScheduledEventResponse;
import com.tplinkra.iot.devices.common.UpdateTimerRequest;
import com.tplinkra.iot.devices.common.UpdateTimerResponse;
import com.tplinkra.iot.devices.smartplug.impl.AddWeekdayRoutineRequest;
import com.tplinkra.iot.devices.smartplug.impl.AddWeekdayRoutineResponse;
import com.tplinkra.iot.devices.smartplug.impl.CloseDeviceBleRequest;
import com.tplinkra.iot.devices.smartplug.impl.CloseDeviceBleResponse;
import com.tplinkra.iot.devices.smartplug.impl.DeleteWeekdayRoutineRequest;
import com.tplinkra.iot.devices.smartplug.impl.DeleteWeekdayRoutineResponse;
import com.tplinkra.iot.devices.smartplug.impl.EditWeekdayRoutineRequest;
import com.tplinkra.iot.devices.smartplug.impl.EditWeekdayRoutineResponse;
import com.tplinkra.iot.devices.smartplug.impl.ErasePowerConsumptionStatsRequest;
import com.tplinkra.iot.devices.smartplug.impl.ErasePowerConsumptionStatsResponse;
import com.tplinkra.iot.devices.smartplug.impl.GetCurrentAmbianceRequest;
import com.tplinkra.iot.devices.smartplug.impl.GetDefaultManualActionRequest;
import com.tplinkra.iot.devices.smartplug.impl.GetDefaultManualActionResponse;
import com.tplinkra.iot.devices.smartplug.impl.GetLightSensorConfigRequest;
import com.tplinkra.iot.devices.smartplug.impl.GetLightSensorConfigResponse;
import com.tplinkra.iot.devices.smartplug.impl.GetModeRequest;
import com.tplinkra.iot.devices.smartplug.impl.GetModeResponse;
import com.tplinkra.iot.devices.smartplug.impl.GetMotionSensorAdcValueRequest;
import com.tplinkra.iot.devices.smartplug.impl.GetMotionSensorAdcValueResponse;
import com.tplinkra.iot.devices.smartplug.impl.GetMotionSensorConfigRequest;
import com.tplinkra.iot.devices.smartplug.impl.GetMotionSensorConfigResponse;
import com.tplinkra.iot.devices.smartplug.impl.GetPowerConsumptionDailyStatsRequest;
import com.tplinkra.iot.devices.smartplug.impl.GetPowerConsumptionDailyStatsResponse;
import com.tplinkra.iot.devices.smartplug.impl.GetPowerConsumptionMonthlyStatsRequest;
import com.tplinkra.iot.devices.smartplug.impl.GetPowerConsumptionMonthlyStatsResponse;
import com.tplinkra.iot.devices.smartplug.impl.GetPowerConsumptionRequest;
import com.tplinkra.iot.devices.smartplug.impl.GetPowerConsumptionResponse;
import com.tplinkra.iot.devices.smartplug.impl.GetProxyIdRequest;
import com.tplinkra.iot.devices.smartplug.impl.GetProxyIdResponse;
import com.tplinkra.iot.devices.smartplug.impl.GetRealTimePowerConsumptionRequest;
import com.tplinkra.iot.devices.smartplug.impl.GetRealTimePowerConsumptionResponse;
import com.tplinkra.iot.devices.smartplug.impl.GetSetupInfoRequest;
import com.tplinkra.iot.devices.smartplug.impl.GetSetupInfoResponse;
import com.tplinkra.iot.devices.smartplug.impl.GetWeekdayRoutineRequest;
import com.tplinkra.iot.devices.smartplug.impl.GetWeekdayRoutineResponse;
import com.tplinkra.iot.devices.smartplug.impl.NotifyEventRequest;
import com.tplinkra.iot.devices.smartplug.impl.NotifyEventResponse;
import com.tplinkra.iot.devices.smartplug.impl.SetBrightnessLevelRequest;
import com.tplinkra.iot.devices.smartplug.impl.SetBrightnessLevelResponse;
import com.tplinkra.iot.devices.smartplug.impl.SetDefaultManualActionRequest;
import com.tplinkra.iot.devices.smartplug.impl.SetDefaultManualActionResponse;
import com.tplinkra.iot.devices.smartplug.impl.SetLightSensorDarkIndexRequest;
import com.tplinkra.iot.devices.smartplug.impl.SetLightSensorDarkIndexResponse;
import com.tplinkra.iot.devices.smartplug.impl.SetLightSensorEnableRequest;
import com.tplinkra.iot.devices.smartplug.impl.SetLightSensorEnableResponse;
import com.tplinkra.iot.devices.smartplug.impl.SetModeRequest;
import com.tplinkra.iot.devices.smartplug.impl.SetModeResponse;
import com.tplinkra.iot.devices.smartplug.impl.SetMotionSensorCodeTimeRequest;
import com.tplinkra.iot.devices.smartplug.impl.SetMotionSensorCodeTimeResponse;
import com.tplinkra.iot.devices.smartplug.impl.SetMotionSensorEnableRequest;
import com.tplinkra.iot.devices.smartplug.impl.SetMotionSensorEnableResponse;
import com.tplinkra.iot.devices.smartplug.impl.SetMotionSensorTriggerSensitivityRequest;
import com.tplinkra.iot.devices.smartplug.impl.SetMotionSensorTriggerSensitivityResponse;
import com.tplinkra.iot.devices.smartplug.impl.SetPeerCloudInfoRequest;
import com.tplinkra.iot.devices.smartplug.impl.SetPeerCloudInfoResponse;
import com.tplinkra.iot.devices.smartplug.impl.SetPeerDeviceInfoRequest;
import com.tplinkra.iot.devices.smartplug.impl.SetPeerDeviceInfoResponse;
import com.tplinkra.iot.devices.smartplug.impl.SetPeerStaInfoRequest;
import com.tplinkra.iot.devices.smartplug.impl.SetPeerStaInfoResponse;
import com.tplinkra.iot.devices.smartplug.impl.SetPowerConsumptionRequest;
import com.tplinkra.iot.devices.smartplug.impl.SetPowerConsumptionResponse;
import com.tplinkra.iot.devices.smartplug.impl.SetProxyIdRequest;
import com.tplinkra.iot.devices.smartplug.impl.SetProxyIdResponse;
import com.tplinkra.iot.devices.smartplug.impl.SetupPeerStatusRequest;
import com.tplinkra.iot.devices.smartplug.impl.SetupPeerStatusResponse;
import com.tplinkra.iot.exceptions.InvalidRequestException;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractSmartPlug extends AbstractSmartDevice implements SmartPlug {
    public static final String MODULE = "smartplug";
    public static final String addWeekdayRoutine = "addWeekdayRoutine";
    public static final String closeDeviceBle = "closeDeviceBle";
    public static final String createAwayModeScheduledEvent = "createAwayModeScheduledEvent";
    public static final String createScheduledEvent = "createScheduledEvent";
    public static final String createTimer = "createTimer";
    public static final String deleteAllAwayModeScheduledEvents = "deleteAllAwayModeScheduledEvents";
    public static final String deleteAllScheduledEvents = "deleteAllScheduledEvents";
    public static final String deleteAllTimers = "deleteAllTimers";
    public static final String deleteAwayModeScheduledEvent = "deleteAwayModeScheduledEvent";
    public static final String deleteScheduledEvent = "deleteScheduledEvent";
    public static final String deleteTimer = "deleteTimer";
    public static final String deleteWeekdayRoutine = "deleteWeekdayRoutine";
    public static final String editWeekdayRoutine = "editWeekdayRoutine";
    public static final String erasePowerConsumptionStats = "erasePowerConsumptionStats";
    public static final String eraseRuntimeStats = "eraseRuntimeStats";
    public static final String getAwayModeSchedule = "getAwayModeSchedule";
    public static final String getCurrentBrightness = "getCurrentBrightness";
    public static final String getDefaultManualAction = "getDefaultManualAction";
    public static final String getLed = "getLed";
    public static final String getLightSensorConfig = "getLightSensorConfig";
    public static final String getMode = "getMode";
    public static final String getMotionSensorAdcValue = "getMotionSensorAdcValue";
    public static final String getMotionSensorConfig = "getMotionSensorConfig";
    public static final String getNextScheduledEvent = "getNextScheduledEvent";
    public static final String getPowerConsumption = "getPowerConsumption";
    public static final String getPowerConsumptionDailyStats = "getPowerConsumptionDailyStats";
    public static final String getPowerConsumptionMonthlyStats = "getPowerConsumptionMonthlyStats";
    public static final String getProxyId = "getProxyId";
    public static final String getRealTimePowerConsumption = "getRealTimePowerConsumption";
    public static final String getRuntimeDailyStats = "getRuntimeDailyStats";
    public static final String getRuntimeMonthlyStats = "getRuntimeMonthlyStats";
    public static final String getSchedule = "getSchedule";
    public static final String getSetupInfo = "getSetupInfo";
    public static final String getTimers = "getTimers";
    public static final String getWeekdayRoutine = "getWeekdayRoutine";
    private static final SDKLogger logger = SDKLogger.v(AbstractSmartPlug.class);
    public static final String notifyEvent = "notifyEvent";
    public static final String setAwayMode = "setAwayMode";
    public static final String setBrightnessLevel = "setBrightnessLevel";
    public static final String setDefaultManualAction = "setDefaultManualAction";
    public static final String setLed = "setLed";
    public static final String setLightSensorDarkIndex = "setLightSensorDarkIndex";
    public static final String setLightSensorEnable = "setLightSensorEnable";
    public static final String setMode = "setMode";
    public static final String setMotionSensorCodeTime = "setMotionSensorCodeTime";
    public static final String setMotionSensorEnable = "setMotionSensorEnable";
    public static final String setMotionSensorTriggerSens = "setMotionSensorTriggerSens";
    public static final String setPeerCloudInfo = "setPeerCloudInfo";
    public static final String setPeerDeviceInfo = "setPeerDeviceInfo";
    public static final String setPeerStaInfo = "setPeerStaInfo";
    public static final String setPowerConsumption = "setPowerConsumption";
    public static final String setProxyId = "setProxyId";
    public static final String setRelayState = "setRelayState";
    public static final String setSchedule = "setSchedule";
    public static final String setupPeerStatus = "setupPeerStatus";
    public static final String updateAwayModeScheduledEvent = "updateAwayModeScheduledEvent";
    public static final String updateScheduledEvent = "updateScheduledEvent";
    public static final String updateTimer = "updateTimer";

    public AbstractSmartPlug(MessageBroker messageBroker) {
        super(messageBroker);
        RequestFactory.d(new SmartPlugRequestFactory());
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<AddWeekdayRoutineResponse> addWeekdayRoutine(IOTRequest<AddWeekdayRoutineRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<CloseDeviceBleResponse> closeDeviceBle(IOTRequest<CloseDeviceBleRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<CreateAwayModeScheduledEventResponse> createAwayModeScheduledEvent(IOTRequest<CreateAwayModeScheduledEventRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<CreateScheduledEventResponse> createScheduledEvent(IOTRequest<CreateScheduledEventRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<CreateTimerResponse> createTimer(IOTRequest<CreateTimerRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<DeleteAllAwayModeScheduledEventsResponse> deleteAllAwayModeScheduledEvents(IOTRequest<DeleteAllAwayModeScheduledEventsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<DeleteAllScheduledEventsResponse> deleteAllScheduledEvents(IOTRequest<DeleteAllScheduledEventsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<DeleteAllTimersResponse> deleteAllTimers(IOTRequest<DeleteAllTimersRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<DeleteAwayModeScheduledEventResponse> deleteAwayModeScheduledEvent(IOTRequest<DeleteAwayModeScheduledEventRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<DeleteScheduledEventResponse> deleteScheduledEvent(IOTRequest<DeleteScheduledEventRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<DeleteTimerResponse> deleteTimer(IOTRequest<DeleteTimerRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<DeleteWeekdayRoutineResponse> deleteWeekdayRoutine(IOTRequest<DeleteWeekdayRoutineRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<EditWeekdayRoutineResponse> editWeekdayRoutine(IOTRequest<EditWeekdayRoutineRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<ErasePowerConsumptionStatsResponse> erasePowerConsumptionStats(IOTRequest<ErasePowerConsumptionStatsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<EraseRuntimeStatsResponse> eraseRuntimeStats(IOTRequest<EraseRuntimeStatsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<GetAwayModeScheduleResponse> getAwayModeSchedule(IOTRequest<GetAwayModeScheduleRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<GetLightSensorConfigResponse> getCurrentBrightness(IOTRequest<GetCurrentAmbianceRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<GetDefaultManualActionResponse> getDefaultManualAction(IOTRequest<GetDefaultManualActionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<GetLedResponse> getLed(IOTRequest<GetLedRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<GetLightSensorConfigResponse> getLightSensorConfig(IOTRequest<GetLightSensorConfigRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<GetModeResponse> getMode(IOTRequest<GetModeRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return MODULE;
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<GetMotionSensorAdcValueResponse> getMotionSensorAdcValue(IOTRequest<GetMotionSensorAdcValueRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<GetMotionSensorConfigResponse> getMotionSensorConfigRequest(IOTRequest<GetMotionSensorConfigRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<GetNextScheduledEventResponse> getNextScheduledEvent(IOTRequest<GetNextScheduledEventRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<GetPowerConsumptionResponse> getPowerConsumption(IOTRequest<GetPowerConsumptionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<GetPowerConsumptionDailyStatsResponse> getPowerConsumptionDailyStats(IOTRequest<GetPowerConsumptionDailyStatsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<GetPowerConsumptionMonthlyStatsResponse> getPowerConsumptionMonthlyStats(IOTRequest<GetPowerConsumptionMonthlyStatsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<GetProxyIdResponse> getProxyId(IOTRequest<GetProxyIdRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<GetRealTimePowerConsumptionResponse> getRealTimePowerConsumption(IOTRequest<GetRealTimePowerConsumptionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<GetRuntimeDailyStatsResponse> getRuntimeDailyStats(IOTRequest<GetRuntimeDailyStatsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<GetRuntimeMonthlyStatsResponse> getRuntimeMonthlyStats(IOTRequest<GetRuntimeMonthlyStatsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<GetScheduleResponse> getSchedule(IOTRequest<GetScheduleRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<GetSetupInfoResponse> getSetupInfo(IOTRequest<GetSetupInfoRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<GetTimersResponse> getTimers(IOTRequest<GetTimersRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<GetWeekdayRoutineResponse> getWeekdayRoutine(IOTRequest<GetWeekdayRoutineRequest> iOTRequest) {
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
            case -1807468793:
                if (method.equals(deleteWeekdayRoutine)) {
                    b11 = 1;
                }
                break;
            case -1766584111:
                if (method.equals(notifyEvent)) {
                    b11 = 2;
                }
                break;
            case -1751854081:
                if (method.equals(setPeerCloudInfo)) {
                    b11 = 3;
                }
                break;
            case -1672782383:
                if (method.equals(setLightSensorEnable)) {
                    b11 = 4;
                }
                break;
            case -1651340248:
                if (method.equals(setPeerDeviceInfo)) {
                    b11 = 5;
                }
                break;
            case -1630176921:
                if (method.equals(setProxyId)) {
                    b11 = 6;
                }
                break;
            case -1592794743:
                if (method.equals("deleteAwayModeScheduledEvent")) {
                    b11 = 7;
                }
                break;
            case -1484084776:
                if (method.equals("setPowerConsumption")) {
                    b11 = 8;
                }
                break;
            case -1466272406:
                if (method.equals(setPeerStaInfo)) {
                    b11 = 9;
                }
                break;
            case -1306228236:
                if (method.equals(getCurrentBrightness)) {
                    b11 = 10;
                }
                break;
            case -1259636366:
                if (method.equals(getWeekdayRoutine)) {
                    b11 = 11;
                }
                break;
            case -1249357099:
                if (method.equals("getLed")) {
                    b11 = 12;
                }
                break;
            case -1222817611:
                if (method.equals(setMotionSensorEnable)) {
                    b11 = 13;
                }
                break;
            case -1219937866:
                if (method.equals("getNextScheduledEvent")) {
                    b11 = 14;
                }
                break;
            case -1132305318:
                if (method.equals("deleteTimer")) {
                    b11 = BinaryMemcacheOpcodes.PREPEND;
                }
                break;
            case -1117802724:
                if (method.equals(getLightSensorConfig)) {
                    b11 = 16;
                }
                break;
            case -1083031566:
                if (method.equals("getPowerConsumptionDailyStats")) {
                    b11 = 17;
                }
                break;
            case -1057908970:
                if (method.equals("updateScheduledEvent")) {
                    b11 = BinaryMemcacheOpcodes.ADDQ;
                }
                break;
            case -914367618:
                if (method.equals("getPowerConsumptionMonthlyStats")) {
                    b11 = BinaryMemcacheOpcodes.REPLACEQ;
                }
                break;
            case -905807287:
                if (method.equals("setLed")) {
                    b11 = BinaryMemcacheOpcodes.DELETEQ;
                }
                break;
            case -816851700:
                if (method.equals(setMotionSensorCodeTime)) {
                    b11 = BinaryMemcacheOpcodes.INCREMENTQ;
                }
                break;
            case -691827418:
                if (method.equals(editWeekdayRoutine)) {
                    b11 = BinaryMemcacheOpcodes.DECREMENTQ;
                }
                break;
            case -680056311:
                if (method.equals("createScheduledEvent")) {
                    b11 = BinaryMemcacheOpcodes.QUITQ;
                }
                break;
            case -610498850:
                if (method.equals("getAwayModeSchedule")) {
                    b11 = BinaryMemcacheOpcodes.FLUSHQ;
                }
                break;
            case -595279890:
                if (method.equals(setLightSensorDarkIndex)) {
                    b11 = BinaryMemcacheOpcodes.APPENDQ;
                }
                break;
            case -583928836:
                if (method.equals("updateTimer")) {
                    b11 = BinaryMemcacheOpcodes.PREPENDQ;
                }
                break;
            case -563440825:
                if (method.equals(getDefaultManualAction)) {
                    b11 = 27;
                }
                break;
            case -504056919:
                if (method.equals("createTimer")) {
                    b11 = BinaryMemcacheOpcodes.TOUCH;
                }
                break;
            case -266948488:
                if (method.equals("deleteScheduledEvent")) {
                    b11 = BinaryMemcacheOpcodes.GAT;
                }
                break;
            case -183164088:
                if (method.equals("getRuntimeDailyStats")) {
                    b11 = BinaryMemcacheOpcodes.GATQ;
                }
                break;
            case -169784793:
                if (method.equals("updateAwayModeScheduledEvent")) {
                    b11 = 31;
                }
                break;
            case -75324903:
                if (method.equals(getMode)) {
                    b11 = 32;
                }
                break;
            case 35335799:
                if (method.equals("getRealTimePowerConsumption")) {
                    b11 = BinaryMemcacheOpcodes.SASL_AUTH;
                }
                break;
            case 59643084:
                if (method.equals("getPowerConsumption")) {
                    b11 = 34;
                }
                break;
            case 180008973:
                if (method.equals(closeDeviceBle)) {
                    b11 = BinaryMemcacheOpcodes.GATK;
                }
                break;
            case 362203778:
                if (method.equals("setRelayState")) {
                    b11 = BinaryMemcacheOpcodes.GATKQ;
                }
                break;
            case 369071460:
                if (method.equals("deleteAllTimers")) {
                    b11 = 37;
                }
                break;
            case 373164083:
                if (method.equals("setAwayMode")) {
                    b11 = 38;
                }
                break;
            case 479994984:
                if (method.equals(getMotionSensorConfig)) {
                    b11 = 39;
                }
                break;
            case 569852244:
                if (method.equals("getRuntimeMonthlyStats")) {
                    b11 = 40;
                }
                break;
            case 707918417:
                if (method.equals(setupPeerStatus)) {
                    b11 = 41;
                }
                break;
            case 727985139:
                if (method.equals(getProxyId)) {
                    b11 = 42;
                }
                break;
            case 749687483:
                if (method.equals(setDefaultManualAction)) {
                    b11 = 43;
                }
                break;
            case 822346948:
                if (method.equals("getTimers")) {
                    b11 = HttpConstants.COMMA;
                }
                break;
            case 1020492887:
                if (method.equals(getMotionSensorAdcValue)) {
                    b11 = 45;
                }
                break;
            case 1291399449:
                if (method.equals("setSchedule")) {
                    b11 = 46;
                }
                break;
            case 1369949053:
                if (method.equals(addWeekdayRoutine)) {
                    b11 = 47;
                }
                break;
            case 1379979277:
                if (method.equals("getSchedule")) {
                    b11 = 48;
                }
                break;
            case 1548287509:
                if (method.equals(getSetupInfo)) {
                    b11 = 49;
                }
                break;
            case 1592871277:
                if (method.equals("eraseRuntimeStats")) {
                    b11 = 50;
                }
                break;
            case 1679429091:
                if (method.equals("erasePowerConsumptionStats")) {
                    b11 = 51;
                }
                break;
            case 1839789297:
                if (method.equals(setBrightnessLevel)) {
                    b11 = 52;
                }
                break;
            case 1891981663:
                if (method.equals("deleteAllAwayModeScheduledEvents")) {
                    b11 = 53;
                }
                break;
            case 1984784677:
                if (method.equals(setMode)) {
                    b11 = 54;
                }
                break;
            case 1993410941:
                if (method.equals(setMotionSensorTriggerSens)) {
                    b11 = 55;
                }
                break;
            case 2074753562:
                if (method.equals("createAwayModeScheduledEvent")) {
                    b11 = 56;
                }
                break;
        }
        switch (b11) {
            case 0:
                return deleteAllScheduledEvents(iOTRequest);
            case 1:
                return deleteWeekdayRoutine(iOTRequest);
            case 2:
                return notifyEvent(iOTRequest);
            case 3:
                return setPeerCloudInfo(iOTRequest);
            case 4:
                return setLightSensorEnable(iOTRequest);
            case 5:
                return setPeerDeviceInfo(iOTRequest);
            case 6:
                return setProxyId(iOTRequest);
            case 7:
                return deleteAwayModeScheduledEvent(iOTRequest);
            case 8:
                return setPowerConsumption(iOTRequest);
            case 9:
                return setPeerStaInfo(iOTRequest);
            case 10:
                return getCurrentBrightness(iOTRequest);
            case 11:
                return getWeekdayRoutine(iOTRequest);
            case 12:
                return getLed(iOTRequest);
            case 13:
                return setMotionSensorEnableRequest(iOTRequest);
            case 14:
                return getNextScheduledEvent(iOTRequest);
            case 15:
                return deleteTimer(iOTRequest);
            case 16:
                return getLightSensorConfig(iOTRequest);
            case 17:
                return getPowerConsumptionDailyStats(iOTRequest);
            case 18:
                return updateScheduledEvent(iOTRequest);
            case 19:
                return getPowerConsumptionMonthlyStats(iOTRequest);
            case 20:
                return setLed(iOTRequest);
            case 21:
                return setMotionSensorCodeTime(iOTRequest);
            case 22:
                return editWeekdayRoutine(iOTRequest);
            case 23:
                return createScheduledEvent(iOTRequest);
            case 24:
                return getAwayModeSchedule(iOTRequest);
            case 25:
                return setLightSensorDarkIndex(iOTRequest);
            case 26:
                return updateTimer(iOTRequest);
            case 27:
                return getDefaultManualAction(iOTRequest);
            case 28:
                return createTimer(iOTRequest);
            case 29:
                return deleteScheduledEvent(iOTRequest);
            case 30:
                return getRuntimeDailyStats(iOTRequest);
            case 31:
                return updateAwayModeScheduledEvent(iOTRequest);
            case 32:
                return getMode(iOTRequest);
            case 33:
                return getRealTimePowerConsumption(iOTRequest);
            case 34:
                return getPowerConsumption(iOTRequest);
            case 35:
                return closeDeviceBle(iOTRequest);
            case 36:
                return setRelayState(iOTRequest);
            case 37:
                return deleteAllTimers(iOTRequest);
            case 38:
                return setAwayMode(iOTRequest);
            case 39:
                return getMotionSensorConfigRequest(iOTRequest);
            case 40:
                return getRuntimeMonthlyStats(iOTRequest);
            case 41:
                return setupPeerStatus(iOTRequest);
            case 42:
                return getProxyId(iOTRequest);
            case 43:
                return setDefaultManualAction(iOTRequest);
            case 44:
                return getTimers(iOTRequest);
            case 45:
                return getMotionSensorAdcValue(iOTRequest);
            case 46:
                return setSchedule(iOTRequest);
            case 47:
                return addWeekdayRoutine(iOTRequest);
            case 48:
                return getSchedule(iOTRequest);
            case 49:
                return getSetupInfo(iOTRequest);
            case 50:
                return eraseRuntimeStats(iOTRequest);
            case 51:
                return erasePowerConsumptionStats(iOTRequest);
            case 52:
                return setBrightnessLevel(iOTRequest);
            case 53:
                return deleteAllAwayModeScheduledEvents(iOTRequest);
            case 54:
                return setMode(iOTRequest);
            case 55:
                return setMotionSensorTriggerSensitivity(iOTRequest);
            case 56:
                return createAwayModeScheduledEvent(iOTRequest);
            default:
                return super.invoke(iOTRequest);
        }
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<NotifyEventResponse> notifyEvent(IOTRequest<NotifyEventRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<SetAwayModeResponse> setAwayMode(IOTRequest<SetAwayModeRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<SetBrightnessLevelResponse> setBrightnessLevel(IOTRequest<SetBrightnessLevelRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<SetDefaultManualActionResponse> setDefaultManualAction(IOTRequest<SetDefaultManualActionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<SetLedResponse> setLed(IOTRequest<SetLedRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<SetLightSensorDarkIndexResponse> setLightSensorDarkIndex(IOTRequest<SetLightSensorDarkIndexRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<SetLightSensorEnableResponse> setLightSensorEnable(IOTRequest<SetLightSensorEnableRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<SetModeResponse> setMode(IOTRequest<SetModeRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<SetMotionSensorCodeTimeResponse> setMotionSensorCodeTime(IOTRequest<SetMotionSensorCodeTimeRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<SetMotionSensorEnableResponse> setMotionSensorEnableRequest(IOTRequest<SetMotionSensorEnableRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<SetMotionSensorTriggerSensitivityResponse> setMotionSensorTriggerSensitivity(IOTRequest<SetMotionSensorTriggerSensitivityRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<SetPeerCloudInfoResponse> setPeerCloudInfo(IOTRequest<SetPeerCloudInfoRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<SetPeerDeviceInfoResponse> setPeerDeviceInfo(IOTRequest<SetPeerDeviceInfoRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<SetPeerStaInfoResponse> setPeerStaInfo(IOTRequest<SetPeerStaInfoRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<SetPowerConsumptionResponse> setPowerConsumption(IOTRequest<SetPowerConsumptionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<SetProxyIdResponse> setProxyId(IOTRequest<SetProxyIdRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<SetRelayStateResponse> setRelayState(IOTRequest<SetRelayStateRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<SetScheduleResponse> setSchedule(IOTRequest<SetScheduleRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<SetupPeerStatusResponse> setupPeerStatus(IOTRequest<SetupPeerStatusRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<UpdateAwayModeScheduledEventResponse> updateAwayModeScheduledEvent(IOTRequest<UpdateAwayModeScheduledEventRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<UpdateScheduledEventResponse> updateScheduledEvent(IOTRequest<UpdateScheduledEventRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.smartplug.SmartPlug
    public IOTResponse<UpdateTimerResponse> updateTimer(IOTRequest<UpdateTimerRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }
}
