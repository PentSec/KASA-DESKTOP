package com.tplinkra.camera.linkie;

import com.google.gson.e;
import com.google.gson.h;
import com.google.gson.j;
import com.tplinkra.camera.linkie.api.LinkieCameraCommand;
import com.tplinkra.camera.linkie.api.LinkieCameraFirmwareUpgradeAgent;
import com.tplinkra.camera.linkie.api.LinkieCameraUtils;
import com.tplinkra.common.exceptions.IOTRuntimeException;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.db.android.model.Device;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.SysInfoNewFeatureMode;
import com.tplinkra.iot.devices.camera.AbstractCamera;
import com.tplinkra.iot.devices.camera.DayNightMode;
import com.tplinkra.iot.devices.camera.ForceLampState;
import com.tplinkra.iot.devices.camera.NightVisionMode;
import com.tplinkra.iot.devices.camera.Sensitivity;
import com.tplinkra.iot.devices.camera.SpotlightTime;
import com.tplinkra.iot.devices.camera.VideoChannel;
import com.tplinkra.iot.devices.camera.VideoChannelResolution;
import com.tplinkra.iot.devices.camera.WIFIConnectStatus;
import com.tplinkra.iot.devices.camera.impl.CameraChargeMode;
import com.tplinkra.iot.devices.camera.impl.CameraDeviceState;
import com.tplinkra.iot.devices.camera.impl.CameraGetSystemInfoResponse;
import com.tplinkra.iot.devices.camera.impl.CameraPowerMode;
import com.tplinkra.iot.devices.camera.impl.CameraSwitchState;
import com.tplinkra.iot.devices.camera.impl.DoNotDisturbSwitchState;
import com.tplinkra.iot.devices.camera.impl.GetCVRStatusResponse;
import com.tplinkra.iot.devices.camera.impl.GetClipAudioEnableRequest;
import com.tplinkra.iot.devices.camera.impl.GetClipAudioEnableResponse;
import com.tplinkra.iot.devices.camera.impl.GetCloudStorageStatusResponse;
import com.tplinkra.iot.devices.camera.impl.GetConnectStatusRequest;
import com.tplinkra.iot.devices.camera.impl.GetConnectStatusResponse;
import com.tplinkra.iot.devices.camera.impl.GetDayNightModeRequest;
import com.tplinkra.iot.devices.camera.impl.GetDayNightModeResponse;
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
import com.tplinkra.iot.devices.camera.impl.GetOutdoorCameraSettingsResponse;
import com.tplinkra.iot.devices.camera.impl.GetPanTiltMotionTrackingEnabledResponse;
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
import com.tplinkra.iot.devices.camera.impl.GetSdCardStateResponse;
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
import com.tplinkra.iot.devices.camera.impl.GetVideoResolutionRequest;
import com.tplinkra.iot.devices.camera.impl.GetVideoResolutionResponse;
import com.tplinkra.iot.devices.camera.impl.GetVideoRotationDegreeRequest;
import com.tplinkra.iot.devices.camera.impl.GetVideoRotationDegreeResponse;
import com.tplinkra.iot.devices.camera.impl.IntelligenceFeature;
import com.tplinkra.iot.devices.camera.impl.IntelligenceFeatureType;
import com.tplinkra.iot.devices.camera.impl.PowerSaveModeType;
import com.tplinkra.iot.devices.camera.impl.SetBabyCryDetectionEnableResponse;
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
import com.tplinkra.iot.devices.camera.impl.SetPanTiltMotionTrackingEnabledResponse;
import com.tplinkra.iot.devices.camera.impl.SetPersonDetectAreaRequest;
import com.tplinkra.iot.devices.camera.impl.SetPersonDetectAreaResponse;
import com.tplinkra.iot.devices.camera.impl.SetPersonDetectionEnableResponse;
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
import com.tplinkra.iot.devices.camera.impl.SetVideoResolutionRequest;
import com.tplinkra.iot.devices.camera.impl.SetVideoResolutionResponse;
import com.tplinkra.iot.devices.camera.impl.SetVideoRotationDegreeRequest;
import com.tplinkra.iot.devices.camera.impl.SetVideoRotationDegreeResponse;
import com.tplinkra.iot.devices.camera.impl.VideoResolution;
import com.tplinkra.iot.devices.common.AccessPoint;
import com.tplinkra.iot.devices.common.AccessPointCipherType;
import com.tplinkra.iot.devices.common.AccessPointKeyType;
import com.tplinkra.iot.devices.common.Action;
import com.tplinkra.iot.devices.common.AddDndRuleRequest;
import com.tplinkra.iot.devices.common.BindCloudRequest;
import com.tplinkra.iot.devices.common.BindCloudResponse;
import com.tplinkra.iot.devices.common.CreateScheduledEventRequest;
import com.tplinkra.iot.devices.common.CreateScheduledEventResponse;
import com.tplinkra.iot.devices.common.DeleteAllScheduledEventsRequest;
import com.tplinkra.iot.devices.common.DeleteAllScheduledEventsResponse;
import com.tplinkra.iot.devices.common.DeleteDndRuleRequest;
import com.tplinkra.iot.devices.common.DeleteScheduledEventRequest;
import com.tplinkra.iot.devices.common.DeleteScheduledEventResponse;
import com.tplinkra.iot.devices.common.DeviceCategory;
import com.tplinkra.iot.devices.common.DeviceCipher;
import com.tplinkra.iot.devices.common.DeviceCipherType;
import com.tplinkra.iot.devices.common.DeviceNewFeature;
import com.tplinkra.iot.devices.common.DeviceState;
import com.tplinkra.iot.devices.common.EditDndRuleRequest;
import com.tplinkra.iot.devices.common.GetBatteryStatusRequest;
import com.tplinkra.iot.devices.common.GetBatteryStatusResponse;
import com.tplinkra.iot.devices.common.GetButtonLedRequest;
import com.tplinkra.iot.devices.common.GetButtonLedResponse;
import com.tplinkra.iot.devices.common.GetCloudInfoRequest;
import com.tplinkra.iot.devices.common.GetCloudInfoResponse;
import com.tplinkra.iot.devices.common.GetDeviceContextRequest;
import com.tplinkra.iot.devices.common.GetDeviceContextResponse;
import com.tplinkra.iot.devices.common.GetDndRulesRequest;
import com.tplinkra.iot.devices.common.GetLedRequest;
import com.tplinkra.iot.devices.common.GetLedResponse;
import com.tplinkra.iot.devices.common.GetScheduleRequest;
import com.tplinkra.iot.devices.common.GetScheduleResponse;
import com.tplinkra.iot.devices.common.GetSystemInfoRequest;
import com.tplinkra.iot.devices.common.GetSystemInfoResponse;
import com.tplinkra.iot.devices.common.GetTimeRequest;
import com.tplinkra.iot.devices.common.GetTimeResponse;
import com.tplinkra.iot.devices.common.GetTimeZoneRequest;
import com.tplinkra.iot.devices.common.GetTimeZoneResponse;
import com.tplinkra.iot.devices.common.GetWiFiInfoRequest;
import com.tplinkra.iot.devices.common.GetWiFiInfoResponse;
import com.tplinkra.iot.devices.common.Protocol;
import com.tplinkra.iot.devices.common.QuickResponseFile;
import com.tplinkra.iot.devices.common.RebootRequest;
import com.tplinkra.iot.devices.common.RebootResponse;
import com.tplinkra.iot.devices.common.ResetRequest;
import com.tplinkra.iot.devices.common.ResetResponse;
import com.tplinkra.iot.devices.common.ScanWiFiRequest;
import com.tplinkra.iot.devices.common.ScanWiFiResponse;
import com.tplinkra.iot.devices.common.Schedule;
import com.tplinkra.iot.devices.common.SetButtonLedRequest;
import com.tplinkra.iot.devices.common.SetButtonLedResponse;
import com.tplinkra.iot.devices.common.SetDeviceAliasRequest;
import com.tplinkra.iot.devices.common.SetDeviceAliasResponse;
import com.tplinkra.iot.devices.common.SetDeviceLocationRequest;
import com.tplinkra.iot.devices.common.SetDeviceLocationResponse;
import com.tplinkra.iot.devices.common.SetDeviceServerRequest;
import com.tplinkra.iot.devices.common.SetDeviceServerResponse;
import com.tplinkra.iot.devices.common.SetLedRequest;
import com.tplinkra.iot.devices.common.SetLedResponse;
import com.tplinkra.iot.devices.common.SetLocalPasswordRequest;
import com.tplinkra.iot.devices.common.SetLocalPasswordResponse;
import com.tplinkra.iot.devices.common.SetOnboardingStatusRequest;
import com.tplinkra.iot.devices.common.SetOnboardingStatusResponse;
import com.tplinkra.iot.devices.common.SetTimeZoneRequest;
import com.tplinkra.iot.devices.common.SetTimeZoneResponse;
import com.tplinkra.iot.devices.common.SetWiFiInfoRequest;
import com.tplinkra.iot.devices.common.SetWiFiInfoResponse;
import com.tplinkra.iot.devices.common.StartWiFiScanRequest;
import com.tplinkra.iot.devices.common.StartWiFiScanResponse;
import com.tplinkra.iot.devices.common.TimeZone;
import com.tplinkra.iot.devices.common.UnbindCloudRequest;
import com.tplinkra.iot.devices.common.UnbindCloudResponse;
import com.tplinkra.iot.devices.common.UpdateFwRequest;
import com.tplinkra.iot.devices.common.UpdateFwResponse;
import com.tplinkra.iot.devices.common.UpdateScheduledEventRequest;
import com.tplinkra.iot.devices.common.UpdateScheduledEventResponse;
import com.tplinkra.iot.devices.common.UpnpCommStatus;
import com.tplinkra.iot.devices.common.UpnpDesc;
import com.tplinkra.iot.devices.common.UpnpEntry;
import com.tplinkra.iot.devices.common.UpnpStatus;
import com.tplinkra.iot.devices.common.WirelessBand;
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
import com.tplinkra.tpcommon.discovery.TPDiscoveryUtils;
import com.tplinkra.tpcommon.tpclient.TPDeviceResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.PatternSyntaxException;
import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;
import qb0.a;

/* JADX INFO: loaded from: classes7.dex */
public class LinkieCamera extends AbstractCamera {
    private static final String ALEXA_SOURCE = "Alexa";
    private static final String UTC = "UTC";
    private SDKLogger logger;

