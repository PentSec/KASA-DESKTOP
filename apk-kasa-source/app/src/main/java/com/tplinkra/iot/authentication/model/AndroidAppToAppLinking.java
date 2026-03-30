package com.tplinkra.iot.authentication.model;

/* JADX INFO: loaded from: classes7.dex */
public class AndroidAppToAppLinking {
    private String appToAppLinkingUrl;

    public static final class Builder {
        private String appToAppLinkingUrl;

        public Builder appToAppLinkingUrl(String str) {
            this.appToAppLinkingUrl = str;
            return this;
        }

        public AndroidAppToAppLinking build() {
            AndroidAppToAppLinking androidAppToAppLinking = new AndroidAppToAppLinking();
            androidAppToAppLinking.setAppToAppLinkingUrl(this.appToAppLinkingUrl);
            return androidAppToAppLinking;
        }

        private Builder() {
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getAppToAppLinkingUrl() {
        return this.appToAppLinkingUrl;
    }

    public void setAppToAppLinkingUrl(String str) {
        this.appToAppLinkingUrl = str;
    }
}
