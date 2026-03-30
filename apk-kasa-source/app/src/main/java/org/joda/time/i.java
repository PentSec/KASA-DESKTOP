package org.joda.time;

/* JADX INFO: compiled from: ReadableInstant.java */
/* JADX INFO: loaded from: classes8.dex */
public interface i extends Comparable<i> {
    int get(DateTimeFieldType dateTimeFieldType);

    a getChronology();

    long getMillis();

    boolean isBefore(i iVar);

    Instant toInstant();
}
