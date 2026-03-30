package com.tplinkra.iot.common;

import java.util.Date;

/* JADX INFO: loaded from: classes7.dex */
public class BaseObject {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Long f72737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f72739c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Date f72740d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Date f72741e;

    public Date getCreatedOn() {
        return this.f72740d;
    }

    public String getDescription() {
        return this.f72739c;
    }

    public Long getId() {
        return this.f72737a;
    }

    public String getTitle() {
        return this.f72738b;
    }

    public Date getUpdatedOn() {
        return this.f72741e;
    }

    public void setCreatedOn(Date date) {
        this.f72740d = date;
    }

    public void setDescription(String str) {
        this.f72739c = str;
    }

    public void setId(Long l11) {
        this.f72737a = l11;
    }

    public void setTitle(String str) {
        this.f72738b = str;
    }

    public void setUpdatedOn(Date date) {
        this.f72741e = date;
    }
}
