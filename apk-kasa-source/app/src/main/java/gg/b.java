package gg;

import com.tplink.hellotp.domain.sdcardsetting.SDCardStatus;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.camera.DayNightMode;
import com.tplinkra.iot.devices.camera.impl.CameraSwitchState;
import com.tplinkra.iot.devices.camera.impl.GetCVRStatusResponse;
import com.tplinkra.iot.devices.camera.impl.GetClipAudioEnableResponse;
import com.tplinkra.iot.devices.camera.impl.GetCloudStorageStatusResponse;
import com.tplinkra.iot.devices.camera.impl.GetDayNightModeResponse;
import com.tplinkra.iot.devices.camera.impl.GetEnableResponse;
import com.tplinkra.iot.devices.camera.impl.GetOutdoorCameraSettingsResponse;
import com.tplinkra.iot.devices.camera.impl.GetPanTiltMotionTrackingEnabledResponse;
import com.tplinkra.iot.devices.camera.impl.GetSdCardStateResponse;
import com.tplinkra.iot.devices.camera.impl.GetVideoRotationDegreeResponse;
import com.tplinkra.iot.devices.common.GetLedResponse;
import com.tplinkra.iot.devices.siren.impl.GetSirenConfigResponse;

/* JADX INFO: compiled from: OutdoorSettingsResponseResolveUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {
    public static boolean a(GetOutdoorCameraSettingsResponse getOutdoorCameraSettingsResponse) {
        GetClipAudioEnableResponse getClipAudioEnableResponse = (GetClipAudioEnableResponse) getOutdoorCameraSettingsResponse.getGetClipAudioEnableResponse().getData();
        r.a("OutdoorSettingsResponseResolveUtils", "clipAudioEnableResponse = " + getClipAudioEnableResponse.getEnabled());
        return getClipAudioEnableResponse.getEnabled().booleanValue();
    }

    public static boolean b(GetOutdoorCameraSettingsResponse getOutdoorCameraSettingsResponse) {
        GetCloudStorageStatusResponse getCloudStorageStatusResponse = (GetCloudStorageStatusResponse) getOutdoorCameraSettingsResponse.getGetCloudStorageStatusResponse().getData();
        r.a("OutdoorSettingsResponseResolveUtils", "getCloudServiceStatus = " + getCloudStorageStatusResponse.isEnabled());
        return getCloudStorageStatusResponse.isEnabled();
    }

    public static Boolean c(GetOutdoorCameraSettingsResponse getOutdoorCameraSettingsResponse) {
        GetCVRStatusResponse getCVRStatusResponse = (GetCVRStatusResponse) getOutdoorCameraSettingsResponse.getGetCVRStatusResponse().getData();
        r.a("OutdoorSettingsResponseResolveUtils", "getCvrStatusEnable = " + getCVRStatusResponse.isEnabled());
        return Boolean.valueOf(getCVRStatusResponse.isEnabled());
    }

    public static CameraSwitchState d(GetOutdoorCameraSettingsResponse getOutdoorCameraSettingsResponse) {
        GetEnableResponse getEnableResponse = (GetEnableResponse) getOutdoorCameraSettingsResponse.getGetEnableResponse().getData();
        CameraSwitchState cameraSwitchStateFromValue = CameraSwitchState.fromValue((getEnableResponse.getEnable().booleanValue() ? CameraSwitchState.ON : CameraSwitchState.OFF).getValue());
        r.a("OutdoorSettingsResponseResolveUtils", "getEnable = " + getEnableResponse.getEnable());
        return cameraSwitchStateFromValue;
    }

    public static boolean e(GetOutdoorCameraSettingsResponse getOutdoorCameraSettingsResponse) {
        GetLedResponse getLedResponse = (GetLedResponse) getOutdoorCameraSettingsResponse.getGetLedResponse().getData();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("ledResponse = ");
        sb2.append(Utils.J(getLedResponse.getEnable(), 0) == 1);
        r.a("OutdoorSettingsResponseResolveUtils", sb2.toString());
        return Utils.J(getLedResponse.getEnable(), 0) == 1;
    }

    public static boolean f(GetOutdoorCameraSettingsResponse getOutdoorCameraSettingsResponse) {
        GetPanTiltMotionTrackingEnabledResponse getPanTiltMotionTrackingEnabledResponse = (GetPanTiltMotionTrackingEnabledResponse) getOutdoorCameraSettingsResponse.getGetPanTiltMotionTrackingEnabledResponse().getData();
        r.a("OutdoorSettingsResponseResolveUtils", "motionTrackingEnabledResponse = " + getPanTiltMotionTrackingEnabledResponse.getEnabled());
        return getPanTiltMotionTrackingEnabledResponse.getEnabled().booleanValue();
    }

    public static DayNightMode g(GetOutdoorCameraSettingsResponse getOutdoorCameraSettingsResponse) {
        GetDayNightModeResponse getDayNightModeResponse = (GetDayNightModeResponse) getOutdoorCameraSettingsResponse.getGetDayNightModeResponse().getData();
        r.a("OutdoorSettingsResponseResolveUtils", "getNightVisionMode = " + getDayNightModeResponse.getDayNightMode());
        return getDayNightModeResponse.getDayNightMode();
    }

    public static SDCardStatus h(GetOutdoorCameraSettingsResponse getOutdoorCameraSettingsResponse) {
        GetSdCardStateResponse getSdCardStateResponse = (GetSdCardStateResponse) getOutdoorCameraSettingsResponse.getGetSdCardStateResponse().getData();
        SDCardStatus.Companion companion = SDCardStatus.INSTANCE;
        SDCardStatus sDCardStatusA = companion.a(getSdCardStateResponse.getState()) != null ? companion.a(getSdCardStateResponse.getState()) : SDCardStatus.IO_ERROR;
        r.a("OutdoorSettingsResponseResolveUtils", "getSdCardState = " + sDCardStatusA);
        return sDCardStatusA;
    }

    public static Integer i(GetOutdoorCameraSettingsResponse getOutdoorCameraSettingsResponse) {
        GetSirenConfigResponse getSirenConfigResponse = (GetSirenConfigResponse) getOutdoorCameraSettingsResponse.getGetSirenConfigResponse().getData();
        r.a("OutdoorSettingsResponseResolveUtils", "getSirenConfigDuration = " + getSirenConfigResponse.getDuration());
        return getSirenConfigResponse.getDuration();
    }

    public static boolean j(GetOutdoorCameraSettingsResponse getOutdoorCameraSettingsResponse) {
        GetSirenConfigResponse getSirenConfigResponse = (GetSirenConfigResponse) getOutdoorCameraSettingsResponse.getGetSirenConfigResponse().getData();
        r.a("OutdoorSettingsResponseResolveUtils", "getSirenConfigEnable = " + getSirenConfigResponse.getEnable());
        return getSirenConfigResponse.getEnable().booleanValue();
    }

    public static Integer k(GetOutdoorCameraSettingsResponse getOutdoorCameraSettingsResponse) {
        GetSirenConfigResponse getSirenConfigResponse = (GetSirenConfigResponse) getOutdoorCameraSettingsResponse.getGetSirenConfigResponse().getData();
        r.a("OutdoorSettingsResponseResolveUtils", "getSirenConfigVolume = " + getSirenConfigResponse.getVolume());
        return getSirenConfigResponse.getVolume();
    }

    public static Integer l(GetOutdoorCameraSettingsResponse getOutdoorCameraSettingsResponse) {
        GetVideoRotationDegreeResponse getVideoRotationDegreeResponse = (GetVideoRotationDegreeResponse) getOutdoorCameraSettingsResponse.getGetVideoRotationDegreeResponse().getData();
        r.a("OutdoorSettingsResponseResolveUtils", "getVideoRotationDegree = " + getVideoRotationDegreeResponse.getRotationDegree());
        return getVideoRotationDegreeResponse.getRotationDegree();
    }

    public static boolean m(GetOutdoorCameraSettingsResponse getOutdoorCameraSettingsResponse) {
        return (getOutdoorCameraSettingsResponse.getGetClipAudioEnableResponse() == null || getOutdoorCameraSettingsResponse.getGetClipAudioEnableResponse().getData() == null) ? false : true;
    }

    public static boolean n(GetOutdoorCameraSettingsResponse getOutdoorCameraSettingsResponse) {
        return (getOutdoorCameraSettingsResponse.getGetCloudStorageStatusResponse() == null || getOutdoorCameraSettingsResponse.getGetCloudStorageStatusResponse().getData() == null) ? false : true;
    }

    public static boolean o(GetOutdoorCameraSettingsResponse getOutdoorCameraSettingsResponse) {
        return (getOutdoorCameraSettingsResponse.getGetEnableResponse() == null || getOutdoorCameraSettingsResponse.getGetEnableResponse().getData() == null) ? false : true;
    }

    public static boolean p(GetOutdoorCameraSettingsResponse getOutdoorCameraSettingsResponse) {
        return (getOutdoorCameraSettingsResponse.getGetLedResponse() == null || getOutdoorCameraSettingsResponse.getGetLedResponse().getData() == null) ? false : true;
    }

    public static boolean q(GetOutdoorCameraSettingsResponse getOutdoorCameraSettingsResponse) {
        return (getOutdoorCameraSettingsResponse.getGetPanTiltMotionTrackingEnabledResponse() == null || getOutdoorCameraSettingsResponse.getGetPanTiltMotionTrackingEnabledResponse().getData() == null) ? false : true;
    }

    public static boolean r(GetOutdoorCameraSettingsResponse getOutdoorCameraSettingsResponse) {
        return (getOutdoorCameraSettingsResponse.getGetDayNightModeResponse() == null || getOutdoorCameraSettingsResponse.getGetDayNightModeResponse().getData() == null) ? false : true;
    }

    public static boolean s(GetOutdoorCameraSettingsResponse getOutdoorCameraSettingsResponse) {
        return (getOutdoorCameraSettingsResponse.getGetSdCardStateResponse() == null || getOutdoorCameraSettingsResponse.getGetSdCardStateResponse().getData() == null || getOutdoorCameraSettingsResponse.getGetCVRStatusResponse() == null || getOutdoorCameraSettingsResponse.getGetCVRStatusResponse().getData() == null) ? false : true;
    }

    public static boolean t(GetOutdoorCameraSettingsResponse getOutdoorCameraSettingsResponse) {
        return (getOutdoorCameraSettingsResponse.getGetSirenConfigResponse() == null || getOutdoorCameraSettingsResponse.getGetSirenConfigResponse().getData() == null) ? false : true;
    }

    public static boolean u(GetOutdoorCameraSettingsResponse getOutdoorCameraSettingsResponse) {
        return (getOutdoorCameraSettingsResponse.getGetVideoRotationDegreeResponse() == null || getOutdoorCameraSettingsResponse.getGetVideoRotationDegreeResponse().getData() == null) ? false : true;
    }
}
