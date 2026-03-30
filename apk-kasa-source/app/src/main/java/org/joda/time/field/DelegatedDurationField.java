package org.joda.time.field;

import java.io.Serializable;
import org.joda.time.DurationFieldType;

/* JADX INFO: loaded from: classes8.dex */
public class DelegatedDurationField extends org.joda.time.d implements Serializable {
    private static final long serialVersionUID = -5576443481242007829L;
    private final org.joda.time.d iField;
    private final DurationFieldType iType;

    protected DelegatedDurationField(org.joda.time.d dVar) {
        this(dVar, null);
    }

    @Override // org.joda.time.d
    public long add(long j11, int i11) {
        return this.iField.add(j11, i11);
    }

    public boolean equals(Object obj) {
        if (obj instanceof DelegatedDurationField) {
            return this.iField.equals(((DelegatedDurationField) obj).iField);
        }
        return false;
    }

    @Override // org.joda.time.d
    public int getDifference(long j11, long j12) {
        return this.iField.getDifference(j11, j12);
    }

    @Override // org.joda.time.d
    public long getDifferenceAsLong(long j11, long j12) {
        return this.iField.getDifferenceAsLong(j11, j12);
    }

    @Override // org.joda.time.d
    public long getMillis(int i11) {
        return this.iField.getMillis(i11);
    }

    @Override // org.joda.time.d
    public String getName() {
        return this.iType.getName();
    }

    @Override // org.joda.time.d
    public DurationFieldType getType() {
        return this.iType;
    }

    @Override // org.joda.time.d
    public long getUnitMillis() {
        return this.iField.getUnitMillis();
    }

    @Override // org.joda.time.d
    public int getValue(long j11) {
        return this.iField.getValue(j11);
    }

    @Override // org.joda.time.d
    public long getValueAsLong(long j11) {
        return this.iField.getValueAsLong(j11);
    }

    public final org.joda.time.d getWrappedField() {
        return this.iField;
    }

    public int hashCode() {
        return this.iField.hashCode() ^ this.iType.hashCode();
    }

    @Override // org.joda.time.d
    public boolean isPrecise() {
        return this.iField.isPrecise();
    }

    @Override // org.joda.time.d
    public boolean isSupported() {
        return this.iField.isSupported();
    }

    @Override // org.joda.time.d
    public String toString() {
        if (this.iType == null) {
            return this.iField.toString();
        }
        return "DurationField[" + this.iType + ']';
    }

    protected DelegatedDurationField(org.joda.time.d dVar, DurationFieldType durationFieldType) {
        if (dVar == null) {
            throw new IllegalArgumentException("The field must not be null");
        }
        this.iField = dVar;
        this.iType = durationFieldType == null ? dVar.getType() : durationFieldType;
    }

    @Override // org.joda.time.d
    public long add(long j11, long j12) {
        return this.iField.add(j11, j12);
    }

    @Override // java.lang.Comparable
    public int compareTo(org.joda.time.d dVar) {
        return this.iField.compareTo(dVar);
    }

    @Override // org.joda.time.d
    public long getMillis(long j11) {
        return this.iField.getMillis(j11);
    }

    @Override // org.joda.time.d
    public int getValue(long j11, long j12) {
        return this.iField.getValue(j11, j12);
    }

    @Override // org.joda.time.d
    public long getValueAsLong(long j11, long j12) {
        return this.iField.getValueAsLong(j11, j12);
    }

    @Override // org.joda.time.d
    public long getMillis(int i11, long j11) {
        return this.iField.getMillis(i11, j11);
    }

    @Override // org.joda.time.d
    public long getMillis(long j11, long j12) {
        return this.iField.getMillis(j11, j12);
    }
}
