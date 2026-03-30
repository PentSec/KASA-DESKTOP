package com.tplinkra.iot.devices.camera;

import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.camera.impl.GetBabyCryDetectionSensitivityLevelRequest;
import com.tplinkra.iot.devices.camera.impl.GetBabyCryDetectionSensitivityLevelResponse;
import com.tplinkra.iot.devices.camera.impl.GetCVRStatusRequest;
import com.tplinkra.iot.devices.camera.impl.GetCVRStatusResponse;
import com.tplinkra.iot.devices.camera.impl.GetCloudStorageStatusRequest;
import com.tplinkra.iot.devices.camera.impl.GetCloudStorageStatusResponse;
import com.tplinkra.iot.devices.camera.impl.GetDetectEventStateRequest;
import com.tplinkra.iot.devices.camera.impl.GetDetectEventStateResponse;
import com.tplinkra.iot.devices.camera.impl.GetDetectZoneBriefRequest;
import com.tplinkra.iot.devices.camera.impl.GetDetectZoneBriefResponse;
import com.tplinkra.iot.devices.camera.impl.GetDetectZoneListRequest;
import com.tplinkra.iot.devices.camera.impl.GetDetectZoneListResponse;
import com.tplinkra.iot.devices.camera.impl.GetDetectZoneRangeRequest;
import com.tplinkra.iot.devices.camera.impl.GetDetectZoneRangeResponse;
import com.tplinkra.iot.devices.camera.impl.GetPersonDetectionSensitivityLevelRequest;
import com.tplinkra.iot.devices.camera.impl.GetPersonDetectionSensitivityLevelResponse;
import com.tplinkra.iot.devices.camera.impl.GetPlaybackInfoRequest;
import com.tplinkra.iot.devices.camera.impl.GetPlaybackInfoResponse;
import com.tplinkra.iot.devices.camera.impl.GetRecordZoneBriefRequest;
import com.tplinkra.iot.devices.camera.impl.GetRecordZoneBriefResponse;
import com.tplinkra.iot.devices.camera.impl.GetRecordZoneListRequest;
import com.tplinkra.iot.devices.camera.impl.GetRecordZoneListResponse;
import com.tplinkra.iot.devices.camera.impl.GetRecordZoneRangeRequest;
import com.tplinkra.iot.devices.camera.impl.GetRecordZoneRangeResponse;
import com.tplinkra.iot.devices.camera.impl.GetSdCardStateRequest;
import com.tplinkra.iot.devices.camera.impl.GetSdCardStateResponse;
import com.tplinkra.iot.devices.camera.impl.GetVideoOnDemandStatusRequest;
import com.tplinkra.iot.devices.camera.impl.GetVideoOnDemandStatusResponse;
import com.tplinkra.iot.devices.camera.impl.ResetPlaybackConnectionRequest;
import com.tplinkra.iot.devices.camera.impl.ResetPlaybackConnectionResponse;
import com.tplinkra.iot.devices.camera.impl.SendHeartbeatRequest;
import com.tplinkra.iot.devices.camera.impl.SendHeartbeatResponse;
import com.tplinkra.iot.devices.camera.impl.SetBabyCryDetectionSensitivityLevelRequest;
import com.tplinkra.iot.devices.camera.impl.SetBabyCryDetectionSensitivityLevelResponse;
import com.tplinkra.iot.devices.camera.impl.SetCVRStatusRequest;
import com.tplinkra.iot.devices.camera.impl.SetCVRStatusResponse;
import com.tplinkra.iot.devices.camera.impl.SetCloudStorageStatusRequest;
import com.tplinkra.iot.devices.camera.impl.SetCloudStorageStatusResponse;
import com.tplinkra.iot.devices.camera.impl.SetDownloadPlaybackRequest;
import com.tplinkra.iot.devices.camera.impl.SetDownloadPlaybackResponse;
import com.tplinkra.iot.devices.camera.impl.SetFormatSdCardRequest;
import com.tplinkra.iot.devices.camera.impl.SetFormatSdCardResponse;
import com.tplinkra.iot.devices.camera.impl.SetPausePlaybackRequest;
import com.tplinkra.iot.devices.camera.impl.SetPausePlaybackResponse;
import com.tplinkra.iot.devices.camera.impl.SetPersonDetectionSensitivityLevelRequest;
import com.tplinkra.iot.devices.camera.impl.SetPersonDetectionSensitivityLevelResponse;
import com.tplinkra.iot.devices.camera.impl.SetStartPlaybackRequest;
import com.tplinkra.iot.devices.camera.impl.SetStartPlaybackResponse;
import com.tplinkra.iot.devices.siren.AbstractSiren;
import com.tplinkra.iot.messagebroker.MessageBroker;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractVideoOnDemandCamera extends AbstractSiren implements VideoOnDemandCamera {
    public static final String MODULE = "camera";
    public static final String getBabyCryDetectionEnable = "getBabyCryDetectionEnable";
    public static final String getBabyCryDetectionSensitivityLevel = "getBabyCryDetectionSensitivityLevel";
    public static final String getCVRStatus = "getCVRStatus";
    public static final String getCloudStorageStatus = "getCloudStorageStatus";
    public static final String getDetectEventState = "getDetectEventState";
    public static final String getDetectZoneBrief = "getDetectZoneBrief";
    public static final String getDetectZoneList = "getDetectZoneList";
    public static final String getDetectZoneRange = "getDetectZoneRange";
    public static final String getPersonDetectionEnable = "getPersonDetectionEnable";
    public static final String getPersonDetectionSensitivityLevel = "getPersonDetectionSensitivityLevel";
    public static final String getPlaybackInfo = "getPlaybackInfo";
    public static final String getRecordZoneBrief = "getRecordZoneBrief";
    public static final String getRecordZoneList = "getRecordZoneList";
    public static final String getRecordZoneRange = "getRecordZoneRange";
    public static final String getSdCardEncryptConfig = "getSdCardEncryptConfig";
    public static final String getSdCardState = "getSdCardState";
    public static final String getVideoOnDemandStatus = "getVideoOnDemandStatus";
    public static final String resetPlaybackPlayback = "resetPlaybackPlayback";
    public static final String sendHeartbeat = "sendHeartbeat";
    public static final String setBabyCryDetectionEnable = "setBabyCryDetectionEnable";
    public static final String setBabyCryDetectionSensitivityLevel = "setBabyCryDetectionSensitivityLevel";
    public static final String setCVRStatus = "setCVRStatus";
    public static final String setCloudStorageStatus = "setCloudStorageStatus";
    public static final String setDownloadPlayback = "setDownloadPlayback";
    public static final String setFormatSdCard = "setFormatSdCard";
    public static final String setPausePlayback = "setPausePlayback";
    public static final String setPersonDetectionEnable = "setPersonDetectionEnable";
    public static final String setPersonDetectionSensitivityLevel = "setPersonDetectionSensitivityLevel";
    public static final String setSdCardEncryptConfig = "setSdCardEncryptConfig";
    public static final String setStartPlayback = "setStartPlayback";

    public AbstractVideoOnDemandCamera(MessageBroker messageBroker) {
        super(messageBroker);
    }

    public IOTResponse<GetBabyCryDetectionSensitivityLevelResponse> getBabyCryDetectionSensitivityLevel(IOTRequest<GetBabyCryDetectionSensitivityLevelRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetCVRStatusResponse> getCVRStatus(IOTRequest<GetCVRStatusRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetCloudStorageStatusResponse> getCloudStorageStatus(IOTRequest<GetCloudStorageStatusRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetDetectEventStateResponse> getDetectEventState(IOTRequest<GetDetectEventStateRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetDetectZoneBriefResponse> getDetectZoneBrief(IOTRequest<GetDetectZoneBriefRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetDetectZoneListResponse> getDetectZoneList(IOTRequest<GetDetectZoneListRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetDetectZoneRangeResponse> getDetectZoneRange(IOTRequest<GetDetectZoneRangeRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.devices.siren.AbstractSiren, com.tplinkra.iot.Base
    public String getModule() {
        return "camera";
    }

    public IOTResponse<GetPersonDetectionSensitivityLevelResponse> getPersonDetectionSensitivityLevel(IOTRequest<GetPersonDetectionSensitivityLevelRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetPlaybackInfoResponse> getPlaybackInfo(IOTRequest<GetPlaybackInfoRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetRecordZoneBriefResponse> getRecordZoneBrief(IOTRequest<GetRecordZoneBriefRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetRecordZoneListResponse> getRecordZoneList(IOTRequest<GetRecordZoneListRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetRecordZoneRangeResponse> getRecordZoneRange(IOTRequest<GetRecordZoneRangeRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetSdCardStateResponse> getSdCardState(IOTRequest<GetSdCardStateRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetVideoOnDemandStatusResponse> getVideoOnDemandStatus(IOTRequest<GetVideoOnDemandStatusRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.tplinkra.iot.devices.siren.AbstractSiren, com.tplinkra.iot.devices.AbstractSmartDevice, com.tplinkra.iot.Base
    public IOTResponse invoke(IOTRequest iOTRequest) {
        String method = iOTRequest.getMethod();
        method.hashCode();
        byte b11 = -1;
        switch (method.hashCode()) {
            case -1854888230:
                if (method.equals(getSdCardState)) {
                    b11 = 0;
                }
                break;
            case -1834235196:
                if (method.equals(setSdCardEncryptConfig)) {
                    b11 = 1;
                }
                break;
            case -1780549819:
                if (method.equals(setDownloadPlayback)) {
                    b11 = 2;
                }
                break;
            case -1616840513:
                if (method.equals(getPersonDetectionSensitivityLevel)) {
                    b11 = 3;
                }
                break;
            case -1313293345:
                if (method.equals(getPlaybackInfo)) {
                    b11 = 4;
                }
                break;
            case -1048893317:
                if (method.equals(getCVRStatus)) {
                    b11 = 5;
                }
                break;
            case -942956709:
                if (method.equals(setStartPlayback)) {
                    b11 = 6;
                }
                break;
            case -859984752:
                if (method.equals(getDetectEventState)) {
                    b11 = 7;
                }
                break;
            case -822007794:
                if (method.equals(getCloudStorageStatus)) {
                    b11 = 8;
                }
                break;
            case -408842073:
                if (method.equals(getRecordZoneBrief)) {
                    b11 = 9;
                }
                break;
            case -394567318:
                if (method.equals(getRecordZoneRange)) {
                    b11 = 10;
                }
                break;
            case -103673583:
                if (method.equals(setPersonDetectionEnable)) {
                    b11 = 11;
                }
                break;
            case -87558262:
                if (method.equals(getBabyCryDetectionEnable)) {
                    b11 = 12;
                }
                break;
            case 149735770:
                if (method.equals(setFormatSdCard)) {
                    b11 = 13;
                }
                break;
            case 264195793:
                if (method.equals(getRecordZoneList)) {
                    b11 = 14;
                }
                break;
            case 311775893:
                if (method.equals(getDetectZoneBrief)) {
                    b11 = BinaryMemcacheOpcodes.PREPEND;
                }
                break;
            case 326050648:
                if (method.equals(getDetectZoneRange)) {
                    b11 = 16;
                }
                break;
            case 408074836:
                if (method.equals(sendHeartbeat)) {
                    b11 = 17;
                }
                break;
            case 500099311:
                if (method.equals(setCVRStatus)) {
                    b11 = BinaryMemcacheOpcodes.ADDQ;
                }
                break;
            case 700407453:
                if (method.equals(getPersonDetectionEnable)) {
                    b11 = BinaryMemcacheOpcodes.REPLACEQ;
                }
                break;
            case 755733398:
                if (method.equals(setBabyCryDetectionEnable)) {
                    b11 = BinaryMemcacheOpcodes.DELETEQ;
                }
                break;
            case 984484472:
                if (method.equals(setBabyCryDetectionSensitivityLevel)) {
                    b11 = BinaryMemcacheOpcodes.INCREMENTQ;
                }
                break;
            case 1147603792:
                if (method.equals(getSdCardEncryptConfig)) {
                    b11 = BinaryMemcacheOpcodes.DECREMENTQ;
                }
                break;
            case 1188550593:
                if (method.equals(getVideoOnDemandStatus)) {
                    b11 = BinaryMemcacheOpcodes.QUITQ;
                }
                break;
            case 1345858799:
                if (method.equals(setPausePlayback)) {
                    b11 = BinaryMemcacheOpcodes.FLUSHQ;
                }
                break;
            case 1534367523:
                if (method.equals(getDetectZoneList)) {
                    b11 = BinaryMemcacheOpcodes.APPENDQ;
                }
                break;
            case 1714203162:
                if (method.equals(setCloudStorageStatus)) {
                    b11 = BinaryMemcacheOpcodes.PREPENDQ;
                }
                break;
            case 1753550188:
                if (method.equals(getBabyCryDetectionSensitivityLevel)) {
                    b11 = 27;
                }
                break;
            case 1974184133:
                if (method.equals(resetPlaybackPlayback)) {
                    b11 = BinaryMemcacheOpcodes.TOUCH;
                }
                break;
            case 2099128883:
                if (method.equals(setPersonDetectionSensitivityLevel)) {
                    b11 = BinaryMemcacheOpcodes.GAT;
                }
                break;
        }
        switch (b11) {
            case 0:
                return getSdCardState(iOTRequest);
            case 1:
                return setSdEncConfig(iOTRequest);
            case 2:
                return setDownloadPlayback(iOTRequest);
            case 3:
                return getPersonDetectionSensitivityLevel(iOTRequest);
            case 4:
                return getPlaybackInfo(iOTRequest);
            case 5:
                return getCVRStatus(iOTRequest);
            case 6:
                return setStartPlayback(iOTRequest);
            case 7:
                return getDetectEventState(iOTRequest);
            case 8:
                return getCloudStorageStatus(iOTRequest);
            case 9:
                return getRecordZoneBrief(iOTRequest);
            case 10:
                return getRecordZoneRange(iOTRequest);
            case 11:
                return setPersonDetectionStatus(iOTRequest);
            case 12:
                return getBabyCryDetectionStatus(iOTRequest);
            case 13:
                return setFormatSdCard(iOTRequest);
            case 14:
                return getRecordZoneList(iOTRequest);
            case 15:
                return getDetectZoneBrief(iOTRequest);
            case 16:
                return getDetectZoneRange(iOTRequest);
            case 17:
                return sendHeartbeat(iOTRequest);
            case 18:
                return setCVRStatus(iOTRequest);
            case 19:
                return getPersonDetectionStatus(iOTRequest);
            case 20:
                return setBabyCryDetectionStatus(iOTRequest);
            case 21:
                return setBabyCryDetectionSensitivityLevel(iOTRequest);
            case 22:
                return getSdEncConfig(iOTRequest);
            case 23:
                return getVideoOnDemandStatus(iOTRequest);
            case 24:
                return setPausePlayback(iOTRequest);
            case 25:
                return getDetectZoneList(iOTRequest);
            case 26:
                return setCloudStorageStatus(iOTRequest);
            case 27:
                return getBabyCryDetectionSensitivityLevel(iOTRequest);
            case 28:
                return resetPlaybackConnection(iOTRequest);
            case 29:
                return setPersonDetectionSensitivityLevel(iOTRequest);
            default:
                return null;
        }
    }

    public IOTResponse<ResetPlaybackConnectionResponse> resetPlaybackConnection(IOTRequest<ResetPlaybackConnectionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SendHeartbeatResponse> sendHeartbeat(IOTRequest<SendHeartbeatRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetBabyCryDetectionSensitivityLevelResponse> setBabyCryDetectionSensitivityLevel(IOTRequest<SetBabyCryDetectionSensitivityLevelRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetCVRStatusResponse> setCVRStatus(IOTRequest<SetCVRStatusRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetCloudStorageStatusResponse> setCloudStorageStatus(IOTRequest<SetCloudStorageStatusRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetDownloadPlaybackResponse> setDownloadPlayback(IOTRequest<SetDownloadPlaybackRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetFormatSdCardResponse> setFormatSdCard(IOTRequest<SetFormatSdCardRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetPausePlaybackResponse> setPausePlayback(IOTRequest<SetPausePlaybackRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetPersonDetectionSensitivityLevelResponse> setPersonDetectionSensitivityLevel(IOTRequest<SetPersonDetectionSensitivityLevelRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<SetStartPlaybackResponse> setStartPlayback(IOTRequest<SetStartPlaybackRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }
}
