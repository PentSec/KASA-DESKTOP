package com.tplink.libtdp.bean.common;

import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class CommonTDPResult extends BaseTDPJsonResult {

    @c("device_id")
    private String deviceIdMd5;

    @c("device_name")
    private String deviceName;

    @c("mgt_encrypt_schm")
    private EncryptScheme encryptScheme;

    @c("encrypt_info")
    private EncryptedInfo encryptedInfo;

    @c(alternate = {"firmware_version"}, value = "firmware_ver")
    private String firmwareVer;

    @c("hardware_version")
    private String hardwareVer;

    @c("hw_ver")
    private String hardwareVersion;

    @c("isResetWiFi")
    private boolean isResetWiFi = true;

    @c("is_support_iot_cloud")
    private boolean isSupportIoTCloud;

    @c("obd_src")
    private String obdSrc;
    private String owner;

    public boolean getANS() {
        EncryptScheme encryptScheme = this.encryptScheme;
        return encryptScheme != null && encryptScheme.getANS();
    }

    public String getDeviceIdMd5() {
        return this.deviceIdMd5;
    }

    public String getDeviceName() {
        return this.deviceName;
    }

    public EncryptScheme getEncryptScheme() {
        return this.encryptScheme;
    }

    public EnumEncryptType getEncryptType() {
        EncryptScheme encryptScheme = this.encryptScheme;
        return encryptScheme != null ? encryptScheme.getEncryptType() : EnumEncryptType.AES;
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

    public String getHardwareVersion() {
        return this.hardwareVersion;
    }

    public int getHttpPort() {
        EncryptScheme encryptScheme = this.encryptScheme;
        if (encryptScheme != null) {
            return encryptScheme.getHttpPort();
        }
        return 0;
    }

    public Integer getKlapVer() {
        EncryptScheme encryptScheme = this.encryptScheme;
        if (encryptScheme != null) {
            return encryptScheme.getKlapVer();
        }
        return null;
    }

    public int getLoginVersion() {
        EncryptScheme encryptScheme = this.encryptScheme;
        if (encryptScheme != null) {
            return encryptScheme.getLoginVersion();
        }
        return 0;
    }

    public String getObdSrc() {
        return this.obdSrc;
    }

    public String getOwner() {
        return this.owner;
    }

    public boolean isResetWiFi() {
        return this.isResetWiFi;
    }

    public boolean isSupportHttps() {
        EncryptScheme encryptScheme = this.encryptScheme;
        return encryptScheme != null && encryptScheme.isSupportHttps();
    }

    public boolean isSupportIoTCloud() {
        return this.isSupportIoTCloud;
    }

    public void setDeviceIdMd5(String str) {
        this.deviceIdMd5 = str;
    }

    public void setDeviceName(String str) {
        this.deviceName = str;
    }

    public void setEncryptScheme(EncryptScheme encryptScheme) {
        this.encryptScheme = encryptScheme;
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

    public void setHardwareVersion(String str) {
        this.hardwareVersion = str;
    }

    public void setObdSrc(String str) {
        this.obdSrc = str;
    }

    public void setOwner(String str) {
        this.owner = str;
    }

    public void setResetWiFi(boolean z11) {
        this.isResetWiFi = z11;
    }

    public void setSupportIoTCloud(boolean z11) {
        this.isSupportIoTCloud = z11;
    }
}
