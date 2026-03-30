package com.tplinkra.security;

/* JADX INFO: loaded from: classes7.dex */
public class CredentialSet {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Credentials f73520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Credentials f73521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Credentials f73522c;

    public static final class CredentialSetBuilder {
        private CredentialSetBuilder() {
        }
    }

    public Credentials getAdmin() {
        return this.f73521b;
    }

    public Credentials getClient() {
        return this.f73522c;
    }

    public Credentials getCustomer() {
        return this.f73520a;
    }

    public void setAdmin(Credentials credentials) {
        this.f73521b = credentials;
    }

    public void setClient(Credentials credentials) {
        this.f73522c = credentials;
    }

    public void setCustomer(Credentials credentials) {
        this.f73520a = credentials;
    }
}
