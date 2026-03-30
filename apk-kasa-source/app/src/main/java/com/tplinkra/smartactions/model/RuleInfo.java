package com.tplinkra.smartactions.model;

/* JADX INFO: loaded from: classes7.dex */
public class RuleInfo {
    private String accountId;
    private String accountUid;
    private Long createdOn;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f73551id;
    private String type;
    private Long updatedOn;

    public String getAccountId() {
        return this.accountId;
    }

    public String getAccountUid() {
        return this.accountUid;
    }

    public Long getCreatedOn() {
        return this.createdOn;
    }

    public String getId() {
        return this.f73551id;
    }

    public String getType() {
        return this.type;
    }

    public Long getUpdatedOn() {
        return this.updatedOn;
    }

    public void setAccountId(String str) {
        this.accountId = str;
    }

    public void setAccountUid(String str) {
        this.accountUid = str;
    }

    public void setCreatedOn(Long l11) {
        this.createdOn = l11;
    }

    public void setId(String str) {
        this.f73551id = str;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setUpdatedOn(Long l11) {
        this.updatedOn = l11;
    }
}
