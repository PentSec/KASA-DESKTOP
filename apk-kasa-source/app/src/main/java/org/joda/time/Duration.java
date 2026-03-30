package org.joda.time;

import java.math.RoundingMode;
import org.joda.convert.FromString;
import org.joda.time.base.BaseDuration;

/* JADX INFO: loaded from: classes8.dex */
public final class Duration extends BaseDuration {
    public static final Duration ZERO = new Duration(0);
    private static final long serialVersionUID = 2471658376918L;

    public Duration(long j11) {
        super(j11);
    }

    public static Duration millis(long j11) {
        return j11 == 0 ? ZERO : new Duration(j11);
    }

    @FromString
    public static Duration parse(String str) {
        return new Duration(str);
    }

    public static Duration standardDays(long j11) {
        return j11 == 0 ? ZERO : new Duration(org.joda.time.field.e.i(j11, 86400000));
    }

    public static Duration standardHours(long j11) {
        return j11 == 0 ? ZERO : new Duration(org.joda.time.field.e.i(j11, 3600000));
    }

    public static Duration standardMinutes(long j11) {
        return j11 == 0 ? ZERO : new Duration(org.joda.time.field.e.i(j11, 60000));
    }

    public static Duration standardSeconds(long j11) {
        return j11 == 0 ? ZERO : new Duration(org.joda.time.field.e.i(j11, 1000));
    }

    public Duration abs() {
        return getMillis() < 0 ? negated() : this;
    }

    public Duration dividedBy(long j11) {
        return j11 == 1 ? this : new Duration(org.joda.time.field.e.f(getMillis(), j11));
    }

    public long getStandardDays() {
        return getMillis() / 86400000;
    }

    public long getStandardHours() {
        return getMillis() / 3600000;
    }

    public long getStandardMinutes() {
        return getMillis() / 60000;
    }

    public long getStandardSeconds() {
        return getMillis() / 1000;
    }

    public Duration minus(long j11) {
        return withDurationAdded(j11, -1);
    }

    public Duration multipliedBy(long j11) {
        return j11 == 1 ? this : new Duration(org.joda.time.field.e.j(getMillis(), j11));
    }

    public Duration negated() {
        if (getMillis() != Long.MIN_VALUE) {
            return new Duration(-getMillis());
        }
        throw new ArithmeticException("Negation of this duration would overflow");
    }

    public Duration plus(long j11) {
        return withDurationAdded(j11, 1);
    }

    public Days toStandardDays() {
        return Days.days(org.joda.time.field.e.m(getStandardDays()));
    }

    public Hours toStandardHours() {
        return Hours.hours(org.joda.time.field.e.m(getStandardHours()));
    }

    public Minutes toStandardMinutes() {
        return Minutes.minutes(org.joda.time.field.e.m(getStandardMinutes()));
    }

    public Seconds toStandardSeconds() {
        return Seconds.seconds(org.joda.time.field.e.m(getStandardSeconds()));
    }

    public Duration withDurationAdded(long j11, int i11) {
        if (j11 == 0 || i11 == 0) {
            return this;
        }
        return new Duration(org.joda.time.field.e.e(getMillis(), org.joda.time.field.e.i(j11, i11)));
    }

    public Duration withMillis(long j11) {
        return j11 == getMillis() ? this : new Duration(j11);
    }

    public Duration(long j11, long j12) {
        super(j11, j12);
    }

    public Duration dividedBy(long j11, RoundingMode roundingMode) {
        return j11 == 1 ? this : new Duration(org.joda.time.field.e.g(getMillis(), j11, roundingMode));
    }

    public Duration minus(h hVar) {
        return hVar == null ? this : withDurationAdded(hVar.getMillis(), -1);
    }

    public Duration plus(h hVar) {
        return hVar == null ? this : withDurationAdded(hVar.getMillis(), 1);
    }

    public Duration(i iVar, i iVar2) {
        super(iVar, iVar2);
    }

    public Duration(Object obj) {
        super(obj);
    }

    public Duration withDurationAdded(h hVar, int i11) {
        return (hVar == null || i11 == 0) ? this : withDurationAdded(hVar.getMillis(), i11);
    }

    @Override // org.joda.time.base.b
    public Duration toDuration() {
        return this;
    }
}
