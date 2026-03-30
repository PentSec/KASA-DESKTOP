package com.tplink.libtpanalytics.bean;

import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class EventParams {

    @c("eep")
    private String encryptedEventParam;

    @c("esrp")
    private String encryptedSourceParam;

    @c("ev")
    private int encryptedVersion;

    @c("evoi")
    private String encryptedVersionOptionId;

    @c("pep")
    private PlaintextEventParam plaintextEventParam;

    public String getEncryptedEventParam() {
        return this.encryptedEventParam;
    }

    public String getEncryptedSourceParam() {
        return this.encryptedSourceParam;
    }

    public int getEncryptedVersion() {
        return this.encryptedVersion;
    }

    public String getEncryptedVersionOptionId() {
        return this.encryptedVersionOptionId;
    }

    public PlaintextEventParam getPlaintextEventParam() {
        return this.plaintextEventParam;
    }

    public void setEncryptedEventParam(String str) {
        this.encryptedEventParam = str;
    }

    public void setEncryptedSourceParam(String str) {
        this.encryptedSourceParam = str;
    }

    public void setEncryptedVersion(int i11) {
        this.encryptedVersion = i11;
    }

    public void setEncryptedVersionOptionId(String str) {
        this.encryptedVersionOptionId = str;
    }

    public void setPlaintextEventParam(PlaintextEventParam plaintextEventParam) {
        this.plaintextEventParam = plaintextEventParam;
    }
}
