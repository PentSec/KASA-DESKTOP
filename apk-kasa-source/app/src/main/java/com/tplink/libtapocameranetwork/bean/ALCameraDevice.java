package com.tplink.libtapocameranetwork.bean;

import ac0.b;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tplink.cloud.bean.device.result.DeviceInfoResult;
import com.tplink.iot.cloud.bean.thing.common.ThingShadow;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbasenetwork.bean.TPDiscoverDevice;
import com.tplink.libcloud.bean.TCDeviceBean;
import com.tplink.libcloud.enumerate.EnumDeviceStatus;
import com.tplink.libcloud.enumerate.EnumUserRole;
import com.tplink.libiotcloud.bean.ThingDevice;
import com.tplink.libtapocameranetwork.model.BasicInfo;
import com.tplink.libtapocameranetwork.model.BatteryStatus;
import com.tplink.libtapocameranetwork.model.CameraComponent;
import com.tplink.libtapocameranetwork.model.ComponentType;
import com.tplink.libtapocameranetwork.model.LastAlarmInfo;
import com.tplink.libtapocameranetwork.model.MicrophoneAlgo;
import com.tplink.libtapocameranetwork.model.P2PSharePwd;
import com.tplink.libtapocameranetwork.model.PubIp;
import com.tplink.libtapocameranetwork.model.SpeakerAlgo;
import com.tplink.libtapocameranetwork.model.UpnpCommStatus;
import com.tplink.libtapocameranetwork.model.UpnpInfo;
import com.tplink.libtapocameranetwork.model.UpnpPsk;
import com.tplink.libtapocameranetwork.model.UpnpStatus;
import com.tplink.libtapocameranetwork.model.camerahub.ChildBasicInfo;
import com.tplink.libtapocameranetwork.model.camerahub.SirenStatusResult;
import com.tplink.libtdp.bean.TDPCameraDevice;
import com.tplink.libtdp.bean.TDPIoTDevice;
import com.tplink.libutility.enumerate.EnumDeviceType;
import java.util.Map;
import org.apache.commons.lang.e;
import qb0.a;
import xc0.d;

/* JADX INFO: loaded from: classes6.dex */
public class ALCameraDevice extends BaseALIoTDevice {
    private CameraBasicInfo cameraBasicInfo;
    protected TCDeviceBean cloudIoTDevice;
    private boolean isDataFromThing = false;
    private boolean isLocal;
    private boolean isSupportChangeHLQ;
    private int localTLL;
    private MicrophoneAlgo microphoneAlgo;
    private P2PSharePwd p2pSharePwd;
    private PubIp pubIp;
    private SpeakerAlgo speakerAlgo;
    private boolean supportEndTag;
    protected TDPCameraDevice tdpIoTDevice;
    private ThingDevice thingDevice;
    private UpnpCommStatus upnpCommStatus;
    private UpnpInfo upnpInfo;
    private UpnpPsk upnpPsk;
    private UpnpStatus upnpStatus;
    private String viewRatio;

    public ALCameraDevice(CameraDeviceCache cameraDeviceCache) {
        DeviceInfoResult cloudIoTDevice = cameraDeviceCache.getCloudIoTDevice();
        if (cloudIoTDevice != null) {
            this.cloudIoTDevice = new TCDeviceBean(cloudIoTDevice);
        }
        setCameraBasicInfo(cameraDeviceCache.getCameraBasicInfo());
        if (cameraDeviceCache.getThingDevice() != null) {
            this.thingDevice = cameraDeviceCache.getThingDevice();
        }
        this.isLocal = this.tdpIoTDevice != null;
        this.isBackupFromCache = true;
        this.isSupportChangeHLQ = cameraDeviceCache.isSupportChangeHLQ();
        setDeviceState(cameraDeviceCache.getDeviceState());
    }

    private void copyOldValue(@Nullable CameraBasicInfo cameraBasicInfo, @Nullable CameraBasicInfo cameraBasicInfo2) {
        if (cameraBasicInfo == null || cameraBasicInfo2 == null || !isSubDevice()) {
            return;
        }
        if (cameraBasicInfo.getLowBattery() == null && cameraBasicInfo2.getLowBattery() != null) {
            a.q("ALCameraDevice", "copyOldValue lowBattery: " + cameraBasicInfo2.getLowBattery());
            cameraBasicInfo.setLowBattery(cameraBasicInfo2.getLowBattery());
        }
        if (cameraBasicInfo.getPowerSaveMode() == null && cameraBasicInfo2.getPowerSaveMode() != null) {
            a.q("ALCameraDevice", "copyOldValue powerSaveMode: " + cameraBasicInfo2.getPowerSaveMode());
            cameraBasicInfo.setPowerSaveMode(cameraBasicInfo2.getPowerSaveMode());
        }
        if (cameraBasicInfo.getPowerSaveStatus() != null || cameraBasicInfo2.getPowerSaveStatus() == null) {
            return;
        }
        a.q("ALCameraDevice", "copyOldValue powerSaveStatus: " + cameraBasicInfo2.getPowerSaveStatus());
        cameraBasicInfo.setPowerSaveStatus(cameraBasicInfo2.getPowerSaveStatus());
    }

