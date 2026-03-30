package com.tplinkra.subscriptiongateway.v3.model;

import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class SGWAccount {
    private SGWAccountAcquisition acquisition;
    private SGWAddress address;
    private String billTo;
    private SGWBillingInfo billingInfo;
    private List<String> ccEmails;
    private String company;
    private Date createdOn;
    private List<SGWCustomField> customFields;
    private Date deletedOn;
    private String email;
    private String exemptionCertificate;
    private String firstName;
    private String hostedLoginToken;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private Long f73638id;
    private String lastName;
    private Long parentAccountId;
    private String preferredLocale;
    private List<SGWAddress> shippingAddresses;
    private SGWAccountStatus status;
    private Boolean taxExempt;
    private String transactionType;
    private Date updatedOn;
    private String username;
    private String vatNumber;

    public static final class Builder {
        private SGWAccountAcquisition acquisition;
        private SGWAddress address;
        private String billTo;
        private SGWBillingInfo billingInfo;
        private List<String> ccEmails;
        private String company;
        private Date createdOn;
        private List<SGWCustomField> customFields;
        private Date deletedOn;
        private String email;
        private String exemptionCertificate;
        private String firstName;
        private String hostedLoginToken;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private Long f73639id;
        private String lastName;
        private Long parentAccountId;
        private String preferredLocale;
        private List<SGWAddress> shippingAddresses;
        private SGWAccountStatus status;
        private Boolean taxExempt;
        private String transactionType;
        private Date updatedOn;
        private String username;
        private String vatNumber;

        public Builder acquisition(SGWAccountAcquisition sGWAccountAcquisition) {
            this.acquisition = sGWAccountAcquisition;
            return this;
        }

        public Builder address(SGWAddress sGWAddress) {
            this.address = sGWAddress;
            return this;
        }

        public Builder billTo(String str) {
            this.billTo = str;
            return this;
        }

        public Builder billingInfo(SGWBillingInfo sGWBillingInfo) {
            this.billingInfo = sGWBillingInfo;
            return this;
        }

        public SGWAccount build() {
            SGWAccount sGWAccount = new SGWAccount();
            sGWAccount.setAcquisition(this.acquisition);
            sGWAccount.setParentAccountId(this.parentAccountId);
            sGWAccount.setId(this.f73639id);
            sGWAccount.setFirstName(this.firstName);
            sGWAccount.setLastName(this.lastName);
            sGWAccount.setUsername(this.username);
            sGWAccount.setEmail(this.email);
            sGWAccount.setCustomFields(this.customFields);
            sGWAccount.setCompany(this.company);
            sGWAccount.setAddress(this.address);
            sGWAccount.setShippingAddresses(this.shippingAddresses);
            sGWAccount.setBillTo(this.billTo);
            sGWAccount.setBillingInfo(this.billingInfo);
            sGWAccount.setPreferredLocale(this.preferredLocale);
            sGWAccount.setStatus(this.status);
            sGWAccount.setTaxExempt(this.taxExempt);
            sGWAccount.setVatNumber(this.vatNumber);
            sGWAccount.setExemptionCertificate(this.exemptionCertificate);
            sGWAccount.setTransactionType(this.transactionType);
            sGWAccount.setCcEmails(this.ccEmails);
            sGWAccount.setHostedLoginToken(this.hostedLoginToken);
            sGWAccount.setCreatedOn(this.createdOn);
            sGWAccount.setUpdatedOn(this.updatedOn);
            sGWAccount.setDeletedOn(this.deletedOn);
            return sGWAccount;
        }

        public Builder ccEmails(List<String> list) {
            this.ccEmails = list;
            return this;
        }

        public Builder company(String str) {
            this.company = str;
            return this;
        }

        public Builder createdOn(Date date) {
            this.createdOn = date;
            return this;
        }

        public Builder customFields(List<SGWCustomField> list) {
            this.customFields = list;
            return this;
        }

        public Builder deletedOn(Date date) {
            this.deletedOn = date;
            return this;
        }

        public Builder email(String str) {
            this.email = str;
            return this;
        }

        public Builder exemptionCertificate(String str) {
            this.exemptionCertificate = str;
            return this;
        }

        public Builder firstName(String str) {
            this.firstName = str;
            return this;
        }

        public Builder hostedLoginToken(String str) {
            this.hostedLoginToken = str;
            return this;
        }

        public Builder id(Long l11) {
            this.f73639id = l11;
            return this;
        }

        public Builder lastName(String str) {
            this.lastName = str;
            return this;
        }

        public Builder parentAccountId(Long l11) {
            this.parentAccountId = l11;
            return this;
        }

        public Builder preferredLocale(String str) {
            this.preferredLocale = str;
            return this;
        }

        public Builder shippingAddresses(List<SGWAddress> list) {
            this.shippingAddresses = list;
            return this;
        }

        public Builder status(SGWAccountStatus sGWAccountStatus) {
            this.status = sGWAccountStatus;
            return this;
        }

        public Builder taxExempt(Boolean bool) {
            this.taxExempt = bool;
            return this;
        }

        public Builder transactionType(String str) {
            this.transactionType = str;
            return this;
        }

        public Builder updatedOn(Date date) {
            this.updatedOn = date;
            return this;
        }

        public Builder username(String str) {
            this.username = str;
            return this;
        }

        public Builder vatNumber(String str) {
            this.vatNumber = str;
            return this;
        }

        private Builder() {
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public SGWAccountAcquisition getAcquisition() {
        return this.acquisition;
    }

    public SGWAddress getAddress() {
        return this.address;
    }

    public String getBillTo() {
        return this.billTo;
    }

    public SGWBillingInfo getBillingInfo() {
        return this.billingInfo;
    }

    public List<String> getCcEmails() {
        return this.ccEmails;
    }

    public String getCompany() {
        return this.company;
    }

    public Date getCreatedOn() {
        return this.createdOn;
    }

    public List<SGWCustomField> getCustomFields() {
        return this.customFields;
    }

    public Date getDeletedOn() {
        return this.deletedOn;
    }

    public String getEmail() {
        return this.email;
    }

    public String getExemptionCertificate() {
        return this.exemptionCertificate;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public String getHostedLoginToken() {
        return this.hostedLoginToken;
    }

    public Long getId() {
        return this.f73638id;
    }

    public String getLastName() {
        return this.lastName;
    }

    public Long getParentAccountId() {
        return this.parentAccountId;
    }

    public String getPreferredLocale() {
        return this.preferredLocale;
    }

    public List<SGWAddress> getShippingAddresses() {
        return this.shippingAddresses;
    }

    public SGWAccountStatus getStatus() {
        return this.status;
    }

    public Boolean getTaxExempt() {
        return this.taxExempt;
    }

    public String getTransactionType() {
        return this.transactionType;
    }

    public Date getUpdatedOn() {
        return this.updatedOn;
    }

    public String getUsername() {
        return this.username;
    }

    public String getVatNumber() {
        return this.vatNumber;
    }

    public void setAcquisition(SGWAccountAcquisition sGWAccountAcquisition) {
        this.acquisition = sGWAccountAcquisition;
    }

    public void setAddress(SGWAddress sGWAddress) {
        this.address = sGWAddress;
    }

    public void setBillTo(String str) {
        this.billTo = str;
    }

    public void setBillingInfo(SGWBillingInfo sGWBillingInfo) {
        this.billingInfo = sGWBillingInfo;
    }

    public void setCcEmails(List<String> list) {
        this.ccEmails = list;
    }

    public void setCompany(String str) {
        this.company = str;
    }

    public void setCreatedOn(Date date) {
        this.createdOn = date;
    }

    public void setCustomFields(List<SGWCustomField> list) {
        this.customFields = list;
    }

    public void setDeletedOn(Date date) {
        this.deletedOn = date;
    }

    public void setEmail(String str) {
        this.email = str;
    }

    public void setExemptionCertificate(String str) {
        this.exemptionCertificate = str;
    }

    public void setFirstName(String str) {
        this.firstName = str;
    }

    public void setHostedLoginToken(String str) {
        this.hostedLoginToken = str;
    }

    public void setId(Long l11) {
        this.f73638id = l11;
    }

    public void setLastName(String str) {
        this.lastName = str;
    }

    public void setParentAccountId(Long l11) {
        this.parentAccountId = l11;
    }

    public void setPreferredLocale(String str) {
        this.preferredLocale = str;
    }

    public void setShippingAddresses(List<SGWAddress> list) {
        this.shippingAddresses = list;
    }

    public void setStatus(SGWAccountStatus sGWAccountStatus) {
        this.status = sGWAccountStatus;
    }

    public void setTaxExempt(Boolean bool) {
        this.taxExempt = bool;
    }

    public void setTransactionType(String str) {
        this.transactionType = str;
    }

    public void setUpdatedOn(Date date) {
        this.updatedOn = date;
    }

    public void setUsername(String str) {
        this.username = str;
    }

    public void setVatNumber(String str) {
        this.vatNumber = str;
    }
}
