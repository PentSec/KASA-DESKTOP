package org.joda.time;

import io.netty.util.internal.StringUtil;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes8.dex */
public final class Partial extends org.joda.time.base.e implements Serializable {
    private static final long serialVersionUID = 12324121189002L;
    private final a iChronology;
    private transient org.joda.time.format.b[] iFormatter;
    private final DateTimeFieldType[] iTypes;
    private final int[] iValues;

    public Partial() {
        this((a) null);
    }

    @Override // org.joda.time.k
    public a getChronology() {
        return this.iChronology;
    }

    @Override // org.joda.time.base.e
    protected b getField(int i11, a aVar) {
        return this.iTypes[i11].getField(aVar);
    }

    @Override // org.joda.time.base.e, org.joda.time.k
    public DateTimeFieldType getFieldType(int i11) {
        return this.iTypes[i11];
    }

    @Override // org.joda.time.base.e
    public DateTimeFieldType[] getFieldTypes() {
        return (DateTimeFieldType[]) this.iTypes.clone();
    }

    public org.joda.time.format.b getFormatter() {
        org.joda.time.format.b[] bVarArr = this.iFormatter;
        if (bVarArr == null) {
            if (size() == 0) {
                return null;
            }
            bVarArr = new org.joda.time.format.b[2];
            try {
                ArrayList arrayList = new ArrayList(Arrays.asList(this.iTypes));
                bVarArr[0] = org.joda.time.format.i.j(arrayList, true, false);
                if (arrayList.size() == 0) {
                    bVarArr[1] = bVarArr[0];
                }
            } catch (IllegalArgumentException unused) {
            }
            this.iFormatter = bVarArr;
        }
        return bVarArr[0];
    }

    @Override // org.joda.time.k
    public int getValue(int i11) {
        return this.iValues[i11];
    }

    @Override // org.joda.time.base.e
    public int[] getValues() {
        return (int[]) this.iValues.clone();
    }

    public boolean isMatch(i iVar) {
        long jH = c.h(iVar);
        a aVarG = c.g(iVar);
        int i11 = 0;
        while (true) {
            DateTimeFieldType[] dateTimeFieldTypeArr = this.iTypes;
            if (i11 >= dateTimeFieldTypeArr.length) {
                return true;
            }
            if (dateTimeFieldTypeArr[i11].getField(aVarG).get(jH) != this.iValues[i11]) {
                return false;
            }
            i11++;
        }
    }

    public Partial minus(l lVar) {
        return withPeriodAdded(lVar, -1);
    }

    public Partial plus(l lVar) {
        return withPeriodAdded(lVar, 1);
    }

    public Property property(DateTimeFieldType dateTimeFieldType) {
        return new Property(this, indexOfSupported(dateTimeFieldType));
    }

    @Override // org.joda.time.k
    public int size() {
        return this.iTypes.length;
    }

    public String toString() {
        org.joda.time.format.b[] bVarArr = this.iFormatter;
        if (bVarArr == null) {
            getFormatter();
            bVarArr = this.iFormatter;
            if (bVarArr == null) {
                return toStringList();
            }
        }
        org.joda.time.format.b bVar = bVarArr[1];
        return bVar == null ? toStringList() : bVar.l(this);
    }

    public String toStringList() {
        int size = size();
        StringBuilder sb2 = new StringBuilder(size * 20);
        sb2.append('[');
        for (int i11 = 0; i11 < size; i11++) {
            if (i11 > 0) {
                sb2.append(StringUtil.COMMA);
                sb2.append(' ');
            }
            sb2.append(this.iTypes[i11].getName());
            sb2.append('=');
            sb2.append(this.iValues[i11]);
        }
        sb2.append(']');
        return sb2.toString();
    }

