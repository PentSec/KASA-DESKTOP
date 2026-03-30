package com.tplinkra.jwt.auth.token;

import com.google.gson.j;

/* JADX INFO: loaded from: classes7.dex */
public class JwtToken {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f73098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private JwtHeader f73099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private JwtPayload f73100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f73101d;

    public static final class JwtTokenBuilder {
        private JwtTokenBuilder() {
        }
    }

    public JwtHeader getHeader() {
        return this.f73099b;
    }

    public j getHeaderAsJsonObject() {
        return this.f73099b.getJson();
    }

    public JwtPayload getPayload() {
        return this.f73100c;
    }

    public j getPayloadAsJsonObject() {
        return this.f73100c.getJson();
    }

    public String getSignature() {
        return this.f73101d;
    }

    public String getToken() {
        return this.f73098a;
    }

    public void setHeader(JwtHeader jwtHeader) {
        this.f73099b = jwtHeader;
    }

    public void setPayload(JwtPayload jwtPayload) {
        this.f73100c = jwtPayload;
    }

    public void setSignature(String str) {
        this.f73101d = str;
    }

    public void setToken(String str) {
        this.f73098a = str;
    }
}
