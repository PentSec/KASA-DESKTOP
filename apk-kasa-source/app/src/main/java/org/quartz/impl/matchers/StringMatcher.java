package org.quartz.impl.matchers;

import org.quartz.Matcher;
import org.quartz.utils.Key;

/* JADX INFO: loaded from: classes8.dex */
public abstract class StringMatcher<T extends Key<?>> implements Matcher<T> {
    private static final long serialVersionUID = -2757924162611145836L;
    protected String compareTo;
    protected StringOperatorName compareWith;

    public enum StringOperatorName {
        EQUALS { // from class: org.quartz.impl.matchers.StringMatcher.StringOperatorName.1
            @Override // org.quartz.impl.matchers.StringMatcher.StringOperatorName
            public boolean evaluate(String str, String str2) {
                return str.equals(str2);
            }
        },
        STARTS_WITH { // from class: org.quartz.impl.matchers.StringMatcher.StringOperatorName.2
            @Override // org.quartz.impl.matchers.StringMatcher.StringOperatorName
            public boolean evaluate(String str, String str2) {
                return str.startsWith(str2);
            }
        },
        ENDS_WITH { // from class: org.quartz.impl.matchers.StringMatcher.StringOperatorName.3
            @Override // org.quartz.impl.matchers.StringMatcher.StringOperatorName
            public boolean evaluate(String str, String str2) {
                return str.endsWith(str2);
            }
        },
        CONTAINS { // from class: org.quartz.impl.matchers.StringMatcher.StringOperatorName.4
            @Override // org.quartz.impl.matchers.StringMatcher.StringOperatorName
            public boolean evaluate(String str, String str2) {
                return str.contains(str2);
            }
        },
        ANYTHING { // from class: org.quartz.impl.matchers.StringMatcher.StringOperatorName.5
            @Override // org.quartz.impl.matchers.StringMatcher.StringOperatorName
            public boolean evaluate(String str, String str2) {
                return true;
            }
        };

        public abstract boolean evaluate(String str, String str2);
    }

    protected StringMatcher(String str, StringOperatorName stringOperatorName) {
        if (str == null) {
            throw new IllegalArgumentException("CompareTo value cannot be null!");
        }
        if (stringOperatorName == null) {
            throw new IllegalArgumentException("CompareWith operator cannot be null!");
        }
        this.compareTo = str;
        this.compareWith = stringOperatorName;
    }

    @Override // org.quartz.Matcher
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        StringMatcher stringMatcher = (StringMatcher) obj;
        String str = this.compareTo;
        if (str == null) {
            if (stringMatcher.compareTo != null) {
                return false;
            }
        } else if (!str.equals(stringMatcher.compareTo)) {
            return false;
        }
        StringOperatorName stringOperatorName = this.compareWith;
        if (stringOperatorName == null) {
            if (stringMatcher.compareWith != null) {
                return false;
            }
        } else if (!stringOperatorName.equals(stringMatcher.compareWith)) {
            return false;
        }
        return true;
    }

    public String getCompareToValue() {
        return this.compareTo;
    }

    public StringOperatorName getCompareWithOperator() {
        return this.compareWith;
    }

    protected abstract String getValue(T t11);

    @Override // org.quartz.Matcher
    public int hashCode() {
        String str = this.compareTo;
        int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
        StringOperatorName stringOperatorName = this.compareWith;
        return iHashCode + (stringOperatorName != null ? stringOperatorName.hashCode() : 0);
    }

    @Override // org.quartz.Matcher
    public boolean isMatch(T t11) {
        return this.compareWith.evaluate(getValue(t11), this.compareTo);
    }
}
