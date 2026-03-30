package com.tplinkra.iot.authentication.model;

/* JADX INFO: loaded from: classes7.dex */
public class IOSAppToAppLinking {
    private String appToAppLinkingUrl;

    public static final class Builder {
        private String appToAppLinkingUrl;

        public Builder appToAppLinkingUrl(String str) {
            this.appToAppLinkingUrl = str;
            return this;
        }

        public IOSAppToAppLinking build() {
            IOSAppToAppLinking iOSAppToAppLinking = new IOSAppToAppLinking();
            iOSAppToAppLinking.setAppToAppLinkingUrl(this.appToAppLinkingUrl);
            return iOSAppToAppLinking;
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
