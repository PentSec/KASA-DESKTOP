package com.tplinkra.common.timezone.model;

/* JADX INFO: loaded from: classes7.dex */
public class TimezoneInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f72501c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Integer f72502d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Integer f72503e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Boolean f72504f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Boolean f72505g;

    public String getDisplayName() {
        return this.f72500b;
    }

    public Boolean getInDaylightSaving() {
        return this.f72505g;
    }

    public Boolean getObservesDaylightSaving() {
        return this.f72504f;
    }

    public Integer getOffsetInMs() {
        return this.f72502d;
    }

    public String getShortName() {
        return this.f72501c;
    }

    public Integer getStandardOffsetInMs() {
        return this.f72503e;
    }

    public String getTimezoneId() {
        return this.f72499a;
    }

    public void setDisplayName(String str) {
        this.f72500b = str;
    }

    public void setInDaylightSaving(Boolean bool) {
        this.f72505g = bool;
    }

    public void setObservesDaylightSaving(Boolean bool) {
        this.f72504f = bool;
    }

    public void setOffsetInMs(Integer num) {
        this.f72502d = num;
    }

    public void setShortName(String str) {
        this.f72501c = str;
    }

    public void setStandardOffsetInMs(Integer num) {
        this.f72503e = num;
    }

    public void setTimezoneId(String str) {
        this.f72499a = str;
    }
}
