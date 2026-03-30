package com.tplinkra.legalese.model;

import java.util.Date;

/* JADX INFO: loaded from: classes7.dex */
public class LegalDocumentType {
    private Date createdOn;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f73262id;
    private Integer sortOrder;
    private String title;
    private String type;
    private Date updatedOn;
    private String urlSlug;

    public Date getCreatedOn() {
        return this.createdOn;
    }

    public Long getId() {
        return this.f73262id;
    }

    public Integer getSortOrder() {
        return this.sortOrder;
    }

    public String getTitle() {
        return this.title;
    }

    public String getType() {
        return this.type;
    }

    public Date getUpdatedOn() {
        return this.updatedOn;
    }

    public String getUrlSlug() {
        return this.urlSlug;
    }

    public void setCreatedOn(Date date) {
        this.createdOn = date;
    }

    public void setId(Long l11) {
        this.f73262id = l11;
    }

    public void setSortOrder(Integer num) {
        this.sortOrder = num;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setUpdatedOn(Date date) {
        this.updatedOn = date;
    }

    public void setUrlSlug(String str) {
        this.urlSlug = str;
    }
}
