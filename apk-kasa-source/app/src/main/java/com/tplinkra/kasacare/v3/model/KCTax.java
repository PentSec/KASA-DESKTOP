package com.tplinkra.kasacare.v3.model;

/* JADX INFO: loaded from: classes7.dex */
public class KCTax {
    private Double taxAmount;
    private Double taxExcludedPrice;
    private Double taxRate;
    private String taxRegion;

    public static final class Builder {
        private Double taxAmount;
        private Double taxExcludedPrice;
        private Double taxRate;
        private String taxRegion;

        public KCTax build() {
            KCTax kCTax = new KCTax();
            kCTax.setTaxExcludedPrice(this.taxExcludedPrice);
            kCTax.setTaxAmount(this.taxAmount);
            kCTax.setTaxRegion(this.taxRegion);
            kCTax.setTaxRate(this.taxRate);
            return kCTax;
        }

        public Builder taxAmount(Double d11) {
            this.taxAmount = d11;
            return this;
        }

        public Builder taxExcludedPrice(Double d11) {
            this.taxExcludedPrice = d11;
            return this;
        }

        public Builder taxRate(Double d11) {
            this.taxRate = d11;
            return this;
        }

        public Builder taxRegion(String str) {
            this.taxRegion = str;
            return this;
        }

        private Builder() {
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public Double getTaxAmount() {
        return this.taxAmount;
    }

    public Double getTaxExcludedPrice() {
        return this.taxExcludedPrice;
    }

    public Double getTaxRate() {
        return this.taxRate;
    }

    public String getTaxRegion() {
        return this.taxRegion;
    }

    public void setTaxAmount(Double d11) {
        this.taxAmount = d11;
    }

    public void setTaxExcludedPrice(Double d11) {
        this.taxExcludedPrice = d11;
    }

    public void setTaxRate(Double d11) {
        this.taxRate = d11;
    }

    public void setTaxRegion(String str) {
        this.taxRegion = str;
    }
}