    public Partial with(DateTimeFieldType dateTimeFieldType, int i11) {
        int i12;
        int iCompareTo;
        if (dateTimeFieldType == null) {
            throw new IllegalArgumentException("The field type must not be null");
        }
        int iIndexOf = indexOf(dateTimeFieldType);
        if (iIndexOf != -1) {
            return i11 == getValue(iIndexOf) ? this : new Partial(this, getField(iIndexOf).set(this, iIndexOf, getValues(), i11));
        }
        int length = this.iTypes.length + 1;
        DateTimeFieldType[] dateTimeFieldTypeArr = new DateTimeFieldType[length];
        int[] iArr = new int[length];
        d field = dateTimeFieldType.getDurationType().getField(this.iChronology);
        if (field.isSupported()) {
            i12 = 0;
            while (true) {
                DateTimeFieldType[] dateTimeFieldTypeArr2 = this.iTypes;
                if (i12 >= dateTimeFieldTypeArr2.length) {
                    break;
                }
                DateTimeFieldType dateTimeFieldType2 = dateTimeFieldTypeArr2[i12];
                d field2 = dateTimeFieldType2.getDurationType().getField(this.iChronology);
                if (field2.isSupported() && ((iCompareTo = field.compareTo(field2)) > 0 || (iCompareTo == 0 && (dateTimeFieldType.getRangeDurationType() == null || (dateTimeFieldType2.getRangeDurationType() != null && dateTimeFieldType.getRangeDurationType().getField(this.iChronology).compareTo(dateTimeFieldType2.getRangeDurationType().getField(this.iChronology)) > 0))))) {
                    break;
                }
                i12++;
            }
        } else {
            i12 = 0;
        }
        System.arraycopy(this.iTypes, 0, dateTimeFieldTypeArr, 0, i12);
        System.arraycopy(this.iValues, 0, iArr, 0, i12);
        dateTimeFieldTypeArr[i12] = dateTimeFieldType;
        iArr[i12] = i11;
        int i13 = i12 + 1;
        int i14 = (length - i12) - 1;
        System.arraycopy(this.iTypes, i12, dateTimeFieldTypeArr, i13, i14);
        System.arraycopy(this.iValues, i12, iArr, i13, i14);
        Partial partial = new Partial(dateTimeFieldTypeArr, iArr, this.iChronology);
        this.iChronology.validate(partial, iArr);
        return partial;
    }

    public Partial withChronologyRetainFields(a aVar) {
        a aVarWithUTC = c.c(aVar).withUTC();
        if (aVarWithUTC == getChronology()) {
            return this;
        }
        Partial partial = new Partial(aVarWithUTC, this.iTypes, this.iValues);
        aVarWithUTC.validate(partial, this.iValues);
        return partial;
    }

    public Partial withField(DateTimeFieldType dateTimeFieldType, int i11) {
        int iIndexOfSupported = indexOfSupported(dateTimeFieldType);
        if (i11 == getValue(iIndexOfSupported)) {
            return this;
        }
        return new Partial(this, getField(iIndexOfSupported).set(this, iIndexOfSupported, getValues(), i11));
    }

    public Partial withFieldAddWrapped(DurationFieldType durationFieldType, int i11) {
        int iIndexOfSupported = indexOfSupported(durationFieldType);
        if (i11 == 0) {
            return this;
        }
        return new Partial(this, getField(iIndexOfSupported).addWrapPartial(this, iIndexOfSupported, getValues(), i11));
    }

    public Partial withFieldAdded(DurationFieldType durationFieldType, int i11) {
        int iIndexOfSupported = indexOfSupported(durationFieldType);
        if (i11 == 0) {
            return this;
        }
        return new Partial(this, getField(iIndexOfSupported).add(this, iIndexOfSupported, getValues(), i11));
    }

    public Partial withPeriodAdded(l lVar, int i11) {
        if (lVar == null || i11 == 0) {
            return this;
        }
        int[] values = getValues();
        for (int i12 = 0; i12 < lVar.size(); i12++) {
            int iIndexOf = indexOf(lVar.getFieldType(i12));
            if (iIndexOf >= 0) {
                values = getField(iIndexOf).add(this, iIndexOf, values, org.joda.time.field.e.h(lVar.getValue(i12), i11));
            }
        }
        return new Partial(this, values);
    }

    public Partial without(DateTimeFieldType dateTimeFieldType) {
        int iIndexOf = indexOf(dateTimeFieldType);
        if (iIndexOf == -1) {
            return this;
        }
        int size = size() - 1;
        DateTimeFieldType[] dateTimeFieldTypeArr = new DateTimeFieldType[size];
        int size2 = size() - 1;
        int[] iArr = new int[size2];
        System.arraycopy(this.iTypes, 0, dateTimeFieldTypeArr, 0, iIndexOf);
        int i11 = iIndexOf + 1;
        System.arraycopy(this.iTypes, i11, dateTimeFieldTypeArr, iIndexOf, size - iIndexOf);
        System.arraycopy(this.iValues, 0, iArr, 0, iIndexOf);
        System.arraycopy(this.iValues, i11, iArr, iIndexOf, size2 - iIndexOf);
        Partial partial = new Partial(this.iChronology, dateTimeFieldTypeArr, iArr);
        this.iChronology.validate(partial, iArr);
        return partial;
    }

