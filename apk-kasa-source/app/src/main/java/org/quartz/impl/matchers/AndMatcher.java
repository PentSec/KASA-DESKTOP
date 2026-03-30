package org.quartz.impl.matchers;

import org.quartz.Matcher;
import org.quartz.utils.Key;

/* JADX INFO: loaded from: classes8.dex */
public class AndMatcher<T extends Key<?>> implements Matcher<T> {
    private static final long serialVersionUID = 4697276220890670941L;
    protected Matcher<T> leftOperand;
    protected Matcher<T> rightOperand;

    protected AndMatcher(Matcher<T> matcher, Matcher<T> matcher2) {
        if (matcher == null || matcher2 == null) {
            throw new IllegalArgumentException("Two non-null operands required!");
        }
        this.leftOperand = matcher;
        this.rightOperand = matcher2;
    }

    public static <U extends Key<?>> AndMatcher<U> and(Matcher<U> matcher, Matcher<U> matcher2) {
        return new AndMatcher<>(matcher, matcher2);
    }

    @Override // org.quartz.Matcher
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AndMatcher andMatcher = (AndMatcher) obj;
        Matcher<T> matcher = this.leftOperand;
        if (matcher == null) {
            if (andMatcher.leftOperand != null) {
                return false;
            }
        } else if (!matcher.equals(andMatcher.leftOperand)) {
            return false;
        }
        Matcher<T> matcher2 = this.rightOperand;
        if (matcher2 == null) {
            if (andMatcher.rightOperand != null) {
                return false;
            }
        } else if (!matcher2.equals(andMatcher.rightOperand)) {
            return false;
        }
        return true;
    }

    public Matcher<T> getLeftOperand() {
        return this.leftOperand;
    }

    public Matcher<T> getRightOperand() {
        return this.rightOperand;
    }

    @Override // org.quartz.Matcher
    public int hashCode() {
        Matcher<T> matcher = this.leftOperand;
        int iHashCode = ((matcher == null ? 0 : matcher.hashCode()) + 31) * 31;
        Matcher<T> matcher2 = this.rightOperand;
        return iHashCode + (matcher2 != null ? matcher2.hashCode() : 0);
    }

    @Override // org.quartz.Matcher
    public boolean isMatch(T t11) {
        return this.leftOperand.isMatch(t11) && this.rightOperand.isMatch(t11);
    }
}
