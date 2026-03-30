package com.tplinkra.subscriptiongateway.v3.model;

import java.util.Date;

/* JADX INFO: loaded from: classes7.dex */
public class SGWShippingMethod {
    private Date createdOn;
    private Date deletedOn;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f73652id;
    private String name;
    private String taxCode;
    private Date updatedOn;

    public Date getCreatedOn() {
        return this.createdOn;
    }

    public Date getDeletedOn() {
        return this.deletedOn;
    }

    public String getId() {
        return this.f73652id;
    }

    public String getName() {
        return this.name;
    }

    public String getTaxCode() {
        return this.taxCode;
    }

    public Date getUpdatedOn() {
        return this.updatedOn;
    }

    public void setCreatedOn(Date date) {
        this.createdOn = date;
    }

    public void setDeletedOn(Date date) {
        this.deletedOn = date;
    }

    public void setId(String str) {
        this.f73652id = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setTaxCode(String str) {
        this.taxCode = str;
    }

    public void setUpdatedOn(Date date) {
        this.updatedOn = date;
    }
}
