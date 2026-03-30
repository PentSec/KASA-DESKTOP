package com.tplinkra.iot.notifications.model;

/* JADX INFO: loaded from: classes7.dex */
public class DeepLink {
    private String url;

    public static final class DeepLinkBuilder {
        private String url;

        public static DeepLinkBuilder aDeepLink() {
            return new DeepLinkBuilder();
        }

        public DeepLink build() {
            DeepLink deepLink = new DeepLink();
            deepLink.setUrl(this.url);
            return deepLink;
        }

        public DeepLinkBuilder url(String str) {
            this.url = str;
            return this;
        }

        private DeepLinkBuilder() {
        }
    }

    public static DeepLinkBuilder builder() {
        return new DeepLinkBuilder();
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String str) {
        this.url = str;
    }
}
