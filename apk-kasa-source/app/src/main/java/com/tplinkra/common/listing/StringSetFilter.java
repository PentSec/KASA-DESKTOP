package com.tplinkra.common.listing;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class StringSetFilter extends AbstractFilter {
    public static final String FILTER_TYPE = "stringSet";

    /* JADX INFO: renamed from: in, reason: collision with root package name */
    private Set<String> f72428in;
    private Set<String> notIn;

    public static Builder builder() {
        return new Builder();
    }

    @Override // com.tplinkra.common.listing.Filter
    public String getFilterType() {
        return FILTER_TYPE;
    }

    public Set<String> getIn() {
        return this.f72428in;
    }

    public Set<String> getNotIn() {
        return this.notIn;
    }

    public void setIn(Set<String> set) {
        this.f72428in = set;
    }

    public void setNotIn(Set<String> set) {
        this.notIn = set;
    }

    public static class Builder {

        /* JADX INFO: renamed from: in, reason: collision with root package name */
        private Set<String> f72429in;
        private String key;
        private Set<String> notIn;

        public StringSetFilter build() {
            StringSetFilter stringSetFilter = new StringSetFilter();
            stringSetFilter.setKey(this.key);
            stringSetFilter.setIn(this.f72429in);
            stringSetFilter.setNotIn(this.notIn);
            return stringSetFilter;
        }

        public Builder in(String str) {
            if (this.f72429in == null) {
                this.f72429in = new HashSet();
            }
            this.f72429in.add(str);
            return this;
        }

        public Builder key(String str) {
            this.key = str;
            return this;
        }

        public Builder notIn(String str) {
            if (this.notIn == null) {
                this.notIn = new HashSet();
            }
            this.notIn.add(str);
            return this;
        }

        public Builder in(Set<String> set) {
            this.f72429in = set;
            return this;
        }
    }
}
