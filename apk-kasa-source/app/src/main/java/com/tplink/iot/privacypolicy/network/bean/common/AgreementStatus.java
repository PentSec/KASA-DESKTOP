package com.tplink.iot.privacypolicy.network.bean.common;

/* JADX INFO: loaded from: classes4.dex */
public class AgreementStatus {
    private int privacyCode;
    private int status;

    public int getPrivacyCode() {
        return this.privacyCode;
    }

    public int getStatus() {
        return this.status;
    }

    public void setPrivacyCode(int i11) {
        this.privacyCode = i11;
    }

    public void setStatus(int i11) {
        this.status = i11;
    }

    public String toString() {
        return "AgreementStatus{privacyCode=" + this.privacyCode + ", status=" + this.status + '}';
    }
}
