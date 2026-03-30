package com.tplinkra.jwt.auth.token;

import com.google.gson.j;

/* JADX INFO: loaded from: classes7.dex */
public class JwtHeader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f73085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f73086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f73087c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f73088d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private j f73089e;

    public static final class JwtHeaderBuilder {
        private JwtHeaderBuilder() {
        }
    }

    private JwtHeader() {
    }

    public String getAlgorithm() {
        return this.f73085a;
    }

    public String getContentType() {
        return this.f73087c;
    }

    public j getJson() {
        return this.f73089e;
    }

    public String getKeyId() {
        return this.f73088d;
    }

    public String getType() {
        return this.f73086b;
    }

    public void setAlgorithm(String str) {
        this.f73085a = str;
    }

    public void setContentType(String str) {
        this.f73087c = str;
    }

    public void setJson(j jVar) {
        this.f73089e = jVar;
    }

    public void setKeyId(String str) {
        this.f73088d = str;
    }

    public void setType(String str) {
        this.f73086b = str;
    }
}
