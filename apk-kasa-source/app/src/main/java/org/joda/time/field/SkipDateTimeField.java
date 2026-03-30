package org.joda.time.field;

import org.joda.time.DateTimeFieldType;
import org.joda.time.IllegalFieldValueException;

/* JADX INFO: loaded from: classes8.dex */
public final class SkipDateTimeField extends DelegatedDateTimeField {
    private static final long serialVersionUID = -8869148464118507846L;
    private final org.joda.time.a iChronology;
    private transient int iMinValue;
    private final int iSkip;

    public SkipDateTimeField(org.joda.time.a aVar, org.joda.time.b bVar) {
        this(aVar, bVar, 0);
    }

    private Object readResolve() {
        return getType().getField(this.iChronology);
    }

    @Override // org.joda.time.field.DelegatedDateTimeField, org.joda.time.b
    public int get(long j11) {
        int i11 = super.get(j11);
        return i11 <= this.iSkip ? i11 - 1 : i11;
    }

    @Override // org.joda.time.field.DelegatedDateTimeField, org.joda.time.b
    public int getMinimumValue() {
        return this.iMinValue;
    }

    @Override // org.joda.time.field.DelegatedDateTimeField, org.joda.time.b
    public long set(long j11, int i11) {
        e.n(this, i11, this.iMinValue, getMaximumValue());
        int i12 = this.iSkip;
        if (i11 <= i12) {
            if (i11 == i12) {
                throw new IllegalFieldValueException(DateTimeFieldType.year(), Integer.valueOf(i11), (Number) null, (Number) null);
            }
            i11++;
        }
        return super.set(j11, i11);
    }

    public SkipDateTimeField(org.joda.time.a aVar, org.joda.time.b bVar, int i11) {
        super(bVar);
        this.iChronology = aVar;
        int minimumValue = super.getMinimumValue();
        if (minimumValue < i11) {
            this.iMinValue = minimumValue - 1;
        } else if (minimumValue == i11) {
            this.iMinValue = i11 + 1;
        } else {
            this.iMinValue = minimumValue;
        }
        this.iSkip = i11;
    }
}
