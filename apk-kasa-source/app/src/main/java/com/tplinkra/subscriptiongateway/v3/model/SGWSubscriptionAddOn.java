package com.tplinkra.subscriptiongateway.v3.model;

import java.util.Date;

/* JADX INFO: loaded from: classes7.dex */
public class SGWSubscriptionAddOn {
    private SGWAddOn addOn;
    private Date createdOn;
    private Date expiredOn;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f73654id;
    private Integer quantity;
    private Double unitAmount;
    private Date updatedOn;

    public static final class Builder {
        private SGWAddOn addOn;
        private Date createdOn;
        private Date expiredOn;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private String f73655id;
        private Integer quantity;
        private Double unitAmount;
        private Date updatedOn;

        public Builder addOn(SGWAddOn sGWAddOn) {
            this.addOn = sGWAddOn;
            return this;
        }

        public SGWSubscriptionAddOn build() {
            SGWSubscriptionAddOn sGWSubscriptionAddOn = new SGWSubscriptionAddOn();
            sGWSubscriptionAddOn.setId(this.f73655id);
            sGWSubscriptionAddOn.setAddOn(this.addOn);
            sGWSubscriptionAddOn.setQuantity(this.quantity);
            sGWSubscriptionAddOn.setUnitAmount(this.unitAmount);
            sGWSubscriptionAddOn.setCreatedOn(this.createdOn);
            sGWSubscriptionAddOn.setUpdatedOn(this.updatedOn);
            sGWSubscriptionAddOn.setExpiredOn(this.expiredOn);
            return sGWSubscriptionAddOn;
        }

        public Builder createdOn(Date date) {
            this.createdOn = date;
            return this;
        }

        public Builder expiredOn(Date date) {
            this.expiredOn = date;
            return this;
        }

        public Builder id(String str) {
            this.f73655id = str;
            return this;
        }

        public Builder quantity(Integer num) {
            this.quantity = num;
            return this;
        }

        public Builder unitAmount(Double d11) {
            this.unitAmount = d11;
            return this;
        }

        public Builder updatedOn(Date date) {
            this.updatedOn = date;
            return this;
        }

        private Builder() {
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public SGWAddOn getAddOn() {
        return this.addOn;
    }

    public Date getCreatedOn() {
        return this.createdOn;
    }

    public Date getExpiredOn() {
        return this.expiredOn;
    }

    public String getId() {
        return this.f73654id;
    }

    public Integer getQuantity() {
        return this.quantity;
    }

    public Double getUnitAmount() {
        return this.unitAmount;
    }

    public Date getUpdatedOn() {
        return this.updatedOn;
    }

    public void setAddOn(SGWAddOn sGWAddOn) {
        this.addOn = sGWAddOn;
    }

    public void setCreatedOn(Date date) {
        this.createdOn = date;
    }

    public void setExpiredOn(Date date) {
        this.expiredOn = date;
    }

    public void setId(String str) {
        this.f73654id = str;
    }

    public void setQuantity(Integer num) {
        this.quantity = num;
    }

    public void setUnitAmount(Double d11) {
        this.unitAmount = d11;
    }

    public void setUpdatedOn(Date date) {
        this.updatedOn = date;
    }
}
