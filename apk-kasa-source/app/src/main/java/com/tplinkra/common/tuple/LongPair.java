package com.tplinkra.common.tuple;

/* JADX INFO: loaded from: classes7.dex */
public class LongPair {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Long f72512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Long f72513b;

    public boolean a(Long l11) {
        return this.f72512a.longValue() <= l11.longValue() && l11.longValue() <= this.f72513b.longValue();
    }

    public boolean b(Long l11) {
        return !a(l11);
    }

    public Long getP1() {
        return this.f72512a;
    }

    public Long getP2() {
        return this.f72513b;
    }

    public void setP1(Long l11) {
        this.f72512a = l11;
    }

    public void setP2(Long l11) {
        this.f72513b = l11;
    }
}
