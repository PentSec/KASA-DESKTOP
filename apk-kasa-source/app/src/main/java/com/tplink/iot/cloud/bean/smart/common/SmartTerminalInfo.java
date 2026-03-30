package com.tplink.iot.cloud.bean.smart.common;

import androidx.annotation.Nullable;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class SmartTerminalInfo {
    private String alias;
    private String appType;
    private String terminalId;
    private String terminalMeta;

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SmartTerminalInfo smartTerminalInfo = (SmartTerminalInfo) obj;
        return Objects.equals(this.terminalId, smartTerminalInfo.terminalId) && Objects.equals(this.alias, smartTerminalInfo.alias) && Objects.equals(this.appType, smartTerminalInfo.appType) && Objects.equals(this.terminalMeta, smartTerminalInfo.terminalMeta);
    }

    public String getAlias() {
        return this.alias;
    }

    public String getAppType() {
        return this.appType;
    }

    public String getTerminalId() {
        return this.terminalId;
    }

    public String getTerminalMeta() {
        return this.terminalMeta;
    }

    public int hashCode() {
        return Objects.hash(this.terminalId, this.alias, this.appType, this.terminalMeta);
    }

    public void setAlias(String str) {
        this.alias = str;
    }

    public void setAppType(String str) {
        this.appType = str;
    }

    public void setTerminalId(String str) {
        this.terminalId = str;
    }

    public void setTerminalMeta(String str) {
        this.terminalMeta = str;
    }
}
