package com.tplink.hellotp.features.legalconsent;

/* JADX INFO: loaded from: classes3.dex */
public enum ConsentStatus {
    ACCEPTED("accepted"),
    DECLINED("declined");

    private String consentStatus;

    ConsentStatus(String str) {
        this.consentStatus = str;
    }

    public String getValue() {
        return this.consentStatus;
    }
}
