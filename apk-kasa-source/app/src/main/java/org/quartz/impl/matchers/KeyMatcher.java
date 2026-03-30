package org.quartz.impl.matchers;

import org.quartz.Matcher;
import org.quartz.utils.Key;

/* JADX INFO: loaded from: classes8.dex */
public class KeyMatcher<T extends Key<?>> implements Matcher<T> {
    private static final long serialVersionUID = 1230009869074992437L;
    protected T compareTo;

    protected KeyMatcher(T t11) {
        this.compareTo = t11;
    }

    public static <U extends Key<?>> KeyMatcher<U> keyEquals(U u11) {
        return new KeyMatcher<>(u11);
    }

    @Override // org.quartz.Matcher
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        KeyMatcher keyMatcher = (KeyMatcher) obj;
        T t11 = this.compareTo;
        if (t11 == null) {
            if (keyMatcher.compareTo != null) {
                return false;
            }
        } else if (!t11.equals(keyMatcher.compareTo)) {
            return false;
        }
        return true;
    }

    public T getCompareToValue() {
        return this.compareTo;
    }

    @Override // org.quartz.Matcher
    public int hashCode() {
        T t11 = this.compareTo;
        return 31 + (t11 == null ? 0 : t11.hashCode());
    }

    @Override // org.quartz.Matcher
    public boolean isMatch(T t11) {
        return this.compareTo.equals(t11);
    }
}
