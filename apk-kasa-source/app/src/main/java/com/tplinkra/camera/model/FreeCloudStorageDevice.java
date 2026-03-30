package com.tplinkra.camera.model;

import java.util.Date;

/* JADX INFO: loaded from: classes7.dex */
public class FreeCloudStorageDevice {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Long f72210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Date f72212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Date f72213d;

    public Long getAccountId() {
        return this.f72210a;
    }

    public Date getCreatedOn() {
        return this.f72212c;
    }

    public String getDeviceId() {
        return this.f72211b;
    }

    public Date getUpdatedOn() {
        return this.f72213d;
    }

    public void setAccountId(Long l11) {
        this.f72210a = l11;
    }

    public void setCreatedOn(Date date) {
        this.f72212c = date;
    }

    public void setDeviceId(String str) {
        this.f72211b = str;
    }

    public void setUpdatedOn(Date date) {
        this.f72213d = date;
    }
}
