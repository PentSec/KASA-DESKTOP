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
import com.tplinkra.iot.devices.camera.impl.GetDndEnableResponse;
import com.tplinkra.iot.devices.camera.impl.GetDoorbellCameraSettingsResponse;
import com.tplinkra.iot.devices.camera.impl.GetEnableResponse;
import com.tplinkra.iot.devices.camera.impl.GetPanTiltMotionTrackingEnabledResponse;
import com.tplinkra.iot.devices.camera.impl.GetSdCardStateResponse;
import com.tplinkra.iot.devices.camera.impl.GetVideoRotationDegreeResponse;
import com.tplinkra.iot.devices.common.GetLedResponse;

/* JADX INFO: compiled from: DoorbellSettingsResponseResolveUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {
    public static boolean a(GetDoorbellCameraSettingsResponse getDoorbellCameraSettingsResponse) {
        GetClipAudioEnableResponse getClipAudioEnableResponse = (GetClipAudioEnableResponse) getDoorbellCameraSettingsResponse.getGetClipAudioEnableResponse().getData();
        r.a("DoorbellSettingsResponseResolveUtils", "clipAudioEnableResponse = " + getClipAudioEnableResponse.getEnabled());
        return getClipAudioEnableResponse.getEnabled().booleanValue();
    }

    public static boolean b(GetDoorbellCameraSettingsResponse getDoorbellCameraSettingsResponse) {
        GetCloudStorageStatusResponse getCloudStorageStatusResponse = (GetCloudStorageStatusResponse) getDoorbellCameraSettingsResponse.getGetCloudStorageStatusResponse().getData();
        r.a("DoorbellSettingsResponseResolveUtils", "getCloudServiceStatus = " + getCloudStorageStatusResponse.isEnabled());
        return getCloudStorageStatusResponse.isEnabled();
    }

    public static Boolean c(GetDoorbellCameraSettingsResponse getDoorbellCameraSettingsResponse) {
        GetCVRStatusResponse getCVRStatusResponse = (GetCVRStatusResponse) getDoorbellCameraSettingsResponse.getGetCVRStatusResponse().getData();
        r.a("DoorbellSettingsResponseResolveUtils", "getCvrStatusEnable = " + getCVRStatusResponse.isEnabled());
        return Boolean.valueOf(getCVRStatusResponse.isEnabled());
    }

    public static boolean d(GetDoorbellCameraSettingsResponse getDoorbellCameraSettingsResponse) {
        GetDndEnableResponse getDndEnableResponse = (GetDndEnableResponse) getDoorbellCameraSettingsResponse.getGetDndEnableResponse().getData();
        r.a("DoorbellSettingsResponseResolveUtils", "dndEnableResponse = " + getDndEnableResponse.getEnabled());
        return getDndEnableResponse.getEnabled().booleanValue();
    }

    public static CameraSwitchState e(GetDoorbellCameraSettingsResponse getDoorbellCameraSettingsResponse) {
        GetEnableResponse getEnableResponse = (GetEnableResponse) getDoorbellCameraSettingsResponse.getGetEnableResponse().getData();
        CameraSwitchState cameraSwitchStateFromValue = CameraSwitchState.fromValue((getEnableResponse.getEnable().booleanValue() ? CameraSwitchState.ON : CameraSwitchState.OFF).getValue());
        r.a("DoorbellSettingsResponseResolveUtils", "getEnable = " + getEnableResponse.getEnable());
        return cameraSwitchStateFromValue;
    }

    public static boolean f(GetDoorbellCameraSettingsResponse getDoorbellCameraSettingsResponse) {
        GetLedResponse getLedResponse = (GetLedResponse) getDoorbellCameraSettingsResponse.getGetLedResponse().getData();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("ledResponse = ");
        sb2.append(Utils.J(getLedResponse.getEnable(), 0) == 1);
        r.a("DoorbellSettingsResponseResolveUtils", sb2.toString());
        return Utils.J(getLedResponse.getEnable(), 0) == 1;
    }

    public static boolean g(GetDoorbellCameraSettingsResponse getDoorbellCameraSettingsResponse) {
        GetPanTiltMotionTrackingEnabledResponse getPanTiltMotionTrackingEnabledResponse = (GetPanTiltMotionTrackingEnabledResponse) getDoorbellCameraSettingsResponse.getGetPanTiltMotionTrackingEnabledResponse().getData();
        r.a("DoorbellSettingsResponseResolveUtils", "motionTrackingEnabledResponse = " + getPanTiltMotionTrackingEnabledResponse.getEnabled());
        return getPanTiltMotionTrackingEnabledResponse.getEnabled().booleanValue();
    }

    public static DayNightMode h(GetDoorbellCameraSettingsResponse getDoorbellCameraSettingsResponse) {
        GetDayNightModeResponse getDayNightModeResponse = (GetDayNightModeResponse) getDoorbellCameraSettingsResponse.getGetDayNightModeResponse().getData();
        r.a("DoorbellSettingsResponseResolveUtils", "getNightVisionMode = " + getDayNightModeResponse.getDayNightMode());
        return getDayNightModeResponse.getDayNightMode();
    }

    public static SDCardStatus i(GetDoorbellCameraSettingsResponse getDoorbellCameraSettingsResponse) {
        GetSdCardStateResponse getSdCardStateResponse = (GetSdCardStateResponse) getDoorbellCameraSettingsResponse.getGetSdCardStateResponse().getData();
        SDCardStatus.Companion companion = SDCardStatus.INSTANCE;
        SDCardStatus sDCardStatusA = companion.a(getSdCardStateResponse.getState()) != null ? companion.a(getSdCardStateResponse.getState()) : SDCardStatus.IO_ERROR;
        r.a("DoorbellSettingsResponseResolveUtils", "getSdCardState = " + sDCardStatusA);
        return sDCardStatusA;
    }

    public static Integer j(GetDoorbellCameraSettingsResponse getDoorbellCameraSettingsResponse) {
        GetVideoRotationDegreeResponse getVideoRotationDegreeResponse = (GetVideoRotationDegreeResponse) getDoorbellCameraSettingsResponse.getGetVideoRotationDegreeResponse().getData();
        r.a("DoorbellSettingsResponseResolveUtils", "getVideoRotationDegree = " + getVideoRotationDegreeResponse.getRotationDegree());
        return getVideoRotationDegreeResponse.getRotationDegree();
    }

    public static boolean k(GetDoorbellCameraSettingsResponse getDoorbellCameraSettingsResponse) {
        return (getDoorbellCameraSettingsResponse.getGetClipAudioEnableResponse() == null || getDoorbellCameraSettingsResponse.getGetClipAudioEnableResponse().getData() == null) ? false : true;
    }

    public static boolean l(GetDoorbellCameraSettingsResponse getDoorbellCameraSettingsResponse) {
        return (getDoorbellCameraSettingsResponse.getGetCloudStorageStatusResponse() == null || getDoorbellCameraSettingsResponse.getGetCloudStorageStatusResponse().getData() == null) ? false : true;
    }

    public static boolean m(GetDoorbellCameraSettingsResponse getDoorbellCameraSettingsResponse) {
        return (getDoorbellCameraSettingsResponse.getGetDndEnableResponse() == null || getDoorbellCameraSettingsResponse.getGetDndEnableResponse().getData() == null) ? false : true;
    }

    public static boolean n(GetDoorbellCameraSettingsResponse getDoorbellCameraSettingsResponse) {
        return (getDoorbellCameraSettingsResponse.getGetEnableResponse() == null || getDoorbellCameraSettingsResponse.getGetEnableResponse().getData() == null) ? false : true;
    }

    public static boolean o(GetDoorbellCameraSettingsResponse getDoorbellCameraSettingsResponse) {
        return (getDoorbellCameraSettingsResponse.getGetLedResponse() == null || getDoorbellCameraSettingsResponse.getGetLedResponse().getData() == null) ? false : true;
    }

    public static boolean p(GetDoorbellCameraSettingsResponse getDoorbellCameraSettingsResponse) {
        return (getDoorbellCameraSettingsResponse.getGetPanTiltMotionTrackingEnabledResponse() == null || getDoorbellCameraSettingsResponse.getGetPanTiltMotionTrackingEnabledResponse().getData() == null) ? false : true;
    }

    public static boolean q(GetDoorbellCameraSettingsResponse getDoorbellCameraSettingsResponse) {
        return (getDoorbellCameraSettingsResponse.getGetDayNightModeResponse() == null || getDoorbellCameraSettingsResponse.getGetDayNightModeResponse().getData() == null) ? false : true;
    }

    public static boolean r(GetDoorbellCameraSettingsResponse getDoorbellCameraSettingsResponse) {
        return (getDoorbellCameraSettingsResponse.getGetSdCardStateResponse() == null || getDoorbellCameraSettingsResponse.getGetSdCardStateResponse().getData() == null || getDoorbellCameraSettingsResponse.getGetCVRStatusResponse() == null || getDoorbellCameraSettingsResponse.getGetCVRStatusResponse().getData() == null) ? false : true;
    }

    public static boolean s(GetDoorbellCameraSettingsResponse getDoorbellCameraSettingsResponse) {
        return (getDoorbellCameraSettingsResponse.getGetVideoRotationDegreeResponse() == null || getDoorbellCameraSettingsResponse.getGetVideoRotationDegreeResponse().getData() == null) ? false : true;
    }
}