    private long getLongValue(String str) {
        try {
            return Long.valueOf(str).longValue();
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0L;
        }
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getAppServerUrl() {
        TCDeviceBean tCDeviceBean = this.cloudIoTDevice;
        return tCDeviceBean != null ? tCDeviceBean.getAppServerUrl() : "";
    }

    public CameraBasicInfo getBasicInfo() {
        return this.cameraBasicInfo;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public int getBindCount() {
        return 0;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public int getBrightness() {
        return 0;
    }

    @Nullable
    public CameraAvatarInfo getCameraAvatarInfo() {
        CameraBasicInfo cameraBasicInfo = this.cameraBasicInfo;
        if (cameraBasicInfo != null) {
            return cameraBasicInfo.getCameraAvatarInfo();
        }
        return null;
    }

    public CameraBasicInfo getCameraBasicInfo() {
        return this.cameraBasicInfo;
    }

    public CameraComponent getCameraComponent() {
        CameraBasicInfo cameraBasicInfo = this.cameraBasicInfo;
        if (cameraBasicInfo == null || cameraBasicInfo.getCameraComponent() == null) {
            return null;
        }
        return this.cameraBasicInfo.getCameraComponent();
    }

    @Nullable
    public SirenStatusResult getCameraHubSirenStatus() {
        CameraBasicInfo cameraBasicInfo = this.cameraBasicInfo;
        if (cameraBasicInfo != null) {
            return cameraBasicInfo.getCameraHubSirenStatus();
        }
        return null;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    @Nullable
    public String getCategory() {
        ThingDevice thingDevice = this.thingDevice;
        if (thingDevice != null) {
            return thingDevice.getCategory();
        }
        return null;
    }

    public TCDeviceBean getCloudCameraDevice() {
        return this.cloudIoTDevice;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public TCDeviceBean getCloudIoTDevice() {
        return this.cloudIoTDevice;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public int getColorTemp() {
        return 0;
    }

    public String getCustomLocationUrl() {
        CameraBasicInfo cameraBasicInfo = this.cameraBasicInfo;
        return cameraBasicInfo != null ? cameraBasicInfo.getCustomLocationUrl() : "";
    }

    public String getDeviceAlias() {
        return getDeviceName();
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getDeviceFwVer() {
        return getSoftwareVersion();
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getDeviceHwVer() {
        return getHardwareVersion();
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getDeviceIcon() {
        if (this.cameraBasicInfo != null && isFirmwareSupportIoTCloud()) {
            return this.cameraBasicInfo.getAvatar();
        }
        CameraBasicInfo cameraBasicInfo = this.cameraBasicInfo;
        if (cameraBasicInfo == null || cameraBasicInfo.getAvatarName() == null) {
            return null;
        }
        return this.cameraBasicInfo.getAvatarName();
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getDeviceId() {
        CameraBasicInfo cameraBasicInfo = this.cameraBasicInfo;
        if (cameraBasicInfo != null && cameraBasicInfo.getDeviceId() != null) {
            return this.cameraBasicInfo.getDeviceId();
        }
        TCDeviceBean tCDeviceBean = this.cloudIoTDevice;
        if (tCDeviceBean != null && tCDeviceBean.getDeviceId() != null) {
            return this.cloudIoTDevice.getDeviceId();
        }
        TDPCameraDevice tDPCameraDevice = this.tdpIoTDevice;
        if (tDPCameraDevice != null && tDPCameraDevice.getDeviceId() != null) {
            return this.tdpIoTDevice.getDeviceId();
        }
        ThingDevice thingDevice = this.thingDevice;
        return (thingDevice == null || thingDevice.getThingName() == null) ? "" : this.thingDevice.getThingName();
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getDeviceIdMD5() {
        CameraBasicInfo cameraBasicInfo = this.cameraBasicInfo;
        if (cameraBasicInfo != null && cameraBasicInfo.getDeviceId() != null) {
            return ac0.a.h(this.cameraBasicInfo.getDeviceId());
        }
        TCDeviceBean tCDeviceBean = this.cloudIoTDevice;
        if (tCDeviceBean != null && !TextUtils.isEmpty(tCDeviceBean.getDeviceId())) {
            return ac0.a.h(this.cloudIoTDevice.getDeviceId());
        }
        TDPCameraDevice tDPCameraDevice = this.tdpIoTDevice;
        if (tDPCameraDevice != null && !TextUtils.isEmpty(tDPCameraDevice.getDeviceId())) {
            return ac0.a.h(this.tdpIoTDevice.getDeviceId());
        }
        ThingDevice thingDevice = this.thingDevice;
        return (thingDevice == null || thingDevice.getThingName() == null) ? "" : ac0.a.h(this.thingDevice.getThingName());
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getDeviceLocation() {
        if (isFirmwareSupportIoTCloud()) {
            CameraBasicInfo cameraBasicInfo = this.cameraBasicInfo;
            return (cameraBasicInfo == null || cameraBasicInfo.getAvatar() == null) ? "" : this.cameraBasicInfo.getAvatar();
        }
        CameraBasicInfo cameraBasicInfo2 = this.cameraBasicInfo;
        return getSuitableValue(cameraBasicInfo2 != null ? cameraBasicInfo2.getDeviceLocation() : "", "", "", "");
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getDeviceMac() {
        return d.a(getMacAddress());
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getDeviceModel() {
        TCDeviceBean tCDeviceBean = this.cloudIoTDevice;
        String deviceModel = tCDeviceBean != null ? tCDeviceBean.getDeviceModel() : null;
        CameraBasicInfo cameraBasicInfo = this.cameraBasicInfo;
        String deviceModel2 = cameraBasicInfo != null ? cameraBasicInfo.getDeviceModel() : null;
        ThingDevice thingDevice = this.thingDevice;
        String model = thingDevice != null ? thingDevice.getModel() : null;
        TDPCameraDevice tDPCameraDevice = this.tdpIoTDevice;
        return getSuitableValue(deviceModel, deviceModel2, model, tDPCameraDevice != null ? tDPCameraDevice.getDeviceModel() : null, "");
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getDeviceName() {
        String strA;
        CameraBasicInfo cameraBasicInfo = this.cameraBasicInfo;
        String deviceAlias = cameraBasicInfo != null ? cameraBasicInfo.getDeviceAlias() : null;
        TDPCameraDevice tDPCameraDevice = this.tdpIoTDevice;
        String deviceName = tDPCameraDevice != null ? tDPCameraDevice.getDeviceName() : null;
        ThingDevice thingDevice = this.thingDevice;
        String nickname = thingDevice != null ? thingDevice.getNickname() : null;
        TCDeviceBean tCDeviceBean = this.cloudIoTDevice;
        String alias = tCDeviceBean != null ? tCDeviceBean.getAlias() : null;
        if (!isCameraHub() || TextUtils.isEmpty(alias)) {
            strA = alias;
        } else {
            try {
                strA = ac0.a.a(alias);
            } catch (IllegalArgumentException unused) {
                strA = alias;
            }
        }
        return getSuitableValue(deviceAlias, deviceName, nickname, strA, "");
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getDeviceRegion() {
        ThingDevice thingDevice = this.thingDevice;
        return (thingDevice == null || thingDevice.getThingInfo() == null || e.d(this.thingDevice.getThingInfo().getRegion())) ? "" : this.thingDevice.getThingInfo().getRegion();
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getDeviceType() {
        TCDeviceBean tCDeviceBean = this.cloudIoTDevice;
        String deviceType = tCDeviceBean != null ? tCDeviceBean.getDeviceType() : null;
        CameraBasicInfo cameraBasicInfo = this.cameraBasicInfo;
        String deviceType2 = cameraBasicInfo != null ? cameraBasicInfo.getDeviceType() : null;
        ThingDevice thingDevice = this.thingDevice;
        String deviceType3 = thingDevice != null ? thingDevice.getDeviceType() : null;
        TDPCameraDevice tDPCameraDevice = this.tdpIoTDevice;
        return getSuitableValue(deviceType, deviceType2, deviceType3, tDPCameraDevice != null ? tDPCameraDevice.getDeviceType() : null, EnumDeviceType.TAPO_CAMERA.getDeviceType());
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getDynamicLightEffectId() {
        return null;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public EnumDeviceType getEnumDeviceType() {
        EnumDeviceType enumDeviceTypeFromType = EnumDeviceType.fromType(getDeviceType());
        return enumDeviceTypeFromType != EnumDeviceType.UNKNOWN ? enumDeviceTypeFromType : EnumDeviceType.TAPO_CAMERA;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getFamilyId() {
        ThingDevice thingDevice = this.thingDevice;
        if (thingDevice != null) {
            return thingDevice.getFamilyId();
        }
        return null;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public int getFanSpeedLevel() {
        return 0;
    }

    public String getHardwareVersion() {
        CameraBasicInfo cameraBasicInfo = this.cameraBasicInfo;
        String hardwareVer = cameraBasicInfo != null ? cameraBasicInfo.getHardwareVer() : null;
        TCDeviceBean tCDeviceBean = this.cloudIoTDevice;
        String deviceHwVer = tCDeviceBean != null ? tCDeviceBean.getDeviceHwVer() : null;
        TDPCameraDevice tDPCameraDevice = this.tdpIoTDevice;
        String hardwareVer2 = tDPCameraDevice != null ? tDPCameraDevice.getHardwareVer() : null;
        ThingDevice thingDevice = this.thingDevice;
        return getSuitableValue(hardwareVer, deviceHwVer, hardwareVer2, thingDevice != null ? thingDevice.getHwVer() : null, "");
    }

    public Integer getHasSetLocationInfo() {
        CameraBasicInfo cameraBasicInfo = this.cameraBasicInfo;
        if (cameraBasicInfo == null) {
            return null;
        }
        return cameraBasicInfo.getHasSetLocationInfo();
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public int getHue() {
        return 0;
    }

    public String getHwId() {
        TCDeviceBean tCDeviceBean = this.cloudIoTDevice;
        return tCDeviceBean == null ? "" : tCDeviceBean.getHwId();
    }

    public String getIPAddress() {
        TDPCameraDevice tDPCameraDevice = this.tdpIoTDevice;
        return (tDPCameraDevice == null || tDPCameraDevice.getIp() == null) ? "" : this.tdpIoTDevice.getIp();
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getIp() {
        TDPCameraDevice tDPCameraDevice = this.tdpIoTDevice;
        return (tDPCameraDevice == null || tDPCameraDevice.getIp() == null) ? "" : this.tdpIoTDevice.getIp();
    }

    public CameraLastEvent getLastAlarmInfo() {
        CameraBasicInfo cameraBasicInfo = this.cameraBasicInfo;
        if (cameraBasicInfo != null) {
            return cameraBasicInfo.getCameraLastEvent();
        }
        return null;
    }

    public long getLastAlarmTime() {
        CameraBasicInfo cameraBasicInfo = this.cameraBasicInfo;
        if (cameraBasicInfo != null && cameraBasicInfo.getLastAlarmTime() > 0) {
            return this.cameraBasicInfo.getLastAlarmTime();
        }
        TDPCameraDevice tDPCameraDevice = this.tdpIoTDevice;
        if (tDPCameraDevice == null || tDPCameraDevice.getLastAlarmType() == null) {
            return 0L;
        }
        return getLongValue(this.tdpIoTDevice.getLastAlarmTime());
    }

    public String getLastAlarmType() {
        CameraBasicInfo cameraBasicInfo = this.cameraBasicInfo;
        if (cameraBasicInfo != null && !TextUtils.isEmpty(cameraBasicInfo.getLastAlarmType())) {
            return this.cameraBasicInfo.getLastAlarmType();
        }
        TDPCameraDevice tDPCameraDevice = this.tdpIoTDevice;
        return (tDPCameraDevice == null || tDPCameraDevice.getLastAlarmType() == null) ? "" : this.tdpIoTDevice.getLastAlarmType();
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public long getLatestLogTimestamp() {
        return 0L;
    }

    public Integer getLatitude() {
        CameraBasicInfo cameraBasicInfo = this.cameraBasicInfo;
        if (cameraBasicInfo == null) {
            return null;
        }
        return cameraBasicInfo.getLatitude();
    }

    public String getLockMessage() {
        CameraBasicInfo cameraBasicInfo = this.cameraBasicInfo;
        if (cameraBasicInfo == null) {
            return null;
        }
        return cameraBasicInfo.getLockMessage();
    }

    public Integer getLongitude() {
        CameraBasicInfo cameraBasicInfo = this.cameraBasicInfo;
        if (cameraBasicInfo == null) {
            return null;
        }
        return cameraBasicInfo.getLongitude();
    }

    public String getMacAddress() {
        TCDeviceBean tCDeviceBean = this.cloudIoTDevice;
        if (tCDeviceBean != null && tCDeviceBean.getDeviceMac() != null) {
            return this.cloudIoTDevice.getDeviceMac();
        }
        TDPCameraDevice tDPCameraDevice = this.tdpIoTDevice;
        if (tDPCameraDevice != null && tDPCameraDevice.getMac() != null) {
            return this.tdpIoTDevice.getMac();
        }
        ThingDevice thingDevice = this.thingDevice;
        return (thingDevice == null || thingDevice.getMac() == null) ? "" : this.thingDevice.getMac();
    }

    public MicrophoneAlgo getMicrophoneAlgo() {
        return this.microphoneAlgo;
    }

    public String getModel() {
        return getDeviceModel();
    }

    public String getOemId() {
        CameraBasicInfo cameraBasicInfo = this.cameraBasicInfo;
        String oemId = cameraBasicInfo != null ? cameraBasicInfo.getOemId() : "";
        TCDeviceBean tCDeviceBean = this.cloudIoTDevice;
        return tCDeviceBean != null ? tCDeviceBean.getOemId() : oemId;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public int getOnBoardingTime() {
        ThingDevice thingDevice = this.thingDevice;
        if (thingDevice != null) {
            return thingDevice.getOnBoardingTime();
        }
        return 0;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getOriginalDeviceId() {
        return null;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getOriginalDeviceIdMD5() {
        return null;
    }

    public P2PSharePwd getP2PSharePwd() {
        return this.p2pSharePwd;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getParentDeviceIDMD5() {
        String parentDeviceId = getParentDeviceId();
        return !TextUtils.isEmpty(parentDeviceId) ? ac0.a.h(parentDeviceId) : "";
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getParentDeviceId() {
        CameraBasicInfo cameraBasicInfo = this.cameraBasicInfo;
        if (cameraBasicInfo != null && !b.d(cameraBasicInfo.getParentDeviceId())) {
            return this.cameraBasicInfo.getParentDeviceId();
        }
        ThingDevice thingDevice = this.thingDevice;
        return (thingDevice == null || e.d(thingDevice.getEdgeThingName())) ? "" : this.thingDevice.getEdgeThingName();
    }

    public PubIp getPubIp() {
        return this.pubIp;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getRoomId() {
        ThingDevice thingDevice = this.thingDevice;
        if (thingDevice != null) {
            return thingDevice.getRoomId();
        }
        return null;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public int getSaturation() {
        return 0;
    }

    public String getSoftwareVersion() {
        CameraBasicInfo cameraBasicInfo = this.cameraBasicInfo;
        String softwareVer = cameraBasicInfo != null ? cameraBasicInfo.getSoftwareVer() : null;
        TCDeviceBean tCDeviceBean = this.cloudIoTDevice;
        String fwVer = tCDeviceBean != null ? tCDeviceBean.getFwVer() : null;
        TDPCameraDevice tDPCameraDevice = this.tdpIoTDevice;
        String firmwareVer = tDPCameraDevice != null ? tDPCameraDevice.getFirmwareVer() : null;
        ThingDevice thingDevice = this.thingDevice;
        return getSuitableValue(softwareVer, fwVer, firmwareVer, thingDevice != null ? thingDevice.getFwVer() : null, "");
    }

    public SpeakerAlgo getSpeakerAlgo() {
        return this.speakerAlgo;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    @Nullable
    public String getSpecs() {
        return null;
    }

    public TDPCameraDevice getTDPCameraDevice() {
        return this.tdpIoTDevice;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public TPDiscoverDevice getTDPDevice() {
        TDPCameraDevice tDPCameraDevice = this.tdpIoTDevice;
        if (tDPCameraDevice != null) {
            return new TPDiscoverDevice(tDPCameraDevice);
        }
        return null;
    }

    public TDPCameraDevice getTdpCameraDevice() {
        return this.tdpIoTDevice;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public ThingDevice getThingDevice() {
        return this.thingDevice;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    @Deprecated
    public String getThingGatewayUrl() {
        ThingDevice thingDevice = this.thingDevice;
        if (thingDevice != null) {
            return thingDevice.getThingGatewayUrl();
        }
        return null;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public String getThingGatewayUrlV2() {
        ThingDevice thingDevice = this.thingDevice;
        if (thingDevice != null) {
            return thingDevice.getThingGatewayUrlV2();
        }
        return null;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    @Nullable
    public String getThingModelId() {
        ThingDevice thingDevice = this.thingDevice;
        if (thingDevice != null) {
            return thingDevice.getThingModelId();
        }
        return null;
    }

    public String getThingName() {
        return getDeviceId();
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public ThingShadow getThingShadow() {
        ThingDevice thingDevice = this.thingDevice;
        if (thingDevice != null) {
            return thingDevice.getThingShadow();
        }
        return null;
    }

    public String getThingUrl() {
        ThingDevice thingDevice = this.thingDevice;
        if (thingDevice != null) {
            return thingDevice.getThingUrl();
        }
        return null;
    }

    public UpnpCommStatus getUpnpCommStatus() {
        return this.upnpCommStatus;
    }

    public UpnpInfo getUpnpInfo() {
        return this.upnpInfo;
    }

    public UpnpPsk getUpnpPsk() {
        return this.upnpPsk;
    }

    public UpnpStatus getUpnpStatus() {
        return this.upnpStatus;
    }

    public String getViewRatio() {
        return this.viewRatio;
    }

    public boolean isBatteryEmpty() {
        CameraBasicInfo cameraBasicInfo = this.cameraBasicInfo;
        if (!((cameraBasicInfo == null || cameraBasicInfo.getCameraComponent() == null || !this.cameraBasicInfo.getCameraComponent().isBatCamera()) ? false : true)) {
            return false;
        }
        CameraBasicInfo cameraBasicInfo2 = this.cameraBasicInfo;
        Integer batteryPercent = cameraBasicInfo2 != null ? cameraBasicInfo2.getBatteryPercent() : null;
        return batteryPercent != null && BatteryStatus.isBatteryEmpty(batteryPercent.intValue());
    }

    public boolean isCameraHubSirenOn() {
        SirenStatusResult cameraHubSirenStatus = getCameraHubSirenStatus();
        return cameraHubSirenStatus != null && cameraHubSirenStatus.isSirenOn();
    }

    public boolean isCameraLocked() {
        CameraBasicInfo cameraBasicInfo = this.cameraBasicInfo;
        return cameraBasicInfo != null && (cameraBasicInfo.getLockStatus() == 1 || this.cameraBasicInfo.getLockStatus() == 17);
    }

    public boolean isChildOnline() {
        if (!isSubDevice()) {
            return true;
        }
        CameraBasicInfo cameraBasicInfo = this.cameraBasicInfo;
        if (cameraBasicInfo != null && cameraBasicInfo.getOnline() != null) {
            return this.cameraBasicInfo.getOnline().booleanValue();
        }
        ThingDevice thingDevice = this.thingDevice;
        if (thingDevice != null) {
            return thingDevice.isThingOnline();
        }
        return false;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isCommonDevice() {
        ThingDevice thingDevice = this.thingDevice;
        if (thingDevice != null) {
            return thingDevice.isCommonDevice();
        }
        return true;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isDataFromThing() {
        return false;
    }

    public boolean isDefaultLocation() {
        CameraBasicInfo cameraBasicInfo;
        return isFirmwareSupportIoTCloud() || (cameraBasicInfo = this.cameraBasicInfo) == null || cameraBasicInfo.isDefaultLocation();
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isDeviceOn() {
        return false;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isDynamicLightEffectEnable() {
        return false;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isFirmwareSupportIoTCloud() {
        CameraComponent cameraComponent;
        CameraBasicInfo cameraBasicInfo = this.cameraBasicInfo;
        if (cameraBasicInfo != null && cameraBasicInfo.getCameraComponent() != null && (cameraComponent = this.cameraBasicInfo.getCameraComponent()) != null) {
            return cameraComponent.isSupportIoTCloud();
        }
        TDPCameraDevice tDPCameraDevice = this.tdpIoTDevice;
        return (tDPCameraDevice == null || !tDPCameraDevice.isSupportIoTCloud()) ? this.thingDevice != null : this.tdpIoTDevice.isSupportIoTCloud();
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isHasThingOrCloudDevice() {
        return (this.cloudIoTDevice == null && this.thingDevice == null) ? false : true;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isLocalOnly() {
        if (isSubDevice()) {
            if (isFirmwareSupportIoTCloud() && this.thingDevice == null) {
                return true;
            }
            return !isFirmwareSupportIoTCloud() && this.cloudIoTDevice == null;
        }
        if (this.isLocal) {
            if (isFirmwareSupportIoTCloud() && this.thingDevice == null) {
                return true;
            }
            if (!isFirmwareSupportIoTCloud() && this.cloudIoTDevice == null) {
                return true;
            }
        }
        return false;
    }

    public boolean isNoRtspConstrain() {
        CameraBasicInfo cameraBasicInfo = this.cameraBasicInfo;
        return (cameraBasicInfo == null || cameraBasicInfo.getNoRtspConstrain() == null || this.cameraBasicInfo.getNoRtspConstrain().intValue() != 1) ? false : true;
    }

    @Deprecated
    public boolean isRemote() {
        return (this.cloudIoTDevice == null && this.thingDevice == null) ? false : true;
    }

    public boolean isRemoteOnline() {
        ThingDevice thingDevice;
        TCDeviceBean tCDeviceBean = this.cloudIoTDevice;
        return (tCDeviceBean != null && EnumDeviceStatus.STATUS_ONLINE == tCDeviceBean.getStatus()) || ((thingDevice = this.thingDevice) != null && thingDevice.isThingOnline());
    }

    public boolean isRemoteOnly() {
        return (this.isLocal || (this.cloudIoTDevice == null && this.thingDevice == null)) ? false : true;
    }

    public boolean isSupportChangeHLQ() {
        return this.isSupportChangeHLQ;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isSupportChild() {
        CameraComponent cameraComponent = getCameraComponent();
        if (cameraComponent != null) {
            return cameraComponent.hasComponent(ComponentType.CHILD_CONTROL);
        }
        return false;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isSupportCloudConnect() {
        return false;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isSupportDeviceShare() {
        CameraComponent cameraComponent = getCameraComponent();
        if (cameraComponent != null) {
            return cameraComponent.hasComponent(ComponentType.DEVICE_SHARE);
        }
        return false;
    }

    public boolean isSupportEndTag() {
        return this.supportEndTag;
    }

    public boolean isSupportFloodLight() {
        CameraComponent cameraComponent;
        CameraBasicInfo cameraBasicInfo = this.cameraBasicInfo;
        if (cameraBasicInfo == null || cameraBasicInfo.getCameraComponent() == null || (cameraComponent = this.cameraBasicInfo.getCameraComponent()) == null) {
            return false;
        }
        return cameraComponent.isSupportFloodLight();
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isSupportIoTCloud() {
        return this.thingDevice != null;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isSupportLED() {
        return false;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isSupportSunriseSunset() {
        return false;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isTapoSubDevice() {
        if (!e.d(getParentDeviceId())) {
            return true;
        }
        ThingDevice thingDevice = this.thingDevice;
        if (thingDevice != null) {
            return thingDevice.isSubThing();
        }
        return false;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isThingOnline() {
        ThingDevice thingDevice = this.thingDevice;
        if (thingDevice != null) {
            return thingDevice.isThingOnline();
        }
        return false;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public boolean isUserRoleTypeDevice() {
        ThingDevice thingDevice;
        boolean z11 = this.cloudIoTDevice == null && (thingDevice = this.thingDevice) != null && thingDevice.getThingInfo() != null && this.thingDevice.getThingInfo().getRole() == EnumUserRole.ROLE_USER.getValue();
        TCDeviceBean tCDeviceBean = this.cloudIoTDevice;
        return (tCDeviceBean != null && tCDeviceBean.getRole() == EnumUserRole.ROLE_USER) || z11;
    }

    public void setBasicInfo(BasicInfo basicInfo) {
        if (this.cameraBasicInfo == null) {
            this.cameraBasicInfo = new CameraBasicInfo();
        }
        this.cameraBasicInfo.setBasicInfo(basicInfo);
    }

    public void setCameraAvatar(String str) {
        if (this.cameraBasicInfo == null) {
            this.cameraBasicInfo = new CameraBasicInfo();
        }
        if (str != null) {
            this.cameraBasicInfo.setAvatar(str);
        }
    }

    public void setCameraAvatarInfo(CameraAvatarInfo cameraAvatarInfo) {
        if (this.cameraBasicInfo == null) {
            this.cameraBasicInfo = new CameraBasicInfo();
        }
        this.cameraBasicInfo.setCameraAvatarInfo(cameraAvatarInfo);
    }

    public void setCameraBasicInfo(CameraBasicInfo cameraBasicInfo) {
        this.cameraBasicInfo = cameraBasicInfo;
    }

    public void setCameraComponent(CameraComponent cameraComponent) {
        if (this.cameraBasicInfo == null) {
            this.cameraBasicInfo = new CameraBasicInfo();
        }
        this.cameraBasicInfo.setCameraComponent(cameraComponent);
    }

    public void setCameraHubSirenStatus(SirenStatusResult sirenStatusResult) {
        if (this.cameraBasicInfo == null) {
            this.cameraBasicInfo = new CameraBasicInfo();
        }
        this.cameraBasicInfo.setCameraHubSirenStatus(sirenStatusResult);
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public void setCloudIoTDevice(TCDeviceBean tCDeviceBean) {
        this.cloudIoTDevice = tCDeviceBean;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public void setCommonDevice(boolean z11) {
        ThingDevice thingDevice = this.thingDevice;
        if (thingDevice != null) {
            thingDevice.setCommonDevice(z11);
        }
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public void setDataFromThing(boolean z11) {
        this.isDataFromThing = z11;
    }

    public void setDeviceAlias(String str) {
        TDPCameraDevice tDPCameraDevice = this.tdpIoTDevice;
        if (tDPCameraDevice != null) {
            tDPCameraDevice.setDeviceName(str);
        }
        CameraBasicInfo cameraBasicInfo = this.cameraBasicInfo;
        if (cameraBasicInfo != null) {
            cameraBasicInfo.setDeviceAlias(str);
        }
        TCDeviceBean tCDeviceBean = this.cloudIoTDevice;
        if (tCDeviceBean != null) {
            tCDeviceBean.setAlias(str);
        }
    }

    public void setDeviceOffline() {
        this.isLocal = false;
        TCDeviceBean tCDeviceBean = this.cloudIoTDevice;
        if (tCDeviceBean != null) {
            tCDeviceBean.setStatus(EnumDeviceStatus.STATUS_OFFLINE);
        }
    }

    public void setDeviceRemoteOffline() {
        TCDeviceBean tCDeviceBean = this.cloudIoTDevice;
        if (tCDeviceBean != null) {
            tCDeviceBean.setStatus(EnumDeviceStatus.STATUS_OFFLINE);
        }
    }

    public void setLastAlarmInfo(LastAlarmInfo lastAlarmInfo) {
        if (this.cameraBasicInfo == null) {
            this.cameraBasicInfo = new CameraBasicInfo();
        }
        this.cameraBasicInfo.setCameraLastEvent(new CameraLastEvent(lastAlarmInfo));
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public void setLocalIoTDevice(Object obj) {
        if (obj instanceof CameraBasicInfo) {
            CameraBasicInfo cameraBasicInfo = (CameraBasicInfo) obj;
            copyOldValue(cameraBasicInfo, this.cameraBasicInfo);
            this.cameraBasicInfo = cameraBasicInfo;
        }
    }

    public void setMicrophoneAlgo(MicrophoneAlgo microphoneAlgo) {
        this.microphoneAlgo = microphoneAlgo;
    }

    public void setP2PSharePwd(P2PSharePwd p2PSharePwd) {
        this.p2pSharePwd = p2PSharePwd;
    }

    public void setPubIp(PubIp pubIp) {
        this.pubIp = pubIp;
    }

    public void setSpeakerAlgo(SpeakerAlgo speakerAlgo) {
        this.speakerAlgo = speakerAlgo;
    }

    public void setSupportChangeHLQ(boolean z11) {
        this.isSupportChangeHLQ = z11;
    }

    public void setSupportEndTag(boolean z11) {
        this.supportEndTag = z11;
    }

    public void setTDPDevice(TDPCameraDevice tDPCameraDevice) {
        this.tdpIoTDevice = tDPCameraDevice;
        this.isLocal = tDPCameraDevice != null;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public void setThingDevice(ThingDevice thingDevice) {
        this.thingDevice = thingDevice;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public void setThingShadow(ThingShadow thingShadow) {
        ThingDevice thingDevice = this.thingDevice;
        if (thingDevice != null) {
            thingDevice.setThingShadow(thingShadow);
        }
        if (this.cameraBasicInfo == null || thingShadow == null || thingShadow.getState() == null) {
            return;
        }
        this.cameraBasicInfo.updateDeviceShadow(thingShadow.getState().getReported());
    }

    public void setUpnpCommStatus(UpnpCommStatus upnpCommStatus) {
        this.upnpCommStatus = upnpCommStatus;
    }

    public void setUpnpInfo(UpnpInfo upnpInfo) {
        this.upnpInfo = upnpInfo;
    }

    public void setUpnpPsk(UpnpPsk upnpPsk) {
        this.upnpPsk = upnpPsk;
    }

    public void setUpnpStatus(UpnpStatus upnpStatus) {
        this.upnpStatus = upnpStatus;
    }

    public void setViewRatio(String str) {
        this.viewRatio = str;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public void updateThingShadow(long j11, Map<String, Object> map, Map<String, Object> map2) {
        ThingDevice thingDevice = this.thingDevice;
        if (thingDevice != null) {
            thingDevice.updateThingShadow(j11, map, map2);
        }
        ThingShadow thingShadow = getThingShadow();
        if (this.cameraBasicInfo == null || thingShadow == null || j11 < thingShadow.getVersion()) {
            return;
        }
        this.cameraBasicInfo.updateDeviceShadow(map2);
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public ALCameraDevice m91clone() {
        ALCameraDevice aLCameraDevice = new ALCameraDevice();
        TCDeviceBean tCDeviceBean = this.cloudIoTDevice;
        aLCameraDevice.cloudIoTDevice = tCDeviceBean != null ? tCDeviceBean.m90clone() : null;
        TDPCameraDevice tDPCameraDevice = this.tdpIoTDevice;
        aLCameraDevice.tdpIoTDevice = tDPCameraDevice != null ? tDPCameraDevice.m102clone() : null;
        aLCameraDevice.deviceState = this.deviceState;
        aLCameraDevice.isBackupFromCache = this.isBackupFromCache;
        CameraBasicInfo cameraBasicInfo = this.cameraBasicInfo;
        aLCameraDevice.cameraBasicInfo = cameraBasicInfo != null ? cameraBasicInfo.m93clone() : null;
        aLCameraDevice.isLocal = this.isLocal;
        aLCameraDevice.viewRatio = this.viewRatio;
        return aLCameraDevice;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public CameraBasicInfo getLocalIoTDevice() {
        return this.cameraBasicInfo;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public void setTDPDevice(TPDiscoverDevice tPDiscoverDevice) {
        if (tPDiscoverDevice != null) {
            TDPIoTDevice tdpIoTDevice = tPDiscoverDevice.getTdpIoTDevice();
            if (tdpIoTDevice instanceof TDPCameraDevice) {
                this.tdpIoTDevice = (TDPCameraDevice) tdpIoTDevice;
                return;
            } else {
                this.tdpIoTDevice = null;
                return;
            }
        }
        this.tdpIoTDevice = null;
    }

    public void setBasicInfo(ChildBasicInfo childBasicInfo) {
        if (this.cameraBasicInfo == null) {
            this.cameraBasicInfo = new CameraBasicInfo();
        }
        this.cameraBasicInfo.setBasicInfo(childBasicInfo);
    }

    public void setLastAlarmInfo(CameraLastEvent cameraLastEvent) {
        if (this.cameraBasicInfo == null) {
            this.cameraBasicInfo = new CameraBasicInfo();
        }
        this.cameraBasicInfo.setCameraLastEvent(cameraLastEvent);
    }

    public ALCameraDevice(TDPCameraDevice tDPCameraDevice) {
        this.tdpIoTDevice = tDPCameraDevice;
        this.isLocal = tDPCameraDevice != null;
    }

    public ALCameraDevice(TCDeviceBean tCDeviceBean) {
        this.cloudIoTDevice = tCDeviceBean;
    }

    @Override // com.tplink.libbasenetwork.base.BaseALIoTDevice
    public void setDeviceOn(boolean z11) {
    }

    public ALCameraDevice(ThingDevice thingDevice) {
        this.thingDevice = thingDevice;
    }

    public ALCameraDevice() {
    }
}
