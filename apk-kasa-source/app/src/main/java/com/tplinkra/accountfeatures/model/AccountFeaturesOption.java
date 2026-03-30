package com.tplinkra.accountfeatures.model;

/* JADX INFO: loaded from: classes4.dex */
public class AccountFeaturesOption {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AccountFeatures f72087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f72088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Boolean f72089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Boolean f72090d;

    public static final class AccountFeaturesOptionBuilder {
        private AccountFeaturesOptionBuilder() {
        }
    }

    public AccountFeatures getAccountFeatures() {
        return this.f72087a;
    }

    public Boolean getDeleteAll() {
        return this.f72090d;
    }

    public Boolean getMerge() {
        return this.f72089c;
    }

    public Boolean getOverwrite() {
        return this.f72088b;
    }

    public void setAccountFeatures(AccountFeatures accountFeatures) {
        this.f72087a = accountFeatures;
    }

    public void setDeleteAll(Boolean bool) {
        this.f72090d = bool;
    }

    public void setMerge(Boolean bool) {
        this.f72089c = bool;
    }

    public void setOverwrite(Boolean bool) {
        this.f72088b = bool;
    }
}
