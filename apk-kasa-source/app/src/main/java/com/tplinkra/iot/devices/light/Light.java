package com.tplinkra.iot.devices.light;

import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.SmartDevice;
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

/* JADX INFO: loaded from: classes7.dex */
public interface Light extends SmartDevice {
    IOTResponse<ApplyPresetResponse> applyPreset(IOTRequest<ApplyPresetRequest> iOTRequest);

    IOTResponse<ApplyPulseEffectResponse> applyPulseEffect(IOTRequest<ApplyPulseEffectRequest> iOTRequest);

    IOTResponse<ConnectResponse> connect(IOTRequest<ConnectRequest> iOTRequest);

    IOTResponse<CreateAwayModeScheduledEventResponse> createAwayModeScheduledEvent(IOTRequest<CreateAwayModeScheduledEventRequest> iOTRequest);

    IOTResponse<CreateScheduledEventResponse> createScheduledEvent(IOTRequest<CreateScheduledEventRequest> iOTRequest);

    IOTResponse<CreateLightTimerResponse> createTimer(IOTRequest<CreateLightTimerRequest> iOTRequest);

    IOTResponse<DeleteAllAwayModeScheduledEventsResponse> deleteAllAwayModeScheduledEvents(IOTRequest<DeleteAllAwayModeScheduledEventsRequest> iOTRequest);

    IOTResponse<DeleteAllScheduledEventsResponse> deleteAllScheduledEvents(IOTRequest<DeleteAllScheduledEventsRequest> iOTRequest);

    IOTResponse<DeleteAllTimersResponse> deleteAllTimers(IOTRequest<DeleteAllTimersRequest> iOTRequest);

    IOTResponse<DeleteAwayModeScheduledEventResponse> deleteAwayModeScheduledEvent(IOTRequest<DeleteAwayModeScheduledEventRequest> iOTRequest);

    IOTResponse<DeletePresetResponse> deletePreset(IOTRequest<DeletePresetRequest> iOTRequest);

    IOTResponse<DeleteScheduledEventResponse> deleteScheduledEvent(IOTRequest<DeleteScheduledEventRequest> iOTRequest);

    IOTResponse<DeleteTimerResponse> deleteTimer(IOTRequest<DeleteTimerRequest> iOTRequest);

    IOTResponse<DisconnectResponse> disconnect(IOTRequest<DisconnectRequest> iOTRequest);

    IOTResponse<EraseConfigResponse> eraseConfig(IOTRequest<EraseConfigRequest> iOTRequest);

    IOTResponse<ErasePowerConsumptionStatsResponse> erasePowerConsumptionStats(IOTRequest<ErasePowerConsumptionStatsRequest> iOTRequest);

    IOTResponse<EraseRuntimeStatsResponse> eraseRuntimeStats(IOTRequest<EraseRuntimeStatsRequest> iOTRequest);

    IOTResponse<GetAwayModeScheduleResponse> getAwayModeSchedule(IOTRequest<GetAwayModeScheduleRequest> iOTRequest);

    IOTResponse<GetDefaultBehaviorResponse> getDefaultBehavior(IOTRequest<GetDefaultBehaviorRequest> iOTRequest);

    IOTResponse<GetFadeOnOffResponse> getFadeOnOff(IOTRequest<GetFadeOnOffRequest> iOTRequest);

    IOTResponse<GetLightDetailsResponse> getLightDetails(IOTRequest<GetLightDetailsRequest> iOTRequest);

    IOTResponse<GetLightParametersResponse> getLightParameters(IOTRequest<GetLightParametersRequest> iOTRequest);

    IOTResponse<GetLightStateResponse> getLightState(IOTRequest<GetLightStateRequest> iOTRequest);

    IOTResponse<GetNextScheduledEventResponse> getNextScheduledEvent(IOTRequest<GetNextScheduledEventRequest> iOTRequest);

    IOTResponse<GetPowerConsumptionResponse> getPowerConsumption(IOTRequest<GetPowerConsumptionRequest> iOTRequest);

    IOTResponse<GetPowerConsumptionDailyStatsResponse> getPowerConsumptionDailyStats(IOTRequest<GetPowerConsumptionDailyStatsRequest> iOTRequest);

    IOTResponse<GetPowerConsumptionMonthlyStatsResponse> getPowerConsumptionMonthlyStats(IOTRequest<GetPowerConsumptionMonthlyStatsRequest> iOTRequest);

    IOTResponse<GetPreferredStateResponse> getPreferredState(IOTRequest<GetPreferredStateRequest> iOTRequest);

    IOTResponse<GetRealTimePowerConsumptionResponse> getRealTimePowerConsumption(IOTRequest<GetRealTimePowerConsumptionRequest> iOTRequest);

    IOTResponse<GetRuntimeDailyStatsResponse> getRuntimeDailyStats(IOTRequest<GetRuntimeDailyStatsRequest> iOTRequest);

    IOTResponse<GetRuntimeMonthlyStatsResponse> getRuntimeMonthlyStats(IOTRequest<GetRuntimeMonthlyStatsRequest> iOTRequest);

    IOTResponse<GetScheduleResponse> getSchedule(IOTRequest<GetScheduleRequest> iOTRequest);

    IOTResponse<GetLightTimersResponse> getTimers(IOTRequest<GetLightTimersRequest> iOTRequest);

    IOTResponse<ResetConfigResponse> resetConfig(IOTRequest<ResetConfigRequest> iOTRequest);

    IOTResponse<SetAwayModeResponse> setAwayMode(IOTRequest<SetAwayModeRequest> iOTRequest);

    IOTResponse<SetBrightnessResponse> setBrightness(IOTRequest<SetBrightnessRequest> iOTRequest);

    IOTResponse<SetColorResponse> setColor(IOTRequest<SetColorRequest> iOTRequest);

    IOTResponse<SetColorTemperatureResponse> setColorTemperature(IOTRequest<SetColorTemperatureRequest> iOTRequest);

    IOTResponse<SetDefaultBehaviorResponse> setDefaultBehavior(IOTRequest<SetDefaultBehaviorRequest> iOTRequest);

    IOTResponse<SetFadeOnOffResponse> setFadeOnOff(IOTRequest<SetFadeOnOffRequest> iOTRequest);

    IOTResponse<SetPowerConsumptionResponse> setPowerConsumption(IOTRequest<SetPowerConsumptionRequest> iOTRequest);

    IOTResponse<SetPreferredStateResponse> setPreferredState(IOTRequest<SetPreferredStateRequest> iOTRequest);

    IOTResponse<SetRelayStateResponse> setRelayState(IOTRequest<SetRelayStateRequest> iOTRequest);

    IOTResponse<SetScheduleResponse> setSchedule(IOTRequest<SetScheduleRequest> iOTRequest);

    IOTResponse<TransitionLightStateResponse> transitionLightState(IOTRequest<TransitionLightStateRequest> iOTRequest);

    IOTResponse<UpdateAwayModeScheduledEventResponse> updateAwayModeScheduledEvent(IOTRequest<UpdateAwayModeScheduledEventRequest> iOTRequest);

    IOTResponse<UpdateScheduledEventResponse> updateScheduledEvent(IOTRequest<UpdateScheduledEventRequest> iOTRequest);

    IOTResponse<UpdateLightTimerResponse> updateTimer(IOTRequest<UpdateLightTimerRequest> iOTRequest);
}
