package com.tplinkra.iot.devices.camera;

import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.camera.impl.GetClipAudioEnableRequest;
import com.tplinkra.iot.devices.camera.impl.GetClipAudioEnableResponse;
import com.tplinkra.iot.devices.camera.impl.GetConnectStatusRequest;
import com.tplinkra.iot.devices.camera.impl.GetConnectStatusResponse;
import com.tplinkra.iot.devices.camera.impl.GetDayNightModeRequest;
import com.tplinkra.iot.devices.camera.impl.GetDayNightModeResponse;
import com.tplinkra.iot.devices.camera.impl.GetDeliveryEmailStatusRequest;
import com.tplinkra.iot.devices.camera.impl.GetDeliveryEmailStatusResponse;
import com.tplinkra.iot.devices.camera.impl.GetDeliveryVideoClipEnableRequest;
import com.tplinkra.iot.devices.camera.impl.GetDeliveryVideoClipEnableResponse;
import com.tplinkra.iot.devices.camera.impl.GetDndEnableRequest;
import com.tplinkra.iot.devices.camera.impl.GetDndEnableResponse;
import com.tplinkra.iot.devices.camera.impl.GetDoorbellCameraSettingsRequest;
import com.tplinkra.iot.devices.camera.impl.GetDoorbellCameraSettingsResponse;
import com.tplinkra.iot.devices.camera.impl.GetEnableRequest;
import com.tplinkra.iot.devices.camera.impl.GetEnableResponse;
import com.tplinkra.iot.devices.camera.impl.GetForceLampStateRequest;
import com.tplinkra.iot.devices.camera.impl.GetForceLampStateResponse;
import com.tplinkra.iot.devices.camera.impl.GetForceLampTimeResponse;
import com.tplinkra.iot.devices.camera.impl.GetLampStatusRequest;
import com.tplinkra.iot.devices.camera.impl.GetLampStatusResponse;
import com.tplinkra.iot.devices.camera.impl.GetMicConfigRequest;
import com.tplinkra.iot.devices.camera.impl.GetMicConfigResponse;
import com.tplinkra.iot.devices.camera.impl.GetMinTriggerTimeRequest;
import com.tplinkra.iot.devices.camera.impl.GetMinTriggerTimeResponse;
import com.tplinkra.iot.devices.camera.impl.GetMotionDetectAreaRequest;
import com.tplinkra.iot.devices.camera.impl.GetMotionDetectAreaResponse;
import com.tplinkra.iot.devices.camera.impl.GetMotionDetectEnableRequest;
import com.tplinkra.iot.devices.camera.impl.GetMotionDetectEnableResponse;
import com.tplinkra.iot.devices.camera.impl.GetMotionDetectSensitivityRequest;
import com.tplinkra.iot.devices.camera.impl.GetMotionDetectSensitivityResponse;
import com.tplinkra.iot.devices.camera.impl.GetMultiCameraSettingRequest;
import com.tplinkra.iot.devices.camera.impl.GetMultiCameraSettingResponse;
import com.tplinkra.iot.devices.camera.impl.GetNightVisionModeRequest;
import com.tplinkra.iot.devices.camera.impl.GetNightVisionModeResponse;
import com.tplinkra.iot.devices.camera.impl.GetNightVisionMotionSettingRequest;
import com.tplinkra.iot.devices.camera.impl.GetNightVisionMotionSettingResponse;
import com.tplinkra.iot.devices.camera.impl.GetOSDLogoEnableRequest;
import com.tplinkra.iot.devices.camera.impl.GetOSDLogoEnableResponse;
import com.tplinkra.iot.devices.camera.impl.GetOSDTimeEnableRequest;
import com.tplinkra.iot.devices.camera.impl.GetOSDTimeEnableResponse;
import com.tplinkra.iot.devices.camera.impl.GetOutdoorCameraSettingsRequest;
import com.tplinkra.iot.devices.camera.impl.GetPersonDetectAreaRequest;
import com.tplinkra.iot.devices.camera.impl.GetPersonDetectAreaResponse;
import com.tplinkra.iot.devices.camera.impl.GetPowerFrequencyRequest;
import com.tplinkra.iot.devices.camera.impl.GetPowerFrequencyResponse;
import com.tplinkra.iot.devices.camera.impl.GetPowerSaveModeRequest;
import com.tplinkra.iot.devices.camera.impl.GetPowerSaveModeResponse;
import com.tplinkra.iot.devices.camera.impl.GetPreviewSnapshotRequest;
import com.tplinkra.iot.devices.camera.impl.GetPreviewSnapshotResponse;
import com.tplinkra.iot.devices.camera.impl.GetPubIPRequest;
import com.tplinkra.iot.devices.camera.impl.GetPubIPResponse;
import com.tplinkra.iot.devices.camera.impl.GetQuickResponseListRequest;
import com.tplinkra.iot.devices.camera.impl.GetQuickResponseListResponse;
import com.tplinkra.iot.devices.camera.impl.GetSensitivityLevelRequest;
import com.tplinkra.iot.devices.camera.impl.GetSensitivityLevelResponse;
import com.tplinkra.iot.devices.camera.impl.GetSoundDetectEnableRequest;
import com.tplinkra.iot.devices.camera.impl.GetSoundDetectEnableResponse;
import com.tplinkra.iot.devices.camera.impl.GetSoundDetectSensitivityRequest;
import com.tplinkra.iot.devices.camera.impl.GetSoundDetectSensitivityResponse;
import com.tplinkra.iot.devices.camera.impl.GetUpnpCommStatusRequest;
import com.tplinkra.iot.devices.camera.impl.GetUpnpCommStatusResponse;
import com.tplinkra.iot.devices.camera.impl.GetUpnpInfoRequest;
import com.tplinkra.iot.devices.camera.impl.GetUpnpInfoResponse;
import com.tplinkra.iot.devices.camera.impl.GetUpnpStatusRequest;
import com.tplinkra.iot.devices.camera.impl.GetUpnpStatusResponse;
import com.tplinkra.iot.devices.camera.impl.GetVideoChannelQualityRequest;
import com.tplinkra.iot.devices.camera.impl.GetVideoChannelQualityResponse;
import com.tplinkra.iot.devices.camera.impl.GetVideoLDCAttributeRequest;
import com.tplinkra.iot.devices.camera.impl.GetVideoLDCAttributeResponse;
import com.tplinkra.iot.devices.camera.impl.GetVideoResolutionRequest;
import com.tplinkra.iot.devices.camera.impl.GetVideoResolutionResponse;
import com.tplinkra.iot.devices.camera.impl.GetVideoRotationDegreeRequest;
import com.tplinkra.iot.devices.camera.impl.GetVideoRotationDegreeResponse;
import com.tplinkra.iot.devices.camera.impl.SetCameraHomeAwaySettingsFirstRequest;
import com.tplinkra.iot.devices.camera.impl.SetCameraHomeAwaySettingsFirstResponse;
import com.tplinkra.iot.devices.camera.impl.SetCameraHomeAwaySettingsSecondRequest;
import com.tplinkra.iot.devices.camera.impl.SetCameraHomeAwaySettingsSecondResponse;
import com.tplinkra.iot.devices.camera.impl.SetChimeRequest;
import com.tplinkra.iot.devices.camera.impl.SetChimeResponse;
import com.tplinkra.iot.devices.camera.impl.SetClipAudioEnableRequest;
import com.tplinkra.iot.devices.camera.impl.SetClipAudioEnableResponse;
import com.tplinkra.iot.devices.camera.impl.SetDayNightModeRequest;
import com.tplinkra.iot.devices.camera.impl.SetDayNightModeResponse;
import com.tplinkra.iot.devices.camera.impl.SetDeliveryEmailStatusRequest;
import com.tplinkra.iot.devices.camera.impl.SetDeliveryEmailStatusResponse;
import com.tplinkra.iot.devices.camera.impl.SetDeliveryVideoClipEnableRequest;
import com.tplinkra.iot.devices.camera.impl.SetDeliveryVideoClipEnableResponse;
import com.tplinkra.iot.devices.camera.impl.SetDndEnableRequest;
import com.tplinkra.iot.devices.camera.impl.SetDndEnableResponse;
import com.tplinkra.iot.devices.camera.impl.SetEnableRequest;
import com.tplinkra.iot.devices.camera.impl.SetEnableResponse;
import com.tplinkra.iot.devices.camera.impl.SetForceLampStateRequest;
import com.tplinkra.iot.devices.camera.impl.SetForceLampStateResponse;
import com.tplinkra.iot.devices.camera.impl.SetForceLampTimeRequest;
import com.tplinkra.iot.devices.camera.impl.SetForceLampTimeResponse;
import com.tplinkra.iot.devices.camera.impl.SetFrameTypeRequest;
import com.tplinkra.iot.devices.camera.impl.SetFrameTypeResponse;
import com.tplinkra.iot.devices.camera.impl.SetMicConfigRequest;
import com.tplinkra.iot.devices.camera.impl.SetMicConfigResponse;
import com.tplinkra.iot.devices.camera.impl.SetMinTriggerTimeRequest;
import com.tplinkra.iot.devices.camera.impl.SetMinTriggerTimeResponse;
import com.tplinkra.iot.devices.camera.impl.SetMotionDetectAreaRequest;
import com.tplinkra.iot.devices.camera.impl.SetMotionDetectAreaResponse;
import com.tplinkra.iot.devices.camera.impl.SetMotionDetectEnableRequest;
import com.tplinkra.iot.devices.camera.impl.SetMotionDetectEnableResponse;
import com.tplinkra.iot.devices.camera.impl.SetMotionDetectSensitivityRequest;
import com.tplinkra.iot.devices.camera.impl.SetMotionDetectSensitivityResponse;
import com.tplinkra.iot.devices.camera.impl.SetNightVisionModeRequest;
import com.tplinkra.iot.devices.camera.impl.SetNightVisionModeResponse;
import com.tplinkra.iot.devices.camera.impl.SetOSDLogoEnableRequest;
import com.tplinkra.iot.devices.camera.impl.SetOSDLogoEnableResponse;
import com.tplinkra.iot.devices.camera.impl.SetOSDTimeEnableRequest;
import com.tplinkra.iot.devices.camera.impl.SetOSDTimeEnableResponse;
import com.tplinkra.iot.devices.camera.impl.SetPersonDetectAreaRequest;
import com.tplinkra.iot.devices.camera.impl.SetPersonDetectAreaResponse;
import com.tplinkra.iot.devices.camera.impl.SetPowerFrequencyRequest;
import com.tplinkra.iot.devices.camera.impl.SetPowerFrequencyResponse;
import com.tplinkra.iot.devices.camera.impl.SetPowerSaveModeRequest;
import com.tplinkra.iot.devices.camera.impl.SetPowerSaveModeResponse;
import com.tplinkra.iot.devices.camera.impl.SetPrepareRTCSessionRequest;
import com.tplinkra.iot.devices.camera.impl.SetPrepareRTCSessionResponse;
import com.tplinkra.iot.devices.camera.impl.SetPrepareRelayRequest;
import com.tplinkra.iot.devices.camera.impl.SetPrepareRelayResponse;
import com.tplinkra.iot.devices.camera.impl.SetQuickResponseOffRequest;
import com.tplinkra.iot.devices.camera.impl.SetQuickResponseOffResponse;
import com.tplinkra.iot.devices.camera.impl.SetQuickResponseStateRequest;
import com.tplinkra.iot.devices.camera.impl.SetQuickResponseStateResponse;
import com.tplinkra.iot.devices.camera.impl.SetRTCSessionStatusRequest;
import com.tplinkra.iot.devices.camera.impl.SetRTCSessionStatusResponse;
import com.tplinkra.iot.devices.camera.impl.SetSensitivityLevelRequest;
import com.tplinkra.iot.devices.camera.impl.SetSensitivityLevelResponse;
import com.tplinkra.iot.devices.camera.impl.SetSoundDetectEnableRequest;
import com.tplinkra.iot.devices.camera.impl.SetSoundDetectEnableResponse;
import com.tplinkra.iot.devices.camera.impl.SetSoundDetectSensitivityRequest;
import com.tplinkra.iot.devices.camera.impl.SetSoundDetectSensitivityResponse;
import com.tplinkra.iot.devices.camera.impl.SetUpnpCommStatusRequest;
import com.tplinkra.iot.devices.camera.impl.SetUpnpCommStatusResponse;
import com.tplinkra.iot.devices.camera.impl.SetUpnpInfoRequest;
import com.tplinkra.iot.devices.camera.impl.SetUpnpInfoResponse;
import com.tplinkra.iot.devices.camera.impl.SetVideoChannelQualityRequest;
import com.tplinkra.iot.devices.camera.impl.SetVideoChannelQualityResponse;
import com.tplinkra.iot.devices.camera.impl.SetVideoLDCAttributeRequest;
import com.tplinkra.iot.devices.camera.impl.SetVideoLDCAttributeResponse;
import com.tplinkra.iot.devices.camera.impl.SetVideoResolutionRequest;
import com.tplinkra.iot.devices.camera.impl.SetVideoResolutionResponse;
import com.tplinkra.iot.devices.camera.impl.SetVideoRotationDegreeRequest;
import com.tplinkra.iot.devices.camera.impl.SetVideoRotationDegreeResponse;
import com.tplinkra.iot.devices.common.AddDndRuleRequest;
import com.tplinkra.iot.devices.common.CreateScheduledEventRequest;
import com.tplinkra.iot.devices.common.CreateScheduledEventResponse;
import com.tplinkra.iot.devices.common.DeleteAllScheduledEventsRequest;
import com.tplinkra.iot.devices.common.DeleteAllScheduledEventsResponse;
import com.tplinkra.iot.devices.common.DeleteDndRuleRequest;
import com.tplinkra.iot.devices.common.DeleteScheduledEventRequest;
import com.tplinkra.iot.devices.common.DeleteScheduledEventResponse;
import com.tplinkra.iot.devices.common.EditDndRuleRequest;
import com.tplinkra.iot.devices.common.GetBatteryStatusRequest;
import com.tplinkra.iot.devices.common.GetBatteryStatusResponse;
import com.tplinkra.iot.devices.common.GetButtonLedRequest;
import com.tplinkra.iot.devices.common.GetButtonLedResponse;
import com.tplinkra.iot.devices.common.GetDndRulesRequest;
import com.tplinkra.iot.devices.common.GetLedRequest;
import com.tplinkra.iot.devices.common.GetLedResponse;
import com.tplinkra.iot.devices.common.GetScheduleRequest;
import com.tplinkra.iot.devices.common.GetScheduleResponse;
import com.tplinkra.iot.devices.common.SetButtonLedRequest;
import com.tplinkra.iot.devices.common.SetButtonLedResponse;
import com.tplinkra.iot.devices.common.SetLedRequest;
import com.tplinkra.iot.devices.common.SetLedResponse;
import com.tplinkra.iot.devices.common.SetLocalPasswordRequest;
import com.tplinkra.iot.devices.common.SetLocalPasswordResponse;
import com.tplinkra.iot.devices.common.SetScheduleRequest;
import com.tplinkra.iot.devices.common.SetScheduleResponse;
import com.tplinkra.iot.devices.common.StartWiFiScanRequest;
import com.tplinkra.iot.devices.common.StartWiFiScanResponse;
import com.tplinkra.iot.devices.common.UpdateScheduledEventRequest;
import com.tplinkra.iot.devices.common.UpdateScheduledEventResponse;
import com.tplinkra.iot.devices.siren.AbstractSiren;
import com.tplinkra.iot.devices.siren.impl.GetSirenConfigRequest;
import com.tplinkra.iot.devices.siren.impl.GetSirenConfigResponse;
import com.tplinkra.iot.devices.siren.impl.GetSirenStateRequest;
import com.tplinkra.iot.devices.siren.impl.GetSirenStateResponse;
import com.tplinkra.iot.devices.siren.impl.SetSirenConfigRequest;
import com.tplinkra.iot.devices.siren.impl.SetSirenConfigResponse;
import com.tplinkra.iot.devices.siren.impl.SetSirenStateRequest;
import com.tplinkra.iot.devices.siren.impl.SetSirenStateResponse;
import com.tplinkra.iot.devices.siren.impl.SetSirenStateWithDurationRequest;
import com.tplinkra.iot.devices.siren.impl.SetSirenStateWithDurationResponse;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractCamera extends AbstractSiren implements Camera {
    public static final String MODULE = "camera";
    public static final String addDndRule = "addDndRule";
    public static final String createScheduledEvent = "createScheduledEvent";
    public static final String deleteAllScheduledEvents = "deleteAllScheduledEvents";
    public static final String deleteDndRule = "deleteDndRule";
    public static final String deleteScheduledEvent = "deleteScheduledEvent";
    public static final String editDndRule = "editDndRule";
    public static final String getBatteryStatus = "getBatteryStatus";
    public static final String getButtonLed = "getButtonLed";
    public static final String getClipAudioEnable = "getClipAudioEnable";
    public static final String getConnectStatus = "getConnectStatus";
    public static final String getDayNightMode = "getDayNightMode";
    public static final String getDeliveryEmailStatus = "getDeliveryEmailStatus";
    public static final String getDeliveryVideoClipEnable = "getDeliveryVideoClipEnable";
    public static final String getDndEnable = "getDndEnable";
    public static final String getDndRules = "getDndRules";
    public static final String getDoorbellCameraSettings = "getDoorbellCameraSettings";
    public static final String getEnable = "getEnable";
    public static final String getForceLampState = "getForceLampState";
    public static final String getForceLampTime = "getForceLampTime";
    public static final String getLampStatus = "getLampStatus";
    public static final String getLed = "getLed";
    public static final String getMicConfig = "getMicConfig";
    public static final String getMinTriggerTime = "getMinTriggerTime";
    public static final String getMotionDetectArea = "getMotionDetectArea";
    public static final String getMotionDetectEnable = "getMotionDetectEnable";
    public static final String getMotionDetectSensitivity = "getMotionDetectSensitivity";
    public static final String getMultiCameraSetting = "getMultiCameraSetting";
    public static final String getNightVisionMode = "getNightVisionMode";
    public static final String getNightVisionModeAndMotionDetectSettings = "getNightVisionModeAndMotionDetectSettings";
    public static final String getOSDLogoEnable = "getOSDLogoEnable";
    public static final String getOSDTimeEnable = "getOSDTimeEnable";
    public static final String getOutdoorCameraSettings = "getOutdoorCameraSettings";
    public static final String getPersonDetectArea = "getPersonDetectArea";
    public static final String getPowerFrequency = "getPowerFrequency";
    public static final String getPowerSaveMode = "getPowerSaveMode";
    public static final String getPreviewSnapshot = "getPreviewSnapshot";
    public static final String getPubIp = "getPubIp";
    public static final String getQuickResponseList = "getQuickResponseList";
    public static final String getSchedule = "getSchedule";
    public static final String getSensitivityLevel = "getSensitivityLevel";
    public static final String getSoundDetectEnable = "getSoundDetectEnable";
    public static final String getSoundDetectSensitivity = "getSoundDetectSensitivity";
    public static final String getUpnpCommStatus = "getUpnpCommStatus";
    public static final String getUpnpInfo = "getUpnpInfo";
    public static final String getUpnpStatus = "getUpnpStatus";
    public static final String getVideoChannelQuality = "getVideoChannelQuality";
    public static final String getVideoLDCAttribute = "getVideoLDCAttribute";
    public static final String getVideoResolution = "getVideoResolution";
    public static final String getVideoRotationDegree = "getVideoRotationDegree";
    public static final String setButtonLed = "setButtonLed";
    public static final String setCameraHomeAwayFirstSettings = "setCameraHomeAwayFirstSettings";
    public static final String setCameraHomeAwaySecondSettings = "setCameraHomeAwaySecondSettings";
    public static final String setChime = "setChime";
    public static final String setClipAudioEnable = "setClipAudioEnable";
    public static final String setDayNightMode = "setDayNightMode";
    public static final String setDeliveryEmailStatus = "setDeliveryEmailStatus";
    public static final String setDeliveryVideoClipEnable = "setDeliveryVideoClipEnable";
    public static final String setDndEnable = "setDndEnable";
    public static final String setEnable = "setEnable";
    public static final String setForceLampState = "setForceLampState";
    public static final String setForceLampTime = "setForceLampTime";
    public static final String setFrameType = "setFrameType";
    public static final String setLed = "setLed";
    public static final String setLocalPassword = "setLocalPassword";
    public static final String setMicConfig = "setMicConfig";
    public static final String setMinTriggerTime = "setMinTriggerTime";
    public static final String setMotionDetectArea = "setMotionDetectArea";
    public static final String setMotionDetectEnable = "setMotionDetectEnable";
    public static final String setMotionDetectSensitivity = "setMotionDetectSensitivity";
    public static final String setNightVisionMode = "setNightVisionMode";
    public static final String setOSDLogoEnable = "setOSDLogoEnable";
    public static final String setOSDTimeEnable = "setOSDTimeEnable";
    public static final String setPersonDetectArea = "setPersonDetectArea";
    public static final String setPowerFrequency = "setPowerFrequency";
    public static final String setPowerSaveMode = "setPowerSaveMode";
    public static final String setPrepareRTCSession = "setPrepareRTCSession";
    public static final String setPrepareRelay = "setPrepareRelay";
    public static final String setQuickResponseOff = "setQuickResponseOff";
    public static final String setQuickResponseState = "setQuickResponseState";
    public static final String setRTCSessionStatus = "setRTCSessionStatus";
    public static final String setSchedule = "setSchedule";
    public static final String setSensitivityLevel = "setSensitivityLevel";
    public static final String setSoundDetectEnable = "setSoundDetectEnable";
    public static final String setSoundDetectSensitivity = "setSoundDetectSensitivity";
    public static final String setUpnpCommStatus = "setUpnpCommStatus";
    public static final String setUpnpInfo = "setUpnpInfo";
    public static final String setVideoChannelQuality = "setVideoChannelQuality";
    public static final String setVideoLDCAttribute = "setVideoLDCAttribute";
    public static final String setVideoResolution = "setVideoResolution";
    public static final String setVideoRotationDegree = "setVideoRotationDegree";
    public static final String startWiFiScan = "startWiFiScan";
    public static final String updateScheduledEvent = "updateScheduledEvent";

    public AbstractCamera(MessageBroker messageBroker) {
        super(messageBroker);
        RequestFactory.d(new CameraRequestFactory());
    }

    public IOTResponse<CreateScheduledEventResponse> addDndRule(IOTRequest<AddDndRuleRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<CreateScheduledEventResponse> createScheduledEvent(IOTRequest<CreateScheduledEventRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<DeleteAllScheduledEventsResponse> deleteAllScheduledEvents(IOTRequest<DeleteAllScheduledEventsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<DeleteScheduledEventResponse> deleteDndRule(IOTRequest<DeleteDndRuleRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<DeleteScheduledEventResponse> deleteScheduledEvent(IOTRequest<DeleteScheduledEventRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<UpdateScheduledEventResponse> editDndRule(IOTRequest<EditDndRuleRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetBatteryStatusResponse> getBatteryStatus(IOTRequest<GetBatteryStatusRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetButtonLedResponse> getButtonLed(IOTRequest<GetButtonLedRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetClipAudioEnableResponse> getClipAudioEnable(IOTRequest<GetClipAudioEnableRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetConnectStatusResponse> getConnectStatus(IOTRequest<GetConnectStatusRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetDayNightModeResponse> getDayNightMode(IOTRequest<GetDayNightModeRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetDeliveryEmailStatusResponse> getDeliveryEmailStatus(IOTRequest<GetDeliveryEmailStatusRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetDeliveryVideoClipEnableResponse> getDeliveryVideoClipEnable(IOTRequest<GetDeliveryVideoClipEnableRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetDndEnableResponse> getDndEnable(IOTRequest<GetDndEnableRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetScheduleResponse> getDndRules(IOTRequest<GetDndRulesRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetDoorbellCameraSettingsResponse> getDoorbellCameraSettings(IOTRequest<GetDoorbellCameraSettingsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetEnableResponse> getEnable(IOTRequest<GetEnableRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetForceLampStateResponse> getForceLampState(IOTRequest<GetForceLampStateRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetForceLampTimeResponse> getForceLampTime(IOTRequest<GetForceLampStateRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetLampStatusResponse> getLampStatus(IOTRequest<GetLampStatusRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetLedResponse> getLed(IOTRequest<GetLedRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetMicConfigResponse> getMicConfig(IOTRequest<GetMicConfigRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetMinTriggerTimeResponse> getMinTriggerTime(IOTRequest<GetMinTriggerTimeRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.siren.AbstractSiren, com.tplinkra.iot.Base
    public String getModule() {
        return "camera";
    }

    public IOTResponse<GetMotionDetectAreaResponse> getMotionDetectArea(IOTRequest<GetMotionDetectAreaRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetMotionDetectEnableResponse> getMotionDetectEnable(IOTRequest<GetMotionDetectEnableRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetMotionDetectSensitivityResponse> getMotionDetectSensitivity(IOTRequest<GetMotionDetectSensitivityRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetMultiCameraSettingResponse> getMultiCameraSetting(IOTRequest<GetMultiCameraSettingRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetNightVisionMotionSettingResponse> getNightVisionAndMotionSetting(IOTRequest<GetNightVisionMotionSettingRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetNightVisionModeResponse> getNightVisionMode(IOTRequest<GetNightVisionModeRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetOSDLogoEnableResponse> getOSDLogoEnable(IOTRequest<GetOSDLogoEnableRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetOSDTimeEnableResponse> getOSDTimeEnable(IOTRequest<GetOSDTimeEnableRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetDoorbellCameraSettingsResponse> getOutdoorCameraSettings(IOTRequest<GetOutdoorCameraSettingsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetPersonDetectAreaResponse> getPersonDetectArea(IOTRequest<GetPersonDetectAreaRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetPowerFrequencyResponse> getPowerFrequency(IOTRequest<GetPowerFrequencyRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetPowerSaveModeResponse> getPowerSaveMode(IOTRequest<GetPowerSaveModeRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetPreviewSnapshotResponse> getPreviewSnapshot(IOTRequest<GetPreviewSnapshotRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetPubIPResponse> getPubIP(IOTRequest<GetPubIPRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetQuickResponseListResponse> getQuickResponseList(IOTRequest<GetQuickResponseListRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetScheduleResponse> getSchedule(IOTRequest<GetScheduleRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetSensitivityLevelResponse> getSensitivityLevel(IOTRequest<GetSensitivityLevelRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.siren.AbstractSiren, com.tplinkra.iot.devices.siren.Siren
    public IOTResponse<GetSirenConfigResponse> getSirenConfig(IOTRequest<GetSirenConfigRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.siren.AbstractSiren, com.tplinkra.iot.devices.siren.Siren
    public IOTResponse<GetSirenStateResponse> getSirenState(IOTRequest<GetSirenStateRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetSoundDetectEnableResponse> getSoundDetectEnable(IOTRequest<GetSoundDetectEnableRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetSoundDetectSensitivityResponse> getSoundDetectSensitivity(IOTRequest<GetSoundDetectSensitivityRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetUpnpCommStatusResponse> getUpnpCommStatus(IOTRequest<GetUpnpCommStatusRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetUpnpInfoResponse> getUpnpInfo(IOTRequest<GetUpnpInfoRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetUpnpStatusResponse> getUpnpStatus(IOTRequest<GetUpnpStatusRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetVideoChannelQualityResponse> getVideoChannelQuality(IOTRequest<GetVideoChannelQualityRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetVideoLDCAttributeResponse> getVideoLDCAttribute(IOTRequest<GetVideoLDCAttributeRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetVideoResolutionResponse> getVideoResolution(IOTRequest<GetVideoResolutionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetVideoRotationDegreeResponse> getVideoRotationDegree(IOTRequest<GetVideoRotationDegreeRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.tplinkra.iot.devices.siren.AbstractSiren, com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.Base
    public IOTResponse invoke(IOTRequest iOTRequest) {
        String method = iOTRequest.getMethod();
        method.hashCode();
        byte b11 = -1;
        switch (method.hashCode()) {
            case -2144426279:
                if (method.equals(setPowerFrequency)) {
                    b11 = 0;
                }
                break;
            case -2129663532:
                if (method.equals("startWiFiScan")) {
                    b11 = 1;
                }
                break;
            case -2124365656:
                if (method.equals(getMultiCameraSetting)) {
                    b11 = 2;
                }
                break;
            case -2102797167:
                if (method.equals(getUpnpCommStatus)) {
                    b11 = 3;
                }
                break;
            case -2067162797:
                if (method.equals(getClipAudioEnable)) {
                    b11 = 4;
                }
                break;
            case -1980920496:
                if (method.equals("deleteAllScheduledEvents")) {
                    b11 = 5;
                }
                break;
            case -1948780571:
                if (method.equals(setQuickResponseState)) {
                    b11 = 6;
                }
                break;
            case -1832305361:
                if (method.equals(getPowerSaveMode)) {
                    b11 = 7;
                }
                break;
            case -1825917264:
                if (method.equals(getMotionDetectSensitivity)) {
                    b11 = 8;
                }
                break;
            case -1776835698:
                if (method.equals(setForceLampTime)) {
                    b11 = 9;
                }
                break;
            case -1735474874:
                if (method.equals(getNightVisionModeAndMotionDetectSettings)) {
                    b11 = 10;
                }
                break;
            case -1488183793:
                if (method.equals(getVideoRotationDegree)) {
                    b11 = 11;
                }
                break;
            case -1453679580:
                if (method.equals(setMotionDetectSensitivity)) {
                    b11 = 12;
                }
                break;
            case -1449560653:
                if (method.equals(getMicConfig)) {
                    b11 = 13;
                }
                break;
            case -1424505574:
                if (method.equals(setPrepareRTCSession)) {
                    b11 = 14;
                }
                break;
            case -1294775161:
                if (method.equals(getDndEnable)) {
                    b11 = BinaryMemcacheOpcodes.PREPEND;
                }
                break;
            case -1273714259:
                if (method.equals(getNightVisionMode)) {
                    b11 = 16;
                }
                break;
            case -1249357099:
                if (method.equals("getLed")) {
                    b11 = 17;
                }
                break;
            case -1204273459:
                if (method.equals(getPowerFrequency)) {
                    b11 = BinaryMemcacheOpcodes.ADDQ;
                }
                break;
            case -1147129145:
                if (method.equals(setClipAudioEnable)) {
                    b11 = BinaryMemcacheOpcodes.REPLACEQ;
                }
                break;
            case -1075855158:
                if (method.equals(setVideoLDCAttribute)) {
                    b11 = BinaryMemcacheOpcodes.DELETEQ;
                }
                break;
            case -1057908970:
                if (method.equals("updateScheduledEvent")) {
                    b11 = BinaryMemcacheOpcodes.INCREMENTQ;
                }
                break;
            case -1050551782:
                if (method.equals(getOSDTimeEnable)) {
                    b11 = BinaryMemcacheOpcodes.DECREMENTQ;
                }
                break;
            case -905807287:
                if (method.equals("setLed")) {
                    b11 = BinaryMemcacheOpcodes.QUITQ;
                }
                break;
            case -865251672:
                if (method.equals(setMotionDetectArea)) {
                    b11 = BinaryMemcacheOpcodes.FLUSHQ;
                }
                break;
            case -851536660:
                if (method.equals(setOSDLogoEnable)) {
                    b11 = BinaryMemcacheOpcodes.APPENDQ;
                }
                break;
            case -848303131:
                if (method.equals(getUpnpStatus)) {
                    b11 = BinaryMemcacheOpcodes.PREPENDQ;
                }
                break;
            case -832692911:
                if (method.equals(getVideoResolution)) {
                    b11 = 27;
                }
                break;
            case -785548893:
                if (method.equals(getSoundDetectSensitivity)) {
                    b11 = BinaryMemcacheOpcodes.TOUCH;
                }
                break;
            case -708704558:
                if (method.equals(getMotionDetectEnable)) {
                    b11 = BinaryMemcacheOpcodes.GAT;
                }
                break;
            case -708520793:
                if (method.equals(setSensitivityLevel)) {
                    b11 = BinaryMemcacheOpcodes.GATQ;
                }
                break;
            case -684178835:
                if (method.equals(setUpnpInfo)) {
                    b11 = 31;
                }
                break;
            case -680056311:
                if (method.equals("createScheduledEvent")) {
                    b11 = 32;
                }
                break;
            case -672422461:
                if (method.equals(setQuickResponseOff)) {
                    b11 = BinaryMemcacheOpcodes.SASL_AUTH;
                }
                break;
            case -671688069:
                if (method.equals(getPersonDetectArea)) {
                    b11 = 34;
                }
                break;
            case -611738164:
                if (method.equals(editDndRule)) {
                    b11 = BinaryMemcacheOpcodes.GATK;
                }
                break;
            case -595599007:
                if (method.equals(getUpnpInfo)) {
                    b11 = BinaryMemcacheOpcodes.GATKQ;
                }
                break;
            case -586560683:
                if (method.equals(addDndRule)) {
                    b11 = 37;
                }
                break;
            case -500979850:
                if (method.equals(getPreviewSnapshot)) {
                    b11 = 38;
                }
                break;
            case -464931754:
                if (method.equals(getVideoLDCAttribute)) {
                    b11 = 39;
                }
                break;
            case -410182261:
                if (method.equals(setCameraHomeAwaySecondSettings)) {
                    b11 = 40;
                }
                break;
            case -353680607:
                if (method.equals(setNightVisionMode)) {
                    b11 = 41;
                }
                break;
            case -266948488:
                if (method.equals("deleteScheduledEvent")) {
                    b11 = 42;
                }
                break;
            case -175055485:
                if (method.equals(setVideoRotationDegree)) {
                    b11 = 43;
                }
                break;
            case -167080799:
                if (method.equals(getVideoChannelQuality)) {
                    b11 = HttpConstants.COMMA;
                }
                break;
            case -162504754:
                if (method.equals(getOutdoorCameraSettings)) {
                    b11 = 45;
                }
                break;
            case -45872412:
                if (method.equals(getDeliveryEmailStatus)) {
                    b11 = 46;
                }
                break;
            case 1953475:
                if (method.equals(getButtonLed)) {
                    b11 = 47;
                }
                break;
            case 54607130:
                if (method.equals(getForceLampTime)) {
                    b11 = 48;
                }
                break;
            case 57742767:
                if (method.equals(setSoundDetectSensitivity)) {
                    b11 = 49;
                }
                break;
            case 87340741:
                if (method.equals(setVideoResolution)) {
                    b11 = 50;
                }
                break;
            case 99431975:
                if (method.equals(setMicConfig)) {
                    b11 = 51;
                }
                break;
            case 182549637:
                if (method.equals(setEnable)) {
                    b11 = 52;
                }
                break;
            case 210486293:
                if (method.equals(getDayNightMode)) {
                    b11 = 53;
                }
                break;
            case 254217467:
                if (method.equals(setDndEnable)) {
                    b11 = 54;
                }
                break;
            case 397166713:
                if (method.equals(getEnable)) {
                    b11 = 55;
                }
                break;
            case 489555059:
                if (method.equals(setSoundDetectEnable)) {
                    b11 = 56;
                }
                break;
            case 496672588:
                if (method.equals(setPrepareRelay)) {
                    b11 = 57;
                }
                break;
            case 519521248:
                if (method.equals(getLampStatus)) {
                    b11 = HttpConstants.COLON;
                }
                break;
            case 631219107:
                if (method.equals(setPowerSaveMode)) {
                    b11 = HttpConstants.SEMICOLON;
                }
                break;
            case 678476188:
                if (method.equals(getMotionDetectArea)) {
                    b11 = 60;
                }
                break;
            case 752061424:
                if (method.equals(setForceLampState)) {
                    b11 = HttpConstants.EQUALS;
                }
                break;
            case 835207067:
                if (method.equals(getSensitivityLevel)) {
                    b11 = 62;
                }
                break;
            case 979906168:
                if (method.equals(getOSDLogoEnable)) {
                    b11 = 63;
                }
                break;
            case 1055059957:
                if (method.equals(setMinTriggerTime)) {
                    b11 = 64;
                }
                break;
            case 1100478463:
                if (method.equals(getSoundDetectEnable)) {
                    b11 = 65;
                }
                break;
            case 1121238817:
                if (method.equals(setDayNightMode)) {
                    b11 = 66;
                }
                break;
            case 1124828644:
                if (method.equals("setLocalPassword")) {
                    b11 = 67;
                }
                break;
            case 1146047509:
                if (method.equals(setVideoChannelQuality)) {
                    b11 = 68;
                }
                break;
            case 1240577622:
                if (method.equals(getQuickResponseList)) {
                    b11 = 69;
                }
                break;
            case 1252017309:
                if (method.equals(setUpnpCommStatus)) {
                    b11 = 70;
                }
                break;
            case 1267255896:
                if (method.equals(setDeliveryEmailStatus)) {
                    b11 = 71;
                }
                break;
            case 1291399449:
                if (method.equals("setSchedule")) {
                    b11 = 72;
                }
                break;
            case 1379979277:
                if (method.equals("getSchedule")) {
                    b11 = 73;
                }
                break;
            case 1389344250:
                if (method.equals(setChime)) {
                    b11 = 74;
                }
                break;
            case 1412972686:
                if (method.equals(setOSDTimeEnable)) {
                    b11 = 75;
                }
                break;
            case 1415900063:
                if (method.equals(setCameraHomeAwayFirstSettings)) {
                    b11 = 76;
                }
                break;
            case 1550946103:
                if (method.equals(setButtonLed)) {
                    b11 = 77;
                }
                break;
            case 1595399947:
                if (method.equals(deleteDndRule)) {
                    b11 = 78;
                }
                break;
            case 1660676356:
                if (method.equals(getDeliveryVideoClipEnable)) {
                    b11 = 79;
                }
                break;
            case 1692214244:
                if (method.equals(getForceLampState)) {
                    b11 = 80;
                }
                break;
            case 1743755631:
                if (method.equals(getDoorbellCameraSettings)) {
                    b11 = 81;
                }
                break;
            case 1827506398:
                if (method.equals(setMotionDetectEnable)) {
                    b11 = 82;
                }
                break;
            case 1962841934:
                if (method.equals(getPubIp)) {
                    b11 = 83;
                }
                break;
            case 1995212777:
                if (method.equals(getMinTriggerTime)) {
                    b11 = 84;
                }
                break;
            case 2032914040:
                if (method.equals(setDeliveryVideoClipEnable)) {
                    b11 = 85;
                }
                break;
            case 2038372806:
                if (method.equals(getConnectStatus)) {
                    b11 = 86;
                }
                break;
            case 2048668019:
                if (method.equals(getDndRules)) {
                    b11 = 87;
                }
                break;
            case 2079551367:
                if (method.equals(setPersonDetectArea)) {
                    b11 = 88;
                }
                break;
            case 2084528133:
                if (method.equals(setFrameType)) {
                    b11 = 89;
                }
                break;
            case 2129924553:
                if (method.equals(setRTCSessionStatus)) {
                    b11 = 90;
                }
                break;
        }
        switch (b11) {
            case 0:
                return setPowerFrequency(iOTRequest);
            case 1:
                return startWiFiScan(iOTRequest);
            case 2:
                return getMultiCameraSetting(iOTRequest);
            case 3:
                return getUpnpCommStatus(iOTRequest);
            case 4:
                return getClipAudioEnable(iOTRequest);
            case 5:
                return deleteAllScheduledEvents(iOTRequest);
            case 6:
                return setQuickResponseState(iOTRequest);
            case 7:
                return getPowerSaveMode(iOTRequest);
            case 8:
                return getMotionDetectSensitivity(iOTRequest);
            case 9:
                return setForceLampTime(iOTRequest);
            case 10:
                return getNightVisionAndMotionSetting(iOTRequest);
            case 11:
                return getVideoRotationDegree(iOTRequest);
            case 12:
                return setMotionDetectSensitivity(iOTRequest);
            case 13:
                return getMicConfig(iOTRequest);
            case 14:
                return setPrepareRTCSession(iOTRequest);
            case 15:
                return getDndEnable(iOTRequest);
            case 16:
                return getNightVisionMode(iOTRequest);
            case 17:
                return getLed(iOTRequest);
            case 18:
                return getPowerFrequency(iOTRequest);
            case 19:
                return setClipAudioEnable(iOTRequest);
            case 20:
                return setVideoLDCAttribute(iOTRequest);
            case 21:
                return updateScheduledEvent(iOTRequest);
            case 22:
                return getOSDTimeEnable(iOTRequest);
            case 23:
                return setLed(iOTRequest);
            case 24:
                return setMotionDetectArea(iOTRequest);
            case 25:
                return setOSDLogoEnable(iOTRequest);
            case 26:
                return getUpnpStatus(iOTRequest);
            case 27:
                return getVideoResolution(iOTRequest);
            case 28:
                return getSoundDetectSensitivity(iOTRequest);
            case 29:
                return getMotionDetectEnable(iOTRequest);
            case 30:
                return setSensitivityLevel(iOTRequest);
            case 31:
                return setUpnpInfo(iOTRequest);
            case 32:
                return createScheduledEvent(iOTRequest);
            case 33:
                return setQuickResponseOff(iOTRequest);
            case 34:
                return getPersonDetectArea(iOTRequest);
            case 35:
                return editDndRule(iOTRequest);
            case 36:
                return getUpnpInfo(iOTRequest);
            case 37:
                return addDndRule(iOTRequest);
            case 38:
                return getPreviewSnapshot(iOTRequest);
            case 39:
                return getVideoLDCAttribute(iOTRequest);
            case 40:
                return setCameraHomeAwaySecondSettings(iOTRequest);
            case 41:
                return setNightVisionMode(iOTRequest);
            case 42:
                return deleteScheduledEvent(iOTRequest);
            case 43:
                return setVideoRotationDegree(iOTRequest);
            case 44:
                return getVideoChannelQuality(iOTRequest);
            case 45:
                return getOutdoorCameraSettings(iOTRequest);
            case 46:
                return getDeliveryEmailStatus(iOTRequest);
            case 47:
                return getButtonLed(iOTRequest);
            case 48:
                return getForceLampTime(iOTRequest);
            case 49:
                return setSoundDetectSensitivity(iOTRequest);
            case 50:
                return setVideoResolution(iOTRequest);
            case 51:
                return setMicConfig(iOTRequest);
            case 52:
                return setEnable(iOTRequest);
            case 53:
                return getDayNightMode(iOTRequest);
            case 54:
                return setDndEnable(iOTRequest);
            case 55:
                return getEnable(iOTRequest);
            case 56:
                return setSoundDetectEnable(iOTRequest);
            case 57:
                return setPrepareRelay(iOTRequest);
            case 58:
                return getLampStatus(iOTRequest);
            case 59:
                return setPowerSaveMode(iOTRequest);
            case 60:
                return getMotionDetectArea(iOTRequest);
            case 61:
                return setForceLampState(iOTRequest);
            case 62:
                return getSensitivityLevel(iOTRequest);
            case 63:
                return getOSDLogoEnable(iOTRequest);
            case 64:
                return setMinTriggerTime(iOTRequest);
            case 65:
                return getSoundDetectEnable(iOTRequest);
            case 66:
                return setDayNightMode(iOTRequest);
            case 67:
                return setLocalPassword(iOTRequest);
            case 68:
                return setVideoChannelQuality(iOTRequest);
            case 69:
                return getQuickResponseList(iOTRequest);
            case 70:
                return setUpnpCommStatus(iOTRequest);
            case 71:
                return setDeliveryEmailStatus(iOTRequest);
            case 72:
                return setSchedule(iOTRequest);
            case 73:
                return getSchedule(iOTRequest);
            case 74:
                return setChime(iOTRequest);
            case 75:
                return setOSDTimeEnable(iOTRequest);
            case 76:
                return setCameraHomeAwayFirstSettings(iOTRequest);
            case 77:
                return setButtonLed(iOTRequest);
            case 78:
                return deleteDndRule(iOTRequest);
            case 79:
                return getDeliveryVideoClipEnable(iOTRequest);
            case 80:
                return getForceLampState(iOTRequest);
            case 81:
                return getDoorbellCameraSettings(iOTRequest);
            case 82:
                return setMotionDetectEnable(iOTRequest);
            case 83:
                return getPubIP(iOTRequest);
            case 84:
                return getMinTriggerTime(iOTRequest);
            case 85:
                return setDeliveryVideoClipEnable(iOTRequest);
            case 86:
                return getConnectStatus(iOTRequest);
            case 87:
                return getDndRules(iOTRequest);
            case 88:
                return setPersonDetectArea(iOTRequest);
            case 89:
                return setFrameType(iOTRequest);
            case 90:
                return setRTCSessionStatus(iOTRequest);
            default:
                return super.invoke(iOTRequest);
        }
    }

    public IOTResponse<SetButtonLedResponse> setButtonLed(IOTRequest<SetButtonLedRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetCameraHomeAwaySettingsFirstResponse> setCameraHomeAwayFirstSettings(IOTRequest<SetCameraHomeAwaySettingsFirstRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetCameraHomeAwaySettingsSecondResponse> setCameraHomeAwaySecondSettings(IOTRequest<SetCameraHomeAwaySettingsSecondRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetChimeResponse> setChime(IOTRequest<SetChimeRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetClipAudioEnableResponse> setClipAudioEnable(IOTRequest<SetClipAudioEnableRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetDayNightModeResponse> setDayNightMode(IOTRequest<SetDayNightModeRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetDeliveryEmailStatusResponse> setDeliveryEmailStatus(IOTRequest<SetDeliveryEmailStatusRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetDeliveryVideoClipEnableResponse> setDeliveryVideoClipEnable(IOTRequest<SetDeliveryVideoClipEnableRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetDndEnableResponse> setDndEnable(IOTRequest<SetDndEnableRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetEnableResponse> setEnable(IOTRequest<SetEnableRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetForceLampStateResponse> setForceLampState(IOTRequest<SetForceLampStateRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetForceLampTimeResponse> setForceLampTime(IOTRequest<SetForceLampTimeRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetFrameTypeResponse> setFrameType(IOTRequest<SetFrameTypeRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetLedResponse> setLed(IOTRequest<SetLedRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetLocalPasswordResponse> setLocalPassword(IOTRequest<SetLocalPasswordRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetMicConfigResponse> setMicConfig(IOTRequest<SetMicConfigRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetMinTriggerTimeResponse> setMinTriggerTime(IOTRequest<SetMinTriggerTimeRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetMotionDetectAreaResponse> setMotionDetectArea(IOTRequest<SetMotionDetectAreaRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetMotionDetectEnableResponse> setMotionDetectEnable(IOTRequest<SetMotionDetectEnableRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetMotionDetectSensitivityResponse> setMotionDetectSensitivity(IOTRequest<SetMotionDetectSensitivityRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetNightVisionModeResponse> setNightVisionMode(IOTRequest<SetNightVisionModeRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetOSDLogoEnableResponse> setOSDLogoEnable(IOTRequest<SetOSDLogoEnableRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetOSDTimeEnableResponse> setOSDTimeEnable(IOTRequest<SetOSDTimeEnableRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetPersonDetectAreaResponse> setPersonDetectArea(IOTRequest<SetPersonDetectAreaRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetPowerFrequencyResponse> setPowerFrequency(IOTRequest<SetPowerFrequencyRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetPowerSaveModeResponse> setPowerSaveMode(IOTRequest<SetPowerSaveModeRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetPrepareRTCSessionResponse> setPrepareRTCSession(IOTRequest<SetPrepareRTCSessionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetPrepareRelayResponse> setPrepareRelay(IOTRequest<SetPrepareRelayRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetQuickResponseOffResponse> setQuickResponseOff(IOTRequest<SetQuickResponseOffRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetQuickResponseStateResponse> setQuickResponseState(IOTRequest<SetQuickResponseStateRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetRTCSessionStatusResponse> setRTCSessionStatus(IOTRequest<SetRTCSessionStatusRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetScheduleResponse> setSchedule(IOTRequest<SetScheduleRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetSensitivityLevelResponse> setSensitivityLevel(IOTRequest<SetSensitivityLevelRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.siren.AbstractSiren, com.tplinkra.iot.devices.siren.Siren
    public IOTResponse<SetSirenConfigResponse> setSirenConfig(IOTRequest<SetSirenConfigRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.siren.AbstractSiren, com.tplinkra.iot.devices.siren.Siren
    public IOTResponse<SetSirenStateResponse> setSirenState(IOTRequest<SetSirenStateRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetSoundDetectEnableResponse> setSoundDetectEnable(IOTRequest<SetSoundDetectEnableRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetSoundDetectSensitivityResponse> setSoundDetectSensitivity(IOTRequest<SetSoundDetectSensitivityRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.siren.AbstractSiren, com.tplinkra.iot.devices.siren.Siren
    public IOTResponse<SetSirenStateWithDurationResponse> setStateWithDuration(IOTRequest<SetSirenStateWithDurationRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetUpnpCommStatusResponse> setUpnpCommStatus(IOTRequest<SetUpnpCommStatusRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetUpnpInfoResponse> setUpnpInfo(IOTRequest<SetUpnpInfoRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetVideoChannelQualityResponse> setVideoChannelQuality(IOTRequest<SetVideoChannelQualityRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetVideoLDCAttributeResponse> setVideoLDCAttribute(IOTRequest<SetVideoLDCAttributeRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetVideoResolutionResponse> setVideoResolution(IOTRequest<SetVideoResolutionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetVideoRotationDegreeResponse> setVideoRotationDegree(IOTRequest<SetVideoRotationDegreeRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<StartWiFiScanResponse> startWiFiScan(IOTRequest<StartWiFiScanRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<UpdateScheduledEventResponse> updateScheduledEvent(IOTRequest<UpdateScheduledEventRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }
}
