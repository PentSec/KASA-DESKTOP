package com.tplinkra.common.listing;

import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class Paginator {
    private String cursor;
    private Long endingBefore;
    private Long from;
    private Map<String, DynamoDBAttributeValue> lastEvaluatedKey;
    private Long pageSize;
    private Long startingAfter;

    /* JADX INFO: renamed from: to, reason: collision with root package name */
    private Long f72422to;
    private Long total;

    public static final class PaginatorBuilder {
        private String cursor;
        private Long endingBefore;
        private Long from;
        private Map<String, DynamoDBAttributeValue> lastEvaluatedKey;
        private Long pageSize;
        private Long startingAfter;

        /* JADX INFO: renamed from: to, reason: collision with root package name */
        private Long f72423to;
        private Long total;

        public static PaginatorBuilder aPaginator() {
            return new PaginatorBuilder();
        }

        public Paginator build() {
            Paginator paginator = new Paginator();
            paginator.setTotal(this.total);
            paginator.setFrom(this.from);
            paginator.setTo(this.f72423to);
            paginator.setPageSize(this.pageSize);
            paginator.setStartingAfter(this.startingAfter);
            paginator.setEndingBefore(this.endingBefore);
            paginator.setCursor(this.cursor);
            paginator.setLastEvaluatedKey(this.lastEvaluatedKey);
            return paginator;
        }

        public PaginatorBuilder cursor(String str) {
            this.cursor = str;
            return this;
        }

        public PaginatorBuilder endingBefore(Long l11) {
            this.endingBefore = l11;
            return this;
        }

        public PaginatorBuilder from(Long l11) {
            this.from = l11;
            return this;
        }

        public PaginatorBuilder lastEvaluatedKey(Map<String, DynamoDBAttributeValue> map) {
            this.lastEvaluatedKey = map;
            return this;
        }

        public PaginatorBuilder pageSize(Long l11) {
            this.pageSize = l11;
            return this;
        }

        public PaginatorBuilder startingAfter(Long l11) {
            this.startingAfter = l11;
            return this;
        }

        public PaginatorBuilder to(Long l11) {
            this.f72423to = l11;
            return this;
        }

        public PaginatorBuilder total(Long l11) {
            this.total = l11;
            return this;
        }

        private PaginatorBuilder() {
        }
    }

    public static PaginatorBuilder builder() {
        return new PaginatorBuilder();
    }

    public static Paginator getDefault() {
        Paginator paginator = new Paginator();
        paginator.setFrom(0L);
        paginator.setPageSize(20L);
        return paginator;
    }

    public String getCursor() {
        return this.cursor;
    }

    public Long getEndingBefore() {
        return this.endingBefore;
    }

    public Long getFrom() {
        return this.from;
    }

    public Map<String, DynamoDBAttributeValue> getLastEvaluatedKey() {
        return this.lastEvaluatedKey;
    }

    public Long getPageSize() {
        return this.pageSize;
    }

    public Long getStartingAfter() {
        return this.startingAfter;
    }

    public Long getTo() {
        return this.f72422to;
    }

    public Long getTotal() {
        return this.total;
    }

    public void setCursor(String str) {
        this.cursor = str;
    }

    public void setEndingBefore(Long l11) {
        this.endingBefore = l11;
    }

    public void setFrom(Long l11) {
        this.from = l11;
    }

    public void setLastEvaluatedKey(Map<String, DynamoDBAttributeValue> map) {
        this.lastEvaluatedKey = map;
    }

    public void setPageSize(Long l11) {
        this.pageSize = l11;
    }

    public void setStartingAfter(Long l11) {
        this.startingAfter = l11;
    }

    public void setTo(Long l11) {
        this.f72422to = l11;
    }

    public void setTotal(Long l11) {
        this.total = l11;
    }

    public static Paginator getDefault(Long l11) {
        Paginator paginator = new Paginator();
        paginator.setFrom(0L);
        paginator.setPageSize(l11);
        return paginator;
    }
}
