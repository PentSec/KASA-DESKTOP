package com.tplinkra.jwt.auth.model;

import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.google.gson.f;
import com.google.gson.g;
import com.google.gson.h;
import com.google.gson.m;
import com.google.gson.n;
import com.tplinkra.common.utils.Utils;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.List;
import z3.b;
import z3.c;

/* JADX INFO: loaded from: classes7.dex */
public class AbstractJwtPayload {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @c("iss")
    private String f73067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @c("sub")
    private String f73068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @b(AudienceAdapter.class)
    @c("aud")
    private List<String> f73069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @c("exp")
    private Integer f73070d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @c("nbf")
    private Integer f73071e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @c("iat")
    private Integer f73072f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @c("jti")
    private String f73073g;

    private static class AudienceAdapter implements n<List<String>>, g<List<String>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static Gson f73074a = new Gson();

        private AudienceAdapter() {
        }

        @Override // com.google.gson.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<String> deserialize(h hVar, Type type, f fVar) throws JsonParseException {
            return hVar.k() ? (List) f73074a.h(hVar, type) : Collections.singletonList((String) f73074a.g(hVar, String.class));
        }

        @Override // com.google.gson.n
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public h serialize(List<String> list, Type type, m mVar) {
            if (Utils.i0(list) || list.size() == 0) {
                return null;
            }
            return list.size() > 1 ? mVar.c(list) : mVar.c(list.get(0));
        }
    }

    public List<String> getAudience() {
        return this.f73069c;
    }

    public Integer getExpiresAt() {
        return this.f73070d;
    }

    public Integer getIssuedAt() {
        return this.f73072f;
    }

    public String getIssuer() {
        return this.f73067a;
    }

    public String getJwtId() {
        return this.f73073g;
    }

    public Integer getNotBefore() {
        return this.f73071e;
    }

    public String getSubject() {
        return this.f73068b;
    }

    public void setAudience(List<String> list) {
        this.f73069c = list;
    }

    public void setExpiresAt(Integer num) {
        this.f73070d = num;
    }

    public void setIssuedAt(Integer num) {
        this.f73072f = num;
    }

    public void setIssuer(String str) {
        this.f73067a = str;
    }

    public void setJwtId(String str) {
        this.f73073g = str;
    }

    public void setNotBefore(Integer num) {
        this.f73071e = num;
    }

    public void setSubject(String str) {
        this.f73068b = str;
    }
}