    /* JADX INFO: renamed from: com.tplinkra.camera.linkie.LinkieCamera$7, reason: invalid class name */
    static /* synthetic */ class AnonymousClass7 {
        static final /* synthetic */ int[] $SwitchMap$com$tplinkra$iot$devices$SysInfoNewFeatureMode;

        static {
            int[] iArr = new int[SysInfoNewFeatureMode.values().length];
            $SwitchMap$com$tplinkra$iot$devices$SysInfoNewFeatureMode = iArr;
            try {
                iArr[SysInfoNewFeatureMode.SD_CARD_ENCRYPTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$tplinkra$iot$devices$SysInfoNewFeatureMode[SysInfoNewFeatureMode.FULL_DUPLEX_AUDIO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$tplinkra$iot$devices$SysInfoNewFeatureMode[SysInfoNewFeatureMode.OSD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$tplinkra$iot$devices$SysInfoNewFeatureMode[SysInfoNewFeatureMode.P2P.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$tplinkra$iot$devices$SysInfoNewFeatureMode[SysInfoNewFeatureMode.MICROPHONE_ADJUSTMENT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$tplinkra$iot$devices$SysInfoNewFeatureMode[SysInfoNewFeatureMode.WIFI_CONNECT_STATUS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$tplinkra$iot$devices$SysInfoNewFeatureMode[SysInfoNewFeatureMode.UPNP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$tplinkra$iot$devices$SysInfoNewFeatureMode[SysInfoNewFeatureMode.DETECTION_SUPPORT_ACTIVITY_ZONE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$tplinkra$iot$devices$SysInfoNewFeatureMode[SysInfoNewFeatureMode.MOTOR_RECTIFY.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public LinkieCamera(MessageBroker messageBroker) {
        super(messageBroker);
        this.logger = SDKLogger.v(LinkieCamera.class);
    }

    private Map<Class<?>, List<Class<?>>> generateCameraHomeAwaySettingsFirstCommandMap() {
        return new HashMap<Class<?>, List<Class<?>>>() { // from class: com.tplinkra.camera.linkie.LinkieCamera.3
            {
                put(LinkieCameraCommand.MotionDetect.class, new ArrayList<Class<?>>() { // from class: com.tplinkra.camera.linkie.LinkieCamera.3.1
                    {
                        add(LinkieCameraCommand.MotionDetect.SetEnable.class);
                    }
                });
                put(LinkieCameraCommand.Intelligence.class, new ArrayList<Class<?>>() { // from class: com.tplinkra.camera.linkie.LinkieCamera.3.2
                    {
                        add(LinkieCameraCommand.Intelligence.SetPersonDetectionEnable.class);
                    }
                });
                put(LinkieCameraCommand.SoundDetect.class, new ArrayList<Class<?>>() { // from class: com.tplinkra.camera.linkie.LinkieCamera.3.3
                    {
                        add(LinkieCameraCommand.SoundDetect.SetEnable.class);
                    }
                });
                put(LinkieCameraCommand.PanTiltZoomControl.class, new ArrayList<Class<?>>() { // from class: com.tplinkra.camera.linkie.LinkieCamera.3.4
                    {
                        add(LinkieCameraCommand.PanTiltZoomControl.SetPanTiltMotionTrackingEnable.class);
                    }
                });
            }
        };
    }

    private Map<Class<?>, List<Class<?>>> generateCameraHomeAwaySettingsSecondCommandMap() {
        return new HashMap<Class<?>, List<Class<?>>>() { // from class: com.tplinkra.camera.linkie.LinkieCamera.4
            {
                put(LinkieCameraCommand.MotionDetect.class, new ArrayList<Class<?>>() { // from class: com.tplinkra.camera.linkie.LinkieCamera.4.1
                    {
                        add(LinkieCameraCommand.MotionDetect.SetSensitivityLevel.class);
                    }
                });
                put(LinkieCameraCommand.Intelligence.class, new ArrayList<Class<?>>() { // from class: com.tplinkra.camera.linkie.LinkieCamera.4.2
                    {
                        add(LinkieCameraCommand.Intelligence.SetBabyCryDetectionEnable.class);
                    }
                });
                put(LinkieCameraCommand.SoundDetect.class, new ArrayList<Class<?>>() { // from class: com.tplinkra.camera.linkie.LinkieCamera.4.3
                    {
                        add(LinkieCameraCommand.SoundDetect.SetSensitivity.class);
                    }
                });
            }
        };
    }

    private Map<Class<?>, List<Class<?>>> generateDoorbellCameraSettingsCommandMap() {
        return new HashMap<Class<?>, List<Class<?>>>() { // from class: com.tplinkra.camera.linkie.LinkieCamera.2
            {
                put(LinkieCameraCommand.Switch.class, new ArrayList<Class<?>>() { // from class: com.tplinkra.camera.linkie.LinkieCamera.2.1
                    {
                        add(LinkieCameraCommand.Switch.GetEnable.class);
                    }
                });
                put(LinkieCameraCommand.PanTiltZoomControl.class, new ArrayList<Class<?>>() { // from class: com.tplinkra.camera.linkie.LinkieCamera.2.2
                    {
                        add(LinkieCameraCommand.PanTiltZoomControl.GetPanTiltMotionTrackingEnable.class);
                    }
                });
                put(LinkieCameraCommand.LED.class, new ArrayList<Class<?>>() { // from class: com.tplinkra.camera.linkie.LinkieCamera.2.3
                    {
                        add(LinkieCameraCommand.LED.GetStatus.class);
                    }
                });
                put(LinkieCameraCommand.VideoControl.class, new ArrayList<Class<?>>() { // from class: com.tplinkra.camera.linkie.LinkieCamera.2.4
                    {
                        add(LinkieCameraCommand.VideoControl.GetRotationDegree.class);
                    }
                });
                put(LinkieCameraCommand.DayNight.class, new ArrayList<Class<?>>() { // from class: com.tplinkra.camera.linkie.LinkieCamera.2.5
                    {
                        add(LinkieCameraCommand.DayNight.GetMode.class);
                    }
                });
                put(LinkieCameraCommand.Delivery.class, new ArrayList<Class<?>>() { // from class: com.tplinkra.camera.linkie.LinkieCamera.2.6
                    {
                        add(LinkieCameraCommand.Delivery.GetClipAudioEnable.class);
                    }
                });
                put(LinkieCameraCommand.SdCard.class, new ArrayList<Class<?>>() { // from class: com.tplinkra.camera.linkie.LinkieCamera.2.7
                    {
                        add(LinkieCameraCommand.SdCard.GetSdCardState.class);
                    }
                });
                put(LinkieCameraCommand.VideoOnDemand.class, new ArrayList<Class<?>>() { // from class: com.tplinkra.camera.linkie.LinkieCamera.2.8
                    {
                        add(LinkieCameraCommand.VideoOnDemand.GetCVRStatus.class);
                    }
                });
                put(LinkieCameraCommand.DoNotDisturb.class, new ArrayList<Class<?>>() { // from class: com.tplinkra.camera.linkie.LinkieCamera.2.9
                    {
                        add(LinkieCameraCommand.DoNotDisturb.GetDndEnable.class);
                    }
                });
            }
        };
    }

    private Map<Class<?>, List<Class<?>>> generateMultiCameraSettingCommandMap() {
        return new HashMap<Class<?>, List<Class<?>>>() { // from class: com.tplinkra.camera.linkie.LinkieCamera.1
            {
                put(LinkieCameraCommand.Switch.class, new ArrayList<Class<?>>() { // from class: com.tplinkra.camera.linkie.LinkieCamera.1.1
                    {
                        add(LinkieCameraCommand.Switch.GetEnable.class);
                    }
                });
                put(LinkieCameraCommand.PanTiltZoomControl.class, new ArrayList<Class<?>>() { // from class: com.tplinkra.camera.linkie.LinkieCamera.1.2
                    {
                        add(LinkieCameraCommand.PanTiltZoomControl.GetPanTiltMotionTrackingEnable.class);
                    }
                });
                put(LinkieCameraCommand.LED.class, new ArrayList<Class<?>>() { // from class: com.tplinkra.camera.linkie.LinkieCamera.1.3
                    {
                        add(LinkieCameraCommand.LED.GetStatus.class);
                    }
                });
                put(LinkieCameraCommand.VideoControl.class, new ArrayList<Class<?>>() { // from class: com.tplinkra.camera.linkie.LinkieCamera.1.4
                    {
                        add(LinkieCameraCommand.VideoControl.GetRotationDegree.class);
                    }
                });
                put(LinkieCameraCommand.DayNight.class, new ArrayList<Class<?>>() { // from class: com.tplinkra.camera.linkie.LinkieCamera.1.5
                    {
                        add(LinkieCameraCommand.DayNight.GetMode.class);
                    }
                });
                put(LinkieCameraCommand.Delivery.class, new ArrayList<Class<?>>() { // from class: com.tplinkra.camera.linkie.LinkieCamera.1.6
                    {
                        add(LinkieCameraCommand.Delivery.GetClipAudioEnable.class);
                    }
                });
                put(LinkieCameraCommand.SdCard.class, new ArrayList<Class<?>>() { // from class: com.tplinkra.camera.linkie.LinkieCamera.1.7
                    {
                        add(LinkieCameraCommand.SdCard.GetSdCardState.class);
                    }
                });
                put(LinkieCameraCommand.VideoOnDemand.class, new ArrayList<Class<?>>() { // from class: com.tplinkra.camera.linkie.LinkieCamera.1.8
                    {
                        add(LinkieCameraCommand.VideoOnDemand.GetCVRStatus.class);
                    }
                });
            }
        };
    }

    private Map<Class<?>, List<Class<?>>> generateOutdoorCameraNightVisionCommandMap() {
        return new HashMap<Class<?>, List<Class<?>>>() { // from class: com.tplinkra.camera.linkie.LinkieCamera.6
            {
                put(LinkieCameraCommand.DayNight.class, new ArrayList<Class<?>>() { // from class: com.tplinkra.camera.linkie.LinkieCamera.6.1
                    {
                        add(LinkieCameraCommand.DayNight.GetNightVisionMode.class);
                    }
                });
                put(LinkieCameraCommand.MotionDetect.class, new ArrayList<Class<?>>() { // from class: com.tplinkra.camera.linkie.LinkieCamera.6.2
                    {
                        add(LinkieCameraCommand.MotionDetect.GetEnable.class);
                    }
                });
            }
        };
    }

    private Map<Class<?>, List<Class<?>>> generateOutdoorCameraSettingsCommandMap() {
        return new HashMap<Class<?>, List<Class<?>>>() { // from class: com.tplinkra.camera.linkie.LinkieCamera.5
            {
                put(LinkieCameraCommand.Switch.class, new ArrayList<Class<?>>() { // from class: com.tplinkra.camera.linkie.LinkieCamera.5.1
                    {
                        add(LinkieCameraCommand.Switch.GetEnable.class);
                    }
                });
                put(LinkieCameraCommand.PanTiltZoomControl.class, new ArrayList<Class<?>>() { // from class: com.tplinkra.camera.linkie.LinkieCamera.5.2
                    {
                        add(LinkieCameraCommand.PanTiltZoomControl.GetPanTiltMotionTrackingEnable.class);
                    }
                });
                put(LinkieCameraCommand.LED.class, new ArrayList<Class<?>>() { // from class: com.tplinkra.camera.linkie.LinkieCamera.5.3
                    {
                        add(LinkieCameraCommand.LED.GetStatus.class);
                    }
                });
                put(LinkieCameraCommand.VideoControl.class, new ArrayList<Class<?>>() { // from class: com.tplinkra.camera.linkie.LinkieCamera.5.4
                    {
                        add(LinkieCameraCommand.VideoControl.GetRotationDegree.class);
                    }
                });
                put(LinkieCameraCommand.DayNight.class, new ArrayList<Class<?>>() { // from class: com.tplinkra.camera.linkie.LinkieCamera.5.5
                    {
                        add(LinkieCameraCommand.DayNight.GetMode.class);
                    }
                });
                put(LinkieCameraCommand.Delivery.class, new ArrayList<Class<?>>() { // from class: com.tplinkra.camera.linkie.LinkieCamera.5.6
                    {
                        add(LinkieCameraCommand.Delivery.GetClipAudioEnable.class);
                    }
                });
                put(LinkieCameraCommand.SdCard.class, new ArrayList<Class<?>>() { // from class: com.tplinkra.camera.linkie.LinkieCamera.5.7
                    {
                        add(LinkieCameraCommand.SdCard.GetSdCardState.class);
                    }
                });
                put(LinkieCameraCommand.VideoOnDemand.class, new ArrayList<Class<?>>() { // from class: com.tplinkra.camera.linkie.LinkieCamera.5.8
                    {
                        add(LinkieCameraCommand.VideoOnDemand.GetCVRStatus.class);
                    }
                });
                put(LinkieCameraCommand.CameraSiren.class, new ArrayList<Class<?>>() { // from class: com.tplinkra.camera.linkie.LinkieCamera.5.9
                    {
                        add(LinkieCameraCommand.CameraSiren.GetConfig.class);
                    }
                });
            }
        };
    }

    private DeviceCipher getDeviceCipher(j jVar) {
        DeviceCipher deviceCipher = new DeviceCipher();
        j jVarU = jVar.u("system").u("get_sysinfo").u("system");
        if (jVarU.v("c_opt")) {
            try {
                e eVarT = jVarU.t("c_opt");
                if (eVarT != null) {
                    HashSet hashSet = new HashSet();
                    for (int i11 = 0; i11 < eVarT.size(); i11++) {
                        DeviceCipherType deviceCipherTypeFromValue = DeviceCipherType.fromValue(eVarT.s(i11).c());
                        if (deviceCipherTypeFromValue != null) {
                            hashSet.add(deviceCipherTypeFromValue);
                        }
                    }
                    deviceCipher.setSupportedCipherTypes(new ArrayList(hashSet));
                }
            } catch (Exception e11) {
                this.logger.n(e11.getMessage(), e11);
            }
        }
        return deviceCipher;
    }

    private DeviceNewFeature getDeviceNewFeature(j jVar) {
        DeviceNewFeature deviceNewFeature = new DeviceNewFeature();
        j jVarU = jVar.u("system").u("get_sysinfo").u("system");
        if (jVarU.v("new_feature")) {
            try {
                e eVarT = jVarU.t("new_feature");
                if (eVarT != null) {
                    for (int i11 = 0; i11 < eVarT.size(); i11++) {
                        SysInfoNewFeatureMode sysInfoNewFeatureModeFromValue = SysInfoNewFeatureMode.fromValue(eVarT.s(i11).c());
                        if (sysInfoNewFeatureModeFromValue != null) {
                            switch (AnonymousClass7.$SwitchMap$com$tplinkra$iot$devices$SysInfoNewFeatureMode[sysInfoNewFeatureModeFromValue.ordinal()]) {
                                case 1:
                                    deviceNewFeature.setSupportSDCardEncryption(Boolean.TRUE);
                                    break;
                                case 2:
                                    deviceNewFeature.setSupportFullDuplexAudio(Boolean.TRUE);
                                    break;
                                case 3:
                                    deviceNewFeature.setSupportOSD(Boolean.TRUE);
                                    break;
                                case 4:
                                    deviceNewFeature.setSupportP2p(Boolean.TRUE);
                                    break;
                                case 5:
                                    deviceNewFeature.setSupportMicrophoneAdjustment(Boolean.TRUE);
                                    break;
                                case 6:
                                    deviceNewFeature.setSupportGetWIFIConnectStatus(Boolean.TRUE);
                                    break;
                                case 7:
                                    deviceNewFeature.setSupportUpnp(Boolean.TRUE);
                                    break;
                                case 8:
                                    deviceNewFeature.setSupportDetectionActivityZone(Boolean.TRUE);
                                    break;
                                case 9:
                                    deviceNewFeature.setSupportMotorRectify(Boolean.TRUE);
                                    break;
                            }
                        }
                    }
                }
            } catch (Exception e11) {
                this.logger.n(e11.getMessage(), e11);
            }
        }
        return deviceNewFeature;
    }

    private DeviceState getDeviceState(j jVar) {
        CameraDeviceState cameraDeviceState = new CameraDeviceState();
        j jVarU = jVar.u("system").u("get_sysinfo").u("system");
        cameraDeviceState.setUpdating(Utils.R(jVarU, "updating"));
        String strW = Utils.W(jVarU, "resolution");
        if (!TextUtils.a(strW)) {
            cameraDeviceState.setVideoResolution(VideoResolution.fromValue(strW));
        }
        if (jVarU.v("camera_switch")) {
            cameraDeviceState.setSwitchState(CameraSwitchState.fromValue(Utils.W(jVarU, "camera_switch")));
        }
        if (jVarU.v("last_activity_timestamp")) {
            cameraDeviceState.setLastActivityTimeStamp(Utils.V(jVarU, "last_activity_timestamp"));
        }
        if (jVarU.v("battery_percent")) {
            cameraDeviceState.setBatteryLevel(Utils.U(jVarU, "battery_percent"));
        }
        if (jVarU.v("battery_charging")) {
            cameraDeviceState.setChargeMode(CameraChargeMode.fromValue(Utils.W(jVarU, "battery_charging")));
        }
        if (jVarU.v("power")) {
            cameraDeviceState.setPowerMode(CameraPowerMode.fromValue(Utils.W(jVarU, "power")));
        }
        if (jVarU.v("a_type")) {
            cameraDeviceState.setAudioType(Utils.U(jVarU, "a_type"));
        }
        if (jVarU.v("dnd_switch")) {
            cameraDeviceState.setDoNotDisturbSwitchState(DoNotDisturbSwitchState.fromValue(Utils.W(jVarU, "dnd_switch")));
        }
        cameraDeviceState.setIntelligenceFeature(getIntelligenceFeature(jVarU));
        return cameraDeviceState;
    }

    private IntelligenceFeature getIntelligenceFeature(j jVar) {
        IntelligenceFeature intelligenceFeature = new IntelligenceFeature();
        if (jVar.v("f_list")) {
            try {
                e eVarT = jVar.t("f_list");
                if (eVarT != null) {
                    ArrayList arrayList = new ArrayList();
                    for (int i11 = 0; i11 < eVarT.size(); i11++) {
                        IntelligenceFeatureType intelligenceFeatureTypeFromValue = IntelligenceFeatureType.fromValue(eVarT.s(i11).c());
                        if (intelligenceFeatureTypeFromValue != null) {
                            arrayList.add(intelligenceFeatureTypeFromValue);
                        }
                    }
                    intelligenceFeature.setSupportedIntelligenceFeatureTypes(arrayList);
                }
            } catch (Exception e11) {
                this.logger.n(e11.getMessage(), e11);
            }
        }
        return intelligenceFeature;
    }

    private Integer getStreamVersion(j jVar) {
        h hVarS;
        j jVarU = jVar.u("system").u("get_sysinfo").u("system");
        if (!jVarU.v("stream_version") || (hVarS = jVarU.s("stream_version")) == null) {
            return null;
        }
        return Integer.valueOf(hVarS.c());
    }

    private void populateBaseRule(LinkieCameraCommand.Schedule.BaseRuleMethod baseRuleMethod, Schedule schedule) {
        baseRuleMethod.f72177id = schedule.getId();
        baseRuleMethod.name = schedule.getName();
        baseRuleMethod.enable = schedule.getEnabled();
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
        baseRuleMethod.wday = schedule.getWday();
    }

    private GetButtonLedResponse resolveGetButtonLedResponse(LinkieCameraCommand linkieCameraCommand) {
        GetButtonLedResponse getButtonLedResponse = new GetButtonLedResponse();
        try {
            getButtonLedResponse.setEnable(Integer.valueOf(linkieCameraCommand.led.get_buttonled_status.value.equalsIgnoreCase("on") ? 1 : 0));
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
        }
        return getButtonLedResponse;
    }

    private GetCVRStatusResponse resolveGetCVRStatusResponse(LinkieCameraCommand linkieCameraCommand) {
        GetCVRStatusResponse getCVRStatusResponse = new GetCVRStatusResponse();
        try {
            getCVRStatusResponse.setEnabled("on".equalsIgnoreCase(linkieCameraCommand.videoOnDemand.get_is_enable.value));
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
        }
        return getCVRStatusResponse;
    }

    private GetClipAudioEnableResponse resolveGetClipAudioEnableResponse(LinkieCameraCommand linkieCameraCommand) {
        GetClipAudioEnableResponse getClipAudioEnableResponse = new GetClipAudioEnableResponse();
        try {
            String str = linkieCameraCommand.delivery.get_clip_audio_is_enable.value;
            if (str != null) {
                getClipAudioEnableResponse.setEnabled(Boolean.valueOf(str.equals("on")));
            }
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
        }
        return getClipAudioEnableResponse;
    }

    private GetCloudStorageStatusResponse resolveGetCloudStorageStatusResponse(LinkieCameraCommand linkieCameraCommand) {
        GetCloudStorageStatusResponse getCloudStorageStatusResponse = new GetCloudStorageStatusResponse();
        try {
            getCloudStorageStatusResponse.setEnabled(linkieCameraCommand.delivery.get_local_clip_is_enable.enabled.booleanValue());
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
        }
        return getCloudStorageStatusResponse;
    }

    private GetDayNightModeResponse resolveGetDayNightModeResponse(LinkieCameraCommand linkieCameraCommand) {
        GetDayNightModeResponse getDayNightModeResponse = new GetDayNightModeResponse();
        try {
            getDayNightModeResponse.setDayNightMode(DayNightMode.fromValue(linkieCameraCommand.dayNight.get_mode.value));
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
        }
        return getDayNightModeResponse;
    }

    private GetDndEnableResponse resolveGetDndEnableResponse(LinkieCameraCommand linkieCameraCommand) {
        GetDndEnableResponse getDndEnableResponse = new GetDndEnableResponse();
        try {
            Boolean bool = linkieCameraCommand.doNotDisturb.get_dnd_enable.enable;
            if (bool != null) {
                getDndEnableResponse.setEnabled(bool);
            }
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
        }
        return getDndEnableResponse;
    }

    private GetEnableResponse resolveGetEnableResponse(LinkieCameraCommand linkieCameraCommand) {
        GetEnableResponse getEnableResponse = new GetEnableResponse();
        try {
            getEnableResponse.setEnable(Boolean.valueOf(linkieCameraCommand.cameraSwitch.get_is_enable.value.equalsIgnoreCase("on")));
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
        }
        return getEnableResponse;
    }

    private GetForceLampTimeResponse resolveGetForceLampTimeResponse(LinkieCameraCommand linkieCameraCommand) {
        GetForceLampTimeResponse getForceLampTimeResponse = new GetForceLampTimeResponse();
        try {
            getForceLampTimeResponse.setValue(SpotlightTime.fromValue(linkieCameraCommand.dayNight.get_force_lamp_time.value));
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
        }
        return getForceLampTimeResponse;
    }

    private GetLedResponse resolveGetLedResponse(LinkieCameraCommand linkieCameraCommand) {
        GetLedResponse getLedResponse = new GetLedResponse();
        try {
            getLedResponse.setEnable(Integer.valueOf(linkieCameraCommand.led.get_status.value.equalsIgnoreCase("on") ? 1 : 0));
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
        }
        return getLedResponse;
    }

    private GetMotionDetectEnableResponse resolveGetMotionDetectEnableResponse(LinkieCameraCommand linkieCameraCommand) {
        GetMotionDetectEnableResponse getMotionDetectEnableResponse = new GetMotionDetectEnableResponse();
        try {
            getMotionDetectEnableResponse.setEnabled(Boolean.valueOf(linkieCameraCommand.motionDetect.get_is_enable.value.equals("on")));
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
        }
        return getMotionDetectEnableResponse;
    }

    private GetNightVisionModeResponse resolveGetNightVisionModeResponse(LinkieCameraCommand linkieCameraCommand) {
        GetNightVisionModeResponse getNightVisionModeResponse = new GetNightVisionModeResponse();
        try {
            getNightVisionModeResponse.setNightVisionMode(NightVisionMode.fromValue(linkieCameraCommand.dayNight.get_night_vision_mode.value));
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
        }
        return getNightVisionModeResponse;
    }

    private GetPanTiltMotionTrackingEnabledResponse resolveGetPanTiltMotionTrackingEnabledResponse(LinkieCameraCommand linkieCameraCommand) {
        GetPanTiltMotionTrackingEnabledResponse getPanTiltMotionTrackingEnabledResponse = new GetPanTiltMotionTrackingEnabledResponse();
        try {
            String str = linkieCameraCommand.panTiltZoomControl.get_ptz_tracking_is_enable.value;
            if (!TextUtils.a(str)) {
                getPanTiltMotionTrackingEnabledResponse.setEnabled(Boolean.valueOf(str.equals("on")));
            }
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
        }
        return getPanTiltMotionTrackingEnabledResponse;
    }

    private GetSdCardStateResponse resolveGetSdCardStateResponse(LinkieCameraCommand linkieCameraCommand) {
        GetSdCardStateResponse getSdCardStateResponse = new GetSdCardStateResponse();
        try {
            getSdCardStateResponse.setReserveCapacity(linkieCameraCommand.sdCard.get_sd_card_state.reserve_capacity);
            getSdCardStateResponse.setSdCapacity(linkieCameraCommand.sdCard.get_sd_card_state.sd_capacity);
            getSdCardStateResponse.setState(linkieCameraCommand.sdCard.get_sd_card_state.state);
            getSdCardStateResponse.setTotal(linkieCameraCommand.sdCard.get_sd_card_state.total);
            getSdCardStateResponse.setFree(linkieCameraCommand.sdCard.get_sd_card_state.free);
            getSdCardStateResponse.setUsed(linkieCameraCommand.sdCard.get_sd_card_state.used);
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
        }
        return getSdCardStateResponse;
    }

    private GetSirenConfigResponse resolveGetSirenConfigResponse(LinkieCameraCommand linkieCameraCommand) {
        GetSirenConfigResponse getSirenConfigResponse = new GetSirenConfigResponse();
        try {
            LinkieCameraCommand.CameraSiren.GetConfig getConfig = linkieCameraCommand.cameraSiren.get_config;
            if (getConfig != null) {
                getSirenConfigResponse.setEnable(getConfig.enable);
                getSirenConfigResponse.setVolume(linkieCameraCommand.cameraSiren.get_config.volume);
                getSirenConfigResponse.setDuration(linkieCameraCommand.cameraSiren.get_config.duration);
            }
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
        }
        return getSirenConfigResponse;
    }

    private GetVideoRotationDegreeResponse resolveGetVideoRotationDegreeResponse(LinkieCameraCommand linkieCameraCommand) {
        GetVideoRotationDegreeResponse getVideoRotationDegreeResponse = new GetVideoRotationDegreeResponse();
        try {
            getVideoRotationDegreeResponse.setRotationDegree(linkieCameraCommand.videoControl.get_rotation_degree.value);
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
        }
        return getVideoRotationDegreeResponse;
    }

    private void writeLegacyDeviceURL(IOTRequest<SetDeviceServerRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            LinkieCameraCommand linkieCameraCommandNewCloudCommand = LinkieCameraUtils.newCloudCommand(LinkieCameraCommand.CameraCloud.LegacySetServerURL.class);
            String deviceServer = ((SetDeviceServerRequest) iOTRequest.getData()).getDeviceServer();
            linkieCameraCommandNewCloudCommand.cloud.set_server_url.default_svr = IOTUtils.y(deviceServer);
            if (deviceServer.contains("devs-beta")) {
                LinkieCameraCommand.CameraCloud.LegacySetServerURL legacySetServerURL = linkieCameraCommandNewCloudCommand.cloud.set_server_url;
                legacySetServerURL.sef_domain = "deventry-beta.tplinkcloud.com";
                legacySetServerURL.ipcserv_svr = "ipcserv-beta.tplinkcloud.com";
            } else {
                LinkieCameraCommand.CameraCloud.LegacySetServerURL legacySetServerURL2 = linkieCameraCommandNewCloudCommand.cloud.set_server_url;
                legacySetServerURL2.sef_domain = "deventry.tplinkcloud.com";
                legacySetServerURL2.ipcserv_svr = "ipcserv.tplinkcloud.com";
            }
            LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewCloudCommand).send();
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<CreateScheduledEventResponse> addDndRule(IOTRequest<AddDndRuleRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            CreateScheduledEventRequest createScheduledEventRequest = (CreateScheduledEventRequest) iOTRequest.getData();
            LinkieCameraCommand linkieCameraCommandNewDndCommand = LinkieCameraUtils.newDndCommand(LinkieCameraCommand.DoNotDisturb.AddRule.class);
            Schedule schedule = createScheduledEventRequest.getSchedule();
            IOTUtils.b(schedule, "schedule");
            LinkieCameraCommand.DoNotDisturb.AddRule addRule = linkieCameraCommandNewDndCommand.doNotDisturb.add_rule;
            addRule.enable = schedule.getEnabled();
            addRule.smin = schedule.getMin();
            addRule.emin = schedule.getEndMin();
            addRule.repeat = Integer.valueOf(schedule.getRepeating().booleanValue() ? 1 : 0);
            addRule.wday = schedule.getWday();
            addRule.year = schedule.getYear();
            addRule.month = schedule.getMonth();
            addRule.day = schedule.getDay();
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewDndCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<CreateScheduledEventResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.doNotDisturb.add_rule : null);
            CreateScheduledEventResponse createScheduledEventResponse = new CreateScheduledEventResponse();
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            String str = response.doNotDisturb.add_rule.f72177id;
            if (str != null) {
                createScheduledEventResponse.setId(str);
            }
            String str2 = response.doNotDisturb.add_rule.conflict_id;
            if (str2 != null) {
                createScheduledEventResponse.setConflictId(str2);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, createScheduledEventResponse);
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<BindCloudResponse> bindCloud(IOTRequest<BindCloudRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            LinkieCameraCommand linkieCameraCommandNewCloudCommand = LinkieCameraUtils.newCloudCommand(LinkieCameraCommand.CameraCloud.SetBind.class);
            linkieCameraCommandNewCloudCommand.cloud.set_bind.username = ((BindCloudRequest) iOTRequest.getData()).getUsername();
            linkieCameraCommandNewCloudCommand.cloud.set_bind.password = ((BindCloudRequest) iOTRequest.getData()).getPassword();
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewCloudCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<BindCloudResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.cloud.set_bind : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new BindCloudResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<CreateScheduledEventResponse> createScheduledEvent(IOTRequest<CreateScheduledEventRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            CreateScheduledEventRequest createScheduledEventRequest = (CreateScheduledEventRequest) iOTRequest.getData();
            LinkieCameraCommand linkieCameraCommandNewScheduleCommand = LinkieCameraUtils.newScheduleCommand(LinkieCameraCommand.Schedule.AddRule.class);
            Schedule schedule = createScheduledEventRequest.getSchedule();
            IOTUtils.b(schedule, "schedule");
            populateBaseRule(linkieCameraCommandNewScheduleCommand.schedule.add_rule, schedule);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewScheduleCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<CreateScheduledEventResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.schedule.add_rule : null);
            CreateScheduledEventResponse createScheduledEventResponse = new CreateScheduledEventResponse();
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            String str = response.schedule.add_rule.f72177id;
            if (str != null) {
                createScheduledEventResponse.setId(str);
            }
            String str2 = response.schedule.add_rule.conflict_id;
            if (str2 != null) {
                createScheduledEventResponse.setConflictId(str2);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, createScheduledEventResponse);
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<DeleteAllScheduledEventsResponse> deleteAllScheduledEvents(IOTRequest<DeleteAllScheduledEventsRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newScheduleCommand(LinkieCameraCommand.Schedule.DeleteAllRules.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<DeleteAllScheduledEventsResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.schedule.delete_all_rules : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new DeleteAllScheduledEventsResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<DeleteScheduledEventResponse> deleteDndRule(IOTRequest<DeleteDndRuleRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            DeleteScheduledEventRequest deleteScheduledEventRequest = (DeleteScheduledEventRequest) iOTRequest.getData();
            LinkieCameraCommand linkieCameraCommandNewDndCommand = LinkieCameraUtils.newDndCommand(LinkieCameraCommand.DoNotDisturb.DeleteRule.class);
            linkieCameraCommandNewDndCommand.doNotDisturb.delete_rule.f72178id = deleteScheduledEventRequest.getId();
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewDndCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<DeleteScheduledEventResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.doNotDisturb.delete_rule : null);
            return iOTResponseCheckError == null ? iOTRequest.clone(IOTResponseStatus.SUCCESS, new DeleteScheduledEventResponse()) : iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<DeleteScheduledEventResponse> deleteScheduledEvent(IOTRequest<DeleteScheduledEventRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            DeleteScheduledEventRequest deleteScheduledEventRequest = (DeleteScheduledEventRequest) iOTRequest.getData();
            LinkieCameraCommand linkieCameraCommandNewScheduleCommand = LinkieCameraUtils.newScheduleCommand(LinkieCameraCommand.Schedule.DeleteRule.class);
            linkieCameraCommandNewScheduleCommand.schedule.delete_rule.f72178id = deleteScheduledEventRequest.getId();
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewScheduleCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<DeleteScheduledEventResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.schedule.delete_rule : null);
            return iOTResponseCheckError == null ? iOTRequest.clone(IOTResponseStatus.SUCCESS, new DeleteScheduledEventResponse()) : iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<UpdateScheduledEventResponse> editDndRule(IOTRequest<EditDndRuleRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            UpdateScheduledEventRequest updateScheduledEventRequest = (UpdateScheduledEventRequest) iOTRequest.getData();
            LinkieCameraCommand linkieCameraCommandNewDndCommand = LinkieCameraUtils.newDndCommand(LinkieCameraCommand.DoNotDisturb.EditRule.class);
            Schedule schedule = updateScheduledEventRequest.getSchedule();
            IOTUtils.b(schedule, "schedule");
            LinkieCameraCommand.DoNotDisturb.EditRule editRule = linkieCameraCommandNewDndCommand.doNotDisturb.edit_rule;
            editRule.f72177id = schedule.getId();
            editRule.enable = schedule.getEnabled();
            editRule.smin = schedule.getMin();
            editRule.emin = schedule.getEndMin();
            editRule.repeat = Integer.valueOf(schedule.getRepeating().booleanValue() ? 1 : 0);
            editRule.wday = schedule.getWday();
            editRule.year = schedule.getYear();
            editRule.month = schedule.getMonth();
            editRule.day = schedule.getDay();
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewDndCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<UpdateScheduledEventResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.doNotDisturb.edit_rule : null);
            UpdateScheduledEventResponse updateScheduledEventResponse = new UpdateScheduledEventResponse();
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            String str = response.doNotDisturb.edit_rule.conflict_id;
            if (str != null) {
                updateScheduledEventResponse.setConflictId(str);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, updateScheduledEventResponse);
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetBatteryStatusResponse> getBatteryStatus(IOTRequest<GetBatteryStatusRequest> iOTRequest) {
        LinkieCameraCommand.Battery battery;
        LinkieCameraCommand.Battery.GetStatus getStatus;
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newBatteryCommand(LinkieCameraCommand.Battery.GetStatus.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetBatteryStatusResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.battery.get_status : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetBatteryStatusResponse getBatteryStatusResponse = new GetBatteryStatusResponse();
            if (response == null || (battery = response.battery) == null || (getStatus = battery.get_status) == null) {
                return iOTResponseCheckError;
            }
            String str = getStatus.power_mode;
            if (str != null) {
                getBatteryStatusResponse.setPowerMode(CameraPowerMode.fromValue(str));
            }
            String str2 = response.battery.get_status.battery_charging;
            if (str2 != null) {
                getBatteryStatusResponse.setChargeMode(CameraChargeMode.fromValue(str2));
            }
            Integer num = response.battery.get_status.battery_percent;
            if (num != null) {
                getBatteryStatusResponse.setBatteryLevel(num);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getBatteryStatusResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetButtonLedResponse> getButtonLed(IOTRequest<GetButtonLedRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newLedCommand(LinkieCameraCommand.LED.GetButtonLedStatus.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetButtonLedResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.led.get_status : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetButtonLedResponse getButtonLedResponse = new GetButtonLedResponse();
            getButtonLedResponse.setEnable(Integer.valueOf(response.led.get_buttonled_status.value.equalsIgnoreCase("on") ? 1 : 0));
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getButtonLedResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetClipAudioEnableResponse> getClipAudioEnable(IOTRequest<GetClipAudioEnableRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newDeliveryCommand(LinkieCameraCommand.Delivery.GetClipAudioEnable.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetClipAudioEnableResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.delivery.get_clip_audio_is_enable : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetClipAudioEnableResponse getClipAudioEnableResponse = new GetClipAudioEnableResponse();
            String str = response.delivery.get_clip_audio_is_enable.value;
            if (str != null) {
                getClipAudioEnableResponse.setEnabled(Boolean.valueOf(str.equals("on")));
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getClipAudioEnableResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetCloudInfoResponse> getCloudInfo(IOTRequest<GetCloudInfoRequest> iOTRequest) {
        LinkieCameraCommand.CameraCloud cameraCloud;
        LinkieCameraCommand.CameraCloud.GetInfo getInfo;
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newCloudCommand(LinkieCameraCommand.CameraCloud.GetInfo.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetCloudInfoResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.cloud.get_info : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetCloudInfoResponse getCloudInfoResponse = new GetCloudInfoResponse();
            if (response != null && (cameraCloud = response.cloud) != null && (getInfo = cameraCloud.get_info) != null) {
                getCloudInfoResponse.setCertificationStatus(getInfo.illegal_type);
                getCloudInfoResponse.setFwDownloadInfoPage(getInfo.fw_dl_page);
                getCloudInfoResponse.setFwNotifyType(getInfo.fw_notify_type);
                getCloudInfoResponse.setIsBinded(getInfo.binded);
                getCloudInfoResponse.setIsCloudConnectionActive(getInfo.cld_connection);
                getCloudInfoResponse.setServer(getInfo.default_svr);
                getCloudInfoResponse.setStopConnect(getInfo.stop_connect);
                getCloudInfoResponse.setTcspInfo(getInfo.tcsp_info);
                getCloudInfoResponse.setTcspStatus(getInfo.tcsp_status);
                getCloudInfoResponse.setUsername(getInfo.username);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getCloudInfoResponse);
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetConnectStatusResponse> getConnectStatus(IOTRequest<GetConnectStatusRequest> iOTRequest) {
        Integer num;
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newWirelessCommand(LinkieCameraCommand.Wireless.GetConnectStatus.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetConnectStatusResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.wireless.get_connect_status : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetConnectStatusResponse getConnectStatusResponse = new GetConnectStatusResponse();
            LinkieCameraCommand.Wireless.GetConnectStatus getConnectStatus = response.wireless.get_connect_status;
            if (getConnectStatus != null && (num = getConnectStatus.status) != null) {
                getConnectStatusResponse.setStatus(WIFIConnectStatus.fromValue(num.intValue()));
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getConnectStatusResponse);
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetDayNightModeResponse> getDayNightMode(IOTRequest<GetDayNightModeRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newDayNightCommand(LinkieCameraCommand.DayNight.GetMode.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetDayNightModeResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.dayNight.get_mode : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetDayNightModeResponse getDayNightModeResponse = new GetDayNightModeResponse();
            getDayNightModeResponse.setDayNightMode(DayNightMode.fromValue(response.dayNight.get_mode.value));
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getDayNightModeResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.SmartDevice
    public DeviceCategory getDeviceCategory() {
        return DeviceCategory.DEVICE_CAMERA;
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.Discoverable
    public DeviceContext getDeviceContext(String str) {
        j jVarS0 = Utils.s0(str);
        DeviceContextImpl deviceContext = TPDiscoveryUtils.toDeviceContext(jVarS0);
        deviceContext.setDeviceState((CameraDeviceState) getDeviceState(jVarS0));
        deviceContext.setIPAddress(Utils.W(jVarS0, Device.IP_ADDRESS));
        deviceContext.setDeviceCipher(getDeviceCipher(jVarS0));
        deviceContext.setDeviceNewFeature(getDeviceNewFeature(jVarS0));
        deviceContext.setStreamVersion(getStreamVersion(jVarS0));
        return deviceContext;
    }

    @Override // com.tplinkra.iot.devices.SmartDevice
    public String getDeviceType() {
        return DeviceRegistry.IOT_CAMERA;
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetDndEnableResponse> getDndEnable(IOTRequest<GetDndEnableRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newDndCommand(LinkieCameraCommand.DoNotDisturb.GetDndEnable.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetDndEnableResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.doNotDisturb.get_dnd_enable : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetDndEnableResponse getDndEnableResponse = new GetDndEnableResponse();
            Boolean bool = response.doNotDisturb.get_dnd_enable.enable;
            if (bool != null) {
                getDndEnableResponse.setEnabled(bool);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getDndEnableResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetScheduleResponse> getDndRules(IOTRequest<GetDndRulesRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newDndCommand(LinkieCameraCommand.DoNotDisturb.GetRules.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetScheduleResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.doNotDisturb.get_rules : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetScheduleResponse getScheduleResponse = new GetScheduleResponse();
            LinkieCameraCommand.DoNotDisturb doNotDisturb = response.doNotDisturb;
            if (doNotDisturb != null) {
                LinkieCameraCommand.DoNotDisturb.GetRules getRules = doNotDisturb.get_rules;
                ArrayList arrayList = new ArrayList();
                List<LinkieCameraCommand.Schedule.Rule> list = getRules.rule_list;
                if (list != null) {
                    for (LinkieCameraCommand.Schedule.Rule rule : list) {
                        Schedule schedule = new Schedule();
                        arrayList.add(schedule);
                        schedule.setId(rule.f72179id);
                        schedule.setEnabled(rule.enable);
                        schedule.setMin(rule.smin);
                        schedule.setEndMin(rule.emin);
                        boolean z11 = true;
                        if (rule.repeat.intValue() != 1) {
                            z11 = false;
                        }
                        schedule.setRepeating(Boolean.valueOf(z11));
                        List<Integer> list2 = rule.wday;
                        if (list2 != null) {
                            schedule.setWday(list2);
                        }
                        schedule.setYear(rule.year);
                        schedule.setMonth(rule.month);
                        schedule.setDay(rule.day);
                    }
                }
                getScheduleResponse.setScheduleList(arrayList);
                getScheduleResponse.setEnable(getRules.enable);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getScheduleResponse);
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetDoorbellCameraSettingsResponse> getDoorbellCameraSettings(IOTRequest<GetDoorbellCameraSettingsRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newMultiCameraSettingCommand(generateDoorbellCameraSettingsCommandMap())).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            GetDoorbellCameraSettingsResponse getDoorbellCameraSettingsResponse = new GetDoorbellCameraSettingsResponse();
            IOTResponse iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.cameraSwitch.get_is_enable : null);
            if (iOTResponseCheckError == null) {
                iOTResponseCheckError = iOTRequest.clone(IOTResponseStatus.SUCCESS, resolveGetEnableResponse(response));
            }
            getDoorbellCameraSettingsResponse.setGetEnableResponse(iOTResponseCheckError);
            IOTResponse iOTResponseCheckError2 = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.panTiltZoomControl.get_ptz_tracking_is_enable : null);
            if (iOTResponseCheckError2 == null) {
                iOTResponseCheckError2 = iOTRequest.clone(IOTResponseStatus.SUCCESS, resolveGetPanTiltMotionTrackingEnabledResponse(response));
            }
            getDoorbellCameraSettingsResponse.setGetPanTiltMotionTrackingEnabledResponse(iOTResponseCheckError2);
            IOTResponse iOTResponseCheckError3 = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.led.get_status : null);
            if (iOTResponseCheckError3 == null) {
                iOTResponseCheckError3 = iOTRequest.clone(IOTResponseStatus.SUCCESS, resolveGetLedResponse(response));
            }
            getDoorbellCameraSettingsResponse.setGetLedResponse(iOTResponseCheckError3);
            IOTResponse iOTResponseCheckError4 = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.videoControl.get_rotation_degree : null);
            if (iOTResponseCheckError4 == null) {
                iOTResponseCheckError4 = iOTRequest.clone(IOTResponseStatus.SUCCESS, resolveGetVideoRotationDegreeResponse(response));
            }
            getDoorbellCameraSettingsResponse.setGetVideoRotationDegreeResponse(iOTResponseCheckError4);
            IOTResponse iOTResponseCheckError5 = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.dayNight.get_mode : null);
            if (iOTResponseCheckError5 == null) {
                iOTResponseCheckError5 = iOTRequest.clone(IOTResponseStatus.SUCCESS, resolveGetDayNightModeResponse(response));
            }
            getDoorbellCameraSettingsResponse.setGetDayNightModeResponse(iOTResponseCheckError5);
            IOTResponse iOTResponseCheckError6 = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.delivery.get_clip_audio_is_enable : null);
            if (iOTResponseCheckError6 == null) {
                iOTResponseCheckError6 = iOTRequest.clone(IOTResponseStatus.SUCCESS, resolveGetClipAudioEnableResponse(response));
            }
            getDoorbellCameraSettingsResponse.setGetClipAudioEnableResponse(iOTResponseCheckError6);
            IOTResponse iOTResponseCheckError7 = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.sdCard.get_sd_card_state : null);
            if (iOTResponseCheckError7 == null) {
                iOTResponseCheckError7 = iOTRequest.clone(IOTResponseStatus.SUCCESS, resolveGetSdCardStateResponse(response));
            }
            getDoorbellCameraSettingsResponse.setGetSdCardStateResponse(iOTResponseCheckError7);
            IOTResponse iOTResponseCheckError8 = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.videoOnDemand.get_is_enable : null);
            if (iOTResponseCheckError8 == null) {
                iOTResponseCheckError8 = iOTRequest.clone(IOTResponseStatus.SUCCESS, resolveGetCVRStatusResponse(response));
            }
            getDoorbellCameraSettingsResponse.setGetCVRStatusResponse(iOTResponseCheckError8);
            IOTResponse iOTResponseCheckError9 = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.doNotDisturb.get_dnd_enable : null);
            if (iOTResponseCheckError9 == null) {
                iOTResponseCheckError9 = iOTRequest.clone(IOTResponseStatus.SUCCESS, resolveGetDndEnableResponse(response));
            }
            getDoorbellCameraSettingsResponse.setGetDndEnableResponse(iOTResponseCheckError9);
            return IOTResponse.builder().status(IOTResponseStatus.SUCCESS).statusCode(200).data(getDoorbellCameraSettingsResponse).build();
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetEnableResponse> getEnable(IOTRequest<GetEnableRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newSwitchCommand(LinkieCameraCommand.Switch.GetEnable.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetEnableResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.cameraSwitch.get_is_enable : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetEnableResponse getEnableResponse = new GetEnableResponse();
            getEnableResponse.setEnable(Boolean.valueOf(response.cameraSwitch.get_is_enable.value.equalsIgnoreCase("on")));
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getEnableResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetForceLampStateResponse> getForceLampState(IOTRequest<GetForceLampStateRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newDayNightCommand(LinkieCameraCommand.DayNight.GetForceLampState.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetForceLampStateResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.dayNight.get_force_lamp_state : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetForceLampStateResponse getForceLampStateResponse = new GetForceLampStateResponse();
            getForceLampStateResponse.setState(ForceLampState.fromValue(response.dayNight.get_force_lamp_state.value));
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getForceLampStateResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetForceLampTimeResponse> getForceLampTime(IOTRequest<GetForceLampStateRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newDayNightCommand(LinkieCameraCommand.DayNight.GetForceLampTime.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetForceLampTimeResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.dayNight.get_force_lamp_time : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetForceLampTimeResponse getForceLampTimeResponse = new GetForceLampTimeResponse();
            getForceLampTimeResponse.setValue(SpotlightTime.fromValue(response.dayNight.get_force_lamp_time.value));
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getForceLampTimeResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetLampStatusResponse> getLampStatus(IOTRequest<GetLampStatusRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newDayNightCommand(LinkieCameraCommand.DayNight.GetLampStatus.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetLampStatusResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.dayNight.get_lamp_status : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetLampStatusResponse getLampStatusResponse = new GetLampStatusResponse();
            getLampStatusResponse.setEnable("on".equals(response.dayNight.get_lamp_status.value));
            Integer num = response.dayNight.get_lamp_status.forcetime;
            getLampStatusResponse.setLeftForceTime(num != null ? num.intValue() : 0);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getLampStatusResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetLedResponse> getLed(IOTRequest<GetLedRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newLedCommand(LinkieCameraCommand.LED.GetStatus.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetLedResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.led.get_status : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetLedResponse getLedResponse = new GetLedResponse();
            getLedResponse.setEnable(Integer.valueOf(response.led.get_status.value.equalsIgnoreCase("on") ? 1 : 0));
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getLedResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetMicConfigResponse> getMicConfig(IOTRequest<GetMicConfigRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newAudioCommand(LinkieCameraCommand.Audio.GetMicConfig.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetMicConfigResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.audio.get_mic_config : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetMicConfigResponse getMicConfigResponse = new GetMicConfigResponse();
            LinkieCameraCommand.Audio.GetMicConfig getMicConfig = response.audio.get_mic_config;
            if (getMicConfig != null) {
                getMicConfigResponse.setVolume(getMicConfig.volume);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getMicConfigResponse);
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetMinTriggerTimeResponse> getMinTriggerTime(IOTRequest<GetMinTriggerTimeRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newMotionDetectCommand(LinkieCameraCommand.MotionDetect.GetMinTriggerTime.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetMinTriggerTimeResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.motionDetect.get_min_trigger_time : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetMinTriggerTimeResponse getMinTriggerTimeResponse = new GetMinTriggerTimeResponse();
            getMinTriggerTimeResponse.setDayModeValue(response.motionDetect.get_min_trigger_time.day_mode_value);
            getMinTriggerTimeResponse.setNightModeValue(response.motionDetect.get_min_trigger_time.night_mode_value);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getMinTriggerTimeResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetMotionDetectAreaResponse> getMotionDetectArea(IOTRequest<GetMotionDetectAreaRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newMotionDetectCommand(LinkieCameraCommand.MotionDetect.GetDetectArea.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetMotionDetectAreaResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.motionDetect.get_detect_area : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetMotionDetectAreaResponse getMotionDetectAreaResponse = new GetMotionDetectAreaResponse();
            getMotionDetectAreaResponse.setDetectAreaList(response.motionDetect.get_detect_area.area);
            getMotionDetectAreaResponse.setMax(response.motionDetect.get_detect_area.max);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getMotionDetectAreaResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetMotionDetectEnableResponse> getMotionDetectEnable(IOTRequest<GetMotionDetectEnableRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newMotionDetectCommand(LinkieCameraCommand.MotionDetect.GetEnable.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetMotionDetectEnableResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.motionDetect.get_is_enable : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetMotionDetectEnableResponse getMotionDetectEnableResponse = new GetMotionDetectEnableResponse();
            String str = response.motionDetect.get_is_enable.value;
            if (str != null) {
                getMotionDetectEnableResponse.setEnabled(Boolean.valueOf(str.equals("on")));
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getMotionDetectEnableResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetMotionDetectSensitivityResponse> getMotionDetectSensitivity(IOTRequest<GetMotionDetectSensitivityRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newMotionDetectCommand(LinkieCameraCommand.MotionDetect.GetSensitivity.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetMotionDetectSensitivityResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.motionDetect.get_sensitivity : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetMotionDetectSensitivityResponse getMotionDetectSensitivityResponse = new GetMotionDetectSensitivityResponse();
            getMotionDetectSensitivityResponse.setSensitivity(Sensitivity.fromValue(response.motionDetect.get_sensitivity.value));
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getMotionDetectSensitivityResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetMultiCameraSettingResponse> getMultiCameraSetting(IOTRequest<GetMultiCameraSettingRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newMultiCameraSettingCommand(generateMultiCameraSettingCommandMap())).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            GetMultiCameraSettingResponse getMultiCameraSettingResponse = new GetMultiCameraSettingResponse();
            IOTResponse iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.cameraSwitch.get_is_enable : null);
            if (iOTResponseCheckError == null) {
                iOTResponseCheckError = iOTRequest.clone(IOTResponseStatus.SUCCESS, resolveGetEnableResponse(response));
            }
            getMultiCameraSettingResponse.setGetEnableResponse(iOTResponseCheckError);
            IOTResponse iOTResponseCheckError2 = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.panTiltZoomControl.get_ptz_tracking_is_enable : null);
            if (iOTResponseCheckError2 == null) {
                iOTResponseCheckError2 = iOTRequest.clone(IOTResponseStatus.SUCCESS, resolveGetPanTiltMotionTrackingEnabledResponse(response));
            }
            getMultiCameraSettingResponse.setGetPanTiltMotionTrackingEnabledResponse(iOTResponseCheckError2);
            IOTResponse iOTResponseCheckError3 = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.led.get_status : null);
            if (iOTResponseCheckError3 == null) {
                iOTResponseCheckError3 = iOTRequest.clone(IOTResponseStatus.SUCCESS, resolveGetButtonLedResponse(response));
            }
            getMultiCameraSettingResponse.setGetButtonLedResponse(iOTResponseCheckError3);
            IOTResponse iOTResponseCheckError4 = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.led.get_status : null);
            if (iOTResponseCheckError4 == null) {
                iOTResponseCheckError4 = iOTRequest.clone(IOTResponseStatus.SUCCESS, resolveGetLedResponse(response));
            }
            getMultiCameraSettingResponse.setGetLedResponse(iOTResponseCheckError4);
            IOTResponse iOTResponseCheckError5 = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.videoControl.get_rotation_degree : null);
            if (iOTResponseCheckError5 == null) {
                iOTResponseCheckError5 = iOTRequest.clone(IOTResponseStatus.SUCCESS, resolveGetVideoRotationDegreeResponse(response));
            }
            getMultiCameraSettingResponse.setGetVideoRotationDegreeResponse(iOTResponseCheckError5);
            IOTResponse iOTResponseCheckError6 = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.dayNight.get_mode : null);
            if (iOTResponseCheckError6 == null) {
                iOTResponseCheckError6 = iOTRequest.clone(IOTResponseStatus.SUCCESS, resolveGetDayNightModeResponse(response));
            }
            getMultiCameraSettingResponse.setGetDayNightModeResponse(iOTResponseCheckError6);
            IOTResponse iOTResponseCheckError7 = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.dayNight.get_force_lamp_time : null);
            if (iOTResponseCheckError7 == null) {
                iOTResponseCheckError7 = iOTRequest.clone(IOTResponseStatus.SUCCESS, resolveGetForceLampTimeResponse(response));
            }
            getMultiCameraSettingResponse.setGetForceLampTimeResponse(iOTResponseCheckError7);
            IOTResponse iOTResponseCheckError8 = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.delivery.get_local_clip_is_enable : null);
            if (iOTResponseCheckError8 == null) {
                iOTResponseCheckError8 = iOTRequest.clone(IOTResponseStatus.SUCCESS, resolveGetCloudStorageStatusResponse(response));
            }
            getMultiCameraSettingResponse.setGetCloudStorageStatusResponse(iOTResponseCheckError8);
            IOTResponse iOTResponseCheckError9 = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.delivery.get_clip_audio_is_enable : null);
            if (iOTResponseCheckError9 == null) {
                iOTResponseCheckError9 = iOTRequest.clone(IOTResponseStatus.SUCCESS, resolveGetClipAudioEnableResponse(response));
            }
            getMultiCameraSettingResponse.setGetClipAudioEnableResponse(iOTResponseCheckError9);
            IOTResponse iOTResponseCheckError10 = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.sdCard.get_sd_card_state : null);
            if (iOTResponseCheckError10 == null) {
                iOTResponseCheckError10 = iOTRequest.clone(IOTResponseStatus.SUCCESS, resolveGetSdCardStateResponse(response));
            }
            getMultiCameraSettingResponse.setGetSdCardStateResponse(iOTResponseCheckError10);
            IOTResponse iOTResponseCheckError11 = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.videoOnDemand.get_is_enable : null);
            if (iOTResponseCheckError11 == null) {
                iOTResponseCheckError11 = iOTRequest.clone(IOTResponseStatus.SUCCESS, resolveGetCVRStatusResponse(response));
            }
            getMultiCameraSettingResponse.setGetCVRStatusResponse(iOTResponseCheckError11);
            return IOTResponse.builder().status(IOTResponseStatus.SUCCESS).statusCode(200).data(getMultiCameraSettingResponse).build();
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetNightVisionMotionSettingResponse> getNightVisionAndMotionSetting(IOTRequest<GetNightVisionMotionSettingRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newMultiCameraSettingCommand(generateOutdoorCameraNightVisionCommandMap())).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            GetNightVisionMotionSettingResponse getNightVisionMotionSettingResponse = new GetNightVisionMotionSettingResponse();
            IOTResponse iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.dayNight.get_night_vision_mode : null);
            if (iOTResponseCheckError == null) {
                iOTResponseCheckError = iOTRequest.clone(IOTResponseStatus.SUCCESS, resolveGetNightVisionModeResponse(response));
            }
            getNightVisionMotionSettingResponse.setGetNightVisionModeResponse(iOTResponseCheckError);
            IOTResponse iOTResponseCheckError2 = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.motionDetect.get_is_enable : null);
            if (iOTResponseCheckError2 == null) {
                iOTResponseCheckError2 = iOTRequest.clone(IOTResponseStatus.SUCCESS, resolveGetMotionDetectEnableResponse(response));
            }
            getNightVisionMotionSettingResponse.setGetMotionDetectionResponse(iOTResponseCheckError2);
            return IOTResponse.builder().status(IOTResponseStatus.SUCCESS).statusCode(200).data(getNightVisionMotionSettingResponse).build();
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetNightVisionModeResponse> getNightVisionMode(IOTRequest<GetNightVisionModeRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newDayNightCommand(LinkieCameraCommand.DayNight.GetNightVisionMode.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetNightVisionModeResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.dayNight.get_night_vision_mode : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetNightVisionModeResponse getNightVisionModeResponse = new GetNightVisionModeResponse();
            getNightVisionModeResponse.setNightVisionMode(NightVisionMode.fromValue(response.dayNight.get_night_vision_mode.value));
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getNightVisionModeResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetOSDLogoEnableResponse> getOSDLogoEnable(IOTRequest<GetOSDLogoEnableRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newOSDCommand(LinkieCameraCommand.OSD.GetOSDLogoEnable.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetOSDLogoEnableResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.osd.get_logo_is_enable : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetOSDLogoEnableResponse getOSDLogoEnableResponse = new GetOSDLogoEnableResponse();
            LinkieCameraCommand.OSD.GetOSDLogoEnable getOSDLogoEnable = response.osd.get_logo_is_enable;
            if (getOSDLogoEnable != null) {
                getOSDLogoEnableResponse.setEnabled("on".equals(getOSDLogoEnable.value));
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getOSDLogoEnableResponse);
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetOSDTimeEnableResponse> getOSDTimeEnable(IOTRequest<GetOSDTimeEnableRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newOSDCommand(LinkieCameraCommand.OSD.GetOSDTimeEnable.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetOSDTimeEnableResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.osd.get_time_is_enable : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetOSDTimeEnableResponse getOSDTimeEnableResponse = new GetOSDTimeEnableResponse();
            LinkieCameraCommand.OSD.GetOSDTimeEnable getOSDTimeEnable = response.osd.get_time_is_enable;
            if (getOSDTimeEnable != null) {
                getOSDTimeEnableResponse.setEnabled("on".equals(getOSDTimeEnable.value));
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getOSDTimeEnableResponse);
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetDoorbellCameraSettingsResponse> getOutdoorCameraSettings(IOTRequest<GetOutdoorCameraSettingsRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newMultiCameraSettingCommand(generateOutdoorCameraSettingsCommandMap())).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            GetOutdoorCameraSettingsResponse getOutdoorCameraSettingsResponse = new GetOutdoorCameraSettingsResponse();
            IOTResponse iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.cameraSwitch.get_is_enable : null);
            if (iOTResponseCheckError == null) {
                iOTResponseCheckError = iOTRequest.clone(IOTResponseStatus.SUCCESS, resolveGetEnableResponse(response));
            }
            getOutdoorCameraSettingsResponse.setGetEnableResponse(iOTResponseCheckError);
            IOTResponse iOTResponseCheckError2 = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.panTiltZoomControl.get_ptz_tracking_is_enable : null);
            if (iOTResponseCheckError2 == null) {
                iOTResponseCheckError2 = iOTRequest.clone(IOTResponseStatus.SUCCESS, resolveGetPanTiltMotionTrackingEnabledResponse(response));
            }
            getOutdoorCameraSettingsResponse.setGetPanTiltMotionTrackingEnabledResponse(iOTResponseCheckError2);
            IOTResponse iOTResponseCheckError3 = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.led.get_status : null);
            if (iOTResponseCheckError3 == null) {
                iOTResponseCheckError3 = iOTRequest.clone(IOTResponseStatus.SUCCESS, resolveGetLedResponse(response));
            }
            getOutdoorCameraSettingsResponse.setGetLedResponse(iOTResponseCheckError3);
            IOTResponse iOTResponseCheckError4 = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.videoControl.get_rotation_degree : null);
            if (iOTResponseCheckError4 == null) {
                iOTResponseCheckError4 = iOTRequest.clone(IOTResponseStatus.SUCCESS, resolveGetVideoRotationDegreeResponse(response));
            }
            getOutdoorCameraSettingsResponse.setGetVideoRotationDegreeResponse(iOTResponseCheckError4);
            IOTResponse iOTResponseCheckError5 = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.dayNight.get_mode : null);
            if (iOTResponseCheckError5 == null) {
                iOTResponseCheckError5 = iOTRequest.clone(IOTResponseStatus.SUCCESS, resolveGetDayNightModeResponse(response));
            }
            getOutdoorCameraSettingsResponse.setGetDayNightModeResponse(iOTResponseCheckError5);
            IOTResponse iOTResponseCheckError6 = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.delivery.get_clip_audio_is_enable : null);
            if (iOTResponseCheckError6 == null) {
                iOTResponseCheckError6 = iOTRequest.clone(IOTResponseStatus.SUCCESS, resolveGetClipAudioEnableResponse(response));
            }
            getOutdoorCameraSettingsResponse.setGetClipAudioEnableResponse(iOTResponseCheckError6);
            IOTResponse iOTResponseCheckError7 = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.sdCard.get_sd_card_state : null);
            if (iOTResponseCheckError7 == null) {
                iOTResponseCheckError7 = iOTRequest.clone(IOTResponseStatus.SUCCESS, resolveGetSdCardStateResponse(response));
            }
            getOutdoorCameraSettingsResponse.setGetSdCardStateResponse(iOTResponseCheckError7);
            IOTResponse iOTResponseCheckError8 = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.videoOnDemand.get_is_enable : null);
            if (iOTResponseCheckError8 == null) {
                iOTResponseCheckError8 = iOTRequest.clone(IOTResponseStatus.SUCCESS, resolveGetCVRStatusResponse(response));
            }
            getOutdoorCameraSettingsResponse.setGetCVRStatusResponse(iOTResponseCheckError8);
            IOTResponse iOTResponseCheckError9 = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.cameraSiren.get_config : null);
            if (iOTResponseCheckError9 == null) {
                iOTResponseCheckError9 = iOTRequest.clone(IOTResponseStatus.SUCCESS, resolveGetSirenConfigResponse(response));
            }
            getOutdoorCameraSettingsResponse.setGetSirenConfigResponse(iOTResponseCheckError9);
            return IOTResponse.builder().status(IOTResponseStatus.SUCCESS).statusCode(200).data(getOutdoorCameraSettingsResponse).build();
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetPersonDetectAreaResponse> getPersonDetectArea(IOTRequest<GetPersonDetectAreaRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newPersonDetectCommand(LinkieCameraCommand.Intelligence.GetPersonDetectionArea.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetPersonDetectAreaResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.intelligence.get_pd_area : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetPersonDetectAreaResponse getPersonDetectAreaResponse = new GetPersonDetectAreaResponse();
            getPersonDetectAreaResponse.setDetectAreaList(response.intelligence.get_pd_area.area);
            getPersonDetectAreaResponse.setMax(response.intelligence.get_pd_area.max);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getPersonDetectAreaResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetPowerFrequencyResponse> getPowerFrequency(IOTRequest<GetPowerFrequencyRequest> iOTRequest) {
        Integer num;
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newVideoControlCommand(LinkieCameraCommand.VideoControl.GetPowerFrequency.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetPowerFrequencyResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.videoControl.get_power_frequency : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetPowerFrequencyResponse getPowerFrequencyResponse = new GetPowerFrequencyResponse();
            if (response != null && (num = response.videoControl.get_power_frequency.value) != null) {
                getPowerFrequencyResponse.setFrequency(num);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getPowerFrequencyResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetPowerSaveModeResponse> getPowerSaveMode(IOTRequest<GetPowerSaveModeRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newBatteryCommand(LinkieCameraCommand.Battery.GetPowerSave.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetPowerSaveModeResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.battery.get_power_save : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetPowerSaveModeResponse getPowerSaveModeResponse = new GetPowerSaveModeResponse();
            getPowerSaveModeResponse.setDevicePowerSaveModeSetting(PowerSaveModeType.fromValue(response.battery.get_power_save.value));
            String str = response.battery.get_power_save.cur_status;
            if (str != null) {
                getPowerSaveModeResponse.setCurrentPowerSaveModeStatus(PowerSaveModeType.fromValue(str));
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getPowerSaveModeResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetPreviewSnapshotResponse> getPreviewSnapshot(IOTRequest<GetPreviewSnapshotRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newRelayCommand(LinkieCameraCommand.Relay.GetPreviewSnapshot.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetPreviewSnapshotResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.relay.get_preview_snapshot : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetPreviewSnapshotResponse getPreviewSnapshotResponse = new GetPreviewSnapshotResponse();
            getPreviewSnapshotResponse.setPath(response.relay.get_preview_snapshot.path);
            getPreviewSnapshotResponse.setApiServerURL(response.relay.get_preview_snapshot.api_srv_url);
            String str = response.relay.get_preview_snapshot.timestamp;
            if (str != null) {
                try {
                    getPreviewSnapshotResponse.setTimeStamp(Long.valueOf(str));
                } catch (NumberFormatException e11) {
                    this.logger.n(e11.getMessage(), e11);
                }
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getPreviewSnapshotResponse);
        } catch (Exception e12) {
            return IOTUtils.I(iOTRequest, e12);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetPubIPResponse> getPubIP(IOTRequest<GetPubIPRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newUPNPCommand(LinkieCameraCommand.UPNP.GetPubIp.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetPubIPResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.upnp.get_pub_ip : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetPubIPResponse getPubIPResponse = new GetPubIPResponse();
            LinkieCameraCommand.UPNP.GetPubIp getPubIp = response.upnp.get_pub_ip;
            if (getPubIp != null) {
                getPubIPResponse.setIp(getPubIp.f72180ip);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getPubIPResponse);
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetQuickResponseListResponse> getQuickResponseList(IOTRequest<GetQuickResponseListRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newAudioCommand(LinkieCameraCommand.Audio.GetQuickresList.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetQuickResponseListResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.audio.get_quickres_list : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetQuickResponseListResponse getQuickResponseListResponse = new GetQuickResponseListResponse();
            getQuickResponseListResponse.setMaxFile(response.audio.get_quickres_list.max_files);
            ArrayList arrayList = new ArrayList();
            for (LinkieCameraCommand.QuickResponseFileInfo quickResponseFileInfo : response.audio.get_quickres_list.files) {
                QuickResponseFile quickResponseFile = new QuickResponseFile();
                quickResponseFile.setFileId(quickResponseFileInfo.file_id);
                quickResponseFile.setFileContent(quickResponseFileInfo.file_content);
                quickResponseFile.setFileTime(quickResponseFileInfo.file_time);
                arrayList.add(quickResponseFile);
            }
            getQuickResponseListResponse.setFiles(arrayList);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getQuickResponseListResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetScheduleResponse> getSchedule(IOTRequest<GetScheduleRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newScheduleCommand(LinkieCameraCommand.Schedule.GetRules.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetScheduleResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.schedule.get_rules : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetScheduleResponse getScheduleResponse = new GetScheduleResponse();
            LinkieCameraCommand.Schedule schedule = response.schedule;
            if (schedule != null) {
                LinkieCameraCommand.Schedule.GetRules getRules = schedule.get_rules;
                ArrayList arrayList = new ArrayList();
                List<LinkieCameraCommand.Schedule.Rule> list = getRules.rule_list;
                if (list != null) {
                    for (LinkieCameraCommand.Schedule.Rule rule : list) {
                        Schedule schedule2 = new Schedule();
                        arrayList.add(schedule2);
                        schedule2.setId(rule.f72179id);
                        schedule2.setName(rule.name);
                        schedule2.setEnabled(Boolean.valueOf(rule.enable.booleanValue()));
                        schedule2.setRepeating(Boolean.valueOf(rule.repeat.intValue() == 1));
                        schedule2.setMin(rule.smin);
                        Integer num = rule.stime_opt;
                        if (num != null) {
                            schedule2.setTimeOption(Schedule.TimeOption.fromValue(num.intValue()));
                        }
                        Integer num2 = rule.sact;
                        if (num2 != null) {
                            schedule2.setAction(Action.fromValue(num2.intValue()));
                        }
                        schedule2.setYear(rule.year);
                        schedule2.setMonth(rule.month);
                        schedule2.setDay(rule.day);
                        List<Integer> list2 = rule.wday;
                        if (list2 != null) {
                            schedule2.setWday(list2);
                        }
                    }
                }
                getScheduleResponse.setScheduleList(arrayList);
                getScheduleResponse.setEnable(getRules.enable);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getScheduleResponse);
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetSensitivityLevelResponse> getSensitivityLevel(IOTRequest<GetSensitivityLevelRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newMotionDetectCommand(LinkieCameraCommand.MotionDetect.GetSensitivityLevel.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetSensitivityLevelResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.motionDetect.get_sensitivity_level : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetSensitivityLevelResponse getSensitivityLevelResponse = new GetSensitivityLevelResponse();
            getSensitivityLevelResponse.setDayModeLevel(response.motionDetect.get_sensitivity_level.day_mode_level);
            getSensitivityLevelResponse.setNightModeLevel(response.motionDetect.get_sensitivity_level.night_mode_level);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getSensitivityLevelResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.siren.AbstractSiren, com.tplinkra.iot.devices.siren.Siren
    public IOTResponse<GetSirenConfigResponse> getSirenConfig(IOTRequest<GetSirenConfigRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newSirenCommand(LinkieCameraCommand.CameraSiren.GetConfig.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetSirenConfigResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.cameraSiren.get_config : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetSirenConfigResponse getSirenConfigResponse = new GetSirenConfigResponse();
            getSirenConfigResponse.setEnable(response.cameraSiren.get_config.enable);
            getSirenConfigResponse.setVolume(response.cameraSiren.get_config.volume);
            getSirenConfigResponse.setDuration(response.cameraSiren.get_config.duration);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getSirenConfigResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.siren.AbstractSiren, com.tplinkra.iot.devices.siren.Siren
    public IOTResponse<GetSirenStateResponse> getSirenState(IOTRequest<GetSirenStateRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newSirenCommand(LinkieCameraCommand.CameraSiren.GetState.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetSirenStateResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.cameraSiren.get_state : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetSirenStateResponse getSirenStateResponse = new GetSirenStateResponse();
            getSirenStateResponse.setState(Integer.valueOf("on".equalsIgnoreCase(response.cameraSiren.get_state.value) ? 1 : 0));
            getSirenStateResponse.setTimeLeft(response.cameraSiren.get_state.time_left);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getSirenStateResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetSoundDetectEnableResponse> getSoundDetectEnable(IOTRequest<GetSoundDetectEnableRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newSoundDetectCommand(LinkieCameraCommand.SoundDetect.GetEnable.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetSoundDetectEnableResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.soundDetect.get_is_enable : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetSoundDetectEnableResponse getSoundDetectEnableResponse = new GetSoundDetectEnableResponse();
            String str = response.soundDetect.get_is_enable.value;
            if (str != null) {
                getSoundDetectEnableResponse.setEnabled(Boolean.valueOf(str.equals("on")));
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getSoundDetectEnableResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetSoundDetectSensitivityResponse> getSoundDetectSensitivity(IOTRequest<GetSoundDetectSensitivityRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newSoundDetectCommand(LinkieCameraCommand.SoundDetect.GetSensitivity.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetSoundDetectSensitivityResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.soundDetect.get_sensitivity : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetSoundDetectSensitivityResponse getSoundDetectSensitivityResponse = new GetSoundDetectSensitivityResponse();
            getSoundDetectSensitivityResponse.setSensitivity(Sensitivity.fromValue(response.soundDetect.get_sensitivity.value));
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getSoundDetectSensitivityResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetSystemInfoResponse> getSystemInfo(IOTRequest<GetSystemInfoRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newSysInfoCommand(LinkieCameraCommand.SysInfo.GetSysInfo.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetSystemInfoResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.sysInfo.get_sysinfo : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            CameraGetSystemInfoResponse cameraGetSystemInfoResponse = new CameraGetSystemInfoResponse();
            IOTResponse iOTResponseClone = iOTRequest.clone(IOTResponseStatus.SUCCESS, cameraGetSystemInfoResponse);
            LinkieCameraCommand.SysInfo.GetSysInfo getSysInfo = response.sysInfo.get_sysinfo;
            cameraGetSystemInfoResponse.setMac(getSysInfo.system.mic_mac);
            cameraGetSystemInfoResponse.setOemId(getSysInfo.system.oemId);
            cameraGetSystemInfoResponse.setType(getSysInfo.system.type);
            cameraGetSystemInfoResponse.setAlias(getSysInfo.system.alias);
            cameraGetSystemInfoResponse.setHardwareId(getSysInfo.system.hwId);
            cameraGetSystemInfoResponse.setSoftwareVersion(getSysInfo.system.sw_ver);
            cameraGetSystemInfoResponse.setDeviceName(getSysInfo.system.dev_name);
            cameraGetSystemInfoResponse.setDeviceId(getSysInfo.system.deviceId);
            cameraGetSystemInfoResponse.setModel(getSysInfo.system.model);
            cameraGetSystemInfoResponse.setHardwareVersion(getSysInfo.system.hw_ver);
            cameraGetSystemInfoResponse.setUpdating(getSysInfo.system.updating);
            cameraGetSystemInfoResponse.setCameraSwitchState(CameraSwitchState.fromValue(getSysInfo.system.camera_switch));
            cameraGetSystemInfoResponse.setAccountId(getSysInfo.system.account_id);
            cameraGetSystemInfoResponse.setCipherOptions(getSysInfo.system.c_opt);
            cameraGetSystemInfoResponse.setAudioType(getSysInfo.system.a_type);
            cameraGetSystemInfoResponse.setIntelligenceFeatures(getSysInfo.system.f_list);
            cameraGetSystemInfoResponse.setNewFeature(getSysInfo.system.new_feature);
            cameraGetSystemInfoResponse.setDoNotDisturbSwitchState(DoNotDisturbSwitchState.fromValue(getSysInfo.system.dnd_switch));
            cameraGetSystemInfoResponse.setStreamVersion(getSysInfo.system.stream_version);
            String str = getSysInfo.system.resolution;
            if (!TextUtils.a(str)) {
                cameraGetSystemInfoResponse.setResolution(VideoResolution.fromValue(str));
            }
            cameraGetSystemInfoResponse.setLastActivityTimeStamp(getSysInfo.system.last_activity_timestamp);
            Integer num = getSysInfo.system.battery_percent;
            if (num != null) {
                cameraGetSystemInfoResponse.setBatteryLevel(num);
            }
            CameraPowerMode cameraPowerModeFromValue = CameraPowerMode.fromValue(getSysInfo.system.power);
            if (cameraPowerModeFromValue != null) {
                cameraGetSystemInfoResponse.setPowerMode(cameraPowerModeFromValue);
            }
            CameraChargeMode cameraChargeModeFromValue = CameraChargeMode.fromValue(getSysInfo.system.battery_charging);
            if (cameraPowerModeFromValue != null) {
                cameraGetSystemInfoResponse.setChargeMode(cameraChargeModeFromValue);
            }
            cameraGetSystemInfoResponse.setRssi(getSysInfo.system.rssi);
            cameraGetSystemInfoResponse.setOnline(getSysInfo.system.online);
            return iOTResponseClone;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetTimeResponse> getTime(IOTRequest<GetTimeRequest> iOTRequest) {
        LinkieCameraCommand.CameraTimeSetting cameraTimeSetting;
        LinkieCameraCommand.CameraTimeSetting.GetTime getTime;
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newDateTimeCommand(LinkieCameraCommand.CameraTimeSetting.GetTime.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetTimeResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.dateTime.get_time : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            IOTResponse<GetTimeZoneResponse> timeZone = getTimeZone(iOTRequest.clone(new GetTimeZoneRequest()));
            IOTUtils.a(timeZone);
            GetTimeZoneResponse data = timeZone.getData();
            GetTimeResponse getTimeResponse = new GetTimeResponse();
            if (response != null && (cameraTimeSetting = response.dateTime) != null && (getTime = cameraTimeSetting.get_time) != null) {
                DateTime dateTime = new DateTime(getTime.epoch_sec.longValue() * 1000);
                if (!TextUtils.a(data.getTimezoneId())) {
                    dateTime = dateTime.withZone(DateTimeZone.forID(data.getTimezoneId()));
                }
                getTimeResponse.setYear(Integer.valueOf(dateTime.getYear()));
                getTimeResponse.setMonth(Integer.valueOf(dateTime.getMonthOfYear()));
                getTimeResponse.setDay(Integer.valueOf(dateTime.getDayOfMonth()));
                getTimeResponse.setHour(Integer.valueOf(dateTime.getHourOfDay()));
                getTimeResponse.setMinutes(Integer.valueOf(dateTime.getMinuteOfHour()));
                getTimeResponse.setSeconds(Integer.valueOf(dateTime.getSecondOfMinute()));
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getTimeResponse);
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetTimeZoneResponse> getTimeZone(IOTRequest<GetTimeZoneRequest> iOTRequest) {
        LinkieCameraCommand.CameraTimeSetting cameraTimeSetting;
        LinkieCameraCommand.CameraTimeSetting.GetTimeZone getTimeZone;
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newDateTimeCommand(LinkieCameraCommand.CameraTimeSetting.GetTimeZone.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetTimeZoneResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.dateTime.get_time_zone : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetTimeZoneResponse getTimeZoneResponse = new GetTimeZoneResponse();
            if (response != null && (cameraTimeSetting = response.dateTime) != null && (getTimeZone = cameraTimeSetting.get_time_zone) != null) {
                if (Utils.k0(getTimeZone.area)) {
                    getTimeZoneResponse.setTimezoneId(getTimeZone.area);
                }
                if (Utils.k0(getTimeZone.timezone)) {
                    try {
                        String[] strArrSplit = getTimeZone.timezone.split(UTC);
                        if (strArrSplit.length > 0) {
                            getTimeZoneResponse.setUtcOffset(strArrSplit[1]);
                        }
                    } catch (PatternSyntaxException e11) {
                        this.logger.n(e11.getMessage(), e11);
                    }
                }
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getTimeZoneResponse);
        } catch (Exception e12) {
            this.logger.n(e12.getMessage(), e12);
            return IOTUtils.I(iOTRequest, e12);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetUpnpCommStatusResponse> getUpnpCommStatus(IOTRequest<GetUpnpCommStatusRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newUPNPCommand(LinkieCameraCommand.UPNP.GetUpnpCommstatus.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetUpnpCommStatusResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.upnp.get_upnp_commstatus : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetUpnpCommStatusResponse getUpnpCommStatusResponse = new GetUpnpCommStatusResponse();
            LinkieCameraCommand.UPNP.GetUpnpCommstatus getUpnpCommstatus = response.upnp.get_upnp_commstatus;
            if (getUpnpCommstatus != null) {
                List<LinkieCameraCommand.UpnpCommStatus> list = getUpnpCommstatus.comm_list;
                ArrayList arrayList = new ArrayList();
                if (list != null) {
                    for (LinkieCameraCommand.UpnpCommStatus upnpCommStatus : list) {
                        UpnpCommStatus upnpCommStatus2 = new UpnpCommStatus();
                        upnpCommStatus2.setStatus(UpnpStatus.parseValue(upnpCommStatus.comm_status));
                        upnpCommStatus2.setDesc(UpnpDesc.parseValue(upnpCommStatus.desc));
                        Long l11 = upnpCommStatus.timestamp;
                        upnpCommStatus2.setTimestamp(l11 != null ? l11.longValue() : -1L);
                        arrayList.add(upnpCommStatus2);
                    }
                }
                getUpnpCommStatusResponse.setCommStatusList(arrayList);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getUpnpCommStatusResponse);
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetUpnpInfoResponse> getUpnpInfo(IOTRequest<GetUpnpInfoRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newUPNPCommand(LinkieCameraCommand.UPNP.GetUpnpInfo.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetUpnpInfoResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.upnp.get_upnp_info : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetUpnpInfoResponse getUpnpInfoResponse = new GetUpnpInfoResponse();
            LinkieCameraCommand.UPNP.GetUpnpInfo getUpnpInfo = response.upnp.get_upnp_info;
            if (getUpnpInfo != null) {
                getUpnpInfoResponse.setEnabled("on".equalsIgnoreCase(getUpnpInfo.enabled));
                getUpnpInfoResponse.setMode(response.upnp.get_upnp_info.mode);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getUpnpInfoResponse);
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetUpnpStatusResponse> getUpnpStatus(IOTRequest<GetUpnpStatusRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newUPNPCommand(LinkieCameraCommand.UPNP.GetUpnpStatus.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetUpnpStatusResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.upnp.get_upnp_status : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetUpnpStatusResponse getUpnpStatusResponse = new GetUpnpStatusResponse();
            LinkieCameraCommand.UPNP.GetUpnpStatus getUpnpStatus = response.upnp.get_upnp_status;
            if (getUpnpStatus != null) {
                List<LinkieCameraCommand.UpnpEntryInfo> list = getUpnpStatus.entry_list;
                ArrayList arrayList = new ArrayList();
                if (list != null) {
                    for (LinkieCameraCommand.UpnpEntryInfo upnpEntryInfo : list) {
                        UpnpEntry upnpEntry = new UpnpEntry();
                        upnpEntry.setIpaddr(upnpEntryInfo.ipaddr);
                        upnpEntry.setStatus("on".equalsIgnoreCase(upnpEntryInfo.status));
                        upnpEntry.setProto(upnpEntryInfo.proto);
                        Integer num = upnpEntryInfo.inner_port;
                        int iIntValue = -1;
                        upnpEntry.setInnerPort(num != null ? num.intValue() : -1);
                        upnpEntry.setDesc(upnpEntryInfo.desc);
                        Integer num2 = upnpEntryInfo.ext_port;
                        if (num2 != null) {
                            iIntValue = num2.intValue();
                        }
                        upnpEntry.setExtPort(iIntValue);
                        arrayList.add(upnpEntry);
                    }
                }
                getUpnpStatusResponse.setEntryList(arrayList);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getUpnpStatusResponse);
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetVideoChannelQualityResponse> getVideoChannelQuality(IOTRequest<GetVideoChannelQualityRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newVideoControlCommand(LinkieCameraCommand.VideoControl.GetChannelQuality.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetVideoChannelQualityResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.videoControl.get_channel_quality : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetVideoChannelQualityResponse getVideoChannelQualityResponse = new GetVideoChannelQualityResponse();
            ArrayList arrayList = new ArrayList();
            getVideoChannelQualityResponse.setVideoChannelList(arrayList);
            for (VideoChannel videoChannel : response.videoControl.get_channel_quality.value) {
                VideoChannel videoChannel2 = new VideoChannel();
                videoChannel2.setChannel(videoChannel.getChannel());
                videoChannel2.setQuality(videoChannel.getQuality());
                arrayList.add(videoChannel2);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getVideoChannelQualityResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetVideoResolutionResponse> getVideoResolution(IOTRequest<GetVideoResolutionRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newVideoControlCommand(LinkieCameraCommand.VideoControl.GetResolution.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetVideoResolutionResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.videoControl.get_resolution : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetVideoResolutionResponse getVideoResolutionResponse = new GetVideoResolutionResponse();
            List<VideoChannelResolution> list = response.videoControl.get_resolution.value;
            if (list != null && list.size() > 0) {
                VideoChannelResolution videoChannelResolution = response.videoControl.get_resolution.value.get(0);
                getVideoResolutionResponse.setChannel(videoChannelResolution.getChannel());
                if (videoChannelResolution.getResolution() != null) {
                    getVideoResolutionResponse.setVideoResolution(VideoResolution.fromValue(videoChannelResolution.getResolution()));
                }
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getVideoResolutionResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<GetVideoRotationDegreeResponse> getVideoRotationDegree(IOTRequest<GetVideoRotationDegreeRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newVideoControlCommand(LinkieCameraCommand.VideoControl.GetRotationDegree.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetVideoRotationDegreeResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.videoControl.get_rotation_degree : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetVideoRotationDegreeResponse getVideoRotationDegreeResponse = new GetVideoRotationDegreeResponse();
            getVideoRotationDegreeResponse.setRotationDegree(response.videoControl.get_rotation_degree.value);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getVideoRotationDegreeResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetWiFiInfoResponse> getWiFiInfo(IOTRequest<GetWiFiInfoRequest> iOTRequest) {
        List<LinkieCameraCommand.NetworkInfo> list;
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newWirelessCommand(LinkieCameraCommand.Wireless.GetUplink.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<GetWiFiInfoResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.wireless.get_uplink : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            GetWiFiInfoResponse getWiFiInfoResponse = new GetWiFiInfoResponse();
            ArrayList arrayList = new ArrayList();
            getWiFiInfoResponse.setWifiInfoList(arrayList);
            LinkieCameraCommand.Wireless.GetUplink getUplink = response.wireless.get_uplink;
            if (getUplink != null && (list = getUplink.uplink_info) != null) {
                for (LinkieCameraCommand.NetworkInfo networkInfo : list) {
                    AccessPoint accessPoint = new AccessPoint();
                    arrayList.add(accessPoint);
                    accessPoint.setSsid(networkInfo.ssid);
                    accessPoint.setBssid(networkInfo.bssid);
                    accessPoint.setSecured(networkInfo.secured);
                    if (!Utils.h0(networkInfo.encryption)) {
                        if (networkInfo.encryption.equals("WEP")) {
                            accessPoint.setKeyType(AccessPointKeyType.WEP);
                            accessPoint.setCipherType(AccessPointCipherType.NONE);
                        } else {
                            accessPoint.setKeyType(AccessPointKeyType.fromValue(networkInfo.wpa_mode));
                            accessPoint.setCipherType(AccessPointCipherType.fromValue(networkInfo.encryption));
                        }
                    }
                    accessPoint.setRssi(networkInfo.rssi);
                    try {
                        String str = networkInfo.channel;
                        if (str != null) {
                            accessPoint.setChannel(Integer.valueOf(Integer.parseInt(str)));
                        }
                    } catch (NumberFormatException e11) {
                        this.logger.n(e11.getMessage(), e11);
                    }
                }
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, getWiFiInfoResponse);
        } catch (Exception e12) {
            this.logger.n(e12.getMessage(), e12);
            return iOTRequest.clone(e12);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<RebootResponse> reboot(IOTRequest<RebootRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            LinkieCameraCommand linkieCameraCommandNewSystemCommand = LinkieCameraUtils.newSystemCommand(LinkieCameraCommand.CameraSystem.SetReboot.class);
            RebootRequest rebootRequest = (RebootRequest) iOTRequest.getData();
            if (rebootRequest != null) {
                linkieCameraCommandNewSystemCommand.system.set_reboot.delay_sec = Integer.valueOf(rebootRequest.getDelay());
            }
            iOTRequest.getIotContext().getDeviceContext().setProtocol(Protocol.TCP);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewSystemCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<RebootResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.system.set_reboot : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new RebootResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<ResetResponse> reset(IOTRequest<ResetRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            LinkieCameraCommand linkieCameraCommandNewSystemCommand = LinkieCameraUtils.newSystemCommand(LinkieCameraCommand.CameraSystem.SetResetConfig.class);
            ResetRequest resetRequest = (ResetRequest) iOTRequest.getData();
            if (resetRequest != null) {
                linkieCameraCommandNewSystemCommand.system.set_reset_config.isfullreset = resetRequest.getFullReset();
            }
            iOTRequest.getIotContext().getDeviceContext().setProtocol(Protocol.TCP);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewSystemCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<ResetResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.system.set_reset_config : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new ResetResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<ScanWiFiResponse> scanWiFi(IOTRequest<ScanWiFiRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            ScanWiFiRequest scanWiFiRequest = (ScanWiFiRequest) iOTRequest.getData();
            LinkieCameraCommand linkieCameraCommandNewWirelessCommand = LinkieCameraUtils.newWirelessCommand(LinkieCameraCommand.Wireless.GetAPList.class);
            if (scanWiFiRequest != null) {
                if (scanWiFiRequest.getBand() != null) {
                    String value = scanWiFiRequest.getBand().getValue();
                    if (WirelessBand.BAND_BOTH.equals(scanWiFiRequest.getBand())) {
                        value = value.toLowerCase();
                    }
                    linkieCameraCommandNewWirelessCommand.wireless.get_ap_list.band = value;
                }
                if (scanWiFiRequest.getRefresh() != null) {
                    linkieCameraCommandNewWirelessCommand.wireless.get_ap_list.scan = Boolean.valueOf(scanWiFiRequest.getRefresh().intValue() > 0);
                }
                if (scanWiFiRequest.getScanType() != null) {
                    linkieCameraCommandNewWirelessCommand.wireless.get_ap_list.scan_type = scanWiFiRequest.getScanType().getValue();
                }
            }
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewWirelessCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<ScanWiFiResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.wireless.get_ap_list : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            ScanWiFiResponse scanWiFiResponse = new ScanWiFiResponse();
            ArrayList arrayList = new ArrayList();
            scanWiFiResponse.setAccessPoints(arrayList);
            IOTResponse iOTResponseClone = iOTRequest.clone(IOTResponseStatus.SUCCESS, scanWiFiResponse);
            LinkieCameraCommand.Wireless.GetAPList getAPList = response.wireless.get_ap_list;
            if (getAPList != null) {
                String str = getAPList.wpa3_supported;
                if (str == null) {
                    scanWiFiResponse.setWpa3Support(null);
                } else {
                    scanWiFiResponse.setWpa3Support(Boolean.valueOf("true".equalsIgnoreCase(str)));
                }
                List<LinkieCameraCommand.NetworkInfo> list = getAPList.ap_info;
                if (list != null) {
                    for (LinkieCameraCommand.NetworkInfo networkInfo : list) {
                        AccessPoint accessPoint = new AccessPoint();
                        arrayList.add(accessPoint);
                        accessPoint.setSsid(networkInfo.ssid);
                        accessPoint.setBssid(networkInfo.bssid);
                        accessPoint.setSecured(networkInfo.secured);
                        if (!Utils.h0(networkInfo.encryption)) {
                            if (networkInfo.encryption.equals("WEP")) {
                                accessPoint.setKeyType(AccessPointKeyType.WEP);
                                accessPoint.setCipherType(AccessPointCipherType.NONE);
                            } else {
                                accessPoint.setKeyType(AccessPointKeyType.fromValue(networkInfo.wpa_mode));
                                accessPoint.setCipherType(AccessPointCipherType.fromValue(networkInfo.encryption));
                            }
                        }
                        accessPoint.setRssi(networkInfo.rssi);
                        try {
                            String str2 = networkInfo.channel;
                            if (str2 != null) {
                                accessPoint.setChannel(Integer.valueOf(Integer.parseInt(str2)));
                            }
                        } catch (NumberFormatException e11) {
                            this.logger.n(e11.getMessage(), e11);
                        }
                    }
                }
            }
            return iOTResponseClone;
        } catch (Exception e12) {
            return IOTUtils.I(iOTRequest, e12);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetButtonLedResponse> setButtonLed(IOTRequest<SetButtonLedRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetButtonLedRequest setButtonLedRequest = (SetButtonLedRequest) iOTRequest.getData();
            LinkieCameraCommand linkieCameraCommandNewLedCommand = LinkieCameraUtils.newLedCommand(LinkieCameraCommand.LED.SetButtonLedStatus.class);
            if (linkieCameraCommandNewLedCommand != null && setButtonLedRequest.getEnable() != null && setButtonLedRequest.getEnable().intValue() == 1) {
                linkieCameraCommandNewLedCommand.led.set_buttonled_status.value = "on";
            } else if (linkieCameraCommandNewLedCommand != null) {
                linkieCameraCommandNewLedCommand.led.set_buttonled_status.value = "off";
            }
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewLedCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetButtonLedResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.led.set_buttonled_status : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetButtonLedResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetCameraHomeAwaySettingsFirstResponse> setCameraHomeAwayFirstSettings(IOTRequest<SetCameraHomeAwaySettingsFirstRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            LinkieCameraCommand linkieCameraCommandNewMultiCameraSettingCommand = LinkieCameraUtils.newMultiCameraSettingCommand(generateCameraHomeAwaySettingsFirstCommandMap());
            String str = "on";
            linkieCameraCommandNewMultiCameraSettingCommand.motionDetect.set_is_enable.value = ((SetCameraHomeAwaySettingsFirstRequest) iOTRequest.getData()).isMotionDetection() ? "on" : "off";
            linkieCameraCommandNewMultiCameraSettingCommand.intelligence.set_pd_enable.value = ((SetCameraHomeAwaySettingsFirstRequest) iOTRequest.getData()).isPersonDetection() ? "on" : "off";
            linkieCameraCommandNewMultiCameraSettingCommand.soundDetect.set_is_enable.value = ((SetCameraHomeAwaySettingsFirstRequest) iOTRequest.getData()).isSoundListenEnable() ? "on" : "off";
            LinkieCameraCommand.PanTiltZoomControl.SetPanTiltMotionTrackingEnable setPanTiltMotionTrackingEnable = linkieCameraCommandNewMultiCameraSettingCommand.panTiltZoomControl.set_ptz_tracking_is_enable;
            if (!((SetCameraHomeAwaySettingsFirstRequest) iOTRequest.getData()).isMotionTrack()) {
                str = "off";
            }
            setPanTiltMotionTrackingEnable.value = str;
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewMultiCameraSettingCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            SetCameraHomeAwaySettingsFirstResponse setCameraHomeAwaySettingsFirstResponse = new SetCameraHomeAwaySettingsFirstResponse();
            IOTResponse iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.motionDetect.set_is_enable : null);
            if (iOTResponseCheckError == null) {
                iOTResponseCheckError = iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetMotionDetectEnableResponse());
            }
            setCameraHomeAwaySettingsFirstResponse.setSetMotionDetectionResponse(iOTResponseCheckError);
            IOTResponse iOTResponseCheckError2 = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.intelligence.set_pd_enable : null);
            if (iOTResponseCheckError2 == null) {
                iOTResponseCheckError2 = iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetPersonDetectionEnableResponse());
            }
            setCameraHomeAwaySettingsFirstResponse.setSetPersonDetectionResponse(iOTResponseCheckError2);
            IOTResponse iOTResponseCheckError3 = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.soundDetect.set_is_enable : null);
            if (iOTResponseCheckError3 == null) {
                iOTResponseCheckError3 = iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetSoundDetectEnableResponse());
            }
            setCameraHomeAwaySettingsFirstResponse.setSetSoundListenEnableResponse(iOTResponseCheckError3);
            IOTResponse iOTResponseCheckError4 = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.panTiltZoomControl.set_ptz_tracking_is_enable : null);
            if (iOTResponseCheckError4 == null) {
                iOTResponseCheckError4 = iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetPanTiltMotionTrackingEnabledResponse());
            }
            setCameraHomeAwaySettingsFirstResponse.setSetMotionTrackResponse(iOTResponseCheckError4);
            return IOTResponse.builder().status(IOTResponseStatus.SUCCESS).statusCode(200).data(setCameraHomeAwaySettingsFirstResponse).build();
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetCameraHomeAwaySettingsSecondResponse> setCameraHomeAwaySecondSettings(IOTRequest<SetCameraHomeAwaySettingsSecondRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            LinkieCameraCommand linkieCameraCommandNewMultiCameraSettingCommand = LinkieCameraUtils.newMultiCameraSettingCommand(generateCameraHomeAwaySettingsSecondCommandMap());
            linkieCameraCommandNewMultiCameraSettingCommand.motionDetect.set_sensitivity_level.day_mode_level = Integer.valueOf(((SetCameraHomeAwaySettingsSecondRequest) iOTRequest.getData()).getMotionDetectionSensitivity());
            linkieCameraCommandNewMultiCameraSettingCommand.motionDetect.set_sensitivity_level.night_mode_level = Integer.valueOf(((SetCameraHomeAwaySettingsSecondRequest) iOTRequest.getData()).getMotionDetectionSensitivity());
            linkieCameraCommandNewMultiCameraSettingCommand.intelligence.set_bcd_enable.value = ((SetCameraHomeAwaySettingsSecondRequest) iOTRequest.getData()).isBabyCryDetection() ? "on" : "off";
            linkieCameraCommandNewMultiCameraSettingCommand.soundDetect.set_sensitivity.value = ((SetCameraHomeAwaySettingsSecondRequest) iOTRequest.getData()).getSoundSensitivity();
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewMultiCameraSettingCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            SetCameraHomeAwaySettingsSecondResponse setCameraHomeAwaySettingsSecondResponse = new SetCameraHomeAwaySettingsSecondResponse();
            IOTResponse iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.motionDetect.set_sensitivity_level : null);
            if (iOTResponseCheckError == null) {
                iOTResponseCheckError = iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetMotionDetectSensitivityResponse());
            }
            setCameraHomeAwaySettingsSecondResponse.setSetMotionDetectionSensitivityResponse(iOTResponseCheckError);
            IOTResponse iOTResponseCheckError2 = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.intelligence.set_bcd_enable : null);
            if (iOTResponseCheckError2 == null) {
                iOTResponseCheckError2 = iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetBabyCryDetectionEnableResponse());
            }
            setCameraHomeAwaySettingsSecondResponse.setSetBabyCryDetectionResponse(iOTResponseCheckError2);
            IOTResponse iOTResponseCheckError3 = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.soundDetect.set_is_enable : null);
            if (iOTResponseCheckError3 == null) {
                iOTResponseCheckError3 = iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetSoundDetectSensitivityResponse());
            }
            setCameraHomeAwaySettingsSecondResponse.setSetSoundSensitivityResponse(iOTResponseCheckError3);
            return IOTResponse.builder().status(IOTResponseStatus.SUCCESS).statusCode(200).data(setCameraHomeAwaySettingsSecondResponse).build();
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetChimeResponse> setChime(IOTRequest<SetChimeRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            LinkieCameraCommand linkieCameraCommandNewAudioCommand = LinkieCameraUtils.newAudioCommand(LinkieCameraCommand.Audio.SetChime.class);
            linkieCameraCommandNewAudioCommand.audio.set_chime.duration = ((SetChimeRequest) iOTRequest.getData()).getDuration();
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewAudioCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetChimeResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.audio.set_chime : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetChimeResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetClipAudioEnableResponse> setClipAudioEnable(IOTRequest<SetClipAudioEnableRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetClipAudioEnableRequest setClipAudioEnableRequest = (SetClipAudioEnableRequest) iOTRequest.getData();
            LinkieCameraCommand linkieCameraCommandNewDeliveryCommand = LinkieCameraUtils.newDeliveryCommand(LinkieCameraCommand.Delivery.SetClipAudioEnable.class);
            if (setClipAudioEnableRequest.getEnabled() != null) {
                linkieCameraCommandNewDeliveryCommand.delivery.set_clip_audio_is_enable.value = setClipAudioEnableRequest.getEnabled().booleanValue() ? "on" : "off";
            }
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewDeliveryCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetClipAudioEnableResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.delivery.set_clip_audio_is_enable : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetClipAudioEnableResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetDayNightModeResponse> setDayNightMode(IOTRequest<SetDayNightModeRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetDayNightModeRequest setDayNightModeRequest = (SetDayNightModeRequest) iOTRequest.getData();
            LinkieCameraCommand linkieCameraCommandNewDayNightCommand = LinkieCameraUtils.newDayNightCommand(LinkieCameraCommand.DayNight.SetMode.class);
            if (setDayNightModeRequest != null) {
                linkieCameraCommandNewDayNightCommand.dayNight.set_mode.value = setDayNightModeRequest.getDayNightMode().getValue();
            }
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewDayNightCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetDayNightModeResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.dayNight.set_mode : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetDayNightModeResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<SetDeviceAliasResponse> setDeviceAlias(IOTRequest<SetDeviceAliasRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetDeviceAliasRequest setDeviceAliasRequest = (SetDeviceAliasRequest) iOTRequest.getData();
            LinkieCameraCommand linkieCameraCommandNewSystemCommand = LinkieCameraUtils.newSystemCommand(LinkieCameraCommand.CameraSystem.SetAlias.class);
            if (setDeviceAliasRequest != null) {
                linkieCameraCommandNewSystemCommand.system.set_alias.value = setDeviceAliasRequest.getAlias();
            }
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewSystemCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetDeviceAliasResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.system.set_alias : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetDeviceAliasResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<SetDeviceLocationResponse> setDeviceLocation(IOTRequest<SetDeviceLocationRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            LinkieCameraCommand linkieCameraCommandNewSystemCommand = LinkieCameraUtils.newSystemCommand(LinkieCameraCommand.CameraSystem.SetDevLocation.class);
            SetDeviceLocationRequest setDeviceLocationRequest = (SetDeviceLocationRequest) iOTRequest.getData();
            linkieCameraCommandNewSystemCommand.system.set_dev_location.latitude = Double.valueOf(Math.round(setDeviceLocationRequest.getLatitude().doubleValue() * 1000000.0d) / 1000000.0d);
            linkieCameraCommandNewSystemCommand.system.set_dev_location.longitude = Double.valueOf(Math.round(setDeviceLocationRequest.getLongitude().doubleValue() * 1000000.0d) / 1000000.0d);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewSystemCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetDeviceLocationResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.system.set_dev_location : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetDeviceLocationResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<SetDeviceServerResponse> setDeviceServer(IOTRequest<SetDeviceServerRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            LinkieCameraCommand linkieCameraCommandNewCloudCommand = LinkieCameraUtils.newCloudCommand(LinkieCameraCommand.CameraCloud.SetServerURL.class);
            String deviceServer = ((SetDeviceServerRequest) iOTRequest.getData()).getDeviceServer();
            linkieCameraCommandNewCloudCommand.cloud.set_n_server_url.default_svr = deviceServer;
            if (deviceServer.contains("devs-beta")) {
                LinkieCameraCommand.CameraCloud.SetServerURL setServerURL = linkieCameraCommandNewCloudCommand.cloud.set_n_server_url;
                setServerURL.sef_domain = "n-deventry-beta.tplinkcloud.com";
                setServerURL.ipcserv_svr = "ipcserv-beta.tplinkcloud.com";
            } else {
                LinkieCameraCommand.CameraCloud.SetServerURL setServerURL2 = linkieCameraCommandNewCloudCommand.cloud.set_n_server_url;
                setServerURL2.sef_domain = "n-deventry.tplinkcloud.com";
                setServerURL2.ipcserv_svr = "ipcserv.tplinkcloud.com";
            }
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewCloudCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            writeLegacyDeviceURL(iOTRequest);
            IOTResponse<SetDeviceServerResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.cloud.set_server_url : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetDeviceServerResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetDndEnableResponse> setDndEnable(IOTRequest<SetDndEnableRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetDndEnableRequest setDndEnableRequest = (SetDndEnableRequest) iOTRequest.getData();
            LinkieCameraCommand linkieCameraCommandNewDndCommand = LinkieCameraUtils.newDndCommand(LinkieCameraCommand.DoNotDisturb.SetDndEnable.class);
            if (setDndEnableRequest.getEnabled() != null) {
                linkieCameraCommandNewDndCommand.doNotDisturb.set_dnd_enable.enable = setDndEnableRequest.getEnabled();
            }
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewDndCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetDndEnableResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.doNotDisturb.set_dnd_enable : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetDndEnableResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetEnableResponse> setEnable(IOTRequest<SetEnableRequest> iOTRequest) {
        LinkieCameraCommand.Switch r12;
        try {
            checkRequired(iOTRequest);
            a.b("DebugCamera: setEnable request start..");
            SetEnableRequest setEnableRequest = (SetEnableRequest) iOTRequest.getData();
            LinkieCameraCommand linkieCameraCommandNewSwitchCommand = LinkieCameraUtils.newSwitchCommand(LinkieCameraCommand.Switch.SetEnable.class);
            if (linkieCameraCommandNewSwitchCommand != null && setEnableRequest.getEnable() != null && setEnableRequest.getEnable().booleanValue()) {
                linkieCameraCommandNewSwitchCommand.cameraSwitch.set_is_enable.value = "on";
            } else if (linkieCameraCommandNewSwitchCommand != null) {
                linkieCameraCommandNewSwitchCommand.cameraSwitch.set_is_enable.value = "off";
            }
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewSwitchCommand).send();
            a.b("DebugCamera: cameraResponse.getResponse() = " + tPDeviceResponseSend.getResponse());
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetEnableResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, (response == null || (r12 = response.cameraSwitch) == null) ? null : r12.set_is_enable);
            return iOTResponseCheckError == null ? iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetEnableResponse()) : iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetForceLampStateResponse> setForceLampState(IOTRequest<SetForceLampStateRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            LinkieCameraCommand linkieCameraCommandNewDayNightCommand = LinkieCameraUtils.newDayNightCommand(LinkieCameraCommand.DayNight.SetForceLampState.class);
            SetForceLampStateRequest setForceLampStateRequest = (SetForceLampStateRequest) iOTRequest.getData();
            if (linkieCameraCommandNewDayNightCommand != null) {
                linkieCameraCommandNewDayNightCommand.dayNight.set_force_lamp_state.value = setForceLampStateRequest.getState().getValue();
            }
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewDayNightCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetForceLampStateResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.dayNight.set_force_lamp_state : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetForceLampStateResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetForceLampTimeResponse> setForceLampTime(IOTRequest<SetForceLampTimeRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            LinkieCameraCommand linkieCameraCommandNewDayNightCommand = LinkieCameraUtils.newDayNightCommand(LinkieCameraCommand.DayNight.SetForceLampTime.class);
            SetForceLampTimeRequest setForceLampTimeRequest = (SetForceLampTimeRequest) iOTRequest.getData();
            if (linkieCameraCommandNewDayNightCommand != null) {
                linkieCameraCommandNewDayNightCommand.dayNight.set_force_lamp_time.value = setForceLampTimeRequest.getValue().getValue();
            }
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewDayNightCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetForceLampTimeResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.dayNight.set_force_lamp_time : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetForceLampTimeResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetFrameTypeResponse> setFrameType(IOTRequest<SetFrameTypeRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetFrameTypeRequest setFrameTypeRequest = (SetFrameTypeRequest) iOTRequest.getData();
            LinkieCameraCommand linkieCameraCommandNewRelayCommand = LinkieCameraUtils.newRelayCommand(LinkieCameraCommand.Relay.SetFrameType.class);
            if (setFrameTypeRequest != null) {
                linkieCameraCommandNewRelayCommand.relay.set_frame_type.frame_type = setFrameTypeRequest.getFrameType().getValue();
            }
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewRelayCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetFrameTypeResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.relay.set_frame_type : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetFrameTypeResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetLedResponse> setLed(IOTRequest<SetLedRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetLedRequest setLedRequest = (SetLedRequest) iOTRequest.getData();
            LinkieCameraCommand linkieCameraCommandNewLedCommand = LinkieCameraUtils.newLedCommand(LinkieCameraCommand.LED.SetStatus.class);
            if (linkieCameraCommandNewLedCommand != null && setLedRequest.getEnable() != null && setLedRequest.getEnable().intValue() == 1) {
                linkieCameraCommandNewLedCommand.led.set_status.value = "on";
            } else if (linkieCameraCommandNewLedCommand != null) {
                linkieCameraCommandNewLedCommand.led.set_status.value = "off";
            }
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewLedCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetLedResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.led.set_status : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetLedResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetLocalPasswordResponse> setLocalPassword(IOTRequest<SetLocalPasswordRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            LinkieCameraCommand linkieCameraCommandNewSystemCommand = LinkieCameraUtils.newSystemCommand(LinkieCameraCommand.CameraSystem.SetChangeLocalPassword.class);
            SetLocalPasswordRequest setLocalPasswordRequest = (SetLocalPasswordRequest) iOTRequest.getData();
            if (setLocalPasswordRequest != null) {
                linkieCameraCommandNewSystemCommand.system.set_change_local_password.c_opt = setLocalPasswordRequest.getCipherType();
                linkieCameraCommandNewSystemCommand.system.set_change_local_password.passphrase = setLocalPasswordRequest.getSecuredPassword();
            }
            iOTRequest.getIotContext().getDeviceContext().setIsLocal(Boolean.FALSE);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewSystemCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetLocalPasswordResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.system.set_change_local_password : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetLocalPasswordResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetMicConfigResponse> setMicConfig(IOTRequest<SetMicConfigRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetMicConfigRequest setMicConfigRequest = (SetMicConfigRequest) iOTRequest.getData();
            LinkieCameraCommand linkieCameraCommandNewAudioCommand = LinkieCameraUtils.newAudioCommand(LinkieCameraCommand.Audio.SetMicConfig.class);
            linkieCameraCommandNewAudioCommand.audio.set_mic_config.volume = Integer.valueOf(setMicConfigRequest.getVolume());
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewAudioCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetMicConfigResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.audio.set_mic_config : null);
            return iOTResponseCheckError == null ? iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetMicConfigResponse()) : iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetMinTriggerTimeResponse> setMinTriggerTime(IOTRequest<SetMinTriggerTimeRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetMinTriggerTimeRequest setMinTriggerTimeRequest = (SetMinTriggerTimeRequest) iOTRequest.getData();
            LinkieCameraCommand linkieCameraCommandNewMotionDetectCommand = LinkieCameraUtils.newMotionDetectCommand(LinkieCameraCommand.MotionDetect.SetMinTriggerTime.class);
            if (setMinTriggerTimeRequest.getDayModeValue() != null) {
                linkieCameraCommandNewMotionDetectCommand.motionDetect.set_min_trigger_time.day_mode_value = setMinTriggerTimeRequest.getDayModeValue();
            }
            if (setMinTriggerTimeRequest.getNightModeValue() != null) {
                linkieCameraCommandNewMotionDetectCommand.motionDetect.set_min_trigger_time.night_mode_value = setMinTriggerTimeRequest.getNightModeValue();
            }
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewMotionDetectCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetMinTriggerTimeResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.motionDetect.set_min_trigger_time : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetMinTriggerTimeResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetMotionDetectAreaResponse> setMotionDetectArea(IOTRequest<SetMotionDetectAreaRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetMotionDetectAreaRequest setMotionDetectAreaRequest = (SetMotionDetectAreaRequest) iOTRequest.getData();
            LinkieCameraCommand linkieCameraCommandNewMotionDetectCommand = LinkieCameraUtils.newMotionDetectCommand(LinkieCameraCommand.MotionDetect.SetDetectArea.class);
            if (linkieCameraCommandNewMotionDetectCommand != null && setMotionDetectAreaRequest.getDetectAreaList() != null) {
                linkieCameraCommandNewMotionDetectCommand.motionDetect.set_detect_area.area = new ArrayList(setMotionDetectAreaRequest.getDetectAreaList());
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

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetMotionDetectEnableResponse> setMotionDetectEnable(IOTRequest<SetMotionDetectEnableRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetMotionDetectEnableRequest setMotionDetectEnableRequest = (SetMotionDetectEnableRequest) iOTRequest.getData();
            LinkieCameraCommand linkieCameraCommandNewMotionDetectCommand = LinkieCameraUtils.newMotionDetectCommand(LinkieCameraCommand.MotionDetect.SetEnable.class);
            if (setMotionDetectEnableRequest.getEnabled() != null) {
                linkieCameraCommandNewMotionDetectCommand.motionDetect.set_is_enable.value = setMotionDetectEnableRequest.getEnabled().booleanValue() ? "on" : "off";
            }
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewMotionDetectCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetMotionDetectEnableResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.motionDetect.set_is_enable : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetMotionDetectEnableResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetMotionDetectSensitivityResponse> setMotionDetectSensitivity(IOTRequest<SetMotionDetectSensitivityRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetMotionDetectSensitivityRequest setMotionDetectSensitivityRequest = (SetMotionDetectSensitivityRequest) iOTRequest.getData();
            LinkieCameraCommand linkieCameraCommandNewMotionDetectCommand = LinkieCameraUtils.newMotionDetectCommand(LinkieCameraCommand.MotionDetect.SetSensitivity.class);
            if (setMotionDetectSensitivityRequest.getSensitivity() != null) {
                linkieCameraCommandNewMotionDetectCommand.motionDetect.set_sensitivity.value = setMotionDetectSensitivityRequest.getSensitivity().getValue();
            }
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewMotionDetectCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetMotionDetectSensitivityResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.motionDetect.set_sensitivity : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetMotionDetectSensitivityResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetNightVisionModeResponse> setNightVisionMode(IOTRequest<SetNightVisionModeRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetNightVisionModeRequest setNightVisionModeRequest = (SetNightVisionModeRequest) iOTRequest.getData();
            LinkieCameraCommand linkieCameraCommandNewDayNightCommand = LinkieCameraUtils.newDayNightCommand(LinkieCameraCommand.DayNight.SetNightVisionMode.class);
            if (setNightVisionModeRequest != null) {
                linkieCameraCommandNewDayNightCommand.dayNight.set_night_vision_mode.value = setNightVisionModeRequest.getNightVisionMode().getValue();
            }
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewDayNightCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetNightVisionModeResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.dayNight.set_night_vision_mode : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetNightVisionModeResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetOSDLogoEnableResponse> setOSDLogoEnable(IOTRequest<SetOSDLogoEnableRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetOSDLogoEnableRequest setOSDLogoEnableRequest = (SetOSDLogoEnableRequest) iOTRequest.getData();
            LinkieCameraCommand linkieCameraCommandNewOSDCommand = LinkieCameraUtils.newOSDCommand(LinkieCameraCommand.OSD.SetOSDLogoEnable.class);
            linkieCameraCommandNewOSDCommand.osd.set_logo_is_enable.value = setOSDLogoEnableRequest.isEnabled() ? "on" : "off";
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewOSDCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetOSDLogoEnableResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.osd.set_logo_is_enable : null);
            return iOTResponseCheckError == null ? iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetOSDLogoEnableResponse()) : iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetOSDTimeEnableResponse> setOSDTimeEnable(IOTRequest<SetOSDTimeEnableRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetOSDTimeEnableRequest setOSDTimeEnableRequest = (SetOSDTimeEnableRequest) iOTRequest.getData();
            LinkieCameraCommand linkieCameraCommandNewOSDCommand = LinkieCameraUtils.newOSDCommand(LinkieCameraCommand.OSD.SetOSDTimeEnable.class);
            linkieCameraCommandNewOSDCommand.osd.set_time_is_enable.value = setOSDTimeEnableRequest.isEnabled() ? "on" : "off";
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewOSDCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetOSDTimeEnableResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.osd.set_time_is_enable : null);
            return iOTResponseCheckError == null ? iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetOSDTimeEnableResponse()) : iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<SetOnboardingStatusResponse> setOnboardingStatus(IOTRequest<SetOnboardingStatusRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            LinkieCameraCommand linkieCameraCommandNewSystemCommand = LinkieCameraUtils.newSystemCommand(LinkieCameraCommand.CameraSystem.SetOnboardingStatus.class);
            linkieCameraCommandNewSystemCommand.system.set_onboarding_status.value = ((SetOnboardingStatusRequest) iOTRequest.getData()).getStatus();
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewSystemCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetOnboardingStatusResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.system.set_onboarding_status : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetOnboardingStatusResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetPersonDetectAreaResponse> setPersonDetectArea(IOTRequest<SetPersonDetectAreaRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetPersonDetectAreaRequest setPersonDetectAreaRequest = (SetPersonDetectAreaRequest) iOTRequest.getData();
            LinkieCameraCommand linkieCameraCommandNewPersonDetectCommand = LinkieCameraUtils.newPersonDetectCommand(LinkieCameraCommand.Intelligence.SetPersonDetectionArea.class);
            if (linkieCameraCommandNewPersonDetectCommand != null && setPersonDetectAreaRequest.getDetectAreaList() != null) {
                linkieCameraCommandNewPersonDetectCommand.intelligence.set_pd_area.area = new ArrayList(setPersonDetectAreaRequest.getDetectAreaList());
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

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetPowerFrequencyResponse> setPowerFrequency(IOTRequest<SetPowerFrequencyRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetPowerFrequencyRequest setPowerFrequencyRequest = (SetPowerFrequencyRequest) iOTRequest.getData();
            LinkieCameraCommand linkieCameraCommandNewVideoControlCommand = LinkieCameraUtils.newVideoControlCommand(LinkieCameraCommand.VideoControl.SetPowerFrequency.class);
            if (setPowerFrequencyRequest.getFrequency() == null) {
                throw new InvalidRequestException("Frequency is required");
            }
            linkieCameraCommandNewVideoControlCommand.videoControl.set_power_frequency.value = setPowerFrequencyRequest.getFrequency();
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewVideoControlCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetPowerFrequencyResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.videoControl.set_power_frequency : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetPowerFrequencyResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetPowerSaveModeResponse> setPowerSaveMode(IOTRequest<SetPowerSaveModeRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetPowerSaveModeRequest setPowerSaveModeRequest = (SetPowerSaveModeRequest) iOTRequest.getData();
            LinkieCameraCommand linkieCameraCommandNewBatteryCommand = LinkieCameraUtils.newBatteryCommand(LinkieCameraCommand.Battery.SetPowerSave.class);
            linkieCameraCommandNewBatteryCommand.battery.set_power_save.value = setPowerSaveModeRequest.getPowerSaveModeType().getValue();
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewBatteryCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetPowerSaveModeResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.battery.set_power_save : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetPowerSaveModeResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetPrepareRTCSessionResponse> setPrepareRTCSession(IOTRequest<SetPrepareRTCSessionRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            String sessionId = ((SetPrepareRTCSessionRequest) iOTRequest.getData()).getSessionId();
            IOTUtils.b(sessionId, "sessionId");
            LinkieCameraCommand linkieCameraCommandNewRtpCommand = LinkieCameraUtils.newRtpCommand(LinkieCameraCommand.Rtp.SetPrepareRTCSession.class);
            linkieCameraCommandNewRtpCommand.rtp.set_prepare_rtc_session.sessionId = sessionId;
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewRtpCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetPrepareRTCSessionResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.rtp.set_prepare_rtc_session : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            SetPrepareRTCSessionResponse setPrepareRTCSessionResponse = new SetPrepareRTCSessionResponse();
            setPrepareRTCSessionResponse.setSpeakerOccupied(response.rtp.set_prepare_rtc_session.speaker_occupied);
            setPrepareRTCSessionResponse.setSessionId(response.rtp.set_prepare_rtc_session.sessionId);
            setPrepareRTCSessionResponse.setDeviceId(IOTUtils.u(iOTRequest));
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, setPrepareRTCSessionResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetPrepareRelayResponse> setPrepareRelay(IOTRequest<SetPrepareRelayRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetPrepareRelayRequest setPrepareRelayRequest = (SetPrepareRelayRequest) iOTRequest.getData();
            LinkieCameraCommand linkieCameraCommandNewRelayCommand = LinkieCameraUtils.newRelayCommand(LinkieCameraCommand.Relay.SetPrepareRelay.class);
            if (setPrepareRelayRequest != null) {
                linkieCameraCommandNewRelayCommand.relay.set_prepare_relay.audio_type = setPrepareRelayRequest.getAudioType();
                linkieCameraCommandNewRelayCommand.relay.set_prepare_relay.frame_type = setPrepareRelayRequest.getFrameType();
                linkieCameraCommandNewRelayCommand.relay.set_prepare_relay.type = setPrepareRelayRequest.getType();
                linkieCameraCommandNewRelayCommand.relay.set_prepare_relay.resolution = setPrepareRelayRequest.getVideoResolution();
                linkieCameraCommandNewRelayCommand.relay.set_prepare_relay.video_type = setPrepareRelayRequest.getVideoType();
                linkieCameraCommandNewRelayCommand.relay.set_prepare_relay.player_id = setPrepareRelayRequest.getPlayerId();
                linkieCameraCommandNewRelayCommand.relay.set_prepare_relay.start_time = setPrepareRelayRequest.getStartTime();
                linkieCameraCommandNewRelayCommand.relay.set_prepare_relay.record_preview = setPrepareRelayRequest.getRecordPreview();
                linkieCameraCommandNewRelayCommand.relay.set_prepare_relay.max_video_res = setPrepareRelayRequest.getMaxVideoResolution();
            }
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewRelayCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetPrepareRelayResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.relay.set_prepare_relay : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            SetPrepareRelayResponse setPrepareRelayResponse = new SetPrepareRelayResponse();
            setPrepareRelayResponse.setCookie(response.relay.set_prepare_relay.cookie);
            setPrepareRelayResponse.setStreamUrl(response.relay.set_prepare_relay.stream_url);
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, setPrepareRelayResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetQuickResponseOffResponse> setQuickResponseOff(IOTRequest<SetQuickResponseOffRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newAudioCommand(LinkieCameraCommand.Audio.SetQuickresOff.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetQuickResponseOffResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.audio.set_quickres_off : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetQuickResponseOffResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetQuickResponseStateResponse> setQuickResponseState(IOTRequest<SetQuickResponseStateRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetQuickResponseStateRequest setQuickResponseStateRequest = (SetQuickResponseStateRequest) iOTRequest.getData();
            LinkieCameraCommand linkieCameraCommandNewAudioCommand = LinkieCameraUtils.newAudioCommand(LinkieCameraCommand.Audio.SetQuickresState.class);
            if (linkieCameraCommandNewAudioCommand != null && setQuickResponseStateRequest.getFileId() != null) {
                if (setQuickResponseStateRequest.getRepeat() != null) {
                    linkieCameraCommandNewAudioCommand.audio.set_quickres_state.repeat = setQuickResponseStateRequest.getRepeat();
                }
                linkieCameraCommandNewAudioCommand.audio.set_quickres_state.file_id = setQuickResponseStateRequest.getFileId();
            }
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewAudioCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetQuickResponseStateResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.audio.set_quickres_state : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetQuickResponseStateResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetRTCSessionStatusResponse> setRTCSessionStatus(IOTRequest<SetRTCSessionStatusRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            String sessionId = ((SetRTCSessionStatusRequest) iOTRequest.getData()).getSessionId();
            IOTUtils.b(sessionId, "sessionId");
            Boolean connected = ((SetRTCSessionStatusRequest) iOTRequest.getData()).getConnected();
            IOTUtils.b(connected, "connected");
            LinkieCameraCommand linkieCameraCommandNewRtpCommand = LinkieCameraUtils.newRtpCommand(LinkieCameraCommand.Rtp.SetRTCSessionStatus.class);
            LinkieCameraCommand.Rtp.SetRTCSessionStatus setRTCSessionStatus = linkieCameraCommandNewRtpCommand.rtp.set_rtc_session_status;
            setRTCSessionStatus.sessionId = sessionId;
            setRTCSessionStatus.connected = connected;
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewRtpCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetRTCSessionStatusResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.rtp.set_rtc_session_status : null);
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            SetRTCSessionStatusResponse setRTCSessionStatusResponse = new SetRTCSessionStatusResponse();
            setRTCSessionStatusResponse.setSpeakerOccupied(response.rtp.set_rtc_session_status.speaker_occupied);
            setRTCSessionStatusResponse.setDeviceId(IOTUtils.u(iOTRequest));
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, setRTCSessionStatusResponse);
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetSensitivityLevelResponse> setSensitivityLevel(IOTRequest<SetSensitivityLevelRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetSensitivityLevelRequest setSensitivityLevelRequest = (SetSensitivityLevelRequest) iOTRequest.getData();
            LinkieCameraCommand linkieCameraCommandNewMotionDetectCommand = LinkieCameraUtils.newMotionDetectCommand(LinkieCameraCommand.MotionDetect.SetSensitivityLevel.class);
            if (setSensitivityLevelRequest.getDayModeLevel() != null) {
                linkieCameraCommandNewMotionDetectCommand.motionDetect.set_sensitivity_level.day_mode_level = setSensitivityLevelRequest.getDayModeLevel();
            }
            if (setSensitivityLevelRequest.getNightModeLevel() != null) {
                linkieCameraCommandNewMotionDetectCommand.motionDetect.set_sensitivity_level.night_mode_level = setSensitivityLevelRequest.getNightModeLevel();
            }
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewMotionDetectCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetSensitivityLevelResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.motionDetect.get_sensitivity_level : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetSensitivityLevelResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.siren.AbstractSiren, com.tplinkra.iot.devices.siren.Siren
    public IOTResponse<SetSirenConfigResponse> setSirenConfig(IOTRequest<SetSirenConfigRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetSirenConfigRequest setSirenConfigRequest = (SetSirenConfigRequest) iOTRequest.getData();
            LinkieCameraCommand linkieCameraCommandNewSirenCommand = LinkieCameraUtils.newSirenCommand(LinkieCameraCommand.CameraSiren.SetConfig.class);
            if (setSirenConfigRequest.getEnable() == null) {
                throw new InvalidRequestException("Enable is required");
            }
            linkieCameraCommandNewSirenCommand.cameraSiren.set_config.enable = setSirenConfigRequest.getEnable();
            if (setSirenConfigRequest.getVolume() != null) {
                linkieCameraCommandNewSirenCommand.cameraSiren.set_config.volume = setSirenConfigRequest.getVolume();
            }
            if (setSirenConfigRequest.getDuration() != null) {
                linkieCameraCommandNewSirenCommand.cameraSiren.set_config.duration = setSirenConfigRequest.getDuration();
            }
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewSirenCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetSirenConfigResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.cameraSiren.set_config : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetSirenConfigResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.siren.AbstractSiren, com.tplinkra.iot.devices.siren.Siren
    public IOTResponse<SetSirenStateResponse> setSirenState(IOTRequest<SetSirenStateRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetSirenStateRequest setSirenStateRequest = (SetSirenStateRequest) iOTRequest.getData();
            LinkieCameraCommand linkieCameraCommandNewSirenCommand = LinkieCameraUtils.newSirenCommand(LinkieCameraCommand.CameraSiren.SetState.class);
            if (linkieCameraCommandNewSirenCommand != null && setSirenStateRequest.getState() != null && setSirenStateRequest.getState().intValue() == 1) {
                linkieCameraCommandNewSirenCommand.cameraSiren.set_state.value = "on";
            } else if (linkieCameraCommandNewSirenCommand != null) {
                linkieCameraCommandNewSirenCommand.cameraSiren.set_state.value = "off";
            }
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewSirenCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetSirenStateResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.cameraSiren.set_state : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetSirenStateResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetSoundDetectEnableResponse> setSoundDetectEnable(IOTRequest<SetSoundDetectEnableRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetSoundDetectEnableRequest setSoundDetectEnableRequest = (SetSoundDetectEnableRequest) iOTRequest.getData();
            LinkieCameraCommand linkieCameraCommandNewSoundDetectCommand = LinkieCameraUtils.newSoundDetectCommand(LinkieCameraCommand.SoundDetect.SetEnable.class);
            if (setSoundDetectEnableRequest.getEnabled() != null) {
                linkieCameraCommandNewSoundDetectCommand.soundDetect.set_is_enable.value = setSoundDetectEnableRequest.getEnabled().booleanValue() ? "on" : "off";
            }
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewSoundDetectCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetSoundDetectEnableResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.soundDetect.set_is_enable : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetSoundDetectEnableResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetSoundDetectSensitivityResponse> setSoundDetectSensitivity(IOTRequest<SetSoundDetectSensitivityRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetSoundDetectSensitivityRequest setSoundDetectSensitivityRequest = (SetSoundDetectSensitivityRequest) iOTRequest.getData();
            LinkieCameraCommand linkieCameraCommandNewSoundDetectCommand = LinkieCameraUtils.newSoundDetectCommand(LinkieCameraCommand.SoundDetect.SetSensitivity.class);
            if (linkieCameraCommandNewSoundDetectCommand != null && setSoundDetectSensitivityRequest.getSensitivity() != null) {
                linkieCameraCommandNewSoundDetectCommand.soundDetect.set_sensitivity.value = setSoundDetectSensitivityRequest.getSensitivity().getValue();
            }
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewSoundDetectCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetSoundDetectSensitivityResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.soundDetect.set_sensitivity : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetSoundDetectSensitivityResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.siren.AbstractSiren, com.tplinkra.iot.devices.siren.Siren
    public IOTResponse<SetSirenStateWithDurationResponse> setStateWithDuration(IOTRequest<SetSirenStateWithDurationRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetSirenStateWithDurationRequest setSirenStateWithDurationRequest = (SetSirenStateWithDurationRequest) iOTRequest.getData();
            LinkieCameraCommand linkieCameraCommandNewSirenCommand = LinkieCameraUtils.newSirenCommand(LinkieCameraCommand.CameraSiren.SetStateWithDuration.class);
            if (linkieCameraCommandNewSirenCommand != null) {
                if (setSirenStateWithDurationRequest.getState() == null || setSirenStateWithDurationRequest.getState().intValue() != 1) {
                    linkieCameraCommandNewSirenCommand.cameraSiren.set_state_with_duration.value = "off";
                } else {
                    linkieCameraCommandNewSirenCommand.cameraSiren.set_state_with_duration.value = "on";
                }
                if (setSirenStateWithDurationRequest.getDuration() != null) {
                    if (setSirenStateWithDurationRequest.getDuration().intValue() > 3600) {
                        linkieCameraCommandNewSirenCommand.cameraSiren.set_state_with_duration.duration = 3600;
                    } else {
                        linkieCameraCommandNewSirenCommand.cameraSiren.set_state_with_duration.duration = setSirenStateWithDurationRequest.getDuration();
                    }
                }
            }
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewSirenCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetSirenStateWithDurationResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.cameraSiren.set_state_with_duration : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetSirenStateWithDurationResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<SetTimeZoneResponse> setTimeZone(IOTRequest<SetTimeZoneRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            IOTUtils.b(((SetTimeZoneRequest) iOTRequest.getData()).getTimezoneId(), "SetTimeZoneRequest.timezoneId");
            LinkieCameraCommand linkieCameraCommandNewDateTimeCommand = LinkieCameraUtils.newDateTimeCommand(LinkieCameraCommand.CameraTimeSetting.SetTimeZone.class);
            String timezoneId = ((SetTimeZoneRequest) iOTRequest.getData()).getTimezoneId();
            LinkieCameraCommand.CameraTimeSetting.SetTimeZone setTimeZone = linkieCameraCommandNewDateTimeCommand.dateTime.set_time_zone;
            setTimeZone.area = timezoneId;
            setTimeZone.timezone = TimeZone.getOffsetFromStandardId(timezoneId);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewDateTimeCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetTimeZoneResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.dateTime.set_time_zone : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetTimeZoneResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetUpnpCommStatusResponse> setUpnpCommStatus(IOTRequest<SetUpnpCommStatusRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetUpnpCommStatusRequest setUpnpCommStatusRequest = (SetUpnpCommStatusRequest) iOTRequest.getData();
            LinkieCameraCommand linkieCameraCommandNewUPNPCommand = LinkieCameraUtils.newUPNPCommand(LinkieCameraCommand.UPNP.SetUpnpCommstatus.class);
            linkieCameraCommandNewUPNPCommand.upnp.set_upnp_commstatus.desc = setUpnpCommStatusRequest.getDesc() != null ? setUpnpCommStatusRequest.getDesc().getValue() : null;
            linkieCameraCommandNewUPNPCommand.upnp.set_upnp_commstatus.comm_status = setUpnpCommStatusRequest.getStatus() != null ? setUpnpCommStatusRequest.getStatus().getValue() : null;
            linkieCameraCommandNewUPNPCommand.upnp.set_upnp_commstatus.timestamp = Long.valueOf(setUpnpCommStatusRequest.getTimestamp());
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewUPNPCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetUpnpCommStatusResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.upnp.set_upnp_commstatus : null);
            return iOTResponseCheckError == null ? iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetUpnpCommStatusResponse()) : iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetUpnpInfoResponse> setUpnpInfo(IOTRequest<SetUpnpInfoRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetUpnpInfoRequest setUpnpInfoRequest = (SetUpnpInfoRequest) iOTRequest.getData();
            LinkieCameraCommand linkieCameraCommandNewUPNPCommand = LinkieCameraUtils.newUPNPCommand(LinkieCameraCommand.UPNP.SetUpnpInfo.class);
            linkieCameraCommandNewUPNPCommand.upnp.set_upnp_info.enabled = setUpnpInfoRequest.isEnabled() ? "on" : "off";
            linkieCameraCommandNewUPNPCommand.upnp.set_upnp_info.mode = setUpnpInfoRequest.getMode();
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewUPNPCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetUpnpInfoResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.upnp.set_upnp_info : null);
            return iOTResponseCheckError == null ? iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetUpnpInfoResponse()) : iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetVideoChannelQualityResponse> setVideoChannelQuality(IOTRequest<SetVideoChannelQualityRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetVideoChannelQualityRequest setVideoChannelQualityRequest = (SetVideoChannelQualityRequest) iOTRequest.getData();
            LinkieCameraCommand linkieCameraCommandNewVideoControlCommand = LinkieCameraUtils.newVideoControlCommand(LinkieCameraCommand.VideoControl.SetChannelQuality.class);
            if (linkieCameraCommandNewVideoControlCommand != null && setVideoChannelQualityRequest.getVideoChannelList() != null) {
                List<VideoChannel> videoChannelList = setVideoChannelQualityRequest.getVideoChannelList();
                linkieCameraCommandNewVideoControlCommand.videoControl.set_channel_quality.value = new ArrayList();
                Iterator<VideoChannel> it = videoChannelList.iterator();
                while (it.hasNext()) {
                    linkieCameraCommandNewVideoControlCommand.videoControl.set_channel_quality.value.add(it.next());
                }
            }
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewVideoControlCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetVideoChannelQualityResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.videoControl.set_channel_quality : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetVideoChannelQualityResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetVideoResolutionResponse> setVideoResolution(IOTRequest<SetVideoResolutionRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetVideoResolutionRequest setVideoResolutionRequest = (SetVideoResolutionRequest) iOTRequest.getData();
            LinkieCameraCommand linkieCameraCommandNewVideoControlCommand = LinkieCameraUtils.newVideoControlCommand(LinkieCameraCommand.VideoControl.SetResolution.class);
            if (setVideoResolutionRequest.getVideoResolution() == null) {
                throw new InvalidRequestException("Resolution is required");
            }
            if (setVideoResolutionRequest.getChannel() == null) {
                throw new InvalidRequestException("Channel is required");
            }
            VideoChannelResolution videoChannelResolution = new VideoChannelResolution();
            videoChannelResolution.setResolution(setVideoResolutionRequest.getVideoResolution().getValue());
            videoChannelResolution.setChannel(setVideoResolutionRequest.getChannel());
            linkieCameraCommandNewVideoControlCommand.videoControl.set_resolution.value = new ArrayList();
            linkieCameraCommandNewVideoControlCommand.videoControl.set_resolution.value.add(videoChannelResolution);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewVideoControlCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetVideoResolutionResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.videoControl.set_resolution : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetVideoResolutionResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<SetVideoRotationDegreeResponse> setVideoRotationDegree(IOTRequest<SetVideoRotationDegreeRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetVideoRotationDegreeRequest setVideoRotationDegreeRequest = (SetVideoRotationDegreeRequest) iOTRequest.getData();
            LinkieCameraCommand linkieCameraCommandNewVideoControlCommand = LinkieCameraUtils.newVideoControlCommand(LinkieCameraCommand.VideoControl.SetRotationDegree.class);
            if (linkieCameraCommandNewVideoControlCommand != null && setVideoRotationDegreeRequest.getRotationDegree() != null) {
                linkieCameraCommandNewVideoControlCommand.videoControl.set_rotation_degree.value = setVideoRotationDegreeRequest.getRotationDegree();
            }
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewVideoControlCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetVideoRotationDegreeResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.videoControl.set_rotation_degree : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetVideoRotationDegreeResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<SetWiFiInfoResponse> setWiFiInfo(IOTRequest<SetWiFiInfoRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            SetWiFiInfoRequest setWiFiInfoRequest = (SetWiFiInfoRequest) iOTRequest.getData();
            LinkieCameraCommand linkieCameraCommandNewWirelessCommand = LinkieCameraUtils.newWirelessCommand(LinkieCameraCommand.Wireless.SetUplink.class);
            LinkieCameraCommand.Wireless.SetUplink setUplink = linkieCameraCommandNewWirelessCommand.wireless.set_uplink;
            if (setWiFiInfoRequest.getBand() != null) {
                setUplink.band = setWiFiInfoRequest.getBand();
            }
            if (!Utils.h0(setWiFiInfoRequest.getSsid())) {
                setUplink.ssid = setWiFiInfoRequest.getSsid();
            }
            if (!Utils.h0(setWiFiInfoRequest.getPassword())) {
                setUplink.passphrase = setWiFiInfoRequest.getPassword();
            }
            if (setWiFiInfoRequest.getApply() != null) {
                setUplink.apply = setWiFiInfoRequest.getApply();
            }
            if (setWiFiInfoRequest.getCipherType() != null) {
                setUplink.encryption = setWiFiInfoRequest.getCipherType().getValue();
            }
            if (setWiFiInfoRequest.getKeyType() != null) {
                setUplink.wpa_mode = AccessPointKeyType.toValue(setWiFiInfoRequest.getKeyType());
                AccessPointKeyType keyType = setWiFiInfoRequest.getKeyType();
                AccessPointKeyType accessPointKeyType = AccessPointKeyType.WEP;
                if (keyType == accessPointKeyType) {
                    setUplink.encryption = accessPointKeyType.getValue();
                    setUplink.wpa_mode = AccessPointKeyType.NONE.getValue();
                    setUplink.key_index = "WEP_INDEX_AUTO";
                }
            }
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewWirelessCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<SetWiFiInfoResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.wireless.set_uplink : null);
            return iOTResponseCheckError == null ? iOTRequest.clone(IOTResponseStatus.SUCCESS, new SetWiFiInfoResponse()) : iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<StartWiFiScanResponse> startWiFiScan(IOTRequest<StartWiFiScanRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            StartWiFiScanRequest startWiFiScanRequest = (StartWiFiScanRequest) iOTRequest.getData();
            LinkieCameraCommand linkieCameraCommandNewWirelessCommand = LinkieCameraUtils.newWirelessCommand(LinkieCameraCommand.Wireless.SetStartScan.class);
            if (startWiFiScanRequest != null) {
                if (startWiFiScanRequest.getBand() != null) {
                    linkieCameraCommandNewWirelessCommand.wireless.set_start_scan.band = startWiFiScanRequest.getBand().getValue();
                }
                if (startWiFiScanRequest.getScanType() != null) {
                    linkieCameraCommandNewWirelessCommand.wireless.set_start_scan.scan_type = startWiFiScanRequest.getScanType().getValue();
                }
            }
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewWirelessCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<StartWiFiScanResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.wireless.set_start_scan : null);
            return iOTResponseCheckError == null ? iOTRequest.clone(IOTResponseStatus.SUCCESS, new StartWiFiScanResponse()) : iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<UnbindCloudResponse> unbindCloud(IOTRequest<UnbindCloudRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, LinkieCameraUtils.newCloudCommand(LinkieCameraCommand.CameraCloud.SetUnbind.class)).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<UnbindCloudResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.cloud.set_unbind : null);
            if (iOTResponseCheckError == null) {
                return iOTRequest.clone(IOTResponseStatus.SUCCESS, new BindCloudResponse());
            }
            return iOTResponseCheckError;
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<UpdateFwResponse> updateFw(IOTRequest<UpdateFwRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            return new LinkieCameraFirmwareUpgradeAgent(iOTRequest).send();
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }

    @Override // com.tplinkra.iot.devices.camera.AbstractCamera, com.tplinkra.iot.devices.camera.Camera
    public IOTResponse<UpdateScheduledEventResponse> updateScheduledEvent(IOTRequest<UpdateScheduledEventRequest> iOTRequest) {
        try {
            checkRequired(iOTRequest);
            UpdateScheduledEventRequest updateScheduledEventRequest = (UpdateScheduledEventRequest) iOTRequest.getData();
            LinkieCameraCommand linkieCameraCommandNewScheduleCommand = LinkieCameraUtils.newScheduleCommand(LinkieCameraCommand.Schedule.EditRule.class);
            Schedule schedule = updateScheduledEventRequest.getSchedule();
            IOTUtils.b(schedule, "schedule");
            populateBaseRule(linkieCameraCommandNewScheduleCommand.schedule.edit_rule, schedule);
            TPDeviceResponse tPDeviceResponseSend = LinkieCameraUtils.getClient(iOTRequest, linkieCameraCommandNewScheduleCommand).send();
            LinkieCameraCommand response = LinkieCameraUtils.getResponse(tPDeviceResponseSend.getResponse());
            IOTResponse<UpdateScheduledEventResponse> iOTResponseCheckError = LinkieCameraUtils.checkError(tPDeviceResponseSend, response != null ? response.schedule.edit_rule : null);
            UpdateScheduledEventResponse updateScheduledEventResponse = new UpdateScheduledEventResponse();
            if (iOTResponseCheckError != null) {
                return iOTResponseCheckError;
            }
            String str = response.schedule.edit_rule.conflict_id;
            if (str != null) {
                updateScheduledEventResponse.setConflictId(str);
            }
            return iOTRequest.clone(IOTResponseStatus.SUCCESS, updateScheduledEventResponse);
        } catch (Exception e11) {
            this.logger.n(e11.getMessage(), e11);
            return iOTRequest.clone(e11);
        }
    }

    @Override // com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.devices.SmartDevice
    public IOTResponse<GetDeviceContextResponse> getDeviceContext(IOTRequest<GetDeviceContextRequest> iOTRequest) {
        try {
            IOTResponse<GetSystemInfoResponse> systemInfo = getSystemInfo(iOTRequest.clone(new GetSystemInfoRequest()));
            IOTResponseStatus status = systemInfo.getStatus();
            IOTResponseStatus iOTResponseStatus = IOTResponseStatus.SUCCESS;
            if (status == iOTResponseStatus) {
                CameraGetSystemInfoResponse cameraGetSystemInfoResponse = (CameraGetSystemInfoResponse) systemInfo.getData();
                GetDeviceContextResponse getDeviceContextResponse = new GetDeviceContextResponse();
                getDeviceContextResponse.setDeviceContext(cameraGetSystemInfoResponse.getDeviceContext());
                return iOTRequest.clone(iOTResponseStatus, getDeviceContextResponse);
            }
            throw new IOTRuntimeException(systemInfo.getErrorCode(), systemInfo.getMsg());
        } catch (Exception e11) {
            return IOTUtils.I(iOTRequest, e11);
        }
    }
}
