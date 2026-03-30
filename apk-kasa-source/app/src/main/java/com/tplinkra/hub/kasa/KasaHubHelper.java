package com.tplinkra.hub.kasa;

import com.tplinkra.hub.kasa.api.KasaHubCommand;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SysInfoNewFeatureMode;
import com.tplinkra.iot.devices.common.DeviceCategory;
import com.tplinkra.iot.devices.common.DeviceCipher;
import com.tplinkra.iot.devices.common.DeviceCipherType;
import com.tplinkra.iot.devices.common.DeviceNewFeature;
import com.tplinkra.iot.devices.common.OnboardingStatus;
import com.tplinkra.iot.devices.hub.impl.HubDeviceState;
import com.tplinkra.tpcommon.discovery.TPDiscoveryUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class KasaHubHelper {
    private KasaHubDeviceStateHelper deviceStateHelper = new KasaHubDeviceStateHelper();

    /* JADX INFO: renamed from: com.tplinkra.hub.kasa.KasaHubHelper$1, reason: invalid class name */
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

    private DeviceNewFeature computeDeviceNewFeature(KasaHubCommand.SysInfo.System system) {
        DeviceNewFeature deviceNewFeature = new DeviceNewFeature();
        try {
            Iterator<Integer> it = system.newFeature.iterator();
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

    private DeviceContextImpl convert(KasaHubCommand.SysInfo.System system) {
        DeviceContextImpl deviceContextImpl = new DeviceContextImpl();
        deviceContextImpl.setBoundEmail(system.account_id);
        deviceContextImpl.setOemId(system.oemId);
        deviceContextImpl.setDeviceAlias(system.alias);
        deviceContextImpl.setHardwareId(system.hwId);
        deviceContextImpl.setSoftwareVersion(system.sw_ver);
        deviceContextImpl.setDeviceName(system.dev_name);
        deviceContextImpl.setDeviceAddress(system.mac);
        deviceContextImpl.setDeviceId(system.deviceId);
        deviceContextImpl.setDeviceModel(system.model);
        deviceContextImpl.setHardwareVersion(system.hw_ver);
        deviceContextImpl.setDeviceType(system.type);
        deviceContextImpl.setIsBoundToCloud(system.bind_status);
        deviceContextImpl.setOnboardingStatus(OnboardingStatus.fromValue(system.status));
        deviceContextImpl.setRSSI(system.rssi);
        deviceContextImpl.setDeviceCipher(getDeviceCipherFrom(system.c_opt));
        return deviceContextImpl;
    }

    private Integer getStreamVersion(KasaHubCommand.SysInfo.System system) {
        Integer num = system.stream_version;
        if (num != null) {
            return num;
        }
        return null;
    }

    public DeviceContext convertChild(DeviceContext deviceContext, KasaHubCommand.SysInfo.System system) {
        DeviceContextImpl deviceContextImplConvert = convert(system);
        deviceContextImplConvert.setDeviceNewFeature(computeDeviceNewFeature(system));
        deviceContextImplConvert.setStreamVersion(getStreamVersion(system));
        Boolean bool = system.online;
        deviceContextImplConvert.setIsLocal(Boolean.valueOf(bool == null ? false : bool.booleanValue()));
        deviceContextImplConvert.setParentDeviceContext(deviceContext);
        TPDiscoveryUtils.sanitizeDeviceContext("sdk.kasahub.convertChild", deviceContextImplConvert);
        DeviceCategory deviceCategory = deviceContextImplConvert.getDeviceCategory();
        if (deviceCategory != null) {
            deviceContextImplConvert.setDeviceState(this.deviceStateHelper.convert(deviceCategory, system));
        }
        return deviceContextImplConvert;
    }

    public DeviceContext convertParent(KasaHubCommand.SysInfo.System system) {
        DeviceContextImpl deviceContextImplConvert = convert(system);
        HubDeviceState hubDeviceState = new HubDeviceState();
        deviceContextImplConvert.setDeviceState(hubDeviceState);
        hubDeviceState.setChildNum(system.child_num);
        hubDeviceState.setUpdating(system.updating);
        hubDeviceState.setSystemTime(system.system_time);
        return deviceContextImplConvert;
    }

    public DeviceCipher getDeviceCipherFrom(List<Integer> list) {
        if (list == null) {
            return null;
        }
        DeviceCipher deviceCipher = new DeviceCipher();
        HashSet hashSet = new HashSet();
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            DeviceCipherType deviceCipherTypeFromValue = DeviceCipherType.fromValue(it.next().intValue());
            if (deviceCipherTypeFromValue != null) {
                hashSet.add(deviceCipherTypeFromValue);
            }
        }
        deviceCipher.setSupportedCipherTypes(new ArrayList(hashSet));
        return deviceCipher;
    }
}
