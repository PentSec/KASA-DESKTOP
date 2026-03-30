package com.tplinkra.tpcommon.discovery.tdp;

import java.io.Serializable;
import z3.c;

/* JADX INFO: loaded from: classes7.dex */
public class TDPIoTDevice extends TDPDevice implements Serializable {

    @c("mgt_encrypt_schm")
    private EncryptScheme encryptScheme;

    @c("hw_ver")
    private String hardwareVersion;
    private String owner;

    public static class EncryptScheme implements Serializable {

        @c("ANS")
        private Boolean ans;

        @c("encrypt_type")
        private EnumEncryptType encryptType;

        @c("http_port")
        private int httpPort;

        @c("is_support_https")
        private boolean isSupportHttps = false;

        @c("new_klap")
        private Integer klapVer;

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

        public boolean isSupportHttps() {
            return this.isSupportHttps;
        }

        public void setEncryptType(EnumEncryptType enumEncryptType) {
            this.encryptType = enumEncryptType;
        }

        public void setHttpPort(int i11) {
            this.httpPort = i11;
        }

        public void setSupportHttps(boolean z11) {
            this.isSupportHttps = z11;
        }
    }

    public boolean getANS() {
        EncryptScheme encryptScheme = this.encryptScheme;
        return encryptScheme != null && encryptScheme.getANS();
    }

    public EncryptScheme getEncryptScheme() {
        return this.encryptScheme;
    }

    public String getHardwareVersion() {
        return this.hardwareVersion;
    }

    public Integer getKlapVersion() {
        EncryptScheme encryptScheme = this.encryptScheme;
        if (encryptScheme != null) {
            return encryptScheme.getKlapVer();
        }
        return null;
    }

    public String getOwner() {
        return this.owner;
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

    public String toString() {
        return GsonUtils.getUnifiedGson().u(this);
    }
}
