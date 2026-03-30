package com.tplinkra.iot.events.model.accountfeatures;

/* JADX INFO: loaded from: classes7.dex */
public class AccountFeature {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f72901id;
    private String params;
    private String source;

    public static final class Builder {

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private String f72902id;
        private String params;
        private String source;

        public AccountFeature build() {
            AccountFeature accountFeature = new AccountFeature();
            accountFeature.f72901id = this.f72902id;
            accountFeature.params = this.params;
            accountFeature.source = this.source;
            return accountFeature;
        }

        public Builder id(String str) {
            this.f72902id = str;
            return this;
        }

        public Builder params(String str) {
            this.params = str;
            return this;
        }

        public Builder source(String str) {
            this.source = str;
            return this;
        }

        private Builder() {
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getId() {
        return this.f72901id;
    }

    public String getParams() {
        return this.params;
    }

    public String getSource() {
        return this.source;
    }

    public void setId(String str) {
        this.f72901id = str;
    }

    public void setParams(String str) {
        this.params = str;
    }

    public void setSource(String str) {
        this.source = str;
    }
}
