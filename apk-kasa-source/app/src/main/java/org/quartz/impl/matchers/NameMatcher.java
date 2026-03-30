package org.quartz.impl.matchers;

import org.quartz.JobKey;
import org.quartz.TriggerKey;
import org.quartz.impl.matchers.StringMatcher;
import org.quartz.utils.Key;

/* JADX INFO: loaded from: classes8.dex */
public class NameMatcher<T extends Key<?>> extends StringMatcher<T> {
    private static final long serialVersionUID = -33104959459613480L;

    protected NameMatcher(String str, StringMatcher.StringOperatorName stringOperatorName) {
        super(str, stringOperatorName);
    }

    public static NameMatcher<JobKey> jobNameContains(String str) {
        return nameContains(str);
    }

    public static NameMatcher<JobKey> jobNameEndsWith(String str) {
        return nameEndsWith(str);
    }

    public static NameMatcher<JobKey> jobNameEquals(String str) {
        return nameEquals(str);
    }

    public static NameMatcher<JobKey> jobNameStartsWith(String str) {
        return nameStartsWith(str);
    }

    public static <U extends Key<?>> NameMatcher<U> nameContains(String str) {
        return new NameMatcher<>(str, StringMatcher.StringOperatorName.CONTAINS);
    }

    public static <U extends Key<?>> NameMatcher<U> nameEndsWith(String str) {
        return new NameMatcher<>(str, StringMatcher.StringOperatorName.ENDS_WITH);
    }

    public static <T extends Key<?>> NameMatcher<T> nameEquals(String str) {
        return new NameMatcher<>(str, StringMatcher.StringOperatorName.EQUALS);
    }

    public static <U extends Key<?>> NameMatcher<U> nameStartsWith(String str) {
        return new NameMatcher<>(str, StringMatcher.StringOperatorName.STARTS_WITH);
    }

    public static NameMatcher<TriggerKey> triggerNameContains(String str) {
        return nameContains(str);
    }

    public static NameMatcher<TriggerKey> triggerNameEndsWith(String str) {
        return nameEndsWith(str);
    }

    public static NameMatcher<TriggerKey> triggerNameEquals(String str) {
        return nameEquals(str);
    }

    public static NameMatcher<TriggerKey> triggerNameStartsWith(String str) {
        return nameStartsWith(str);
    }

    @Override // org.quartz.impl.matchers.StringMatcher
    protected String getValue(T t11) {
        return t11.getName();
    }
}
