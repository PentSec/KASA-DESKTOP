package com.tplinkra.appsetting.model;

import com.google.gson.j;

/* JADX INFO: loaded from: classes4.dex */
public class AppSetting {
    private Long accountId;
    private Long createdOn;
    private String key;
    private j settings;
    private Long updatedOn;

    public static final class Builder {
        private Long accountId;
        private Long createdOn;
        private String key;
        private j settings;
        private Long updatedOn;

        private Builder() {
        }

        public static Builder builder() {
            return new Builder();
        }

        public Builder accountId(Long l11) {
            this.accountId = l11;
            return this;
        }

        public AppSetting build() {
            AppSetting appSetting = new AppSetting();
            appSetting.setAccountId(this.accountId);
            appSetting.setKey(this.key);
            appSetting.setSettings(this.settings);
            appSetting.setCreatedOn(this.createdOn);
            appSetting.setUpdatedOn(this.updatedOn);
            return appSetting;
        }

        public Builder createdOn(Long l11) {
            this.createdOn = l11;
            return this;
        }

        public Builder key(String str) {
            this.key = str;
            return this;
        }

        public Builder settings(j jVar) {
            this.settings = jVar;
            return this;
        }

        public Builder updatedOn(Long l11) {
            this.updatedOn = l11;
            return this;
        }
    }

    public Long getAccountId() {
        return this.accountId;
    }

    public Long getCreatedOn() {
        return this.createdOn;
    }

    public String getKey() {
        return this.key;
    }

    public j getSettings() {
        return this.settings;
    }

    public Long getUpdatedOn() {
        return this.updatedOn;
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }

    public void setCreatedOn(Long l11) {
        this.createdOn = l11;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setSettings(j jVar) {
        this.settings = jVar;
    }

    public void setUpdatedOn(Long l11) {
        this.updatedOn = l11;
    }
}
