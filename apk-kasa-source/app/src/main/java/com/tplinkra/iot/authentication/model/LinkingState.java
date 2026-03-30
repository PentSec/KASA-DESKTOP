package com.tplinkra.iot.authentication.model;

import java.util.Date;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public class LinkingState {
    private Date createdOn;
    private String errorCode;
    private String errorDescription;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f72732id;
    private Long linkedAccountId;
    private Long linkedTerminalId;
    private String state;
    private String status;
    private Date updatedOn;

    public Date getCreatedOn() {
        return this.createdOn;
    }

    public String getErrorCode() {
        return this.errorCode;
    }

    public String getErrorDescription() {
        return this.errorDescription;
    }

    public Long getId() {
        return this.f72732id;
    }

    public Long getLinkedAccountId() {
        return this.linkedAccountId;
    }

    public Long getLinkedTerminalId() {
        return this.linkedTerminalId;
    }

    public String getState() {
        return this.state;
    }

    public String getStatus() {
        return this.status;
    }

    public Date getUpdatedOn() {
        return this.updatedOn;
    }

    public void setCreatedOn(Date date) {
        this.createdOn = date;
    }

    public void setErrorCode(String str) {
        this.errorCode = str;
    }

    public void setErrorDescription(String str) {
        this.errorDescription = str;
    }

    public void setId(Long l11) {
        this.f72732id = l11;
    }

    public void setLinkedAccountId(Long l11) {
        this.linkedAccountId = l11;
    }

    public void setLinkedTerminalId(Long l11) {
        this.linkedTerminalId = l11;
    }

    public void setState(String str) {
        this.state = str;
    }

    public void setStatus(String str) {
        this.status = str;
    }

    public void setUpdatedOn(Date date) {
        this.updatedOn = date;
    }
}
