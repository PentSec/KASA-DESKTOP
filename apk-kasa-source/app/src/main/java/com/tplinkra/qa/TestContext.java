package com.tplinkra.qa;

import com.tplinkra.security.CredentialSet;
import com.tplinkra.security.Credentials;
import com.tplinkra.security.TokenType;

/* JADX INFO: loaded from: classes7.dex */
public class TestContext {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f73498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f73499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f73500c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f73501d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f73502e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TokenType f73503f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CredentialSet f73504g;

    public static final class TestContextBuilder {
        private TestContextBuilder() {
        }
    }

    public CredentialSet getCredentials() {
        return this.f73504g;
    }

    public TokenType getIdentifiedTokenType() {
        return this.f73503f;
    }

    public String getMethod() {
        return this.f73501d;
    }

    public String getMockId() {
        return this.f73502e;
    }

    public String getModule() {
        return this.f73500c;
    }

    public String getTestId() {
        return this.f73499b;
    }

    public String getTestSuiteId() {
        return this.f73498a;
    }

    public void setAdminCredentials(Credentials credentials) {
        if (this.f73504g == null) {
            this.f73504g = new CredentialSet();
        }
        this.f73504g.setAdmin(credentials);
    }

    public void setClientCredentials(Credentials credentials) {
        if (this.f73504g == null) {
            this.f73504g = new CredentialSet();
        }
        this.f73504g.setClient(credentials);
    }

    public void setCredentials(CredentialSet credentialSet) {
        this.f73504g = credentialSet;
    }

    public void setCustomerCredentials(Credentials credentials) {
        if (this.f73504g == null) {
            this.f73504g = new CredentialSet();
        }
        this.f73504g.setCustomer(credentials);
    }

    public void setIdentifiedTokenType(TokenType tokenType) {
        this.f73503f = tokenType;
    }

    public void setMethod(String str) {
        this.f73501d = str;
    }

    public void setMockId(String str) {
        this.f73502e = str;
    }

    public void setModule(String str) {
        this.f73500c = str;
    }

    public void setTestId(String str) {
        this.f73499b = str;
    }

    public void setTestSuiteId(String str) {
        this.f73498a = str;
    }
}
