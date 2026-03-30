package com.tplink.libtdp.bean;

import com.tplink.libtdp.bean.common.CommonTDPResult;
import com.tplink.libtdp.bean.common.EnumEncryptType;
import com.tplink.libtdp.bean.iot.TDPIoTResult;
import com.tplink.libutility.enumerate.EnumDeviceType;
import com.tplink.tdp.bean.BaseTDPDevice;
import java.io.Serializable;
import xc0.b;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class TDPIoTDevice extends BaseTDPDevice implements Serializable {

    @c("ANS")
    protected boolean ans;

    @c("device_id_md5")
    protected String deviceIdMd5;

    @c("device_model")
    protected String deviceModel;

    @c("device_type")
    protected String deviceType;
    protected EnumEncryptType encryptType;

    @c("factory_default")
    protected boolean factoryDefault;

    @c("http_port")
    protected int httpPort;

    @c("is_support_https")
    protected boolean isSupportHttps;

    @c("is_support_iot_cloud")
    protected boolean isSupportIoTCloud;

    @c("new_klap")
    protected Integer klapVer;

    @c("lv")
    private int loginVersion;

    @c("obd_src")
    private String obdSrc;

    @c("owner")
    protected String owner;

    public TDPIoTDevice() {
    }

    public boolean getANS() {
        return this.ans;
    }

    public String getDeviceIdMd5() {
        return this.deviceIdMd5;
    }

    public String getDeviceModel() {
        return this.deviceModel;
    }

    public String getDeviceType() {
        return this.deviceType;
    }

    public EnumEncryptType getEncryptType() {
        return this.encryptType;
    }

    public int getHttpPort() {
        return this.httpPort;
    }

    public Integer getKlapVerison() {
        return this.klapVer;
    }

    public int getLoginVersion() {
        return this.loginVersion;
    }

    public String getObdSrc() {
        return this.obdSrc;
    }

    public String getOwner() {
        return this.owner;
    }

    public boolean isFactoryDefault() {
        return this.factoryDefault;
    }

    public boolean isRobotType() {
        return EnumDeviceType.ROBOVAC == EnumDeviceType.fromType(this.deviceType);
    }

    public boolean isSupportHttps() {
        return this.isSupportHttps;
    }

    public boolean isSupportIoTCloud() {
        return this.isSupportIoTCloud;
    }

    public void setDeviceIdMd5(String str) {
        this.deviceIdMd5 = str;
    }

    public void setDeviceModel(String str) {
        this.deviceModel = str;
    }

    public void setDeviceType(String str) {
        this.deviceType = str;
    }

    public void setFactoryDefault(boolean z11) {
        this.factoryDefault = z11;
    }

    public void setHttpPort(int i11) {
        this.httpPort = i11;
    }

    public void setLoginVersion(int i11) {
        this.loginVersion = i11;
    }

    public void setObdSrc(String str) {
        this.obdSrc = str;
    }

    public void setOwner(String str) {
        this.owner = str;
    }

    public void setSupportHttps(boolean z11) {
        this.isSupportHttps = z11;
    }

    public void setSupportIoTCloud(boolean z11) {
        this.isSupportIoTCloud = z11;
    }

    public String toString() {
        return b.i(this);
    }

    public TDPIoTDevice(TDPIoTResult tDPIoTResult) {
        this.f71902ip = tDPIoTResult.getIp();
        this.mac = tDPIoTResult.getMac();
        this.deviceIdMd5 = tDPIoTResult.getDeviceIdMd5();
        this.deviceType = tDPIoTResult.getDeviceType();
        this.deviceModel = tDPIoTResult.getDeviceModel();
        this.owner = tDPIoTResult.getOwner();
        this.factoryDefault = tDPIoTResult.isFactoryDefault();
        this.isSupportHttps = tDPIoTResult.isSupportHttps();
        this.httpPort = tDPIoTResult.getHttpPort();
        this.isSupportIoTCloud = tDPIoTResult.isSupportIoTCloud();
        this.obdSrc = tDPIoTResult.getObdSrc();
        this.loginVersion = tDPIoTResult.getLoginVersion();
        this.encryptType = tDPIoTResult.getEncryptType();
        this.klapVer = tDPIoTResult.getKlapVer();
        this.ans = tDPIoTResult.getANS();
    }

    public TDPIoTDevice(CommonTDPResult commonTDPResult) {
        this.f71902ip = commonTDPResult.getIp();
        this.mac = commonTDPResult.getMac();
        this.deviceIdMd5 = commonTDPResult.getDeviceIdMd5();
        this.deviceType = commonTDPResult.getDeviceType();
        this.deviceModel = commonTDPResult.getDeviceModel();
        this.owner = commonTDPResult.getOwner();
        this.factoryDefault = commonTDPResult.isFactoryDefault();
        this.isSupportHttps = commonTDPResult.isSupportHttps();
        this.httpPort = commonTDPResult.getHttpPort();
        this.isSupportIoTCloud = commonTDPResult.isSupportIoTCloud();
        this.obdSrc = commonTDPResult.getObdSrc();
        this.loginVersion = commonTDPResult.getLoginVersion();
        this.encryptType = commonTDPResult.getEncryptType();
        this.klapVer = commonTDPResult.getKlapVer();
        this.ans = commonTDPResult.getANS();
    }
}
