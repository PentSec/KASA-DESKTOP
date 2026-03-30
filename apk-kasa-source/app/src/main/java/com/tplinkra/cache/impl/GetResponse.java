package com.tplinkra.cache.impl;

import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes4.dex */
public class GetResponse extends Response {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DataFormatType f72145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Integer f72146c;

    public String getData() {
        return this.f72144a;
    }

    public DataFormatType getFormat() {
        return this.f72145b;
    }

    public Integer getVersion() {
        return this.f72146c;
    }

    public void setData(String str) {
        this.f72144a = str;
    }

    public void setFormat(DataFormatType dataFormatType) {
        this.f72145b = dataFormatType;
    }

    public void setVersion(Integer num) {
        this.f72146c = num;
    }
}
