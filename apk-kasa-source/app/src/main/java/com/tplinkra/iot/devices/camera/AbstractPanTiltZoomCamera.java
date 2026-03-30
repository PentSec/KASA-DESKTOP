package com.tplinkra.iot.devices.camera;

import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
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
import com.tplinkra.iot.devices.camera.impl.GetCurrentPositionRequest;
import com.tplinkra.iot.devices.camera.impl.GetCurrentPositionResponse;
import com.tplinkra.iot.devices.camera.impl.GetPanTiltMotionTrackingEnabledRequest;
import com.tplinkra.iot.devices.camera.impl.GetPanTiltMotionTrackingEnabledResponse;
import com.tplinkra.iot.devices.camera.impl.GetPatrolIsEnableRequest;
import com.tplinkra.iot.devices.camera.impl.GetPatrolIsEnableResponse;
import com.tplinkra.iot.devices.camera.impl.GetPtzRectifyStateRequest;
import com.tplinkra.iot.devices.camera.impl.GetPtzRectifyStateResponse;
import com.tplinkra.iot.devices.camera.impl.MoveToPositionRequest;
import com.tplinkra.iot.devices.camera.impl.MoveToPositionResponse;
import com.tplinkra.iot.devices.camera.impl.SetMotorRectifyRequest;
import com.tplinkra.iot.devices.camera.impl.SetMotorRectifyResponse;
import com.tplinkra.iot.devices.camera.impl.SetPanTiltMotionTrackingEnabledRequest;
import com.tplinkra.iot.devices.camera.impl.SetPanTiltMotionTrackingEnabledResponse;
import com.tplinkra.iot.devices.camera.impl.SetPatrolIsEnableRequest;
import com.tplinkra.iot.devices.camera.impl.SetPatrolIsEnableResponse;
import com.tplinkra.iot.devices.camera.impl.SetRunToPresetRequest;
import com.tplinkra.iot.devices.camera.impl.SetRunToPresetResponse;
import com.tplinkra.iot.devices.camera.impl.StartMovingDeviceRequest;
import com.tplinkra.iot.devices.camera.impl.StartMovingDeviceResponse;
import com.tplinkra.iot.devices.camera.impl.StopMovingDeviceRequest;
import com.tplinkra.iot.devices.camera.impl.StopMovingDeviceResponse;
import com.tplinkra.iot.devices.siren.AbstractSiren;
import com.tplinkra.iot.messagebroker.MessageBroker;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractPanTiltZoomCamera extends AbstractSiren implements PanTiltZoomCamera {
    public static final String MODULE = "camera";
    public static final String addPreset = "addPreset";
    public static final String deletePreset = "deletePreset";
    public static final String editPreset = "editPreset";
    public static final String getAllPersonDetectArea = "getAllPersonDetectArea";
    public static final String getAllPreset = "getAllPreset";
    public static final String getCurrentPosition = "getCurrentPosition";
    public static final String getPanTiltMotionTrackingEnabled = "getPanTiltMotionTrackingEnabled";
    public static final String getPatrolIsEnable = "getPatrolIsEnable";
    public static final String getPtzRectifyState = "getPtzRectifyState";
    public static final String moveToPosition = "moveToPosition";
    public static final String setMotorRectify = "setMotorRectify";
    public static final String setPanTiltMotionTrackingEnabled = "setPanTiltMotionTrackingEnabled";
    public static final String setPatrolIsEnable = "setPatrolIsEnable";
    public static final String setRunToPreset = "setRunToPreset";
    public static final String startMovingDevice = "startMovingDevice";
    public static final String stopMovingDevice = "stopMovingDevice";

    public AbstractPanTiltZoomCamera(MessageBroker messageBroker) {
        super(messageBroker);
    }

    public IOTResponse<AddPresetResponse> addPreset(IOTRequest<AddPresetRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<DeletePresetResponse> deletePreset(IOTRequest<DeletePresetRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<EditPresetResponse> editPreset(IOTRequest<EditPresetRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetAllPersonDetectAreaResponse> getAllPersonDetectArea(IOTRequest<GetAllPersonDetectAreaRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetAllPresetResponse> getAllPreset(IOTRequest<GetAllPresetRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetCurrentPositionResponse> getCurrentPosition(IOTRequest<GetCurrentPositionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.siren.AbstractSiren, com.tplinkra.iot.Base
    public String getModule() {
        return "camera";
    }

    public IOTResponse<GetPanTiltMotionTrackingEnabledResponse> getPanTiltMotionTrackingEnabled(IOTRequest<GetPanTiltMotionTrackingEnabledRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetPatrolIsEnableResponse> getPatrolIsEnable(IOTRequest<GetPatrolIsEnableRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetPtzRectifyStateResponse> getPtzRectifyState(IOTRequest<GetPtzRectifyStateRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.siren.AbstractSiren, com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.Base
    public IOTResponse invoke(IOTRequest iOTRequest) {
        String method = iOTRequest.getMethod();
        method.hashCode();
        switch (method) {
            case "setRunToPreset":
                return setRunToPreset(iOTRequest);
            case "deletePreset":
                return deletePreset(iOTRequest);
            case "startMovingDevice":
                return startMovingDevice(iOTRequest);
            case "getAllPreset":
                return getAllPreset(iOTRequest);
            case "addPreset":
                return addPreset(iOTRequest);
            case "stopMovingDevice":
                return stopMovingDevice(iOTRequest);
            case "setPatrolIsEnable":
                return setPatrolIsEnable(iOTRequest);
            case "getAllPersonDetectArea":
                return getAllPersonDetectArea(iOTRequest);
            case "getPatrolIsEnable":
                return getPatrolIsEnable(iOTRequest);
            case "setMotorRectify":
                return setMotorRectify(iOTRequest);
            case "editPreset":
                return editPreset(iOTRequest);
            case "setPanTiltMotionTrackingEnabled":
                return setPanTiltMotionTrackingEnabled(iOTRequest);
            case "getPanTiltMotionTrackingEnabled":
                return getPanTiltMotionTrackingEnabled(iOTRequest);
            default:
                return null;
        }
    }

    public IOTResponse<MoveToPositionResponse> moveToPosition(IOTRequest<MoveToPositionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetMotorRectifyResponse> setMotorRectify(IOTRequest<SetMotorRectifyRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetPanTiltMotionTrackingEnabledResponse> setPanTiltMotionTrackingEnabled(IOTRequest<SetPanTiltMotionTrackingEnabledRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetPatrolIsEnableResponse> setPatrolIsEnable(IOTRequest<SetPatrolIsEnableRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetRunToPresetResponse> setRunToPreset(IOTRequest<SetRunToPresetRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<StartMovingDeviceResponse> startMovingDevice(IOTRequest<StartMovingDeviceRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<StopMovingDeviceResponse> stopMovingDevice(IOTRequest<StopMovingDeviceRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }
}
