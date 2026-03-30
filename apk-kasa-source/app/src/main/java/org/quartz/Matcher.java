package org.quartz;

import java.io.Serializable;
import org.quartz.utils.Key;

/* JADX INFO: loaded from: classes8.dex */
public interface Matcher<T extends Key<?>> extends Serializable {
    boolean equals(Object obj);

    int hashCode();

    boolean isMatch(T t11);
}
