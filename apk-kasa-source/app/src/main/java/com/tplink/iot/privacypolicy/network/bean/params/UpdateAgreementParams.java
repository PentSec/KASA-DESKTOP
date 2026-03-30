package com.tplink.iot.privacypolicy.network.bean.params;

/* JADX INFO: loaded from: classes4.dex */
public class UpdateAgreementParams {
    private Boolean agree;
    private int privacyCode;

    public Boolean getAgree() {
        return this.agree;
    }

    public int getPrivacyCode() {
        return this.privacyCode;
    }

    public void setAgree(Boolean bool) {
        this.agree = bool;
    }

    public void setPrivacyCode(int i11) {
        this.privacyCode = i11;
    }

    public String toString() {
        return "UpdateAgreementParams{privacyCode=" + this.privacyCode + ", agree=" + this.agree + '}';
    }
}
