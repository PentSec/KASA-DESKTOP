package com.tplinkra.cache.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes4.dex */
public class PutRequest extends Request {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DataFormatType f72149c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Integer f72150d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Integer f72151e;

    public static final class PutRequestBuilder {
        private PutRequestBuilder() {
        }
    }

    public String getData() {
        return this.f72148b;
    }

    public Integer getExpirationSec() {
        return this.f72151e;
    }

    public DataFormatType getFormat() {
        return this.f72149c;
    }

    public String getKey() {
        return this.f72147a;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "put";
    }

    public Integer getVersion() {
        return this.f72150d;
    }

    public void setData(String str) {
        this.f72148b = str;
    }

    public void setExpirationSec(Integer num) {
        this.f72151e = num;
    }

    public void setFormat(DataFormatType dataFormatType) {
        this.f72149c = dataFormatType;
    }

    public void setKey(String str) {
        this.f72147a = str;
    }

    public void setVersion(Integer num) {
        this.f72150d = num;
    }
}
