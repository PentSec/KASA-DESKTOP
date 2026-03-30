package com.tplinkra.iot.authentication.model;

import androidx.work.WorkRequest;
import com.tplinkra.common.utils.Utils;
import java.util.Date;

/* JADX INFO: loaded from: classes7.dex */
public class AccessToken {
    private String accessToken;
    private Long accountId;
    private Long authorizationId;
    private Long clientId;
    private Date createdOn;
    private String deviceId;
    private String email;
    private Date expiresOn;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f72720id;
    private String refreshToken;
    private Date updatedOn;

    public String getAccessToken() {
        return this.accessToken;
    }

    public Long getAccountId() {
        return this.accountId;
    }

    public Long getAuthorizationId() {
        return this.authorizationId;
    }

    public Long getClientId() {
        return this.clientId;
    }

    public Date getCreatedOn() {
        return this.createdOn;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getEmail() {
        return this.email;
    }

    public Date getExpiresOn() {
        return this.expiresOn;
    }

    public Long getId() {
        return this.f72720id;
    }

    public String getRefreshToken() {
        return this.refreshToken;
    }

    public Date getUpdatedOn() {
        return this.updatedOn;
    }

    public boolean isExpired() {
        return !isValid() || this.expiresOn.getTime() - System.currentTimeMillis() < WorkRequest.MIN_BACKOFF_MILLIS;
    }

    public boolean isValid() {
        return (Utils.h0(this.accessToken) || Utils.h0(this.refreshToken) || this.expiresOn == null) ? false : true;
    }

    public void setAccessToken(String str) {
        this.accessToken = str;
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }

    public void setAuthorizationId(Long l11) {
        this.authorizationId = l11;
    }

    public void setClientId(Long l11) {
        this.clientId = l11;
    }

    public void setCreatedOn(Date date) {
        this.createdOn = date;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public void setExpiresOn(Date date) {
        this.expiresOn = date;
    }

    public void setId(Long l11) {
        this.f72720id = l11;
    }

    public void setRefreshToken(String str) {
        this.refreshToken = str;
    }

    public void setUpdatedOn(Date date) {
        this.updatedOn = date;
    }
}
