package org.quartz;

import java.io.Serializable;

/* JADX INFO: loaded from: classes8.dex */
public interface Calendar extends Serializable, Cloneable {
    public static final int MONTH = 0;

    Object clone();

    Calendar getBaseCalendar();

    String getDescription();

    long getNextIncludedTime(long j11);

    boolean isTimeIncluded(long j11);

    void setBaseCalendar(Calendar calendar);

    void setDescription(String str);
}
