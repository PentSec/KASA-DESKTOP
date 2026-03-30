package com.tplinkra.iot.authentication.model;

/* JADX INFO: loaded from: classes7.dex */
public class RedirectEndpoint {
    private String endpoint;
    private String pathPrefix;

    public static final class RedirectEndpointBuilder {
        private String endpoint;
        private String pathPrefix;

        public static RedirectEndpointBuilder aRedirectEndpoint() {
            return new RedirectEndpointBuilder();
        }

        public RedirectEndpoint build() {
            RedirectEndpoint redirectEndpoint = new RedirectEndpoint();
            redirectEndpoint.setEndpoint(this.endpoint);
            redirectEndpoint.setPathPrefix(this.pathPrefix);
            return redirectEndpoint;
        }

        public RedirectEndpointBuilder endpoint(String str) {
            this.endpoint = str;
            return this;
        }

        public RedirectEndpointBuilder pathPrefix(String str) {
            this.pathPrefix = str;
            return this;
        }

        private RedirectEndpointBuilder() {
        }
    }

    public static RedirectEndpointBuilder builder() {
        return new RedirectEndpointBuilder();
    }

    public String getEndpoint() {
        return this.endpoint;
    }

    public String getPathPrefix() {
        return this.pathPrefix;
    }

    public void setEndpoint(String str) {
        this.endpoint = str;
    }

    public void setPathPrefix(String str) {
        this.pathPrefix = str;
    }
}
