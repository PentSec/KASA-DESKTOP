package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SysInfoNewFeatureMode;
import com.tplinkra.iot.devices.common.DeviceCipher;
import com.tplinkra.iot.devices.common.DeviceCipherType;
import com.tplinkra.iot.devices.common.DeviceNewFeature;
import com.tplinkra.iot.devices.common.GetSystemInfoResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class CameraGetSystemInfoResponse extends GetSystemInfoResponse {
    String accountId;
    Integer audioType;
    Integer batteryLevel;
    CameraSwitchState cameraSwitchState;
    CameraChargeMode chargeMode;
    List<Integer> cipherOptions;
    DoNotDisturbSwitchState doNotDisturbSwitchState;
    List<Integer> intelligenceFeatures;
    Long lastActivityTimeStamp;
    List<Integer> newFeature;
    Boolean online;
    CameraPowerMode powerMode;
    Integer streamVersion;
    VideoResolution videoResolution;

    /* JADX INFO: renamed from: com.tplinkra.iot.devices.camera.impl.CameraGetSystemInfoResponse$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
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
                $SwitchMap$com$tplinkra$iot$devices$SysInfoNewFeatureMode[SysInfoNewFeatureMode.MICROPHONE_ADJUSTMENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$tplinkra$iot$devices$SysInfoNewFeatureMode[SysInfoNewFeatureMode.P2P.ordinal()] = 5;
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

    private DeviceCipher computeDeviceCipher() {
        DeviceCipher deviceCipher = new DeviceCipher();
        if (getCipherOptions() == null) {
            return deviceCipher;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = getCipherOptions().iterator();
        while (it.hasNext()) {
            DeviceCipherType deviceCipherTypeFromValue = DeviceCipherType.fromValue(it.next().intValue());
            if (deviceCipherTypeFromValue != null) {
                arrayList.add(deviceCipherTypeFromValue);
            }
        }
        deviceCipher.setSupportedCipherTypes(new ArrayList(arrayList));
        return deviceCipher;
    }

    private DeviceNewFeature computeDeviceNewFeature() {
        DeviceNewFeature deviceNewFeature = new DeviceNewFeature();
        try {
            Iterator<Integer> it = getNewFeature().iterator();
            while (it.hasNext()) {
                SysInfoNewFeatureMode sysInfoNewFeatureModeFromValue = SysInfoNewFeatureMode.fromValue(it.next().intValue());
                if (sysInfoNewFeatureModeFromValue != null) {
                    switch (AnonymousClass1.$SwitchMap$com$tplinkra$iot$devices$SysInfoNewFeatureMode[sysInfoNewFeatureModeFromValue.ordinal()]) {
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
                            deviceNewFeature.setSupportMicrophoneAdjustment(Boolean.TRUE);
                            break;
                        case 5:
                            deviceNewFeature.setSupportP2p(Boolean.TRUE);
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
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return deviceNewFeature;
    }

    private IntelligenceFeature computeIntelligenceFeature() {
        if (getIntelligenceFeatures() == null) {
            return null;
        }
        IntelligenceFeature intelligenceFeature = new IntelligenceFeature();
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = getIntelligenceFeatures().iterator();
        while (it.hasNext()) {
            IntelligenceFeatureType intelligenceFeatureTypeFromValue = IntelligenceFeatureType.fromValue(it.next().intValue());
            if (intelligenceFeatureTypeFromValue != null) {
                arrayList.add(intelligenceFeatureTypeFromValue);
            }
        }
        intelligenceFeature.setSupportedIntelligenceFeatureTypes(arrayList);
        return intelligenceFeature;
    }

    public String getAccountId() {
        return this.accountId;
    }

    public Integer getAudioType() {
        return this.audioType;
    }

    public Integer getBatteryLevel() {
        return this.batteryLevel;
    }

    public CameraSwitchState getCameraSwitchState() {
        return this.cameraSwitchState;
    }

    public CameraChargeMode getChargeMode() {
        return this.chargeMode;
    }

    public List<Integer> getCipherOptions() {
        return this.cipherOptions;
    }

    @Override // com.tplinkra.iot.devices.common.GetSystemInfoResponse
    public DeviceContext getDeviceContext() {
        DeviceContextImpl deviceContextImpl = (DeviceContextImpl) super.getDeviceContext();
        deviceContextImpl.setBoundEmail(getAccountId());
        deviceContextImpl.setDeviceCipher(computeDeviceCipher());
        deviceContextImpl.setDeviceNewFeature(computeDeviceNewFeature());
        deviceContextImpl.setStreamVersion(getStreamVersion());
        CameraDeviceState cameraDeviceState = new CameraDeviceState();
        cameraDeviceState.setUpdating(getUpdating());
        cameraDeviceState.setSwitchState(getCameraSwitchState());
        cameraDeviceState.setVideoResolution(getResolution());
        cameraDeviceState.setLastActivityTimeStamp(getLastActivityTimeStamp());
        cameraDeviceState.setBatteryLevel(getBatteryLevel());
        cameraDeviceState.setAudioType(getAudioType());
        cameraDeviceState.setChargeMode(getChargeMode());
        cameraDeviceState.setPowerMode(getPowerMode());
        cameraDeviceState.setIntelligenceFeature(computeIntelligenceFeature());
        cameraDeviceState.setDoNotDisturbSwitchState(getDoNotDisturbSwitchState());
        deviceContextImpl.setDeviceState(cameraDeviceState);
        deviceContextImpl.setOnline(getOnline());
        return deviceContextImpl;
    }

    public DoNotDisturbSwitchState getDoNotDisturbSwitchState() {
        return this.doNotDisturbSwitchState;
    }

    public List<Integer> getIntelligenceFeatures() {
        return this.intelligenceFeatures;
    }

    public Long getLastActivityTimeStamp() {
        return this.lastActivityTimeStamp;
    }

    public List<Integer> getNewFeature() {
        return this.newFeature;
    }

    public Boolean getOnline() {
        return this.online;
    }

    public CameraPowerMode getPowerMode() {
        return this.powerMode;
    }

    public VideoResolution getResolution() {
        return this.videoResolution;
    }

    @Override // com.tplinkra.iot.devices.common.GetSystemInfoResponse
    public Integer getStreamVersion() {
        return this.streamVersion;
    }

    public void setAccountId(String str) {
        this.accountId = str;
    }

    public void setAudioType(Integer num) {
        this.audioType = num;
    }

    public void setBatteryLevel(Integer num) {
        this.batteryLevel = num;
    }

    public void setCameraSwitchState(CameraSwitchState cameraSwitchState) {
        this.cameraSwitchState = cameraSwitchState;
    }

    public void setChargeMode(CameraChargeMode cameraChargeMode) {
        this.chargeMode = cameraChargeMode;
    }

    public void setCipherOptions(List<Integer> list) {
        this.cipherOptions = list;
    }

    public void setDoNotDisturbSwitchState(DoNotDisturbSwitchState doNotDisturbSwitchState) {
        this.doNotDisturbSwitchState = doNotDisturbSwitchState;
    }

    public void setIntelligenceFeatures(List<Integer> list) {
        this.intelligenceFeatures = list;
    }

    public void setLastActivityTimeStamp(Long l11) {
        this.lastActivityTimeStamp = l11;
    }

    public void setNewFeature(List<Integer> list) {
        this.newFeature = list;
    }

    public void setOnline(Boolean bool) {
        this.online = bool;
    }

    public void setPowerMode(CameraPowerMode cameraPowerMode) {
        this.powerMode = cameraPowerMode;
    }

    public void setResolution(VideoResolution videoResolution) {
        this.videoResolution = videoResolution;
    }

    @Override // com.tplinkra.iot.devices.common.GetSystemInfoResponse
    public void setStreamVersion(Integer num) {
        this.streamVersion = num;
    }
}
