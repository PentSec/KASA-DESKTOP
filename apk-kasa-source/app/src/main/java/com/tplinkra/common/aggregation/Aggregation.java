package com.tplinkra.common.aggregation;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class Aggregation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<Bucket> f72299b;

    public List<Bucket> getBuckets() {
        return this.f72299b;
    }

    public String getName() {
        return this.f72298a;
    }

    public void setBuckets(List<Bucket> list) {
        this.f72299b = list;
    }

    public void setName(String str) {
        this.f72298a = str;
    }
}
