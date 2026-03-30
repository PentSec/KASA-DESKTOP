package com.tplinkra.kasacare.v3.model;

/* JADX INFO: loaded from: classes7.dex */
public class KCTransactionTax {
    private Double taxPaid;
    private Double taxRefunded;
    private String taxRegion;
    private String transactionId;

    public Double getTaxPaid() {
        return this.taxPaid;
    }

    public Double getTaxRefunded() {
        return this.taxRefunded;
    }

    public String getTaxRegion() {
        return this.taxRegion;
    }

    public String getTransactionId() {
        return this.transactionId;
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

    public void setTransactionId(String str) {
        this.transactionId = str;
    }
}
