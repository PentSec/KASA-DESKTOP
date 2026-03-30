package org.joda.time;

/* JADX INFO: compiled from: ReadablePartial.java */
/* JADX INFO: loaded from: classes8.dex */
public interface k extends Comparable<k> {
    int get(DateTimeFieldType dateTimeFieldType);

    a getChronology();

    b getField(int i11);

    DateTimeFieldType getFieldType(int i11);

    int getValue(int i11);

    boolean isSupported(DateTimeFieldType dateTimeFieldType);

    int size();
}
