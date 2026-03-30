package com.tplinkra.security;

/* JADX INFO: loaded from: classes7.dex */
public class ClientIdAndSecretCredentials {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f73516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f73517b;

    public static final class ClientIdAndSecretCredentialsBuilder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f73518a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f73519b;

        public ClientIdAndSecretCredentials a() {
            ClientIdAndSecretCredentials clientIdAndSecretCredentials = new ClientIdAndSecretCredentials();
            clientIdAndSecretCredentials.setClientId(this.f73518a);
            clientIdAndSecretCredentials.setClientSecret(this.f73519b);
            return clientIdAndSecretCredentials;
        }

        public ClientIdAndSecretCredentialsBuilder b(String str) {
            this.f73518a = str;
            return this;
        }

        public ClientIdAndSecretCredentialsBuilder c(String str) {
            this.f73519b = str;
            return this;
        }

        private ClientIdAndSecretCredentialsBuilder() {
        }
    }

    public static ClientIdAndSecretCredentialsBuilder a() {
        return new ClientIdAndSecretCredentialsBuilder();
    }

    public String getClientId() {
        return this.f73516a;
    }

    public String getClientSecret() {
        return this.f73517b;
    }

    public void setClientId(String str) {
        this.f73516a = str;
    }

    public void setClientSecret(String str) {
        this.f73517b = str;
    }
}
