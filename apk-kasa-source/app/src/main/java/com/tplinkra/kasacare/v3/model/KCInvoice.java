package com.tplinkra.kasacare.v3.model;

import com.tplinkra.common.money.Currency;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class KCInvoice {
    private Long accountId;
    private Double balance;
    private Date closedOn;
    private Date createdOn;
    private List<KCCreditPayment> creditPayments;
    private Currency currency;
    private Date dueOn;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f73111id;
    private KCInvoiceOrigin origin;
    private Double paid;
    private Double refundableAmount;
    private KCInvoiceStatus status;
    private Double subtotal;
    private Double taxPaid;
    private Double taxRefunded;
    private String taxRegion;
    private Double total;
    private List<KCTransaction> transactions;
    private KCInvoiceType type;
    private Date updatedOn;

    public Long getAccountId() {
        return this.accountId;
    }

    public Double getBalance() {
        return this.balance;
    }

    public Date getClosedOn() {
        return this.closedOn;
    }

    public Date getCreatedOn() {
        return this.createdOn;
    }

    public List<KCCreditPayment> getCreditPayments() {
        return this.creditPayments;
    }

    public Currency getCurrency() {
        return this.currency;
    }

    public Date getDueOn() {
        return this.dueOn;
    }

    public Long getId() {
        return this.f73111id;
    }

    public KCInvoiceOrigin getOrigin() {
        return this.origin;
    }

    public Double getPaid() {
        return this.paid;
    }

    public Double getRefundableAmount() {
        return this.refundableAmount;
    }

    public KCInvoiceStatus getStatus() {
        return this.status;
    }

    public Double getSubtotal() {
        return this.subtotal;
    }

    public Double getTaxPaid() {
        return this.taxPaid;
    }

    public Double getTaxRefunded() {
        return this.taxRefunded;
    }

    public String getTaxRegion() {
        return this.taxRegion;
    }

    public Double getTotal() {
        return this.total;
    }

    public List<KCTransaction> getTransactions() {
        return this.transactions;
    }

    public KCInvoiceType getType() {
        return this.type;
    }

    public Date getUpdatedOn() {
        return this.updatedOn;
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }

    public void setBalance(Double d11) {
        this.balance = d11;
    }

    public void setClosedOn(Date date) {
        this.closedOn = date;
    }

    public void setCreatedOn(Date date) {
        this.createdOn = date;
    }

    public void setCreditPayments(List<KCCreditPayment> list) {
        this.creditPayments = list;
    }

    public void setCurrency(Currency currency) {
        this.currency = currency;
    }

    public void setDueOn(Date date) {
        this.dueOn = date;
    }

    public void setId(Long l11) {
        this.f73111id = l11;
    }

    public void setOrigin(KCInvoiceOrigin kCInvoiceOrigin) {
        this.origin = kCInvoiceOrigin;
    }

    public void setPaid(Double d11) {
        this.paid = d11;
    }

    public void setRefundableAmount(Double d11) {
        this.refundableAmount = d11;
    }

    public void setStatus(KCInvoiceStatus kCInvoiceStatus) {
        this.status = kCInvoiceStatus;
    }

    public void setSubtotal(Double d11) {
        this.subtotal = d11;
    }

    public void setTaxPaid(Double d11) {
        this.taxPaid = d11;
    }

    public void setTaxRefunded(Double d11) {
        this.taxRefunded = d11;
    }

    public void setTaxRegion(String str) {
        this.taxRegion = str;
    }

    public void setTotal(Double d11) {
        this.total = d11;
    }

    public void setTransactions(List<KCTransaction> list) {
        this.transactions = list;
    }

    public void setType(KCInvoiceType kCInvoiceType) {
        this.type = kCInvoiceType;
    }

    public void setUpdatedOn(Date date) {
        this.updatedOn = date;
    }
}
