package org.joda.time;

/* JADX INFO: compiled from: ReadableInterval.java */
/* JADX INFO: loaded from: classes8.dex */
public interface j {
    a getChronology();

    DateTime getEnd();

    long getEndMillis();

    DateTime getStart();

    long getStartMillis();

    long toDurationMillis();

    Period toPeriod(PeriodType periodType);
}