    public Partial(a aVar) {
        this.iChronology = c.c(aVar).withUTC();
        this.iTypes = new DateTimeFieldType[0];
        this.iValues = new int[0];
    }

    public static class Property extends org.joda.time.field.a implements Serializable {
        private static final long serialVersionUID = 53278362873888L;
        private final int iFieldIndex;
        private final Partial iPartial;

        Property(Partial partial, int i11) {
            this.iPartial = partial;
            this.iFieldIndex = i11;
        }

        public Partial addToCopy(int i11) {
            return new Partial(this.iPartial, getField().add(this.iPartial, this.iFieldIndex, this.iPartial.getValues(), i11));
        }

        public Partial addWrapFieldToCopy(int i11) {
            return new Partial(this.iPartial, getField().addWrapField(this.iPartial, this.iFieldIndex, this.iPartial.getValues(), i11));
        }

        @Override // org.joda.time.field.a
        public int get() {
            return this.iPartial.getValue(this.iFieldIndex);
        }

        @Override // org.joda.time.field.a
        public b getField() {
            return this.iPartial.getField(this.iFieldIndex);
        }

        public Partial getPartial() {
            return this.iPartial;
        }

        @Override // org.joda.time.field.a
        protected k getReadablePartial() {
            return this.iPartial;
        }

        public Partial setCopy(int i11) {
            return new Partial(this.iPartial, getField().set(this.iPartial, this.iFieldIndex, this.iPartial.getValues(), i11));
        }

        public Partial withMaximumValue() {
            return setCopy(getMaximumValue());
        }

        public Partial withMinimumValue() {
            return setCopy(getMinimumValue());
        }

        public Partial setCopy(String str, Locale locale) {
            return new Partial(this.iPartial, getField().set(this.iPartial, this.iFieldIndex, this.iPartial.getValues(), str, locale));
        }

        public Partial setCopy(String str) {
            return setCopy(str, null);
        }
    }

    public Partial(DateTimeFieldType dateTimeFieldType, int i11) {
        this(dateTimeFieldType, i11, (a) null);
    }

    public boolean isMatch(k kVar) {
        if (kVar == null) {
            throw new IllegalArgumentException("The partial must not be null");
        }
        int i11 = 0;
        while (true) {
            DateTimeFieldType[] dateTimeFieldTypeArr = this.iTypes;
            if (i11 >= dateTimeFieldTypeArr.length) {
                return true;
            }
            if (kVar.get(dateTimeFieldTypeArr[i11]) != this.iValues[i11]) {
                return false;
            }
            i11++;
        }
    }

    public Partial(DateTimeFieldType dateTimeFieldType, int i11, a aVar) {
        a aVarWithUTC = c.c(aVar).withUTC();
        this.iChronology = aVarWithUTC;
        if (dateTimeFieldType != null) {
            this.iTypes = new DateTimeFieldType[]{dateTimeFieldType};
            int[] iArr = {i11};
            this.iValues = iArr;
            aVarWithUTC.validate(this, iArr);
            return;
        }
        throw new IllegalArgumentException("The field type must not be null");
    }

    public String toString(String str) {
        if (str == null) {
            return toString();
        }
        return org.joda.time.format.a.e(str).l(this);
    }

    public String toString(String str, Locale locale) {
        if (str == null) {
            return toString();
        }
        return org.joda.time.format.a.e(str).v(locale).l(this);
    }

    public Partial(DateTimeFieldType[] dateTimeFieldTypeArr, int[] iArr) {
        this(dateTimeFieldTypeArr, iArr, (a) null);
    }

