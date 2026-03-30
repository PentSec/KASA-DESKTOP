package com.tplinkra.jwt.auth.model;

import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;

/* JADX INFO: loaded from: classes7.dex */
public class JwtKeyPair {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f73081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f73082b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RSAPublicKey f73083c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RSAPrivateKey f73084d;

    public static final class Builder {
        private Builder() {
        }
    }

    public String getId() {
        return this.f73081a;
    }

    public RSAPrivateKey getPrivateKey() {
        return this.f73084d;
    }

    public RSAPublicKey getPublicKey() {
        return this.f73083c;
    }

    public String getType() {
        return this.f73082b;
    }

    public void setId(String str) {
        this.f73081a = str;
    }

    public void setPrivateKey(RSAPrivateKey rSAPrivateKey) {
        this.f73084d = rSAPrivateKey;
    }

    public void setPublicKey(RSAPublicKey rSAPublicKey) {
        this.f73083c = rSAPublicKey;
    }

    public void setType(String str) {
        this.f73082b = str;
    }
}
