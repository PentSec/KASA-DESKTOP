package com.tplinkra.iot.authentication.model;

import java.util.Date;

/* JADX INFO: loaded from: classes7.dex */
public class UserTag {
    private Date createdOn;
    private Long data;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f72735id;
    private String name;
    private Date updatedOn;
    private Long userId;
    private String value;

    public Date getCreatedOn() {
        return this.createdOn;
    }

    public Long getData() {
        return this.data;
    }

    public Long getId() {
        return this.f72735id;
    }

    public String getName() {
        return this.name;
    }

    public Date getUpdatedOn() {
        return this.updatedOn;
    }

    public Long getUserId() {
        return this.userId;
    }

    public String getValue() {
        return this.value;
    }

    public void setCreatedOn(Date date) {
        this.createdOn = date;
    }

    public void setData(Long l11) {
        this.data = l11;
    }

    public void setId(Long l11) {
        this.f72735id = l11;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setUpdatedOn(Date date) {
        this.updatedOn = date;
    }

    public void setUserId(Long l11) {
        this.userId = l11;
    }

    public void setValue(String str) {
        this.value = str;
    }
}
