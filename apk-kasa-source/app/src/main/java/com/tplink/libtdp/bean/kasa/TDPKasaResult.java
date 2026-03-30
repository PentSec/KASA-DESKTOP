package com.tplink.libtdp.bean.kasa;

import com.tplink.libtdp.bean.common.BaseTDPJsonResult;
import com.tplink.libtdp.bean.common.EncryptScheme;
import java.io.Serializable;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class TDPKasaResult extends BaseTDPJsonResult implements Serializable {

    @c("device_id")
    private String deviceId;

    @c("mgt_encrypt_schm")
    private EncryptScheme encryptScheme;

    @c("hw_ver")
    private String hardwareVersion;
    private String owner;

    public String getDeviceId() {
        return this.deviceId;
    }

    public EncryptScheme getEncryptScheme() {
        return this.encryptScheme;
    }

    public String getHardwareVersion() {
        return this.hardwareVersion;
    }

    public String getOwner() {
        return this.owner;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setEncryptScheme(EncryptScheme encryptScheme) {
        this.encryptScheme = encryptScheme;
    }

    public void setHardwareVersion(String str) {
        this.hardwareVersion = str;
    }

    public void setOwner(String str) {
        this.owner = str;
    }
}
