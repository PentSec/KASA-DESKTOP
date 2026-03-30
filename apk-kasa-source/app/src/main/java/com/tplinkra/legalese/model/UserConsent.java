package com.tplinkra.legalese.model;

import com.tplinkra.common.utils.Utils;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class UserConsent {
    private Long accountId;
    private List<ConsentEntry> consentEntries;
    private Date createdOn;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f73263id;
    private Date updatedOn;

    public static final class Builder {
        private Long accountId;
        private List<ConsentEntry> consentEntry;
        private Date createdOn;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private String f73264id;
        private Date updatedOn;

        public static Builder anUserConsent() {
            return new Builder();
        }

        public Builder accountId(Long l11) {
            this.accountId = l11;
            return this;
        }

        public UserConsent build() {
            UserConsent userConsent = new UserConsent();
            userConsent.setAccountId(this.accountId);
            userConsent.setId(this.f73264id);
            userConsent.setConsentEntries(this.consentEntry);
            userConsent.setCreatedOn(this.createdOn);
            userConsent.setUpdatedOn(this.updatedOn);
            return userConsent;
        }

        public Builder consentEntry(List<ConsentEntry> list) {
            this.consentEntry = list;
            return this;
        }

        public Builder createdOn(Date date) {
            this.createdOn = date;
            return this;
        }

        public Builder id(String str) {
            this.f73264id = str;
            return this;
        }

        public Builder updatedOn(Date date) {
            this.updatedOn = date;
            return this;
        }

        private Builder() {
        }

        public Builder consentEntry(ConsentEntry consentEntry) {
            if (this.consentEntry == null) {
                this.consentEntry = new ArrayList();
            }
            if (this.consentEntry.contains(consentEntry)) {
                return this;
            }
            this.consentEntry.add(consentEntry);
            return this;
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof UserConsent)) {
            return false;
        }
        UserConsent userConsent = (UserConsent) obj;
        try {
            Utils.f(this.accountId, userConsent.accountId, "userConsent.accountId");
            Utils.h(this.f73263id, userConsent.f73263id, "userConsent.id");
            Utils.i(this.consentEntries, userConsent.consentEntries, "userConsent.consentEntries");
            return true;
        } catch (RuntimeException unused) {
            return false;
        }
    }

    public Long getAccountId() {
        return this.accountId;
    }

    public List<ConsentEntry> getConsentEntries() {
        return this.consentEntries;
    }

    public Date getCreatedOn() {
        return this.createdOn;
    }

    public String getId() {
        return this.f73263id;
    }

    public Date getUpdatedOn() {
        return this.updatedOn;
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }

    public void setConsentEntries(List<ConsentEntry> list) {
        this.consentEntries = list;
    }

    public void setCreatedOn(Date date) {
        this.createdOn = date;
    }

    public void setId(String str) {
        this.f73263id = str;
    }

    public void setUpdatedOn(Date date) {
        this.updatedOn = date;
    }
}
