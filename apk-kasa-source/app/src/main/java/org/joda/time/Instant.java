package org.joda.time;

import java.io.Serializable;
import org.joda.convert.FromString;
import org.joda.time.chrono.ISOChronology;

/* JADX INFO: loaded from: classes8.dex */
public final class Instant extends org.joda.time.base.c implements Serializable {
    public static final Instant EPOCH = new Instant(0);
    private static final long serialVersionUID = 3299096530934209741L;
    private final long iMillis;

    public Instant() {
        this.iMillis = c.b();
    }

    public static Instant now() {
        return new Instant();
    }

    public static Instant ofEpochMilli(long j11) {
        return new Instant(j11);
    }

    public static Instant ofEpochSecond(long j11) {
        return new Instant(org.joda.time.field.e.i(j11, 1000));
    }

    @FromString
    public static Instant parse(String str) {
        return parse(str, org.joda.time.format.i.i());
    }

    @Override // org.joda.time.i
    public a getChronology() {
        return ISOChronology.getInstanceUTC();
    }

    @Override // org.joda.time.i
    public long getMillis() {
        return this.iMillis;
    }

    public Instant minus(long j11) {
        return withDurationAdded(j11, -1);
    }

    public Instant plus(long j11) {
        return withDurationAdded(j11, 1);
    }

    @Override // org.joda.time.base.c, org.joda.time.g
    public DateTime toDateTime() {
        return new DateTime(getMillis(), ISOChronology.getInstance());
    }

    @Override // org.joda.time.base.c
    @Deprecated
    public DateTime toDateTimeISO() {
        return toDateTime();
    }

    @Override // org.joda.time.base.c
    public MutableDateTime toMutableDateTime() {
        return new MutableDateTime(getMillis(), ISOChronology.getInstance());
    }

    @Override // org.joda.time.base.c
    @Deprecated
    public MutableDateTime toMutableDateTimeISO() {
        return toMutableDateTime();
    }

    public Instant withDurationAdded(long j11, int i11) {
        return (j11 == 0 || i11 == 0) ? this : withMillis(getChronology().add(getMillis(), j11, i11));
    }

    public Instant withMillis(long j11) {
        return j11 == this.iMillis ? this : new Instant(j11);
    }

    public static Instant parse(String str, org.joda.time.format.b bVar) {
        return bVar.f(str).toInstant();
    }

    public Instant minus(h hVar) {
        return withDurationAdded(hVar, -1);
    }

    public Instant plus(h hVar) {
        return withDurationAdded(hVar, 1);
    }

    public Instant(long j11) {
        this.iMillis = j11;
    }

    public Instant withDurationAdded(h hVar, int i11) {
        return (hVar == null || i11 == 0) ? this : withDurationAdded(hVar.getMillis(), i11);
    }

    public Instant(Object obj) {
        this.iMillis = nk0.d.b().c(obj).k(obj, ISOChronology.getInstanceUTC());
    }

    @Override // org.joda.time.base.c, org.joda.time.i
    public Instant toInstant() {
        return this;
    }
}
