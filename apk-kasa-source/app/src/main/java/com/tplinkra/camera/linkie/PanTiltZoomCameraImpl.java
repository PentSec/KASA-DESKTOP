package com.tplinkra.camera.linkie;

import com.tplinkra.camera.linkie.api.LinkieCameraCommand;
import com.tplinkra.camera.linkie.api.LinkieCameraUtils;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.camera.AbstractCamera;
import com.tplinkra.iot.devices.camera.AbstractPanTiltZoomCamera;
import com.tplinkra.iot.devices.camera.impl.AddPresetRequest;
import com.tplinkra.iot.devices.camera.impl.AddPresetResponse;
import com.tplinkra.iot.devices.camera.impl.DeletePresetRequest;
import com.tplinkra.iot.devices.camera.impl.DeletePresetResponse;
import com.tplinkra.iot.devices.camera.impl.EditPresetRequest;
import com.tplinkra.iot.devices.camera.impl.EditPresetResponse;
import com.tplinkra.iot.devices.camera.impl.GetAllPersonDetectAreaRequest;
import com.tplinkra.iot.devices.camera.impl.GetAllPersonDetectAreaResponse;
import com.tplinkra.iot.devices.camera.impl.GetAllPresetRequest;
import com.tplinkra.iot.devices.camera.impl.GetAllPresetResponse;
import com.tplinkra.iot.devices.camera.impl.GetClipAudioEnableRequest;
import com.tplinkra.iot.devices.camera.impl.GetClipAudioEnableResponse;
import com.tplinkra.iot.devices.camera.impl.GetConnectStatusRequest;
import com.tplinkra.iot.devices.camera.impl.GetConnectStatusResponse;
import com.tplinkra.iot.devices.camera.impl.GetCurrentPositionRequest;
import com.tplinkra.iot.devices.camera.impl.GetCurrentPositionResponse;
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
import com.tplinkra.iot.devices.camera.impl.GetPanTiltMotionTrackingEnabledRequest;
import com.tplinkra.iot.devices.camera.impl.GetPanTiltMotionTrackingEnabledResponse;
import com.tplinkra.iot.devices.camera.impl.GetPatrolIsEnableRequest;
import com.tplinkra.iot.devices.camera.impl.GetPatrolIsEnableResponse;
import com.tplinkra.iot.devices.camera.impl.GetPersonDetectAreaRequest;
import com.tplinkra.iot.devices.camera.impl.GetPersonDetectAreaResponse;
import com.tplinkra.iot.devices.camera.impl.GetPowerFrequencyRequest;
import com.tplinkra.iot.devices.camera.impl.GetPowerFrequencyResponse;
import com.tplinkra.iot.devices.camera.impl.GetPowerSaveModeRequest;
import com.tplinkra.iot.devices.camera.impl.GetPowerSaveModeResponse;
import com.tplinkra.iot.devices.camera.impl.GetPreviewSnapshotRequest;
import com.tplinkra.iot.devices.camera.impl.GetPreviewSnapshotResponse;
import com.tplinkra.iot.devices.camera.impl.GetPtzRectifyStateRequest;
import com.tplinkra.iot.devices.camera.impl.GetPtzRectifyStateResponse;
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
import com.tplinkra.iot.devices.camera.impl.MoveToPositionRequest;
import com.tplinkra.iot.devices.camera.impl.MoveToPositionResponse;
import com.tplinkra.iot.devices.camera.impl.PresetAttribute;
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
import com.tplinkra.iot.devices.camera.impl.SetMotorRectifyRequest;
import com.tplinkra.iot.devices.camera.impl.SetMotorRectifyResponse;
import com.tplinkra.iot.devices.camera.impl.SetNightVisionModeRequest;
import com.tplinkra.iot.devices.camera.impl.SetNightVisionModeResponse;
import com.tplinkra.iot.devices.camera.impl.SetOSDLogoEnableRequest;
import com.tplinkra.iot.devices.camera.impl.SetOSDLogoEnableResponse;
import com.tplinkra.iot.devices.camera.impl.SetOSDTimeEnableRequest;
import com.tplinkra.iot.devices.camera.impl.SetOSDTimeEnableResponse;
import com.tplinkra.iot.devices.camera.impl.SetPanTiltMotionTrackingEnabledRequest;
import com.tplinkra.iot.devices.camera.impl.SetPanTiltMotionTrackingEnabledResponse;
import com.tplinkra.iot.devices.camera.impl.SetPatrolIsEnableRequest;
import com.tplinkra.iot.devices.camera.impl.SetPatrolIsEnableResponse;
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
import com.tplinkra.iot.devices.camera.impl.SetRunToPresetRequest;
import com.tplinkra.iot.devices.camera.impl.SetRunToPresetResponse;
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
import com.tplinkra.iot.devices.camera.impl.StartMovingDeviceRequest;
import com.tplinkra.iot.devices.camera.impl.StartMovingDeviceResponse;
import com.tplinkra.iot.devices.camera.impl.StopMovingDeviceRequest;
import com.tplinkra.iot.devices.camera.impl.StopMovingDeviceResponse;
import com.tplinkra.iot.devices.common.AddDndRuleRequest;
import com.tplinkra.iot.devices.common.CreateScheduledEventRequest;
import com.tplinkra.iot.devices.common.CreateScheduledEventResponse;
import com.tplinkra.iot.devices.common.DeleteAllScheduledEventsRequest;
import com.tplinkra.iot.devices.common.DeleteAllScheduledEventsResponse;
import com.tplinkra.iot.devices.common.DeleteDndRuleRequest;
import com.tplinkra.iot.devices.common.DeleteScheduledEventRequest;
import com.tplinkra.iot.devices.common.DeleteScheduledEventResponse;
import com.tplinkra.iot.devices.common.DeviceCategory;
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
import com.tplinkra.iot.exceptions.InvalidRequestException;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.tpcommon.tpclient.TPDeviceResponse;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.lang.b;

