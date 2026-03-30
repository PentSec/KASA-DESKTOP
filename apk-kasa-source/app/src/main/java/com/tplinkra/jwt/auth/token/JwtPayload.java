package com.tplinkra.jwt.auth.token;

import com.google.gson.j;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class JwtPayload {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f73090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f73091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<String> f73092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Date f73093d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Date f73094e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Date f73095f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f73096g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private j f73097h;

    public static final class JwtPayloadBuilder {
        private JwtPayloadBuilder() {
        }
    }

    private JwtPayload() {
    }

    public List<String> getAudience() {
        return this.f73092c;
    }

    public Date getExpiresAt() {
        return this.f73093d;
    }

    public String getId() {
        return this.f73096g;
    }

    public Date getIssuedAt() {
        return this.f73095f;
    }

    public String getIssuer() {
        return this.f73090a;
    }

    public j getJson() {
        return this.f73097h;
    }

    public Date getNotBefore() {
        return this.f73094e;
    }

    public String getSubject() {
        return this.f73091b;
    }

    public void setAudience(List<String> list) {
        this.f73092c = list;
    }

    public void setExpiresAt(Date date) {
        this.f73093d = date;
    }

    public void setId(String str) {
        this.f73096g = str;
    }

    public void setIssuedAt(Date date) {
        this.f73095f = date;
    }

    public void setIssuer(String str) {
        this.f73090a = str;
    }

    public void setJson(j jVar) {
        this.f73097h = jVar;
    }

    public void setNotBefore(Date date) {
        this.f73094e = date;
    }

    public void setSubject(String str) {
        this.f73091b = str;
    }
}
