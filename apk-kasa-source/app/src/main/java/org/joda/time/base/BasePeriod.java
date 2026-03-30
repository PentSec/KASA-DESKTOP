package org.joda.time.base;

import java.io.Serializable;
import nk0.m;
import org.joda.time.Duration;
import org.joda.time.DurationFieldType;
import org.joda.time.MutablePeriod;
import org.joda.time.PeriodType;
import org.joda.time.chrono.ISOChronology;
import org.joda.time.h;
import org.joda.time.i;
import org.joda.time.k;
import org.joda.time.l;

/* JADX INFO: loaded from: classes8.dex */
public abstract class BasePeriod extends f implements Serializable {
    private static final l DUMMY_PERIOD = new a();
    private static final long serialVersionUID = -2110953284060001145L;
    private final PeriodType iType;
    private final int[] iValues;

    static class a extends f {
        a() {
        }

        @Override // org.joda.time.l
        public PeriodType getPeriodType() {
            return PeriodType.time();
        }

        @Override // org.joda.time.l
        public int getValue(int i11) {
            return 0;
        }
    }

    protected BasePeriod(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, PeriodType periodType) {
        this.iType = checkPeriodType(periodType);
        this.iValues = setPeriodInternal(i11, i12, i13, i14, i15, i16, i17, i18);
    }

    private void checkAndUpdate(DurationFieldType durationFieldType, int[] iArr, int i11) {
        int iIndexOf = indexOf(durationFieldType);
        if (iIndexOf != -1) {
            iArr[iIndexOf] = i11;
        } else {
            if (i11 == 0) {
                return;
            }
            throw new IllegalArgumentException("Period does not support field '" + durationFieldType.getName() + "'");
        }
    }

    private void setPeriodInternal(l lVar) {
        int[] iArr = new int[size()];
        int size = lVar.size();
        for (int i11 = 0; i11 < size; i11++) {
            checkAndUpdate(lVar.getFieldType(i11), iArr, lVar.getValue(i11));
        }
        setValues(iArr);
    }

    protected void addField(DurationFieldType durationFieldType, int i11) {
        addFieldInto(this.iValues, durationFieldType, i11);
    }

    protected void addFieldInto(int[] iArr, DurationFieldType durationFieldType, int i11) {
        int iIndexOf = indexOf(durationFieldType);
        if (iIndexOf != -1) {
            iArr[iIndexOf] = org.joda.time.field.e.d(iArr[iIndexOf], i11);
            return;
        }
        if (i11 != 0 || durationFieldType == null) {
            throw new IllegalArgumentException("Period does not support field '" + durationFieldType + "'");
        }
    }

    protected void addPeriod(l lVar) {
        if (lVar != null) {
            setValues(addPeriodInto(getValues(), lVar));
        }
    }

    protected int[] addPeriodInto(int[] iArr, l lVar) {
        int size = lVar.size();
        for (int i11 = 0; i11 < size; i11++) {
            DurationFieldType fieldType = lVar.getFieldType(i11);
            int value = lVar.getValue(i11);
            if (value != 0) {
                int iIndexOf = indexOf(fieldType);
                if (iIndexOf == -1) {
                    throw new IllegalArgumentException("Period does not support field '" + fieldType.getName() + "'");
                }
                iArr[iIndexOf] = org.joda.time.field.e.d(getValue(iIndexOf), value);
            }
        }
        return iArr;
    }

    protected PeriodType checkPeriodType(PeriodType periodType) {
        return org.joda.time.c.k(periodType);
    }

    @Override // org.joda.time.l
    public PeriodType getPeriodType() {
        return this.iType;
    }

    @Override // org.joda.time.l
    public int getValue(int i11) {
        return this.iValues[i11];
    }

    protected void mergePeriod(l lVar) {
        if (lVar != null) {
            setValues(mergePeriodInto(getValues(), lVar));
        }
    }

    protected int[] mergePeriodInto(int[] iArr, l lVar) {
        int size = lVar.size();
        for (int i11 = 0; i11 < size; i11++) {
            checkAndUpdate(lVar.getFieldType(i11), iArr, lVar.getValue(i11));
        }
        return iArr;
    }

    protected void setField(DurationFieldType durationFieldType, int i11) {
        setFieldInto(this.iValues, durationFieldType, i11);
    }