    public Partial(DateTimeFieldType[] dateTimeFieldTypeArr, int[] iArr, a aVar) {
        a aVarWithUTC = c.c(aVar).withUTC();
        this.iChronology = aVarWithUTC;
        if (dateTimeFieldTypeArr == null) {
            throw new IllegalArgumentException("Types array must not be null");
        }
        if (iArr != null) {
            if (iArr.length == dateTimeFieldTypeArr.length) {
                if (dateTimeFieldTypeArr.length == 0) {
                    this.iTypes = dateTimeFieldTypeArr;
                    this.iValues = iArr;
                    return;
                }
                int i11 = 0;
                for (int i12 = 0; i12 < dateTimeFieldTypeArr.length; i12++) {
                    if (dateTimeFieldTypeArr[i12] == null) {
                        throw new IllegalArgumentException("Types array must not contain null: index " + i12);
                    }
                }
                d dVar = null;
                while (i11 < dateTimeFieldTypeArr.length) {
                    DateTimeFieldType dateTimeFieldType = dateTimeFieldTypeArr[i11];
                    d field = dateTimeFieldType.getDurationType().getField(this.iChronology);
                    if (i11 > 0) {
                        if (!field.isSupported()) {
                            if (dVar.isSupported()) {
                                throw new IllegalArgumentException("Types array must be in order largest-smallest: " + dateTimeFieldTypeArr[i11 - 1].getName() + " < " + dateTimeFieldType.getName());
                            }
                            throw new IllegalArgumentException("Types array must not contain duplicate unsupported: " + dateTimeFieldTypeArr[i11 - 1].getName() + " and " + dateTimeFieldType.getName());
                        }
                        int iCompareTo = dVar.compareTo(field);
                        if (iCompareTo < 0) {
                            throw new IllegalArgumentException("Types array must be in order largest-smallest: " + dateTimeFieldTypeArr[i11 - 1].getName() + " < " + dateTimeFieldType.getName());
                        }
                        if (iCompareTo != 0) {
                            continue;
                        } else if (dVar.equals(field)) {
                            int i13 = i11 - 1;
                            DurationFieldType rangeDurationType = dateTimeFieldTypeArr[i13].getRangeDurationType();
                            DurationFieldType rangeDurationType2 = dateTimeFieldType.getRangeDurationType();
                            if (rangeDurationType == null) {
                                if (rangeDurationType2 == null) {
                                    throw new IllegalArgumentException("Types array must not contain duplicate: " + dateTimeFieldTypeArr[i13].getName() + " and " + dateTimeFieldType.getName());
                                }
                            } else if (rangeDurationType2 != null) {
                                d field2 = rangeDurationType.getField(this.iChronology);
                                d field3 = rangeDurationType2.getField(this.iChronology);
                                if (field2.compareTo(field3) >= 0) {
                                    if (field2.compareTo(field3) == 0) {
                                        throw new IllegalArgumentException("Types array must not contain duplicate: " + dateTimeFieldTypeArr[i13].getName() + " and " + dateTimeFieldType.getName());
                                    }
                                } else {
                                    throw new IllegalArgumentException("Types array must be in order largest-smallest: " + dateTimeFieldTypeArr[i13].getName() + " < " + dateTimeFieldType.getName());
                                }
                            } else {
                                throw new IllegalArgumentException("Types array must be in order largest-smallest: " + dateTimeFieldTypeArr[i13].getName() + " < " + dateTimeFieldType.getName());
                            }
                        } else if (dVar.isSupported() && dVar.getType() != DurationFieldType.YEARS_TYPE) {
                            throw new IllegalArgumentException("Types array must be in order largest-smallest, for year-based fields, years is defined as being largest: " + dateTimeFieldTypeArr[i11 - 1].getName() + " < " + dateTimeFieldType.getName());
                        }
                    }
                    i11++;
                    dVar = field;
                }
                this.iTypes = (DateTimeFieldType[]) dateTimeFieldTypeArr.clone();
                aVarWithUTC.validate(this, iArr);
                this.iValues = (int[]) iArr.clone();
                return;
            }
            throw new IllegalArgumentException("Values array must be the same length as the types array");
        }
        throw new IllegalArgumentException("Values array must not be null");
    }

    public Partial(k kVar) {
        if (kVar != null) {
            this.iChronology = c.c(kVar.getChronology()).withUTC();
            this.iTypes = new DateTimeFieldType[kVar.size()];
            this.iValues = new int[kVar.size()];
            for (int i11 = 0; i11 < kVar.size(); i11++) {
                this.iTypes[i11] = kVar.getFieldType(i11);
                this.iValues[i11] = kVar.getValue(i11);
            }
            return;
        }
        throw new IllegalArgumentException("The partial must not be null");
    }

    Partial(Partial partial, int[] iArr) {
        this.iChronology = partial.iChronology;
        this.iTypes = partial.iTypes;
        this.iValues = iArr;
    }

    Partial(a aVar, DateTimeFieldType[] dateTimeFieldTypeArr, int[] iArr) {
        this.iChronology = aVar;
        this.iTypes = dateTimeFieldTypeArr;
        this.iValues = iArr;
    }
}
