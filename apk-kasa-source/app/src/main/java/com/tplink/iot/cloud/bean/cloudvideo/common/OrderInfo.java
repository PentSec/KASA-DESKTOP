package com.tplink.iot.cloud.bean.cloudvideo.common;

/* JADX INFO: loaded from: classes4.dex */
public class OrderInfo {
    private String accountId;
    private boolean autoRenew;
    private long endTime;
    private long gracePeriod;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f24844id;
    private long orderCreatedTime;
    private String orderPlatform;
    private ProductInfo product;
    private long startTime;
    private String status;
    private int trial;

    public String getAccountId() {
        return this.accountId;
    }

    public long getEndTime() {
        return this.endTime;
    }

    public long getGracePeriod() {
        return this.gracePeriod;
    }

    public String getId() {
        return this.f24844id;
    }

    public long getOrderCreatedTime() {
        return this.orderCreatedTime;
    }

    public String getOrderPlatform() {
        return this.orderPlatform;
    }

    public ProductInfo getProduct() {
        return this.product;
    }

    public long getStartTime() {
        return this.startTime;
    }

    public String getStatus() {
        return this.status;
    }

    public int getTrial() {
        return this.trial;
    }

    public boolean isAutoRenew() {
        return this.autoRenew;
    }

    public void setAccountId(String str) {
        this.accountId = str;
    }

    public void setAutoRenew(boolean z11) {
        this.autoRenew = z11;
    }

    public void setEndTime(long j11) {
        this.endTime = j11;
    }

    public void setGracePeriod(long j11) {
        this.gracePeriod = j11;
    }

    public void setId(String str) {
        this.f24844id = str;
    }

    public void setOrderCreatedTime(long j11) {
        this.orderCreatedTime = j11;
    }

    public void setOrderPlatform(String str) {
        this.orderPlatform = str;
    }

    public void setProduct(ProductInfo productInfo) {
        this.product = productInfo;
    }

    public void setStartTime(long j11) {
        this.startTime = j11;
    }

    public void setStatus(String str) {
        this.status = str;
    }

    public void setTrial(int i11) {
        this.trial = i11;
    }
}
