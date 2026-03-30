package com.tplink.libtdp.bean;

import com.tplink.libtdp.bean.common.CommonTDPResult;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class TDPKasaDevice extends TDPIoTDevice {

    @c("hw_ver")
    private String hardwareVersion;

    public TDPKasaDevice() {
    }

    public String getHardwareVersion() {
        return this.hardwareVersion;
    }

    public void setHardwareVersion(String str) {
        this.hardwareVersion = str;
    }

    public TDPKasaDevice(CommonTDPResult commonTDPResult) {
        this.f71902ip = commonTDPResult.getIp();
        this.mac = commonTDPResult.getMac();
        this.deviceType = commonTDPResult.getDeviceType();
        this.deviceModel = commonTDPResult.getDeviceModel();
        this.owner = commonTDPResult.getOwner();
        this.factoryDefault = commonTDPResult.isFactoryDefault();
        this.isSupportHttps = commonTDPResult.isSupportHttps();
        this.httpPort = commonTDPResult.getHttpPort();
        this.hardwareVersion = commonTDPResult.getHardwareVersion();
        this.isSupportIoTCloud = commonTDPResult.isSupportIoTCloud();
        this.deviceIdMd5 = commonTDPResult.getDeviceIdMd5().toLowerCase();
        this.encryptType = commonTDPResult.getEncryptType();
        this.klapVer = commonTDPResult.getKlapVer();
        this.ans = commonTDPResult.getANS();
    }
}
