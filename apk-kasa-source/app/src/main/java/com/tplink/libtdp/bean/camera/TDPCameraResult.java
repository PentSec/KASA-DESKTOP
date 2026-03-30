package com.tplink.libtdp.bean.camera;

import com.tplink.libtdp.bean.common.BaseTDPJsonResult;
import com.tplink.libtdp.bean.common.EncryptedInfo;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class TDPCameraResult extends BaseTDPJsonResult {

    @c("device_id")
    private String deviceId;

    @c("device_name")
    private String deviceName;

    @c("mgt_encrypt_schm")
    private TapoCameraEncryptScheme encryptScheme;

    @c("encrypt_info")
    private EncryptedInfo encryptedInfo;

    @c(alternate = {"firmware_version"}, value = "firmware_ver")
    private String firmwareVer;

    @c("hardware_version")
    private String hardwareVer;

    @c("isResetWiFi")
    private boolean isResetWiFi;

    @c("is_support_iot_cloud")
    private boolean isSupportIoTCloud;

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getDeviceName() {
        return this.deviceName;
    }

    public TapoCameraEncryptScheme getEncryptScheme() {
        return this.encryptScheme;
    }

    public EncryptedInfo getEncryptedInfo() {
        return this.encryptedInfo;
    }

    public String getFirmwareVer() {
        return this.firmwareVer;
    }

    public String getHardwareVer() {
        return this.hardwareVer;
    }

    public boolean isResetWiFi() {
        return this.isResetWiFi;
    }

    public boolean isSupportIoTCloud() {
        return this.isSupportIoTCloud;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setDeviceName(String str) {
        this.deviceName = str;
    }

    public void setEncryptScheme(TapoCameraEncryptScheme tapoCameraEncryptScheme) {
        this.encryptScheme = tapoCameraEncryptScheme;
    }

    public void setEncryptedInfo(EncryptedInfo encryptedInfo) {
        this.encryptedInfo = encryptedInfo;
    }

    public void setFirmwareVer(String str) {
        this.firmwareVer = str;
    }

    public void setHardwareVer(String str) {
        this.hardwareVer = str;
    }

    public void setResetWiFi(boolean z11) {
        this.isResetWiFi = z11;
    }

    public void setSupportIoTCloud(boolean z11) {
        this.isSupportIoTCloud = z11;
    }
}
