package com.tplinkra.jwt.auth.model;

import z3.c;

/* JADX INFO: loaded from: classes7.dex */
public class Jwk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f73075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f73076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @c("alg")
    private String f73077c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @c("use")
    private String f73078d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @c("n")
    private String f73079e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @c("e")
    private String f73080f;

    public static final class Builder {
        private Builder() {
        }
    }

    public String getAlgorithm() {
        return this.f73077c;
    }

    public String getExponent() {
        return this.f73080f;
    }

    public String getKid() {
        return this.f73075a;
    }

    public String getKty() {
        return this.f73076b;
    }

    public String getModulus() {
        return this.f73079e;
    }

    public String getUsage() {
        return this.f73078d;
    }

    public void setAlgorithm(String str) {
        this.f73077c = str;
    }

    public void setExponent(String str) {
        this.f73080f = str;
    }

    public void setKid(String str) {
        this.f73075a = str;
    }

    public void setKty(String str) {
        this.f73076b = str;
    }

    public void setModulus(String str) {
        this.f73079e = str;
    }

    public void setUsage(String str) {
        this.f73078d = str;
    }
}
