package com.tplinkra.camera.model;

import java.util.Date;

/* JADX INFO: loaded from: classes7.dex */
public class CloudStorageEligibleDevice {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Long f72205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Boolean f72207c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Date f72208d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Date f72209e;

    public Long getAccountId() {
        return this.f72205a;
    }

    public Date getCreatedOn() {
        return this.f72208d;
    }

    public String getDeviceId() {
        return this.f72206b;
    }

    public Boolean getEligible() {
        return this.f72207c;
    }

    public Boolean getIsEligible() {
        return this.f72207c;
    }

    public Date getUpdatedOn() {
        return this.f72209e;
    }

    public void setAccountId(Long l11) {
        this.f72205a = l11;
    }

    public void setCreatedOn(Date date) {
        this.f72208d = date;
    }

    public void setDeviceId(String str) {
        this.f72206b = str;
    }

    public void setEligible(Boolean bool) {
        this.f72207c = bool;
    }

    public void setIsEligible(Boolean bool) {
        this.f72207c = bool;
    }

    public void setUpdatedOn(Date date) {
        this.f72209e = date;
    }
}