    protected void setFieldInto(int[] iArr, DurationFieldType durationFieldType, int i11) {
        int iIndexOf = indexOf(durationFieldType);
        if (iIndexOf != -1) {
            iArr[iIndexOf] = i11;
            return;
        }
        if (i11 != 0 || durationFieldType == null) {
            throw new IllegalArgumentException("Period does not support field '" + durationFieldType + "'");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setPeriod(l lVar) {
        if (lVar == null) {
            setValues(new int[size()]);
        } else {
            setPeriodInternal(lVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setValue(int i11, int i12) {
        this.iValues[i11] = i12;
    }

    protected void setValues(int[] iArr) {
        int[] iArr2 = this.iValues;
        System.arraycopy(iArr, 0, iArr2, 0, iArr2.length);
    }

    public Duration toDurationFrom(i iVar) {
        long jH = org.joda.time.c.h(iVar);
        return new Duration(jH, org.joda.time.c.g(iVar).add(this, jH, 1));
    }

    public Duration toDurationTo(i iVar) {
        long jH = org.joda.time.c.h(iVar);
        return new Duration(org.joda.time.c.g(iVar).add(this, jH, -1), jH);
    }

    protected void setPeriod(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        setValues(setPeriodInternal(i11, i12, i13, i14, i15, i16, i17, i18));
    }

    protected BasePeriod(long j11, long j12, PeriodType periodType, org.joda.time.a aVar) {
        PeriodType periodTypeCheckPeriodType = checkPeriodType(periodType);
        org.joda.time.a aVarC = org.joda.time.c.c(aVar);
        this.iType = periodTypeCheckPeriodType;
        this.iValues = aVarC.get(this, j11, j12);
    }

    private int[] setPeriodInternal(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        int[] iArr = new int[size()];
        checkAndUpdate(DurationFieldType.years(), iArr, i11);
        checkAndUpdate(DurationFieldType.months(), iArr, i12);
        checkAndUpdate(DurationFieldType.weeks(), iArr, i13);
        checkAndUpdate(DurationFieldType.days(), iArr, i14);
        checkAndUpdate(DurationFieldType.hours(), iArr, i15);
        checkAndUpdate(DurationFieldType.minutes(), iArr, i16);
        checkAndUpdate(DurationFieldType.seconds(), iArr, i17);
        checkAndUpdate(DurationFieldType.millis(), iArr, i18);
        return iArr;
    }

    protected BasePeriod(i iVar, i iVar2, PeriodType periodType) {
        PeriodType periodTypeCheckPeriodType = checkPeriodType(periodType);
        if (iVar == null && iVar2 == null) {
            this.iType = periodTypeCheckPeriodType;
            this.iValues = new int[size()];
            return;
        }
        long jH = org.joda.time.c.h(iVar);
        long jH2 = org.joda.time.c.h(iVar2);
        org.joda.time.a aVarI = org.joda.time.c.i(iVar, iVar2);
        this.iType = periodTypeCheckPeriodType;
        this.iValues = aVarI.get(this, jH, jH2);
    }

    protected BasePeriod(k kVar, k kVar2, PeriodType periodType) {
        if (kVar != null && kVar2 != null) {
            if ((kVar instanceof g) && (kVar2 instanceof g) && kVar.getClass() == kVar2.getClass()) {
                PeriodType periodTypeCheckPeriodType = checkPeriodType(periodType);
                long localMillis = ((g) kVar).getLocalMillis();
                long localMillis2 = ((g) kVar2).getLocalMillis();
                org.joda.time.a aVarC = org.joda.time.c.c(kVar.getChronology());
                this.iType = periodTypeCheckPeriodType;
                this.iValues = aVarC.get(this, localMillis, localMillis2);
                return;
            }
            if (kVar.size() == kVar2.size()) {
                int size = kVar.size();
                for (int i11 = 0; i11 < size; i11++) {
                    if (kVar.getFieldType(i11) != kVar2.getFieldType(i11)) {
                        throw new IllegalArgumentException("ReadablePartial objects must have the same set of fields");
                    }
                }
                if (org.joda.time.c.n(kVar)) {
                    this.iType = checkPeriodType(periodType);
                    org.joda.time.a aVarWithUTC = org.joda.time.c.c(kVar.getChronology()).withUTC();
                    this.iValues = aVarWithUTC.get(this, aVarWithUTC.set(kVar, 0L), aVarWithUTC.set(kVar2, 0L));
                    return;
                }
                throw new IllegalArgumentException("ReadablePartial objects must be contiguous");
            }
            throw new IllegalArgumentException("ReadablePartial objects must have the same set of fields");
        }
        throw new IllegalArgumentException("ReadablePartial objects must not be null");
    }

    protected BasePeriod(i iVar, h hVar, PeriodType periodType) {
        PeriodType periodTypeCheckPeriodType = checkPeriodType(periodType);
        long jH = org.joda.time.c.h(iVar);
        long jE = org.joda.time.field.e.e(jH, org.joda.time.c.f(hVar));
        org.joda.time.a aVarG = org.joda.time.c.g(iVar);
        this.iType = periodTypeCheckPeriodType;
        this.iValues = aVarG.get(this, jH, jE);
    }

    protected BasePeriod(h hVar, i iVar, PeriodType periodType) {
        PeriodType periodTypeCheckPeriodType = checkPeriodType(periodType);
        long jF = org.joda.time.c.f(hVar);
        long jH = org.joda.time.c.h(iVar);
        long jL = org.joda.time.field.e.l(jH, jF);
        org.joda.time.a aVarG = org.joda.time.c.g(iVar);
        this.iType = periodTypeCheckPeriodType;
        this.iValues = aVarG.get(this, jL, jH);
    }

    protected BasePeriod(long j11) {
        this.iType = PeriodType.standard();
        int[] iArr = ISOChronology.getInstanceUTC().get(DUMMY_PERIOD, j11);
        int[] iArr2 = new int[8];
        this.iValues = iArr2;
        System.arraycopy(iArr, 0, iArr2, 4, 4);
    }

    protected BasePeriod(long j11, PeriodType periodType, org.joda.time.a aVar) {
        PeriodType periodTypeCheckPeriodType = checkPeriodType(periodType);
        org.joda.time.a aVarC = org.joda.time.c.c(aVar);
        this.iType = periodTypeCheckPeriodType;
        this.iValues = aVarC.get(this, j11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected BasePeriod(Object obj, PeriodType periodType, org.joda.time.a aVar) {
        m mVarF = nk0.d.b().f(obj);
        PeriodType periodTypeCheckPeriodType = checkPeriodType(periodType == null ? mVarF.h(obj) : periodType);
        this.iType = periodTypeCheckPeriodType;
        if (this instanceof org.joda.time.f) {
            this.iValues = new int[size()];
            mVarF.d((org.joda.time.f) this, obj, org.joda.time.c.c(aVar));
        } else {
            this.iValues = new MutablePeriod(obj, periodTypeCheckPeriodType, aVar).getValues();
        }
    }

    protected BasePeriod(int[] iArr, PeriodType periodType) {
        this.iType = periodType;
        this.iValues = iArr;
    }
}
