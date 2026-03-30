package com.tplinkra.iot.authentication.model;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class Client {
    private String apiKey;
    private String clientId;
    private String clientSecret;
    private String description;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f72725id;
    private List<String> redirectUrls;
    private String title;
    private Long tokenExpirationInSeconds;
    private String type;

    public String getApiKey() {
        return this.apiKey;
    }

    public String getClientId() {
        return this.clientId;
    }

    public String getClientSecret() {
        return this.clientSecret;
    }

    public String getDescription() {
        return this.description;
    }

    public Long getId() {
        return this.f72725id;
    }

    public List<String> getRedirectUrls() {
        return this.redirectUrls;
    }

    public String getTitle() {
        return this.title;
    }

    public Long getTokenExpirationInSeconds() {
        return this.tokenExpirationInSeconds;
    }

    public String getType() {
        return this.type;
    }

    public void setApiKey(String str) {
        this.apiKey = str;
    }

    public void setClientId(String str) {
        this.clientId = str;
    }

    public void setClientSecret(String str) {
        this.clientSecret = str;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setId(Long l11) {
        this.f72725id = l11;
    }

    public void setRedirectUrls(List<String> list) {
        this.redirectUrls = list;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setTokenExpirationInSeconds(Long l11) {
        this.tokenExpirationInSeconds = l11;
    }

    public void setType(String str) {
        this.type = str;
    }
}
