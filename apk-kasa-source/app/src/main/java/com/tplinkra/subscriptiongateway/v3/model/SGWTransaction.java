package com.tplinkra.subscriptiongateway.v3.model;

import java.util.Date;

/* JADX INFO: loaded from: classes7.dex */
public class SGWTransaction {
    private Date date;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f73657id;
    private String invoiceId;
    private Integer invoiceNumber;
    private String subscriptionId;
    private Integer unitAmount;

    public Date getDate() {
        return this.date;
    }

    public String getId() {
        return this.f73657id;
    }

    public String getInvoiceId() {
        return this.invoiceId;
    }

    public Integer getInvoiceNumber() {
        return this.invoiceNumber;
    }

    public String getSubscriptionId() {
        return this.subscriptionId;
    }

    public Integer getUnitAmount() {
        return this.unitAmount;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public void setId(String str) {
        this.f73657id = str;
    }

    public void setInvoiceId(String str) {
        this.invoiceId = str;
    }

    public void setInvoiceNumber(Integer num) {
        this.invoiceNumber = num;
    }

    public void setSubscriptionId(String str) {
        this.subscriptionId = str;
    }

    public void setUnitAmount(Integer num) {
        this.unitAmount = num;
    }
}
