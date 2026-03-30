package com.tplinkra.security;

import com.tplinkra.jwt.auth.token.JwtToken;

/* JADX INFO: loaded from: classes7.dex */
public class Credentials {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TokenType f73523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ClientIdAndSecretCredentials f73524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f73525c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private JwtToken f73526d;

    public static final class CredentialsBuilder {
        private CredentialsBuilder() {
        }
    }

    private Credentials() {
    }

    public ClientIdAndSecretCredentials getClientIdAndSecret() {
        return this.f73524b;
    }

    public JwtToken getJwtToken() {
        return this.f73526d;
    }

    public String getToken() {
        return this.f73525c;
    }

    public TokenType getTokenType() {
        return this.f73523a;
    }

    public void setClientIdAndSecret(ClientIdAndSecretCredentials clientIdAndSecretCredentials) {
        this.f73524b = clientIdAndSecretCredentials;
    }

    public void setJwtToken(JwtToken jwtToken) {
        this.f73526d = jwtToken;
    }

    public void setToken(String str) {
        this.f73525c = str;
    }

    public void setTokenType(TokenType tokenType) {
        this.f73523a = tokenType;
    }
}
