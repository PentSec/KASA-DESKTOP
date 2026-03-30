package com.tplinkra.kasacare.v3.model;

import com.tplinkra.common.money.Currency;
import java.util.Date;

/* JADX INFO: loaded from: classes7.dex */
public class KCCreditPayment {
    private Long accountId;
    private KCCreditPaymentAction action;
    private Double amount;
    private Date createdOn;
    private Currency currency;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f73110id;
    private Long invoiceId;
    private Long previousInvoiceId;
    private Date updatedOn;
    private Date voidedOn;

    public Long getAccountId() {
        return this.accountId;
    }

    public KCCreditPaymentAction getAction() {
        return this.action;
    }

    public Double getAmount() {
        return this.amount;
    }

    public Date getCreatedOn() {
        return this.createdOn;
    }

    public Currency getCurrency() {
        return this.currency;
    }

    public String getId() {
        return this.f73110id;
    }

    public Long getInvoiceId() {
        return this.invoiceId;
    }

    public Long getPreviousInvoiceId() {
        return this.previousInvoiceId;
    }

    public Date getUpdatedOn() {
        return this.updatedOn;
    }

    public Date getVoidedOn() {
        return this.voidedOn;
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }

    public void setAction(KCCreditPaymentAction kCCreditPaymentAction) {
        this.action = kCCreditPaymentAction;
    }

    public void setAmount(Double d11) {
        this.amount = d11;
    }

    public void setCreatedOn(Date date) {
        this.createdOn = date;
    }

    public void setCurrency(Currency currency) {
        this.currency = currency;
    }

    public void setId(String str) {
        this.f73110id = str;
    }

    public void setInvoiceId(Long l11) {
        this.invoiceId = l11;
    }

    public void setPreviousInvoiceId(Long l11) {
        this.previousInvoiceId = l11;
    }

    public void setUpdatedOn(Date date) {
        this.updatedOn = date;
    }

    public void setVoidedOn(Date date) {
        this.voidedOn = date;
    }
}
