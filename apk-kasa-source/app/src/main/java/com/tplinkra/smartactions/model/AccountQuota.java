package com.tplinkra.smartactions.model;

import com.google.gson.JsonParseException;
import com.google.gson.f;
import com.google.gson.g;
import com.google.gson.h;
import com.tplinkra.common.utils.Utils;
import java.lang.reflect.Type;
import z3.b;

/* JADX INFO: loaded from: classes7.dex */
@b(AccountQuotaDeserializer.class)
public class AccountQuota {
    private Long accountId;
    private Long createOn;
    private String key;
    private Long quota;
    private Long updateOn;

    public static final class AccountQuotaBuilder {
        private Long accountId;
        private Long createOn;
        private String key;
        private Long quota;
        private Long updateOn;

        public AccountQuotaBuilder accountId(Long l11) {
            this.accountId = l11;
            return this;
        }

        public AccountQuota build() {
            AccountQuota accountQuota = new AccountQuota();
            accountQuota.setAccountId(this.accountId);
            accountQuota.setKey(this.key);
            accountQuota.setQuota(this.quota);
            accountQuota.setUpdateOn(this.updateOn);
            accountQuota.setCreateOn(this.createOn);
            return accountQuota;
        }

        public AccountQuotaBuilder createOn(Long l11) {
            this.createOn = l11;
            return this;
        }

        public AccountQuotaBuilder key(String str) {
            this.key = str;
            return this;
        }

        public AccountQuotaBuilder quota(Long l11) {
            this.quota = l11;
            return this;
        }

        public AccountQuotaBuilder updateOn(Long l11) {
            this.updateOn = l11;
            return this;
        }

        private AccountQuotaBuilder() {
        }
    }

    public static final class AccountQuotaDeserializer implements g<AccountQuota> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.google.gson.g
        public AccountQuota deserialize(h hVar, Type type, f fVar) throws JsonParseException {
            AccountQuota accountQuota = new AccountQuota();
            accountQuota.setAccountId(Utils.V(hVar.f(), "accountId"));
            accountQuota.setKey(Utils.W(hVar.f(), "key"));
            accountQuota.setQuota(Utils.V(hVar.f(), "quota"));
            accountQuota.setCreateOn(Utils.V(hVar.f(), "createOn"));
            accountQuota.setUpdateOn(Utils.V(hVar.f(), "updateOn"));
            return accountQuota;
        }
    }

    public static AccountQuotaBuilder builder() {
        return new AccountQuotaBuilder();
    }

    public Long getAccountId() {
        return this.accountId;
    }

    public Long getCreateOn() {
        return this.createOn;
    }

    public String getKey() {
        return this.key;
    }

    public Long getQuota() {
        return this.quota;
    }

    public Long getUpdateOn() {
        return this.updateOn;
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }

    public void setCreateOn(Long l11) {
        this.createOn = l11;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setQuota(Long l11) {
        this.quota = l11;
    }

    public void setUpdateOn(Long l11) {
        this.updateOn = l11;
    }
}
