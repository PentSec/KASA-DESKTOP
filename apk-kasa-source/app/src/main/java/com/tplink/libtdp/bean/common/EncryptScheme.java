package com.tplink.libtdp.bean.common;

import java.io.Serializable;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class EncryptScheme implements Serializable {

    @c("ANS")
    private Boolean ans;

    @c("encrypt_type")
    private EnumEncryptType encryptType;

    @c("http_port")
    private int httpPort;

    @c("is_support_https")
    private boolean isSupportHttps;

    @c("new_klap")
    private Integer klapVer;

    @c("lv")
    private int loginVersion;

    public boolean getANS() {
        Boolean bool = this.ans;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public EnumEncryptType getEncryptType() {
        return this.encryptType;
    }

    public int getHttpPort() {
        return this.httpPort;
    }

    public Integer getKlapVer() {
        return this.klapVer;
    }

    public int getLoginVersion() {
        return this.loginVersion;
    }

    public boolean isSupportHttps() {
        return this.isSupportHttps;
    }

    public void setEncryptType(EnumEncryptType enumEncryptType) {
        this.encryptType = enumEncryptType;
    }

    public void setHttpPort(int i11) {
        this.httpPort = i11;
    }

    public void setLoginVersion(int i11) {
        this.loginVersion = i11;
    }

    public void setSupportHttps(boolean z11) {
        this.isSupportHttps = z11;
    }
}
