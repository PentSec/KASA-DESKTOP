package org.joda.time.base;

import androidx.core.location.LocationRequestCompat;
import java.io.Serializable;
import nk0.h;
import org.joda.time.DateTimeZone;
import org.joda.time.chrono.ISOChronology;

/* JADX INFO: loaded from: classes8.dex */
public abstract class BaseDateTime extends a implements Serializable {
    private static final long serialVersionUID = -6728882245981L;
    private volatile org.joda.time.a iChronology;
    private volatile long iMillis;

    public BaseDateTime() {
        this(org.joda.time.c.b(), ISOChronology.getInstance());
    }

    private void adjustForMinMax() {
        if (this.iMillis == Long.MIN_VALUE || this.iMillis == LocationRequestCompat.PASSIVE_INTERVAL) {
            this.iChronology = this.iChronology.withUTC();
        }
    }

    protected org.joda.time.a checkChronology(org.joda.time.a aVar) {
        return org.joda.time.c.c(aVar);
    }

    @Override // org.joda.time.i
    public org.joda.time.a getChronology() {
        return this.iChronology;
    }

    @Override // org.joda.time.i
    public long getMillis() {
        return this.iMillis;
    }

    protected void setChronology(org.joda.time.a aVar) {
        this.iChronology = checkChronology(aVar);
    }

    protected void setMillis(long j11) {
        this.iMillis = checkInstant(j11, this.iChronology);
    }

    public BaseDateTime(DateTimeZone dateTimeZone) {
        this(org.joda.time.c.b(), ISOChronology.getInstance(dateTimeZone));
    }

    public BaseDateTime(org.joda.time.a aVar) {
        this(org.joda.time.c.b(), aVar);
    }

    public BaseDateTime(long j11) {
        this(j11, ISOChronology.getInstance());
    }

    public BaseDateTime(long j11, DateTimeZone dateTimeZone) {
        this(j11, ISOChronology.getInstance(dateTimeZone));
    }

    public BaseDateTime(long j11, org.joda.time.a aVar) {
        this.iChronology = checkChronology(aVar);
        this.iMillis = checkInstant(j11, this.iChronology);
        adjustForMinMax();
    }

    public BaseDateTime(Object obj, DateTimeZone dateTimeZone) {
        h hVarC = nk0.d.b().c(obj);
        org.joda.time.a aVarCheckChronology = checkChronology(hVarC.b(obj, dateTimeZone));
        this.iChronology = aVarCheckChronology;
        this.iMillis = checkInstant(hVarC.k(obj, aVarCheckChronology), aVarCheckChronology);
        adjustForMinMax();
    }

    public BaseDateTime(Object obj, org.joda.time.a aVar) {
        h hVarC = nk0.d.b().c(obj);
        this.iChronology = checkChronology(hVarC.a(obj, aVar));
        this.iMillis = checkInstant(hVarC.k(obj, aVar), this.iChronology);
        adjustForMinMax();
    }

    public BaseDateTime(int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        this(i11, i12, i13, i14, i15, i16, i17, ISOChronology.getInstance());
    }

    public BaseDateTime(int i11, int i12, int i13, int i14, int i15, int i16, int i17, DateTimeZone dateTimeZone) {
        this(i11, i12, i13, i14, i15, i16, i17, ISOChronology.getInstance(dateTimeZone));
    }

    public BaseDateTime(int i11, int i12, int i13, int i14, int i15, int i16, int i17, org.joda.time.a aVar) {
        this.iChronology = checkChronology(aVar);
        this.iMillis = checkInstant(this.iChronology.getDateTimeMillis(i11, i12, i13, i14, i15, i16, i17), this.iChronology);
        adjustForMinMax();
    }

    protected long checkInstant(long j11, org.joda.time.a aVar) {
        return j11;
    }
}
