package com.tplink.hellotp.model;

/* JADX INFO: loaded from: classes3.dex */
public class TimeZoneModel implements Comparable<TimeZoneModel> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f21757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f21758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f21759c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f21760d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f21761e;

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(TimeZoneModel timeZoneModel) {
        return this.f21761e - timeZoneModel.getIndex();
    }

    public String getDespription() {
        return this.f21760d;
    }

    public int getIndex() {
        return this.f21761e;
    }

    public String getOffset() {
        return this.f21759c;
    }

    public String getTimeZoneName() {
        return this.f21757a;
    }

    public void setDespription(String str) {
        this.f21760d = str;
    }

    public void setDst(boolean z11) {
        this.f21758b = z11;
    }

    public void setIndex(int i11) {
        this.f21761e = i11;
    }

    public void setOffset(String str) {
        this.f21759c = str;
    }

    public void setTimeZoneName(String str) {
        this.f21757a = str;
    }
}
