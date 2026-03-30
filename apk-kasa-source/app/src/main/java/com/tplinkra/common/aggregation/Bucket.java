package com.tplinkra.common.aggregation;

/* JADX INFO: loaded from: classes7.dex */
public class Bucket {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Long f72301b;

    public Long getCount() {
        return this.f72301b;
    }

    public String getKey() {
        return this.f72300a;
    }

    public void setCount(Long l11) {
        this.f72301b = l11;
    }

    public void setKey(String str) {
        this.f72300a = str;
    }
}
