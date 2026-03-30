package com.tplink.libtdp.bean.iot;

import com.tplink.libtdp.bean.common.BaseTDPJsonResult;
import com.tplink.libtdp.bean.common.EncryptScheme;
import com.tplink.libtdp.bean.common.EnumEncryptType;
import java.io.Serializable;
import xc0.b;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class TDPIoTResult extends BaseTDPJsonResult implements Serializable {

    @c("device_id")
    private String deviceIdMd5;

    @c("mgt_encrypt_schm")
    private EncryptScheme encryptScheme;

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

    public EncryptScheme getEncryptScheme() {
        return this.encryptScheme;
    }

    public EnumEncryptType getEncryptType() {
        EncryptScheme encryptScheme = this.encryptScheme;
        return encryptScheme != null ? encryptScheme.getEncryptType() : EnumEncryptType.AES;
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

    public void setEncryptScheme(EncryptScheme encryptScheme) {
        this.encryptScheme = encryptScheme;
    }

    public void setObdSrc(String str) {
        this.obdSrc = str;
    }

    public void setOwner(String str) {
        this.owner = str;
    }

    public void setSupportIoTCloud(boolean z11) {
        this.isSupportIoTCloud = z11;
    }

    @Override // com.tplink.libtdp.bean.common.BaseTDPJsonResult
    public String toString() {
        return b.i(this);
    }
}
