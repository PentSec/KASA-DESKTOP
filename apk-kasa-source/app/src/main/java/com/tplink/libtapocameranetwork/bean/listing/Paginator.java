package com.tplink.libtapocameranetwork.bean.listing;

/* JADX INFO: loaded from: classes6.dex */
public class Paginator {
    private Long endingBefore;
    private Long from;
    private Long pageSize;
    private Long startingAfter;

    /* JADX INFO: renamed from: to, reason: collision with root package name */
    private Long f66763to;
    private Long total;

    public static Paginator getDefault() {
        Paginator paginator = new Paginator();
        paginator.setFrom(0L);
        paginator.setPageSize(20L);
        return paginator;
    }

    public Long getEndingBefore() {
        return this.endingBefore;
    }

    public Long getFrom() {
        return this.from;
    }

    public Long getPageSize() {
        return this.pageSize;
    }

    public Long getStartingAfter() {
        return this.startingAfter;
    }

    public Long getTo() {
        return this.f66763to;
    }

    public Long getTotal() {
        return this.total;
    }

    public void setEndingBefore(Long l11) {
        this.endingBefore = l11;
    }

    public void setFrom(Long l11) {
        this.from = l11;
    }

    public void setPageSize(Long l11) {
        this.pageSize = l11;
    }

    public void setStartingAfter(Long l11) {
        this.startingAfter = l11;
    }

    public void setTo(Long l11) {
        this.f66763to = l11;
    }

    public void setTotal(Long l11) {
        this.total = l11;
    }
}
