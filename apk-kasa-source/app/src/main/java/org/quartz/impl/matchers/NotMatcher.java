package org.quartz.impl.matchers;

import org.quartz.Matcher;
import org.quartz.utils.Key;

/* JADX INFO: loaded from: classes8.dex */
public class NotMatcher<T extends Key<?>> implements Matcher<T> {
    private static final long serialVersionUID = -2856769076151741391L;
    protected Matcher<T> operand;

    protected NotMatcher(Matcher<T> matcher) {
        if (matcher == null) {
            throw new IllegalArgumentException("Non-null operand required!");
        }
        this.operand = matcher;
    }

    public static <U extends Key<?>> NotMatcher<U> not(Matcher<U> matcher) {
        return new NotMatcher<>(matcher);
    }

    @Override // org.quartz.Matcher
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        NotMatcher notMatcher = (NotMatcher) obj;
        Matcher<T> matcher = this.operand;
        if (matcher == null) {
            if (notMatcher.operand != null) {
                return false;
            }
        } else if (!matcher.equals(notMatcher.operand)) {
            return false;
        }
        return true;
    }

    public Matcher<T> getOperand() {
        return this.operand;
    }

    @Override // org.quartz.Matcher
    public int hashCode() {
        Matcher<T> matcher = this.operand;
        return 31 + (matcher == null ? 0 : matcher.hashCode());
    }

    @Override // org.quartz.Matcher
    public boolean isMatch(T t11) {
        return !this.operand.isMatch(t11);
    }
}
