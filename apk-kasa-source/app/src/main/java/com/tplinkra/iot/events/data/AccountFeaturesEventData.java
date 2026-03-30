package com.tplinkra.iot.events.data;

import com.tplinkra.iot.events.model.accountfeatures.AccountFeature;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class AccountFeaturesEventData extends EventData {
    private List<AccountFeature> accountFeatures;

    public static final class Builder {
        private List<AccountFeature> accountFeatures;

        public Builder accountFeatures(List<AccountFeature> list) {
            this.accountFeatures = list;
            return this;
        }

        public AccountFeaturesEventData build() {
            AccountFeaturesEventData accountFeaturesEventData = new AccountFeaturesEventData();
            accountFeaturesEventData.accountFeatures = this.accountFeatures;
            return accountFeaturesEventData;
        }

        private Builder() {
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public List<AccountFeature> getAccountFeatures() {
        return this.accountFeatures;
    }

    public void setAccountFeatures(List<AccountFeature> list) {
        this.accountFeatures = list;
    }
}
