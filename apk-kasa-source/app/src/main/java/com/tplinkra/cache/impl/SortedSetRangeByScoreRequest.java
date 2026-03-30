package com.tplinkra.cache.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes4.dex */
public class SortedSetRangeByScoreRequest extends Request {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Double f72162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Double f72163c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Integer f72164d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Integer f72165e;

    public Integer getCount() {
        return this.f72165e;
    }

    public String getKey() {
        return this.f72161a;
    }

    public Double getMax() {
        return this.f72163c;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "sortedSetRangeByScore";
    }

    public Double getMin() {
        return this.f72162b;
    }

    public Integer getOffset() {
        return this.f72164d;
    }

    public void setCount(Integer num) {
        this.f72165e = num;
    }

    public void setKey(String str) {
        this.f72161a = str;
    }

    public void setMax(Double d11) {
        this.f72163c = d11;
    }

    public void setMin(Double d11) {
        this.f72162b = d11;
    }

    public void setOffset(Integer num) {
        this.f72164d = num;
    }
}
