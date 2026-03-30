package org.joda.time.base;

import java.io.Serializable;
import java.util.Locale;
import nk0.l;

/* JADX INFO: loaded from: classes8.dex */
public abstract class BasePartial extends e implements Serializable {
    private static final long serialVersionUID = 2353678632973660L;
    private final org.joda.time.a iChronology;
    private final int[] iValues;

    protected BasePartial() {
        this(org.joda.time.c.b(), (org.joda.time.a) null);
    }

    @Override // org.joda.time.k
    public org.joda.time.a getChronology() {
        return this.iChronology;
    }

    @Override // org.joda.time.k
    public int getValue(int i11) {
        return this.iValues[i11];
    }

    @Override // org.joda.time.base.e
    public int[] getValues() {
        return (int[]) this.iValues.clone();
    }

    protected void setValue(int i11, int i12) {
        int[] iArr = getField(i11).set(this, i11, this.iValues, i12);
        int[] iArr2 = this.iValues;
        System.arraycopy(iArr, 0, iArr2, 0, iArr2.length);
    }

    protected void setValues(int[] iArr) {
        getChronology().validate(this, iArr);
        int[] iArr2 = this.iValues;
        System.arraycopy(iArr, 0, iArr2, 0, iArr2.length);
    }

    @Override // org.joda.time.k
    public abstract /* synthetic */ int size();

    public String toString(String str) {
        return str == null ? toString() : org.joda.time.format.a.e(str).l(this);
    }

    protected BasePartial(org.joda.time.a aVar) {
        this(org.joda.time.c.b(), aVar);
    }

    protected BasePartial(long j11) {
        this(j11, (org.joda.time.a) null);
    }

    public String toString(String str, Locale locale) throws IllegalArgumentException {
        if (str == null) {
            return toString();
        }
        return org.joda.time.format.a.e(str).v(locale).l(this);
    }

    protected BasePartial(long j11, org.joda.time.a aVar) {
        org.joda.time.a aVarC = org.joda.time.c.c(aVar);
        this.iChronology = aVarC.withUTC();
        this.iValues = aVarC.get(this, j11);
    }

    protected BasePartial(Object obj, org.joda.time.a aVar) {
        l lVarE = nk0.d.b().e(obj);
        org.joda.time.a aVarC = org.joda.time.c.c(lVarE.a(obj, aVar));
        this.iChronology = aVarC.withUTC();
        this.iValues = lVarE.i(this, obj, aVarC);
    }

    protected BasePartial(Object obj, org.joda.time.a aVar, org.joda.time.format.b bVar) {
        l lVarE = nk0.d.b().e(obj);
        org.joda.time.a aVarC = org.joda.time.c.c(lVarE.a(obj, aVar));
        this.iChronology = aVarC.withUTC();
        this.iValues = lVarE.f(this, obj, aVarC, bVar);
    }

    protected BasePartial(int[] iArr, org.joda.time.a aVar) {
        org.joda.time.a aVarC = org.joda.time.c.c(aVar);
        this.iChronology = aVarC.withUTC();
        aVarC.validate(this, iArr);
        this.iValues = iArr;
    }

    protected BasePartial(BasePartial basePartial, int[] iArr) {
        this.iChronology = basePartial.iChronology;
        this.iValues = iArr;
    }

    protected BasePartial(BasePartial basePartial, org.joda.time.a aVar) {
        this.iChronology = aVar.withUTC();
        this.iValues = basePartial.iValues;
    }
}
