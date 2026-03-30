package org.joda.time.field;

import java.io.Serializable;
import java.util.HashMap;
import org.joda.time.DurationFieldType;

/* JADX INFO: loaded from: classes8.dex */
public final class UnsupportedDurationField extends org.joda.time.d implements Serializable {
    private static HashMap<DurationFieldType, UnsupportedDurationField> cCache = null;
    private static final long serialVersionUID = -6390301302770925357L;
    private final DurationFieldType iType;

    private UnsupportedDurationField(DurationFieldType durationFieldType) {
        this.iType = durationFieldType;
    }

    public static synchronized UnsupportedDurationField getInstance(DurationFieldType durationFieldType) {
        UnsupportedDurationField unsupportedDurationField;
        HashMap<DurationFieldType, UnsupportedDurationField> map = cCache;
        if (map == null) {
            cCache = new HashMap<>(7);
            unsupportedDurationField = null;
        } else {
            unsupportedDurationField = map.get(durationFieldType);
        }
        if (unsupportedDurationField == null) {
            unsupportedDurationField = new UnsupportedDurationField(durationFieldType);
            cCache.put(durationFieldType, unsupportedDurationField);
        }
        return unsupportedDurationField;
    }

    private Object readResolve() {
        return getInstance(this.iType);
    }

    private UnsupportedOperationException unsupported() {
        return new UnsupportedOperationException(this.iType + " field is unsupported");
    }

    @Override // org.joda.time.d
    public long add(long j11, int i11) {
        throw unsupported();
    }

    @Override // java.lang.Comparable
    public int compareTo(org.joda.time.d dVar) {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UnsupportedDurationField)) {
            return false;
        }
        UnsupportedDurationField unsupportedDurationField = (UnsupportedDurationField) obj;
        return unsupportedDurationField.getName() == null ? getName() == null : unsupportedDurationField.getName().equals(getName());
    }

    @Override // org.joda.time.d
    public int getDifference(long j11, long j12) {
        throw unsupported();
    }

    @Override // org.joda.time.d
    public long getDifferenceAsLong(long j11, long j12) {
        throw unsupported();
    }

    @Override // org.joda.time.d
    public long getMillis(int i11) {
        throw unsupported();
    }

    @Override // org.joda.time.d
    public String getName() {
        return this.iType.getName();
    }

    @Override // org.joda.time.d
    public final DurationFieldType getType() {
        return this.iType;
    }

    @Override // org.joda.time.d
    public long getUnitMillis() {
        return 0L;
    }

    @Override // org.joda.time.d
    public int getValue(long j11) {
        throw unsupported();
    }

    @Override // org.joda.time.d
    public long getValueAsLong(long j11) {
        throw unsupported();
    }

    public int hashCode() {
        return getName().hashCode();
    }

    @Override // org.joda.time.d
    public boolean isPrecise() {
        return true;
    }

    @Override // org.joda.time.d
    public boolean isSupported() {
        return false;
    }

    @Override // org.joda.time.d
    public String toString() {
        return "UnsupportedDurationField[" + getName() + ']';
    }

    @Override // org.joda.time.d
    public long add(long j11, long j12) {
        throw unsupported();
    }

    @Override // org.joda.time.d
    public long getMillis(long j11) {
        throw unsupported();
    }

    @Override // org.joda.time.d
    public int getValue(long j11, long j12) {
        throw unsupported();
    }

    @Override // org.joda.time.d
    public long getValueAsLong(long j11, long j12) {
        throw unsupported();
    }

    @Override // org.joda.time.d
    public long getMillis(int i11, long j11) {
        throw unsupported();
    }

    @Override // org.joda.time.d
    public long getMillis(long j11, long j12) {
        throw unsupported();
    }
}
