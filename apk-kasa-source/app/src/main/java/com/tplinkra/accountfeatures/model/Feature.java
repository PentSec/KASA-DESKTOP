package com.tplinkra.accountfeatures.model;

import com.google.gson.j;

/* JADX INFO: loaded from: classes4.dex */
public class Feature {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private j f72092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f72093c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Long f72094d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Long f72095e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Long f72096f;

    public static final class FeatureBuilder {
        private FeatureBuilder() {
        }
    }

    public Long getCreatedOn() {
        return this.f72094d;
    }

    public Long getExpiresOn() {
        return this.f72096f;
    }

    public String getId() {
        return this.f72091a;
    }

    public j getParams() {
        return this.f72092b;
    }

    public String getSource() {
        return this.f72093c;
    }

    public Long getUpdatedOn() {
        return this.f72095e;
    }

    public void setCreatedOn(Long l11) {
        this.f72094d = l11;
    }

    public void setExpiresOn(Long l11) {
        this.f72096f = l11;
    }

    public void setId(String str) {
        this.f72091a = str;
    }

    public void setParams(j jVar) {
        this.f72092b = jVar;
    }

    public void setSource(String str) {
        this.f72093c = str;
    }

    public void setUpdatedOn(Long l11) {
        this.f72095e = l11;
    }
}
