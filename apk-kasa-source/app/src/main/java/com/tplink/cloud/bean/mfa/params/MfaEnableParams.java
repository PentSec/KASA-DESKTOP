package com.tplink.cloud.bean.mfa.params;

import com.tplink.cloud.bean.account.params.TerminalBindParam;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class MfaEnableParams {
    private String appType;
    private String appVersion;
    private String cloudPassword;
    private String cloudUserName;
    private String code;
    private List<Integer> enabledMFATypes;
    private boolean terminalBindEnabled;
    private TerminalBindParam terminalBindParams;

    public MfaEnableParams() {
    }

    public String getAppType() {
        return this.appType;
    }

    public String getAppVersion() {
        return this.appVersion;
    }

    public String getCloudPassword() {
        return this.cloudPassword;
    }

    public String getCloudUserName() {
        return this.cloudUserName;
    }

    public String getCode() {
        return this.code;
    }

    public List<Integer> getEnabledMFATypes() {
        return this.enabledMFATypes;
    }

    public TerminalBindParam getTerminalBindParams() {
        return this.terminalBindParams;
    }

    public boolean isTerminalBindEnabled() {
        return this.terminalBindEnabled;
    }

    public void setAppType(String str) {
        this.appType = str;
    }

    public void setAppVersion(String str) {
        this.appVersion = str;
    }

    public void setCloudPassword(String str) {
        this.cloudPassword = str;
    }

    public void setCloudUserName(String str) {
        this.cloudUserName = str;
    }

    public void setCode(String str) {
        this.code = str;
    }

    public void setEnabledMFATypes(List<Integer> list) {
        this.enabledMFATypes = list;
    }

    public void setTerminalBindEnabled(boolean z11) {
        this.terminalBindEnabled = z11;
    }

    public void setTerminalBindParams(TerminalBindParam terminalBindParam) {
        this.terminalBindParams = terminalBindParam;
    }

    public MfaEnableParams(String str, String str2, String str3, String str4, String str5, List<Integer> list, boolean z11, TerminalBindParam terminalBindParam) {
        this.cloudUserName = str;
        this.cloudPassword = str2;
        this.appType = str3;
        this.appVersion = str4;
        this.code = str5;
        this.enabledMFATypes = list;
        this.terminalBindEnabled = z11;
        this.terminalBindParams = terminalBindParam;
    }
}
