package com.tplinkra.iot.devices.light;

import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.common.CreateAwayModeScheduledEventRequest;
import com.tplinkra.iot.devices.common.CreateAwayModeScheduledEventResponse;
import com.tplinkra.iot.devices.common.CreateScheduledEventRequest;
import com.tplinkra.iot.devices.common.CreateScheduledEventResponse;
import com.tplinkra.iot.devices.common.DeleteAllAwayModeScheduledEventsRequest;
import com.tplinkra.iot.devices.common.DeleteAllAwayModeScheduledEventsResponse;
import com.tplinkra.iot.devices.common.DeleteAllScheduledEventsRequest;
import com.tplinkra.iot.devices.common.DeleteAllScheduledEventsResponse;
import com.tplinkra.iot.devices.common.DeleteAllTimersRequest;
import com.tplinkra.iot.devices.common.DeleteAllTimersResponse;
import com.tplinkra.iot.devices.common.DeleteAwayModeScheduledEventRequest;
import com.tplinkra.iot.devices.common.DeleteAwayModeScheduledEventResponse;
import com.tplinkra.iot.devices.common.DeletePresetRequest;
import com.tplinkra.iot.devices.common.DeletePresetResponse;
import com.tplinkra.iot.devices.common.DeleteScheduledEventRequest;
import com.tplinkra.iot.devices.common.DeleteScheduledEventResponse;
import com.tplinkra.iot.devices.common.DeleteTimerRequest;
import com.tplinkra.iot.devices.common.DeleteTimerResponse;
import com.tplinkra.iot.devices.common.EraseRuntimeStatsRequest;
import com.tplinkra.iot.devices.common.EraseRuntimeStatsResponse;
import com.tplinkra.iot.devices.common.GetAwayModeScheduleRequest;
import com.tplinkra.iot.devices.common.GetAwayModeScheduleResponse;
import com.tplinkra.iot.devices.common.GetNextScheduledEventRequest;
import com.tplinkra.iot.devices.common.GetNextScheduledEventResponse;
import com.tplinkra.iot.devices.common.GetPreferredStateRequest;
import com.tplinkra.iot.devices.common.GetPreferredStateResponse;
import com.tplinkra.iot.devices.common.GetRuntimeDailyStatsRequest;
import com.tplinkra.iot.devices.common.GetRuntimeDailyStatsResponse;
import com.tplinkra.iot.devices.common.GetRuntimeMonthlyStatsRequest;
import com.tplinkra.iot.devices.common.GetRuntimeMonthlyStatsResponse;
import com.tplinkra.iot.devices.common.GetScheduleRequest;
import com.tplinkra.iot.devices.common.GetScheduleResponse;
import com.tplinkra.iot.devices.common.SetAwayModeRequest;
import com.tplinkra.iot.devices.common.SetAwayModeResponse;
import com.tplinkra.iot.devices.common.SetBrightnessRequest;
import com.tplinkra.iot.devices.common.SetBrightnessResponse;
import com.tplinkra.iot.devices.common.SetPreferredStateRequest;
import com.tplinkra.iot.devices.common.SetPreferredStateResponse;
import com.tplinkra.iot.devices.common.SetRelayStateRequest;
import com.tplinkra.iot.devices.common.SetRelayStateResponse;
import com.tplinkra.iot.devices.common.SetScheduleRequest;
import com.tplinkra.iot.devices.common.SetScheduleResponse;
import com.tplinkra.iot.devices.common.UpdateAwayModeScheduledEventRequest;
import com.tplinkra.iot.devices.common.UpdateAwayModeScheduledEventResponse;
import com.tplinkra.iot.devices.common.UpdateScheduledEventRequest;
import com.tplinkra.iot.devices.common.UpdateScheduledEventResponse;
import com.tplinkra.iot.devices.light.impl.ApplyPresetRequest;
import com.tplinkra.iot.devices.light.impl.ApplyPresetResponse;
import com.tplinkra.iot.devices.light.impl.ApplyPulseEffectRequest;
import com.tplinkra.iot.devices.light.impl.ApplyPulseEffectResponse;
import com.tplinkra.iot.devices.light.impl.ConnectRequest;
import com.tplinkra.iot.devices.light.impl.ConnectResponse;
import com.tplinkra.iot.devices.light.impl.CreateLightTimerRequest;
import com.tplinkra.iot.devices.light.impl.CreateLightTimerResponse;
import com.tplinkra.iot.devices.light.impl.DisconnectRequest;
import com.tplinkra.iot.devices.light.impl.DisconnectResponse;
import com.tplinkra.iot.devices.light.impl.EraseConfigRequest;
import com.tplinkra.iot.devices.light.impl.EraseConfigResponse;
import com.tplinkra.iot.devices.light.impl.ErasePowerConsumptionStatsRequest;
import com.tplinkra.iot.devices.light.impl.ErasePowerConsumptionStatsResponse;
import com.tplinkra.iot.devices.light.impl.GetDefaultBehaviorRequest;
import com.tplinkra.iot.devices.light.impl.GetDefaultBehaviorResponse;
import com.tplinkra.iot.devices.light.impl.GetFadeOnOffRequest;
import com.tplinkra.iot.devices.light.impl.GetFadeOnOffResponse;
import com.tplinkra.iot.devices.light.impl.GetLightDetailsRequest;
import com.tplinkra.iot.devices.light.impl.GetLightDetailsResponse;
import com.tplinkra.iot.devices.light.impl.GetLightParametersRequest;
import com.tplinkra.iot.devices.light.impl.GetLightParametersResponse;
import com.tplinkra.iot.devices.light.impl.GetLightStateRequest;
import com.tplinkra.iot.devices.light.impl.GetLightStateResponse;
import com.tplinkra.iot.devices.light.impl.GetLightTimersRequest;
import com.tplinkra.iot.devices.light.impl.GetLightTimersResponse;
import com.tplinkra.iot.devices.light.impl.GetPowerConsumptionDailyStatsRequest;
import com.tplinkra.iot.devices.light.impl.GetPowerConsumptionDailyStatsResponse;
import com.tplinkra.iot.devices.light.impl.GetPowerConsumptionMonthlyStatsRequest;
import com.tplinkra.iot.devices.light.impl.GetPowerConsumptionMonthlyStatsResponse;
import com.tplinkra.iot.devices.light.impl.GetPowerConsumptionRequest;
import com.tplinkra.iot.devices.light.impl.GetPowerConsumptionResponse;
import com.tplinkra.iot.devices.light.impl.GetRealTimePowerConsumptionRequest;
import com.tplinkra.iot.devices.light.impl.GetRealTimePowerConsumptionResponse;
import com.tplinkra.iot.devices.light.impl.ResetConfigRequest;
import com.tplinkra.iot.devices.light.impl.ResetConfigResponse;
import com.tplinkra.iot.devices.light.impl.SetColorRequest;
import com.tplinkra.iot.devices.light.impl.SetColorResponse;
import com.tplinkra.iot.devices.light.impl.SetColorTemperatureRequest;
import com.tplinkra.iot.devices.light.impl.SetColorTemperatureResponse;
import com.tplinkra.iot.devices.light.impl.SetDefaultBehaviorRequest;
import com.tplinkra.iot.devices.light.impl.SetDefaultBehaviorResponse;
import com.tplinkra.iot.devices.light.impl.SetFadeOnOffRequest;
import com.tplinkra.iot.devices.light.impl.SetFadeOnOffResponse;
import com.tplinkra.iot.devices.light.impl.SetPowerConsumptionRequest;
import com.tplinkra.iot.devices.light.impl.SetPowerConsumptionResponse;
import com.tplinkra.iot.devices.light.impl.TransitionLightStateRequest;
import com.tplinkra.iot.devices.light.impl.TransitionLightStateResponse;
import com.tplinkra.iot.devices.light.impl.UpdateLightTimerRequest;
import com.tplinkra.iot.devices.light.impl.UpdateLightTimerResponse;
import com.tplinkra.iot.devices.lightingeffects.DeviceLightingEffects;
import com.tplinkra.iot.devices.lightingeffects.impl.ExecuteLightingEffectRequest;
import com.tplinkra.iot.devices.lightingeffects.impl.ExecuteLightingEffectResponse;
import com.tplinkra.iot.devices.lightingeffects.impl.GetLightingEffectStateRequest;
import com.tplinkra.iot.devices.lightingeffects.impl.GetLightingEffectStateResponse;
import com.tplinkra.iot.devices.lightingeffects.impl.GetLightingEffectUsageRequest;
import com.tplinkra.iot.devices.lightingeffects.impl.GetLightingEffectUsageResponse;
import com.tplinkra.iot.devices.lightingeffects.impl.StopLightingEffectExecutionRequest;
import com.tplinkra.iot.devices.lightingeffects.impl.StopLightingEffectExecutionResponse;
import com.tplinkra.iot.devices.lightingeffects.impl.SyncLightingEffectRequest;
import com.tplinkra.iot.devices.lightingeffects.impl.SyncLightingEffectResponse;
import com.tplinkra.iot.exceptions.InvalidRequestException;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractLight extends AbstractSmartDevice implements Light, DeviceLightingEffects {
    public static final String MODULE = "light";
    public static final String applyPreset = "applyPreset";
    public static final String applyPulseEffect = "applyPulseEffect";
    public static final String connect = "connect";
    public static final String createAwayModeScheduledEvent = "createAwayModeScheduledEvent";
    public static final String createScheduledEvent = "createScheduledEvent";
    public static final String createTimer = "createTimer";
    public static final String deleteAllAwayModeScheduledEvents = "deleteAllAwayModeScheduledEvents";
    public static final String deleteAllScheduledEvents = "deleteAllScheduledEvents";
    public static final String deleteAllTimers = "deleteAllTimers";
    public static final String deleteAwayModeScheduledEvent = "deleteAwayModeScheduledEvent";
    public static final String deletePreset = "deletePreset";
    public static final String deleteScheduledEvent = "deleteScheduledEvent";
    public static final String deleteTimer = "deleteTimer";
    public static final String disconnect = "disconnect";
    public static final String eraseConfig = "eraseConfig";
    public static final String erasePowerConsumptionStats = "erasePowerConsumptionStats";
    public static final String eraseRuntimeStats = "eraseRuntimeStats";
    public static final String getAwayModeSchedule = "getAwayModeSchedule";
    public static final String getDefaultBehavior = "getDefaultBehavior";
    public static final String getFadeOnOff = "getFadeOnOff";
    public static final String getLightDetails = "getLightDetails";
    public static final String getLightParameters = "getLightParameters";
    public static final String getLightState = "getLightState";
    public static final String getNextScheduledEvent = "getNextScheduledEvent";
    public static final String getPowerConsumption = "getPowerConsumption";
    public static final String getPowerConsumptionDailyStats = "getPowerConsumptionDailyStats";
    public static final String getPowerConsumptionMonthlyStats = "getPowerConsumptionMonthlyStats";
    public static final String getPreferredState = "getPreferredState";
    public static final String getRealTimePowerConsumption = "getRealTimePowerConsumption";
    public static final String getRuntimeDailyStats = "getRuntimeDailyStats";
    public static final String getRuntimeMonthlyStats = "getRuntimeMonthlyStats";
    public static final String getSchedule = "getSchedule";
    public static final String getTimers = "getTimers";
    public static final String resetConfig = "resetConfig";
    public static final String setAwayMode = "setAwayMode";
    public static final String setBrightness = "setBrightness";
    public static final String setColor = "setColor";
    public static final String setColorTemperature = "setColorTemperature";
    public static final String setDefaultBehavior = "setDefaultBehavior";
    public static final String setFadeOnOff = "setFadeOnOff";
    public static final String setPowerConsumption = "setPowerConsumption";
    public static final String setPreferredState = "setPreferredState";
    public static final String setRelayState = "setRelayState";
    public static final String setSchedule = "setSchedule";
    public static final String transitionLightState = "transitionLightState";
    public static final String updateAwayModeScheduledEvent = "updateAwayModeScheduledEvent";
    public static final String updateScheduledEvent = "updateScheduledEvent";
    public static final String updateTimer = "updateTimer";

    public AbstractLight(MessageBroker messageBroker) {
        super(messageBroker);
        RequestFactory.d(new LightRequestFactory());
    }

    @Override // com.tplinkra.iot.devices.light.Light
    public IOTResponse<ApplyPresetResponse> applyPreset(IOTRequest<ApplyPresetRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.light.Light
    public IOTResponse<ApplyPulseEffectResponse> applyPulseEffect(IOTRequest<ApplyPulseEffectRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.light.Light
    public IOTResponse<ConnectResponse> connect(IOTRequest<ConnectRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.light.Light
    public IOTResponse<CreateAwayModeScheduledEventResponse> createAwayModeScheduledEvent(IOTRequest<CreateAwayModeScheduledEventRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.light.Light
    public IOTResponse<CreateScheduledEventResponse> createScheduledEvent(IOTRequest<CreateScheduledEventRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.light.Light
    public IOTResponse<CreateLightTimerResponse> createTimer(IOTRequest<CreateLightTimerRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.light.Light
    public IOTResponse<DeleteAllAwayModeScheduledEventsResponse> deleteAllAwayModeScheduledEvents(IOTRequest<DeleteAllAwayModeScheduledEventsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.light.Light
    public IOTResponse<DeleteAllScheduledEventsResponse> deleteAllScheduledEvents(IOTRequest<DeleteAllScheduledEventsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.light.Light
    public IOTResponse<DeleteAllTimersResponse> deleteAllTimers(IOTRequest<DeleteAllTimersRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.light.Light
    public IOTResponse<DeleteAwayModeScheduledEventResponse> deleteAwayModeScheduledEvent(IOTRequest<DeleteAwayModeScheduledEventRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.light.Light
    public IOTResponse<DeletePresetResponse> deletePreset(IOTRequest<DeletePresetRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.light.Light
    public IOTResponse<DeleteScheduledEventResponse> deleteScheduledEvent(IOTRequest<DeleteScheduledEventRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.light.Light
    public IOTResponse<DeleteTimerResponse> deleteTimer(IOTRequest<DeleteTimerRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.light.Light
    public IOTResponse<DisconnectResponse> disconnect(IOTRequest<DisconnectRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.light.Light
    public IOTResponse<EraseConfigResponse> eraseConfig(IOTRequest<EraseConfigRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.light.Light
    public IOTResponse<ErasePowerConsumptionStatsResponse> erasePowerConsumptionStats(IOTRequest<ErasePowerConsumptionStatsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.light.Light
    public IOTResponse<EraseRuntimeStatsResponse> eraseRuntimeStats(IOTRequest<EraseRuntimeStatsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.lightingeffects.DeviceLightingEffects
    public IOTResponse<ExecuteLightingEffectResponse> executeLightingEffect(IOTRequest<ExecuteLightingEffectRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.light.Light
    public IOTResponse<GetAwayModeScheduleResponse> getAwayModeSchedule(IOTRequest<GetAwayModeScheduleRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.light.Light
    public IOTResponse<GetDefaultBehaviorResponse> getDefaultBehavior(IOTRequest<GetDefaultBehaviorRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.light.Light
    public IOTResponse<GetFadeOnOffResponse> getFadeOnOff(IOTRequest<GetFadeOnOffRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.light.Light
    public IOTResponse<GetLightDetailsResponse> getLightDetails(IOTRequest<GetLightDetailsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.light.Light
    public IOTResponse<GetLightParametersResponse> getLightParameters(IOTRequest<GetLightParametersRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.light.Light
    public IOTResponse<GetLightStateResponse> getLightState(IOTRequest<GetLightStateRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.lightingeffects.DeviceLightingEffects
    public IOTResponse<GetLightingEffectStateResponse> getLightingEffectState(IOTRequest<GetLightingEffectStateRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.lightingeffects.DeviceLightingEffects
    public IOTResponse<GetLightingEffectUsageResponse> getLightingEffectUsage(IOTRequest<GetLightingEffectUsageRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return "light";
    }

    @Override // com.tplinkra.iot.devices.light.Light
    public IOTResponse<GetNextScheduledEventResponse> getNextScheduledEvent(IOTRequest<GetNextScheduledEventRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.light.Light
    public IOTResponse<GetPowerConsumptionResponse> getPowerConsumption(IOTRequest<GetPowerConsumptionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.light.Light
    public IOTResponse<GetPowerConsumptionDailyStatsResponse> getPowerConsumptionDailyStats(IOTRequest<GetPowerConsumptionDailyStatsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.light.Light
    public IOTResponse<GetPowerConsumptionMonthlyStatsResponse> getPowerConsumptionMonthlyStats(IOTRequest<GetPowerConsumptionMonthlyStatsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.light.Light
    public IOTResponse<GetPreferredStateResponse> getPreferredState(IOTRequest<GetPreferredStateRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.light.Light
    public IOTResponse<GetRealTimePowerConsumptionResponse> getRealTimePowerConsumption(IOTRequest<GetRealTimePowerConsumptionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.light.Light
    public IOTResponse<GetRuntimeDailyStatsResponse> getRuntimeDailyStats(IOTRequest<GetRuntimeDailyStatsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.light.Light
    public IOTResponse<GetRuntimeMonthlyStatsResponse> getRuntimeMonthlyStats(IOTRequest<GetRuntimeMonthlyStatsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.light.Light
    public IOTResponse<GetScheduleResponse> getSchedule(IOTRequest<GetScheduleRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.light.Light
    public IOTResponse<GetLightTimersResponse> getTimers(IOTRequest<GetLightTimersRequest> iOTRequest) {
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
            case -2046227079:
                if (method.equals(DeviceLightingEffects.stopLightingEffectExecution)) {
                    b11 = 0;
                }
                break;
            case -1989111906:
                if (method.equals(DeviceLightingEffects.getLightingEffectState)) {
                    b11 = 1;
                }
                break;
            case -1987295058:
                if (method.equals(DeviceLightingEffects.getLightingEffectUsage)) {
                    b11 = 2;
                }
                break;
            case -1980920496:
                if (method.equals("deleteAllScheduledEvents")) {
                    b11 = 3;
                }
                break;
            case -1977008762:
                if (method.equals("getPreferredState")) {
                    b11 = 4;
                }
                break;
            case -1954248723:
                if (method.equals(applyPreset)) {
                    b11 = 5;
                }
                break;
            case -1852325526:
                if (method.equals(getLightParameters)) {
                    b11 = 6;
                }
                break;
            case -1711718852:
                if (method.equals(applyPulseEffect)) {
                    b11 = 7;
                }
                break;
            case -1687977326:
                if (method.equals(DeviceLightingEffects.executeLightingEffect)) {
                    b11 = 8;
                }
                break;
            case -1592794743:
                if (method.equals("deleteAwayModeScheduledEvent")) {
                    b11 = 9;
                }
                break;
            case -1484084776:
                if (method.equals("setPowerConsumption")) {
                    b11 = 10;
                }
                break;
            case -1249317507:
                if (method.equals("getDefaultBehavior")) {
                    b11 = 11;
                }
                break;
            case -1235413647:
                if (method.equals(resetConfig)) {
                    b11 = 12;
                }
                break;
            case -1233261176:
                if (method.equals(eraseConfig)) {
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
            case -1083031566:
                if (method.equals("getPowerConsumptionDailyStats")) {
                    b11 = 16;
                }
                break;
            case -1057908970:
                if (method.equals("updateScheduledEvent")) {
                    b11 = 17;
                }
                break;
            case -985612208:
                if (method.equals(transitionLightState)) {
                    b11 = BinaryMemcacheOpcodes.ADDQ;
                }
                break;
            case -914367618:
                if (method.equals("getPowerConsumptionMonthlyStats")) {
                    b11 = BinaryMemcacheOpcodes.REPLACEQ;
                }
                break;
            case -908542146:
                if (method.equals(getFadeOnOff)) {
                    b11 = BinaryMemcacheOpcodes.DELETEQ;
                }
                break;
            case -848156566:
                if (method.equals("deletePreset")) {
                    b11 = BinaryMemcacheOpcodes.INCREMENTQ;
                }
                break;
            case -680056311:
                if (method.equals("createScheduledEvent")) {
                    b11 = BinaryMemcacheOpcodes.DECREMENTQ;
                }
                break;
            case -610498850:
                if (method.equals("getAwayModeSchedule")) {
                    b11 = BinaryMemcacheOpcodes.QUITQ;
                }
                break;
            case -583928836:
                if (method.equals("updateTimer")) {
                    b11 = BinaryMemcacheOpcodes.FLUSHQ;
                }
                break;
            case -517401327:
                if (method.equals(getLightState)) {
                    b11 = BinaryMemcacheOpcodes.APPENDQ;
                }
                break;
            case -504056919:
                if (method.equals("createTimer")) {
                    b11 = BinaryMemcacheOpcodes.PREPENDQ;
                }
                break;
            case -329283855:
                if (method.equals(setDefaultBehavior)) {
                    b11 = 27;
                }
                break;
            case -266948488:
                if (method.equals("deleteScheduledEvent")) {
                    b11 = BinaryMemcacheOpcodes.TOUCH;
                }
                break;
            case -183164088:
                if (method.equals("getRuntimeDailyStats")) {
                    b11 = BinaryMemcacheOpcodes.GAT;
                }
                break;
            case -169784793:
                if (method.equals("updateAwayModeScheduledEvent")) {
                    b11 = BinaryMemcacheOpcodes.GATQ;
                }
                break;
            case 35335799:
                if (method.equals("getRealTimePowerConsumption")) {
                    b11 = 31;
                }
                break;
            case 59643084:
                if (method.equals("getPowerConsumption")) {
                    b11 = 32;
                }
                break;
            case 153428674:
                if (method.equals(getLightDetails)) {
                    b11 = BinaryMemcacheOpcodes.SASL_AUTH;
                }
                break;
            case 359911059:
                if (method.equals(setColorTemperature)) {
                    b11 = 34;
                }
                break;
            case 362203778:
                if (method.equals("setRelayState")) {
                    b11 = BinaryMemcacheOpcodes.GATK;
                }
                break;
            case 369071460:
                if (method.equals("deleteAllTimers")) {
                    b11 = BinaryMemcacheOpcodes.GATKQ;
                }
                break;
            case 373164083:
                if (method.equals("setAwayMode")) {
                    b11 = 37;
                }
                break;
            case 530405532:
                if (method.equals(disconnect)) {
                    b11 = 38;
                }
                break;
            case 569852244:
                if (method.equals("getRuntimeMonthlyStats")) {
                    b11 = 39;
                }
                break;
            case 640450482:
                if (method.equals(setFadeOnOff)) {
                    b11 = 40;
                }
                break;
            case 822346948:
                if (method.equals("getTimers")) {
                    b11 = 41;
                }
                break;
            case 951351530:
                if (method.equals(connect)) {
                    b11 = 42;
                }
                break;
            case 1124545107:
                if (method.equals("setBrightness")) {
                    b11 = 43;
                }
                break;
            case 1291399449:
                if (method.equals("setSchedule")) {
                    b11 = HttpConstants.COMMA;
                }
                break;
            case 1377805714:
                if (method.equals("setPreferredState")) {
                    b11 = 45;
                }
                break;
            case 1379979277:
                if (method.equals("getSchedule")) {
                    b11 = 46;
                }
                break;
            case 1389555745:
                if (method.equals(setColor)) {
                    b11 = 47;
                }
                break;
            case 1592871277:
                if (method.equals("eraseRuntimeStats")) {
                    b11 = 48;
                }
                break;
            case 1679429091:
                if (method.equals("erasePowerConsumptionStats")) {
                    b11 = 49;
                }
                break;
            case 1891981663:
                if (method.equals("deleteAllAwayModeScheduledEvents")) {
                    b11 = 50;
                }
                break;
            case 2040081208:
                if (method.equals(DeviceLightingEffects.syncLightingEffect)) {
                    b11 = 51;
                }
                break;
            case 2074753562:
                if (method.equals("createAwayModeScheduledEvent")) {
                    b11 = 52;
                }
                break;
        }
        switch (b11) {
            case 0:
                return stopLightingEffectExecution(iOTRequest);
            case 1:
                return getLightingEffectState(iOTRequest);
            case 2:
                return getLightingEffectUsage(iOTRequest);
            case 3:
                return deleteAllScheduledEvents(iOTRequest);
            case 4:
                return getPreferredState(iOTRequest);
            case 5:
                return applyPreset(iOTRequest);
            case 6:
                return getLightParameters(iOTRequest);
            case 7:
                return applyPulseEffect(iOTRequest);
            case 8:
                return executeLightingEffect(iOTRequest);
            case 9:
                return deleteAwayModeScheduledEvent(iOTRequest);
            case 10:
                return setPowerConsumption(iOTRequest);
            case 11:
                return getDefaultBehavior(iOTRequest);
            case 12:
                return resetConfig(iOTRequest);
            case 13:
                return eraseConfig(iOTRequest);
            case 14:
                return getNextScheduledEvent(iOTRequest);
            case 15:
                return deleteTimer(iOTRequest);
            case 16:
                return getPowerConsumptionDailyStats(iOTRequest);
            case 17:
                return updateScheduledEvent(iOTRequest);
            case 18:
                return transitionLightState(iOTRequest);
            case 19:
                return getPowerConsumptionMonthlyStats(iOTRequest);
            case 20:
                return getFadeOnOff(iOTRequest);
            case 21:
                return deletePreset(iOTRequest);
            case 22:
                return createScheduledEvent(iOTRequest);
            case 23:
                return getAwayModeSchedule(iOTRequest);
            case 24:
                return updateTimer(iOTRequest);
            case 25:
                return getLightState(iOTRequest);
            case 26:
                return createTimer(iOTRequest);
            case 27:
                return setDefaultBehavior(iOTRequest);
            case 28:
                return deleteScheduledEvent(iOTRequest);
            case 29:
                return getRuntimeDailyStats(iOTRequest);
            case 30:
                return updateAwayModeScheduledEvent(iOTRequest);
            case 31:
                return getRealTimePowerConsumption(iOTRequest);
            case 32:
                return getPowerConsumption(iOTRequest);
            case 33:
                return getLightDetails(iOTRequest);
            case 34:
                return setColorTemperature(iOTRequest);
            case 35:
                return setRelayState(iOTRequest);
            case 36:
                return deleteAllTimers(iOTRequest);
            case 37:
                return setAwayMode(iOTRequest);
            case 38:
                return disconnect(iOTRequest);
            case 39:
                return getRuntimeMonthlyStats(iOTRequest);
            case 40:
                return setFadeOnOff(iOTRequest);
            case 41:
                return getTimers(iOTRequest);
            case 42:
                return connect(iOTRequest);
            case 43:
                return setBrightness(iOTRequest);
            case 44:
                return setSchedule(iOTRequest);
            case 45:
                return setPreferredState(iOTRequest);
            case 46:
                return getSchedule(iOTRequest);
            case 47:
                return setColor(iOTRequest);
            case 48:
                return eraseRuntimeStats(iOTRequest);
            case 49:
                return erasePowerConsumptionStats(iOTRequest);
            case 50:
                return deleteAllAwayModeScheduledEvents(iOTRequest);
            case 51:
                return syncLightingEffect(iOTRequest);
            case 52:
                return createAwayModeScheduledEvent(iOTRequest);
            default:
                return super.invoke(iOTRequest);
        }
    }

    @Override // com.tplinkra.iot.devices.light.Light
    public IOTResponse<ResetConfigResponse> resetConfig(IOTRequest<ResetConfigRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.light.Light
    public IOTResponse<SetAwayModeResponse> setAwayMode(IOTRequest<SetAwayModeRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.light.Light
    public IOTResponse<SetBrightnessResponse> setBrightness(IOTRequest<SetBrightnessRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.light.Light
    public IOTResponse<SetColorResponse> setColor(IOTRequest<SetColorRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.light.Light
    public IOTResponse<SetColorTemperatureResponse> setColorTemperature(IOTRequest<SetColorTemperatureRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.light.Light
    public IOTResponse<SetDefaultBehaviorResponse> setDefaultBehavior(IOTRequest<SetDefaultBehaviorRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.light.Light
    public IOTResponse<SetFadeOnOffResponse> setFadeOnOff(IOTRequest<SetFadeOnOffRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.light.Light
    public IOTResponse<SetPowerConsumptionResponse> setPowerConsumption(IOTRequest<SetPowerConsumptionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.light.Light
    public IOTResponse<SetPreferredStateResponse> setPreferredState(IOTRequest<SetPreferredStateRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.light.Light
    public IOTResponse<SetRelayStateResponse> setRelayState(IOTRequest<SetRelayStateRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.light.Light
    public IOTResponse<SetScheduleResponse> setSchedule(IOTRequest<SetScheduleRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.lightingeffects.DeviceLightingEffects
    public IOTResponse<StopLightingEffectExecutionResponse> stopLightingEffectExecution(IOTRequest<StopLightingEffectExecutionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.lightingeffects.DeviceLightingEffects
    public IOTResponse<SyncLightingEffectResponse> syncLightingEffect(IOTRequest<SyncLightingEffectRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.light.Light
    public IOTResponse<TransitionLightStateResponse> transitionLightState(IOTRequest<TransitionLightStateRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.light.Light
    public IOTResponse<UpdateAwayModeScheduledEventResponse> updateAwayModeScheduledEvent(IOTRequest<UpdateAwayModeScheduledEventRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.light.Light
    public IOTResponse<UpdateScheduledEventResponse> updateScheduledEvent(IOTRequest<UpdateScheduledEventRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.light.Light
    public IOTResponse<UpdateLightTimerResponse> updateTimer(IOTRequest<UpdateLightTimerRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }
}
