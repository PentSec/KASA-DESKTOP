package com.tplinkra.camera.model;

/* JADX INFO: loaded from: classes7.dex */
public class CloudStorageEligibilityInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72203a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f72204b;

    public static final class Builder {
    }

    public Boolean getIsCloudStorageEligible() {
        return this.f72204b;
    }

    public String getPlanId() {
        return this.f72203a;
    }

    public void setIsCloudStorageEligible(Boolean bool) {
        this.f72204b = bool;
    }

    public void setPlanId(String str) {
        this.f72203a = str;
    }
}