/* JADX INFO: loaded from: classes7.dex */
public class PanTiltZoomCameraImpl extends AbstractPanTiltZoomCamera {
    private LinkieCamera linkieCamera;
    private SDKLogger logger;

    public PanTiltZoomCameraImpl(MessageBroker messageBroker) {
        super(messageBroker);
        this.logger = SDKLogger.v(PanTiltZoomCameraImpl.class);
        this.linkieCamera = new LinkieCamera(messageBroker);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<CreateScheduledEventResponse> addDndRule(IOTRequest<AddDndRuleRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractPanTiltZoomCamera, com.tplinkra.iot.devices.camera.PanTiltZoomCamera
    public IOTResponse<AddPresetResponse> addPreset(IOTRequest<AddPresetRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            LinkieCameraCommand linkieCameraCommandNewPanTiltZoomControlCommand = LinkieCameraUtils.newPanTiltZoomControlCommand(LinkieCameraCommand.PanTiltZoomControl.AddPreset.class);
            AddPresetRequest addPresetRequest = (AddPresetRequest) iOTRequest.getData();
            if (addPresetRequest != null) {
                linkieCameraCommandNewPanTiltZoomControlCommand.panTiltZoomControl.add_preset.index = addPresetRequest.getIndex();
                linkieCameraCommandNewPanTiltZoomControlCommand.panTiltZoomControl.add_preset.name = addPresetRequest.getName();
                linkieCameraCommandNewPanTiltZoomControlCommand.panTiltZoomControl.add_preset.wait_time = addPresetRequest.getWaitTime();
            }
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewPanTiltZoomControlCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<AddPresetResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.panTiltZoomControl.add_preset : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            AddPresetResponse addPresetResponse = new AddPresetResponse();
            PresetAttribute presetAttribute = new PresetAttribute();
            presetAttribute.setIndex(addPresetRequest.getIndex());
            presetAttribute.setApiServerURL(response.panTiltZoomControl.add_preset.api_srv_url);
            presetAttribute.setPath(response.panTiltZoomControl.add_preset.path);
            addPresetResponse.setPresetAttribute(presetAttribute);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, addPresetResponse);
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<CreateScheduledEventResponse> createScheduledEvent(IOTRequest<CreateScheduledEventRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<DeleteAllScheduledEventsResponse> deleteAllScheduledEvents(IOTRequest<DeleteAllScheduledEventsRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<DeleteScheduledEventResponse> deleteDndRule(IOTRequest<DeleteDndRuleRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractPanTiltZoomCamera, com.tplinkra.iot.devices.camera.PanTiltZoomCamera
    public IOTResponse<DeletePresetResponse> deletePreset(IOTRequest<DeletePresetRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            LinkieCameraCommand linkieCameraCommandNewPanTiltZoomControlCommand = LinkieCameraUtils.newPanTiltZoomControlCommand(LinkieCameraCommand.PanTiltZoomControl.DeletePreset.class);
            DeletePresetRequest deletePresetRequest = (DeletePresetRequest) iOTRequest.getData();
            if (deletePresetRequest != null) {
                linkieCameraCommandNewPanTiltZoomControlCommand.panTiltZoomControl.delete_preset.index = deletePresetRequest.getIndex();
            }
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewPanTiltZoomControlCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<DeletePresetResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.panTiltZoomControl.delete_preset : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new DeletePresetResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<DeleteScheduledEventResponse> deleteScheduledEvent(IOTRequest<DeleteScheduledEventRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<UpdateScheduledEventResponse> editDndRule(IOTRequest<EditDndRuleRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractPanTiltZoomCamera, com.tplinkra.iot.devices.camera.PanTiltZoomCamera
    public IOTResponse<EditPresetResponse> editPreset(IOTRequest<EditPresetRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            LinkieCameraCommand linkieCameraCommandNewPanTiltZoomControlCommand = LinkieCameraUtils.newPanTiltZoomControlCommand(LinkieCameraCommand.PanTiltZoomControl.EditPreset.class);
            EditPresetRequest editPresetRequest = (EditPresetRequest) iOTRequest.getData();
            if (editPresetRequest != null) {
                linkieCameraCommandNewPanTiltZoomControlCommand.panTiltZoomControl.edit_preset.index = editPresetRequest.getIndex();
                linkieCameraCommandNewPanTiltZoomControlCommand.panTiltZoomControl.edit_preset.name = editPresetRequest.getName();
                linkieCameraCommandNewPanTiltZoomControlCommand.panTiltZoomControl.edit_preset.wait_time = editPresetRequest.getWaitTime();
            }
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewPanTiltZoomControlCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<EditPresetResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.panTiltZoomControl.edit_preset : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new EditPresetResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractPanTiltZoomCamera, com.tplinkra.iot.devices.camera.PanTiltZoomCamera
    public IOTResponse<GetAllPersonDetectAreaResponse> getAllPersonDetectArea(IOTRequest<GetAllPersonDetectAreaRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractPanTiltZoomCamera, com.tplinkra.iot.devices.camera.PanTiltZoomCamera
    public IOTResponse<GetAllPresetResponse> getAllPreset(IOTRequest<GetAllPresetRequest> iOTRequest) {
        List<LinkieCameraCommand.PanTiltZoomControl.PresetAttr> list;
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newPanTiltZoomControlCommand(LinkieCameraCommand.PanTiltZoomControl.GetAllPreset.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetAllPresetResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.panTiltZoomControl.get_all_preset : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetAllPresetResponse getAllPresetResponse = new GetAllPresetResponse();
            ArrayList arrayList = new ArrayList();
            LinkieCameraCommand.PanTiltZoomControl.GetAllPreset getAllPreset = response.panTiltZoomControl.get_all_preset;
            if (getAllPreset != null && (list = getAllPreset.preset_attr) != null && !list.isEmpty()) {
                for (LinkieCameraCommand.PanTiltZoomControl.PresetAttr presetAttr : getAllPreset.preset_attr) {
                    PresetAttribute presetAttribute = new PresetAttribute();
                    presetAttribute.setIndex(Integer.valueOf(presetAttr.index));
                    presetAttribute.setName(presetAttr.name);
                    presetAttribute.setWaitTime(presetAttr.wait_time);
                    presetAttribute.setApiServerURL(presetAttr.api_srv_url);
                    presetAttribute.setPath(presetAttr.path);
                    arrayList.add(presetAttribute);
                }
            }
            getAllPresetResponse.setListing(arrayList);
            getAllPresetResponse.setMaximum(getAllPreset.maximum);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getAllPresetResponse);
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetBatteryStatusResponse> getBatteryStatus(IOTRequest<GetBatteryStatusRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetButtonLedResponse> getButtonLed(IOTRequest<GetButtonLedRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetClipAudioEnableResponse> getClipAudioEnable(IOTRequest<GetClipAudioEnableRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetConnectStatusResponse> getConnectStatus(IOTRequest<GetConnectStatusRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractPanTiltZoomCamera, com.tplinkra.iot.devices.camera.PanTiltZoomCamera
    public IOTResponse<GetCurrentPositionResponse> getCurrentPosition(IOTRequest<GetCurrentPositionRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newPanTiltZoomControlCommand(LinkieCameraCommand.PanTiltZoomControl.GetCurrentPosition.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetCurrentPositionResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.panTiltZoomControl.get_position : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetCurrentPositionResponse getCurrentPositionResponse = new GetCurrentPositionResponse();
            getCurrentPositionResponse.setxPosition(response.panTiltZoomControl.get_position.f72173x);
            getCurrentPositionResponse.setyPosition(response.panTiltZoomControl.get_position.f72174y);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getCurrentPositionResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetDayNightModeResponse> getDayNightMode(IOTRequest<GetDayNightModeRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetDeliveryEmailStatusResponse> getDeliveryEmailStatus(IOTRequest<GetDeliveryEmailStatusRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetDeliveryVideoClipEnableResponse> getDeliveryVideoClipEnable(IOTRequest<GetDeliveryVideoClipEnableRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.SmartDevice
    public DeviceCategory getDeviceCategory() {
        return DeviceCategory.DEVICE_CAMERA;
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.Discoverable
    public DeviceContext getDeviceContext(String str) {
        return this.linkieCamera.getDeviceContext(str);
    }

    @Override // com.tplinkra.iot.devices.SmartDevice
    public String getDeviceType() {
        return DeviceRegistry.IOT_CAMERA;
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetDndEnableResponse> getDndEnable(IOTRequest<GetDndEnableRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetScheduleResponse> getDndRules(IOTRequest<GetDndRulesRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetDoorbellCameraSettingsResponse> getDoorbellCameraSettings(IOTRequest<GetDoorbellCameraSettingsRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetEnableResponse> getEnable(IOTRequest<GetEnableRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetForceLampStateResponse> getForceLampState(IOTRequest<GetForceLampStateRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetForceLampTimeResponse> getForceLampTime(IOTRequest<GetForceLampStateRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetLampStatusResponse> getLampStatus(IOTRequest<GetLampStatusRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetLedResponse> getLed(IOTRequest<GetLedRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetMicConfigResponse> getMicConfig(IOTRequest<GetMicConfigRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetMinTriggerTimeResponse> getMinTriggerTime(IOTRequest<GetMinTriggerTimeRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetMotionDetectAreaResponse> getMotionDetectArea(IOTRequest<GetMotionDetectAreaRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            GetMotionDetectAreaRequest getMotionDetectAreaRequest = (GetMotionDetectAreaRequest) iOTRequest.getData();
            LinkieCameraCommand linkieCameraCommandNewMotionDetectCommand = LinkieCameraUtils.newMotionDetectCommand(LinkieCameraCommand.MotionDetect.GetDetectArea.class);
            if (linkieCameraCommandNewMotionDetectCommand != null && getMotionDetectAreaRequest.getViewPointIndex() != null) {
                linkieCameraCommandNewMotionDetectCommand.motionDetect.get_detect_area.viewpoint = getMotionDetectAreaRequest.getViewPointIndex();
            }
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewMotionDetectCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetMotionDetectAreaResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.motionDetect.get_detect_area : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetMotionDetectAreaResponse getMotionDetectAreaResponse = new GetMotionDetectAreaResponse();
            getMotionDetectAreaResponse.setDetectAreaList(response.motionDetect.get_detect_area.area);
            getMotionDetectAreaResponse.setMax(response.motionDetect.get_detect_area.max);
            getMotionDetectAreaResponse.setViewPointIndex(response.motionDetect.get_detect_area.viewpoint);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getMotionDetectAreaResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetMotionDetectEnableResponse> getMotionDetectEnable(IOTRequest<GetMotionDetectEnableRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetMotionDetectSensitivityResponse> getMotionDetectSensitivity(IOTRequest<GetMotionDetectSensitivityRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetMultiCameraSettingResponse> getMultiCameraSetting(IOTRequest<GetMultiCameraSettingRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetNightVisionMotionSettingResponse> getNightVisionAndMotionSetting(IOTRequest<GetNightVisionMotionSettingRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetNightVisionModeResponse> getNightVisionMode(IOTRequest<GetNightVisionModeRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetOSDLogoEnableResponse> getOSDLogoEnable(IOTRequest<GetOSDLogoEnableRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetOSDTimeEnableResponse> getOSDTimeEnable(IOTRequest<GetOSDTimeEnableRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetDoorbellCameraSettingsResponse> getOutdoorCameraSettings(IOTRequest<GetOutdoorCameraSettingsRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractPanTiltZoomCamera, com.tplinkra.iot.devices.camera.PanTiltZoomCamera
    public IOTResponse<GetPanTiltMotionTrackingEnabledResponse> getPanTiltMotionTrackingEnabled(IOTRequest<GetPanTiltMotionTrackingEnabledRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newPanTiltZoomControlCommand(LinkieCameraCommand.PanTiltZoomControl.GetPanTiltMotionTrackingEnable.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetPanTiltMotionTrackingEnabledResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.panTiltZoomControl.get_ptz_tracking_is_enable : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetPanTiltMotionTrackingEnabledResponse getPanTiltMotionTrackingEnabledResponse = new GetPanTiltMotionTrackingEnabledResponse();
            String str = response.panTiltZoomControl.get_ptz_tracking_is_enable.value;
            if (!TextUtils.a(str)) {
                getPanTiltMotionTrackingEnabledResponse.setEnabled(Boolean.valueOf(str.equals("on")));
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getPanTiltMotionTrackingEnabledResponse);
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractPanTiltZoomCamera, com.tplinkra.iot.devices.camera.PanTiltZoomCamera
    public IOTResponse<GetPatrolIsEnableResponse> getPatrolIsEnable(IOTRequest<GetPatrolIsEnableRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newPanTiltZoomControlCommand(LinkieCameraCommand.PanTiltZoomControl.GetPatrolIsEnable.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetPatrolIsEnableResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.panTiltZoomControl.get_patrol_is_enable : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetPatrolIsEnableResponse getPatrolIsEnableResponse = new GetPatrolIsEnableResponse();
            String str = response.panTiltZoomControl.get_patrol_is_enable.value;
            if (!TextUtils.a(str)) {
                getPatrolIsEnableResponse.setEnable(Boolean.valueOf(str.equals("on")));
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getPatrolIsEnableResponse);
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetPersonDetectAreaResponse> getPersonDetectArea(IOTRequest<GetPersonDetectAreaRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            GetPersonDetectAreaRequest getPersonDetectAreaRequest = (GetPersonDetectAreaRequest) iOTRequest.getData();
            LinkieCameraCommand linkieCameraCommandNewPersonDetectCommand = LinkieCameraUtils.newPersonDetectCommand(LinkieCameraCommand.Intelligence.GetPersonDetectionArea.class);
            if (linkieCameraCommandNewPersonDetectCommand != null && getPersonDetectAreaRequest.getViewPointIndex() != null) {
                linkieCameraCommandNewPersonDetectCommand.intelligence.get_pd_area.viewpoint = getPersonDetectAreaRequest.getViewPointIndex();
            }
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewPersonDetectCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetPersonDetectAreaResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.intelligence.get_pd_area : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetPersonDetectAreaResponse getPersonDetectAreaResponse = new GetPersonDetectAreaResponse();
            getPersonDetectAreaResponse.setDetectAreaList(response.intelligence.get_pd_area.area);
            getPersonDetectAreaResponse.setMax(response.intelligence.get_pd_area.max);
            getPersonDetectAreaResponse.setViewPointIndex(response.intelligence.get_pd_area.viewpoint);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getPersonDetectAreaResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetPowerFrequencyResponse> getPowerFrequency(IOTRequest<GetPowerFrequencyRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetPowerSaveModeResponse> getPowerSaveMode(IOTRequest<GetPowerSaveModeRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetPreviewSnapshotResponse> getPreviewSnapshot(IOTRequest<GetPreviewSnapshotRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractPanTiltZoomCamera, com.tplinkra.iot.devices.camera.PanTiltZoomCamera
    public IOTResponse<GetPtzRectifyStateResponse> getPtzRectifyState(IOTRequest<GetPtzRectifyStateRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newPanTiltZoomControlCommand(LinkieCameraCommand.PanTiltZoomControl.GetPtzRectifyState.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetPtzRectifyStateResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.panTiltZoomControl.get_ptz_rectify_state : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetPtzRectifyStateResponse getPtzRectifyStateResponse = new GetPtzRectifyStateResponse();
            getPtzRectifyStateResponse.setRectifyStatus(response.panTiltZoomControl.get_ptz_rectify_state.value);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getPtzRectifyStateResponse);
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetPubIPResponse> getPubIP(IOTRequest<GetPubIPRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetQuickResponseListResponse> getQuickResponseList(IOTRequest<GetQuickResponseListRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetScheduleResponse> getSchedule(IOTRequest<GetScheduleRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetSensitivityLevelResponse> getSensitivityLevel(IOTRequest<GetSensitivityLevelRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.siren.AbstractSiren, com.tplinkra.iot.devices.siren.Siren
    public IOTResponse<GetSirenConfigResponse> getSirenConfig(IOTRequest<GetSirenConfigRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.siren.AbstractSiren, com.tplinkra.iot.devices.siren.Siren
    public IOTResponse<GetSirenStateResponse> getSirenState(IOTRequest<GetSirenStateRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetSoundDetectEnableResponse> getSoundDetectEnable(IOTRequest<GetSoundDetectEnableRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetSoundDetectSensitivityResponse> getSoundDetectSensitivity(IOTRequest<GetSoundDetectSensitivityRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetUpnpCommStatusResponse> getUpnpCommStatus(IOTRequest<GetUpnpCommStatusRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetUpnpInfoResponse> getUpnpInfo(IOTRequest<GetUpnpInfoRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetUpnpStatusResponse> getUpnpStatus(IOTRequest<GetUpnpStatusRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetVideoChannelQualityResponse> getVideoChannelQuality(IOTRequest<GetVideoChannelQualityRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetVideoLDCAttributeResponse> getVideoLDCAttribute(IOTRequest<GetVideoLDCAttributeRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetVideoResolutionResponse> getVideoResolution(IOTRequest<GetVideoResolutionRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetVideoRotationDegreeResponse> getVideoRotationDegree(IOTRequest<GetVideoRotationDegreeRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.tplinkra.iot.devices.camera.AbstractPanTiltZoomCamera, com.tplinkra.iot.devices.siren.AbstractSiren, com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.Base
    public IOTResponse invoke(IOTRequest iOTRequest) {
        if (!isValidRequest(iOTRequest)) {
            return iOTRequest.clone(new InvalidRequestException("Mandatory parameter missing: method"));
        }
        String method = iOTRequest.getMethod();
        method.hashCode();
        byte b11 = -1;
        switch (method.hashCode()) {
            case -2104645771:
                if (method.equals(AbstractPanTiltZoomCamera.moveToPosition)) {
                    b11 = 0;
                }
                break;
            case -1774942023:
                if (method.equals(AbstractPanTiltZoomCamera.getPtzRectifyState)) {
                    b11 = 1;
                }
                break;
            case -1757019252:
                if (method.equals(AbstractPanTiltZoomCamera.getCurrentPosition)) {
                    b11 = 2;
                }
                break;
            case -1380191453:
                if (method.equals(AbstractPanTiltZoomCamera.setRunToPreset)) {
                    b11 = 3;
                }
                break;
            case -865251672:
                if (method.equals(AbstractCamera.setMotionDetectArea)) {
                    b11 = 4;
                }
                break;
            case -848156566:
                if (method.equals("deletePreset")) {
                    b11 = 5;
                }
                break;
            case -714844730:
                if (method.equals(AbstractPanTiltZoomCamera.startMovingDevice)) {
                    b11 = 6;
                }
                break;
            case -671688069:
                if (method.equals(AbstractCamera.getPersonDetectArea)) {
                    b11 = 7;
                }
                break;
            case -529187542:
                if (method.equals(AbstractPanTiltZoomCamera.getAllPreset)) {
                    b11 = 8;
                }
                break;
            case -87258400:
                if (method.equals(AbstractPanTiltZoomCamera.addPreset)) {
                    b11 = 9;
                }
                break;
            case 52898150:
                if (method.equals(AbstractPanTiltZoomCamera.stopMovingDevice)) {
                    b11 = 10;
                }
                break;
            case 149276347:
                if (method.equals(AbstractPanTiltZoomCamera.setPatrolIsEnable)) {
                    b11 = 11;
                }
                break;
            case 678476188:
                if (method.equals(AbstractCamera.getMotionDetectArea)) {
                    b11 = 12;
                }
                break;
            case 953592720:
                if (method.equals(AbstractPanTiltZoomCamera.getAllPersonDetectArea)) {
                    b11 = 13;
                }
                break;
            case 1089429167:
                if (method.equals(AbstractPanTiltZoomCamera.getPatrolIsEnable)) {
                    b11 = 14;
                }
                break;
            case 1308864997:
                if (method.equals(AbstractPanTiltZoomCamera.setMotorRectify)) {
                    b11 = BinaryMemcacheOpcodes.PREPEND;
                }
                break;
            case 1851592073:
                if (method.equals(AbstractPanTiltZoomCamera.editPreset)) {
                    b11 = 16;
                }
                break;
            case 1878599324:
                if (method.equals(AbstractPanTiltZoomCamera.setPanTiltMotionTrackingEnabled)) {
                    b11 = 17;
                }
                break;
            case 1963967376:
                if (method.equals(AbstractPanTiltZoomCamera.getPanTiltMotionTrackingEnabled)) {
                    b11 = BinaryMemcacheOpcodes.ADDQ;
                }
                break;
            case 2079551367:
                if (method.equals(AbstractCamera.setPersonDetectArea)) {
                    b11 = BinaryMemcacheOpcodes.REPLACEQ;
                }
                break;
        }
        switch (b11) {
            case 0:
                return moveToPosition(iOTRequest);
            case 1:
                return getPtzRectifyState(iOTRequest);
            case 2:
                return getCurrentPosition(iOTRequest);
            case 3:
                return setRunToPreset(iOTRequest);
            case 4:
                return setMotionDetectArea(iOTRequest);
            case 5:
                return deletePreset(iOTRequest);
            case 6:
                return startMovingDevice(iOTRequest);
            case 7:
                return getPersonDetectArea(iOTRequest);
            case 8:
                return getAllPreset(iOTRequest);
            case 9:
                return addPreset(iOTRequest);
            case 10:
                return stopMovingDevice(iOTRequest);
            case 11:
                return setPatrolIsEnable(iOTRequest);
            case 12:
                return getMotionDetectArea(iOTRequest);
            case 13:
                return getAllPersonDetectArea(iOTRequest);
            case 14:
                return getPatrolIsEnable(iOTRequest);
            case 15:
                return setMotorRectify(iOTRequest);
            case 16:
                return editPreset(iOTRequest);
            case 17:
                return setPanTiltMotionTrackingEnabled(iOTRequest);
            case 18:
                return getPanTiltMotionTrackingEnabled(iOTRequest);
            case 19:
                return setPersonDetectArea(iOTRequest);
            default:
                return this.linkieCamera.invoke(iOTRequest);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractPanTiltZoomCamera, com.tplinkra.iot.devices.camera.PanTiltZoomCamera
    public IOTResponse<MoveToPositionResponse> moveToPosition(IOTRequest<MoveToPositionRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            MoveToPositionRequest moveToPositionRequest = (MoveToPositionRequest) iOTRequest.getData();
            LinkieCameraCommand linkieCameraCommandNewPanTiltZoomControlCommand = LinkieCameraUtils.newPanTiltZoomControlCommand(LinkieCameraCommand.PanTiltZoomControl.MoveToPosition.class);
            linkieCameraCommandNewPanTiltZoomControlCommand.panTiltZoomControl.set_target.f72175x = moveToPositionRequest.getxPosition();
            linkieCameraCommandNewPanTiltZoomControlCommand.panTiltZoomControl.set_target.f72176y = moveToPositionRequest.getyPosition();
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewPanTiltZoomControlCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<MoveToPositionResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.panTiltZoomControl.set_target : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new MoveToPositionResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetButtonLedResponse> setButtonLed(IOTRequest<SetButtonLedRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetCameraHomeAwaySettingsFirstResponse> setCameraHomeAwayFirstSettings(IOTRequest<SetCameraHomeAwaySettingsFirstRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetCameraHomeAwaySettingsSecondResponse> setCameraHomeAwaySecondSettings(IOTRequest<SetCameraHomeAwaySettingsSecondRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetChimeResponse> setChime(IOTRequest<SetChimeRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetClipAudioEnableResponse> setClipAudioEnable(IOTRequest<SetClipAudioEnableRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetDayNightModeResponse> setDayNightMode(IOTRequest<SetDayNightModeRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetDeliveryEmailStatusResponse> setDeliveryEmailStatus(IOTRequest<SetDeliveryEmailStatusRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetDeliveryVideoClipEnableResponse> setDeliveryVideoClipEnable(IOTRequest<SetDeliveryVideoClipEnableRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetDndEnableResponse> setDndEnable(IOTRequest<SetDndEnableRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetEnableResponse> setEnable(IOTRequest<SetEnableRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetForceLampStateResponse> setForceLampState(IOTRequest<SetForceLampStateRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetForceLampTimeResponse> setForceLampTime(IOTRequest<SetForceLampTimeRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetFrameTypeResponse> setFrameType(IOTRequest<SetFrameTypeRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetLedResponse> setLed(IOTRequest<SetLedRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetLocalPasswordResponse> setLocalPassword(IOTRequest<SetLocalPasswordRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetMicConfigResponse> setMicConfig(IOTRequest<SetMicConfigRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetMinTriggerTimeResponse> setMinTriggerTime(IOTRequest<SetMinTriggerTimeRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetMotionDetectAreaResponse> setMotionDetectArea(IOTRequest<SetMotionDetectAreaRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetMotionDetectAreaRequest setMotionDetectAreaRequest = (SetMotionDetectAreaRequest) iOTRequest.getData();
            LinkieCameraCommand linkieCameraCommandNewMotionDetectCommand = LinkieCameraUtils.newMotionDetectCommand(LinkieCameraCommand.MotionDetect.SetDetectArea.class);
            if (linkieCameraCommandNewMotionDetectCommand != null && setMotionDetectAreaRequest.getDetectAreaList() != null) {
                linkieCameraCommandNewMotionDetectCommand.motionDetect.set_detect_area.area = new ArrayList(setMotionDetectAreaRequest.getDetectAreaList());
                linkieCameraCommandNewMotionDetectCommand.motionDetect.set_detect_area.viewpoint = setMotionDetectAreaRequest.getViewPointIndex();
            }
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewMotionDetectCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetMotionDetectAreaResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.motionDetect.set_detect_area : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetMotionDetectAreaResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetMotionDetectEnableResponse> setMotionDetectEnable(IOTRequest<SetMotionDetectEnableRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetMotionDetectSensitivityResponse> setMotionDetectSensitivity(IOTRequest<SetMotionDetectSensitivityRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractPanTiltZoomCamera, com.tplinkra.iot.devices.camera.PanTiltZoomCamera
    public IOTResponse<SetMotorRectifyResponse> setMotorRectify(IOTRequest<SetMotorRectifyRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newPanTiltZoomControlCommand(LinkieCameraCommand.PanTiltZoomControl.SetMotorRectify.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetMotorRectifyResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.panTiltZoomControl.set_motor_rectify : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetMotorRectifyResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetNightVisionModeResponse> setNightVisionMode(IOTRequest<SetNightVisionModeRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetOSDLogoEnableResponse> setOSDLogoEnable(IOTRequest<SetOSDLogoEnableRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetOSDTimeEnableResponse> setOSDTimeEnable(IOTRequest<SetOSDTimeEnableRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractPanTiltZoomCamera, com.tplinkra.iot.devices.camera.PanTiltZoomCamera
    public IOTResponse<SetPanTiltMotionTrackingEnabledResponse> setPanTiltMotionTrackingEnabled(IOTRequest<SetPanTiltMotionTrackingEnabledRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            LinkieCameraCommand linkieCameraCommandNewPanTiltZoomControlCommand = LinkieCameraUtils.newPanTiltZoomControlCommand(LinkieCameraCommand.PanTiltZoomControl.SetPanTiltMotionTrackingEnable.class);
            SetPanTiltMotionTrackingEnabledRequest setPanTiltMotionTrackingEnabledRequest = (SetPanTiltMotionTrackingEnabledRequest) iOTRequest.getData();
            if (setPanTiltMotionTrackingEnabledRequest != null && setPanTiltMotionTrackingEnabledRequest.getEnable() != null) {
                linkieCameraCommandNewPanTiltZoomControlCommand.panTiltZoomControl.set_ptz_tracking_is_enable.value = b.d(setPanTiltMotionTrackingEnabledRequest.getEnable()) ? "on" : "off";
            }
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewPanTiltZoomControlCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetPanTiltMotionTrackingEnabledResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.panTiltZoomControl.set_ptz_tracking_is_enable : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetPanTiltMotionTrackingEnabledResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractPanTiltZoomCamera, com.tplinkra.iot.devices.camera.PanTiltZoomCamera
    public IOTResponse<SetPatrolIsEnableResponse> setPatrolIsEnable(IOTRequest<SetPatrolIsEnableRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            LinkieCameraCommand linkieCameraCommandNewPanTiltZoomControlCommand = LinkieCameraUtils.newPanTiltZoomControlCommand(LinkieCameraCommand.PanTiltZoomControl.SetPatrolIsEnable.class);
            SetPatrolIsEnableRequest setPatrolIsEnableRequest = (SetPatrolIsEnableRequest) iOTRequest.getData();
            if (setPatrolIsEnableRequest != null && setPatrolIsEnableRequest.getEnable() != null) {
                linkieCameraCommandNewPanTiltZoomControlCommand.panTiltZoomControl.set_patrol_is_enable.value = b.d(setPatrolIsEnableRequest.getEnable()) ? "on" : "off";
            }
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewPanTiltZoomControlCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetPatrolIsEnableResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.panTiltZoomControl.set_patrol_is_enable : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetPatrolIsEnableResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetPersonDetectAreaResponse> setPersonDetectArea(IOTRequest<SetPersonDetectAreaRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetPersonDetectAreaRequest setPersonDetectAreaRequest = (SetPersonDetectAreaRequest) iOTRequest.getData();
            LinkieCameraCommand linkieCameraCommandNewPersonDetectCommand = LinkieCameraUtils.newPersonDetectCommand(LinkieCameraCommand.Intelligence.SetPersonDetectionArea.class);
            if (linkieCameraCommandNewPersonDetectCommand != null && setPersonDetectAreaRequest.getDetectAreaList() != null) {
                linkieCameraCommandNewPersonDetectCommand.intelligence.set_pd_area.area = new ArrayList(setPersonDetectAreaRequest.getDetectAreaList());
                linkieCameraCommandNewPersonDetectCommand.intelligence.set_pd_area.viewpoint = setPersonDetectAreaRequest.getViewPointIndex();
            }
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewPersonDetectCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetPersonDetectAreaResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.intelligence.set_pd_area : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetPersonDetectAreaResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetPowerFrequencyResponse> setPowerFrequency(IOTRequest<SetPowerFrequencyRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetPowerSaveModeResponse> setPowerSaveMode(IOTRequest<SetPowerSaveModeRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetPrepareRTCSessionResponse> setPrepareRTCSession(IOTRequest<SetPrepareRTCSessionRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetPrepareRelayResponse> setPrepareRelay(IOTRequest<SetPrepareRelayRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetQuickResponseOffResponse> setQuickResponseOff(IOTRequest<SetQuickResponseOffRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetQuickResponseStateResponse> setQuickResponseState(IOTRequest<SetQuickResponseStateRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetRTCSessionStatusResponse> setRTCSessionStatus(IOTRequest<SetRTCSessionStatusRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractPanTiltZoomCamera, com.tplinkra.iot.devices.camera.PanTiltZoomCamera
    public IOTResponse<SetRunToPresetResponse> setRunToPreset(IOTRequest<SetRunToPresetRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            LinkieCameraCommand linkieCameraCommandNewPanTiltZoomControlCommand = LinkieCameraUtils.newPanTiltZoomControlCommand(LinkieCameraCommand.PanTiltZoomControl.SetRunToPreset.class);
            SetRunToPresetRequest setRunToPresetRequest = (SetRunToPresetRequest) iOTRequest.getData();
            if (setRunToPresetRequest != null) {
                linkieCameraCommandNewPanTiltZoomControlCommand.panTiltZoomControl.set_run_to_preset.index = setRunToPresetRequest.getIndex();
            }
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewPanTiltZoomControlCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetRunToPresetResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.panTiltZoomControl.set_run_to_preset : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetRunToPresetResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetScheduleResponse> setSchedule(IOTRequest<SetScheduleRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetSensitivityLevelResponse> setSensitivityLevel(IOTRequest<SetSensitivityLevelRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.siren.AbstractSiren, com.tplinkra.iot.devices.siren.Siren
    public IOTResponse<SetSirenConfigResponse> setSirenConfig(IOTRequest<SetSirenConfigRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.siren.AbstractSiren, com.tplinkra.iot.devices.siren.Siren
    public IOTResponse<SetSirenStateResponse> setSirenState(IOTRequest<SetSirenStateRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetSoundDetectEnableResponse> setSoundDetectEnable(IOTRequest<SetSoundDetectEnableRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetSoundDetectSensitivityResponse> setSoundDetectSensitivity(IOTRequest<SetSoundDetectSensitivityRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.siren.AbstractSiren, com.tplinkra.iot.devices.siren.Siren
    public IOTResponse<SetSirenStateWithDurationResponse> setStateWithDuration(IOTRequest<SetSirenStateWithDurationRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetUpnpCommStatusResponse> setUpnpCommStatus(IOTRequest<SetUpnpCommStatusRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetUpnpInfoResponse> setUpnpInfo(IOTRequest<SetUpnpInfoRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetVideoChannelQualityResponse> setVideoChannelQuality(IOTRequest<SetVideoChannelQualityRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetVideoLDCAttributeResponse> setVideoLDCAttribute(IOTRequest<SetVideoLDCAttributeRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetVideoResolutionResponse> setVideoResolution(IOTRequest<SetVideoResolutionRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetVideoRotationDegreeResponse> setVideoRotationDegree(IOTRequest<SetVideoRotationDegreeRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractPanTiltZoomCamera, com.tplinkra.iot.devices.camera.PanTiltZoomCamera
    public IOTResponse<StartMovingDeviceResponse> startMovingDevice(IOTRequest<StartMovingDeviceRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            LinkieCameraCommand linkieCameraCommandNewPanTiltZoomControlCommand = LinkieCameraUtils.newPanTiltZoomControlCommand(LinkieCameraCommand.PanTiltZoomControl.StartMovingDevice.class);
            StartMovingDeviceRequest startMovingDeviceRequest = (StartMovingDeviceRequest) iOTRequest.getData();
            if (startMovingDeviceRequest != null) {
                linkieCameraCommandNewPanTiltZoomControlCommand.panTiltZoomControl.set_move.direction = startMovingDeviceRequest.getControl().getDirection().getValue();
                linkieCameraCommandNewPanTiltZoomControlCommand.panTiltZoomControl.set_move.speed = startMovingDeviceRequest.getControl().getSpeed();
            }
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewPanTiltZoomControlCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<StartMovingDeviceResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.panTiltZoomControl.set_move : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new StartMovingDeviceResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<StartWiFiScanResponse> startWiFiScan(IOTRequest<StartWiFiScanRequest> iOTRequest) {
        return invoke(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractPanTiltZoomCamera, com.tplinkra.iot.devices.camera.PanTiltZoomCamera
    public IOTResponse<StopMovingDeviceResponse> stopMovingDevice(IOTRequest<StopMovingDeviceRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newPanTiltZoomControlCommand(LinkieCameraCommand.PanTiltZoomControl.StopMovingDevice.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<StopMovingDeviceResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.panTiltZoomControl.set_stop : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new StopMovingDeviceResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<UpdateScheduledEventResponse> updateScheduledEvent(IOTRequest<UpdateScheduledEventRequest> iOTRequest) {
        return invoke(iOTRequest);
    }
}
