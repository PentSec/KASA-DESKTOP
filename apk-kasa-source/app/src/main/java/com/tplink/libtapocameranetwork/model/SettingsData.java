package com.tplink.libtapocameranetwork.model;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class SettingsData {
    private AccountInfoCache accountInfo;
    private BatCamWhiteLampConfig batCamWhiteLampConfig;
    private CameraInfoCache cameraInfo;
    private DeviceInfoCache deviceInfoCache;
    private FirmwareUpdateStatus firmwareUpdateStatus;
    private boolean hasNewFirmware;
    private ImageFlip imageFlip;
    private ImageFlipOptionSwitch imageFlipEnable;
    private String ipAddress;
    private OptionSwitch ledEnable;
    private LightFrequencyConfigs lightFrequencyConfigs;
    private LightFrequencyMode lightFrequencyMode;
    private String mac;
    private NetworkInfoCache networkInfo;
    private RebootInfoCache rebootInfoCache;
    private OptionSwitch recordEnable;
    private ResolutionType resolutionType;
    private List<ResolutionType> resolutionTypes = new ArrayList();
    private SdCardInfoCache sdCardInfoCache;
    private ServiceList tapoCareNeedPayFunctionList;
    private String timezone;
    private String zoneId;

    public AccountInfoCache getAccountInfo() {
        return this.accountInfo;
    }

    public BatCamWhiteLampConfig getBatCamWhiteLampConfig() {
        return this.batCamWhiteLampConfig;
    }

    public CameraInfoCache getCameraInfo() {
        return this.cameraInfo;
    }

    public DeviceInfoCache getDeviceInfoCache() {
        return this.deviceInfoCache;
    }

    public ImageFlip getImageFlip() {
        return this.imageFlip;
    }

    public boolean getImageFlipEnable() {
        return ImageFlipOptionSwitch.ON.equals(this.imageFlipEnable);
    }

    public String getIpAddress() {
        return this.ipAddress;
    }

    public LightFrequencyConfigs getLightFrequencyConfigs() {
        return this.lightFrequencyConfigs;
    }

    public LightFrequencyMode getLightFrequencyMode() {
        return this.lightFrequencyMode;
    }

    public String getMac() {
        return this.mac;
    }

    public NetworkInfoCache getNetworkInfo() {
        return this.networkInfo;
    }

    public RebootInfoCache getRebootConfig() {
        return this.rebootInfoCache;
    }

    public ResolutionType getResolutionType() {
        return this.resolutionType;
    }

    public List<ResolutionType> getResolutionTypes() {
        return this.resolutionTypes;
    }

    public SdCardInfoCache getSdCardInfoCache() {
        return this.sdCardInfoCache;
    }

    public ServiceList getTapoCareNeedPayFunctionList() {
        return this.tapoCareNeedPayFunctionList;
    }

    public String getTimezone() {
        return this.timezone;
    }

    public String getZoneId() {
        return this.zoneId;
    }

    public boolean isFirmwareUpgrading() {
        return "upgrading".equals(this.firmwareUpdateStatus.getStatus());
    }

    public boolean isHasNewFirmware() {
        return this.hasNewFirmware;
    }

    public boolean isLastUpgradeSuccess() {
        return this.firmwareUpdateStatus.getLastUpgradingSuccess();
    }

    public boolean isLedEnable() {
        return OptionSwitch.ON.equals(this.ledEnable);
    }

    public boolean isRebootEnable() {
        RebootInfoCache rebootInfoCache = this.rebootInfoCache;
        if (rebootInfoCache == null || rebootInfoCache.getEnable() == null) {
            return false;
        }
        return OptionSwitch.ON.equals(this.rebootInfoCache.getEnable());
    }

    public boolean isRecordEnable() {
        return OptionSwitch.ON.equals(this.recordEnable);
    }

    public void setAccountInfo(AccountInfoCache accountInfoCache) {
        this.accountInfo = accountInfoCache;
    }

    public void setBatCamWhiteLampConfig(BatCamWhiteLampConfig batCamWhiteLampConfig) {
        this.batCamWhiteLampConfig = batCamWhiteLampConfig;
    }

    public void setCameraInfo(CameraInfoCache cameraInfoCache) {
        this.cameraInfo = cameraInfoCache;
    }

    public void setDeviceInfoCache(DeviceInfoCache deviceInfoCache) {
        this.deviceInfoCache = deviceInfoCache;
    }

    public void setFirmwareUpdateStatus(FirmwareUpdateStatus firmwareUpdateStatus) {
        this.firmwareUpdateStatus = firmwareUpdateStatus;
    }

    public void setHasNewFirmware(boolean z11) {
        this.hasNewFirmware = z11;
    }

    public void setImageFlip(ImageFlip imageFlip) {
        this.imageFlip = imageFlip;
    }

    public void setImageFlipEnable(String str) {
        this.imageFlipEnable = ImageFlipOptionSwitch.fromString(str);
    }

    public void setIpAddress(String str) {
        this.ipAddress = str;
    }

    public void setLedEnable(boolean z11) {
        this.ledEnable = z11 ? OptionSwitch.ON : OptionSwitch.OFF;
    }

    public void setLightFrequencyConfigs(LightFrequencyConfigs lightFrequencyConfigs) {
        this.lightFrequencyConfigs = lightFrequencyConfigs;
    }

    public void setLightFrequencyMode(LightFrequencyMode lightFrequencyMode) {
        this.lightFrequencyMode = lightFrequencyMode;
    }

    public void setMac(String str) {
        this.mac = str;
    }

    public void setNetworkInfo(NetworkInfoCache networkInfoCache) {
        this.networkInfo = networkInfoCache;
    }

    public void setRebootConfig(RebootInfoCache rebootInfoCache) {
        this.rebootInfoCache = rebootInfoCache;
    }

    public void setRecordEnable(String str) {
        this.recordEnable = OptionSwitch.fromString(str);
    }

    public void setResolutionType(ResolutionType resolutionType) {
        this.resolutionType = resolutionType;
    }

    public void setResolutionTypes(List<ResolutionType> list) {
        this.resolutionTypes = list;
    }

    public void setSdCardInfoCache(SdCardInfoCache sdCardInfoCache) {
        this.sdCardInfoCache = sdCardInfoCache;
        if (TextUtils.equals(sdCardInfoCache.getTotalSpace(), sdCardInfoCache.getUsedSpace()) && sdCardInfoCache.getStatus() == SdCardStatus.NORMAL) {
            sdCardInfoCache.setStatus(SdCardStatus.FULL);
        }
    }

    public void setTapoCareNeedPayFunctionList(ServiceList serviceList) {
        this.tapoCareNeedPayFunctionList = serviceList;
    }

    public void setTimezone(String str, String str2) {
        this.timezone = str;
        this.zoneId = str2;
    }

    public void setImageFlipEnable(boolean z11) {
        this.imageFlipEnable = z11 ? ImageFlipOptionSwitch.ON : ImageFlipOptionSwitch.OFF;
    }

    public void setLedEnable(String str) {
        this.ledEnable = OptionSwitch.fromString(str);
    }

    public void setRecordEnable(boolean z11) {
        this.recordEnable = z11 ? OptionSwitch.ON : OptionSwitch.OFF;
    }
}
