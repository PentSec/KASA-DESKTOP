package org.threeten.bp;

import androidx.core.location.LocationRequestCompat;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.threeten.bp.chrono.IsoChronology;
import org.threeten.bp.chrono.a;
import org.threeten.bp.chrono.c;
import org.threeten.bp.format.DateTimeParseException;
import org.threeten.bp.temporal.ChronoUnit;
import org.threeten.bp.temporal.UnsupportedTemporalTypeException;
import org.threeten.bp.temporal.e;
import org.threeten.bp.temporal.i;
import vk0.d;

/* JADX INFO: loaded from: classes8.dex */
public final class Period extends c implements Serializable {
    private static final long serialVersionUID = -8290556941213247973L;
    private final int days;
    private final int months;
    private final int years;
    public static final Period ZERO = new Period(0, 0, 0);
    private static final Pattern PATTERN = Pattern.compile("([-+]?)P(?:([-+]?[0-9]+)Y)?(?:([-+]?[0-9]+)M)?(?:([-+]?[0-9]+)W)?(?:([-+]?[0-9]+)D)?", 2);

    private Period(int i11, int i12, int i13) {
        this.years = i11;
        this.months = i12;
        this.days = i13;
    }

    public static Period between(LocalDate localDate, LocalDate localDate2) {
        return localDate.until((a) localDate2);
    }

    private static Period create(int i11, int i12, int i13) {
        return ((i11 | i12) | i13) == 0 ? ZERO : new Period(i11, i12, i13);
    }

    public static Period from(e eVar) {
        if (eVar instanceof Period) {
            return (Period) eVar;
        }
        if ((eVar instanceof c) && !IsoChronology.INSTANCE.equals(((c) eVar).getChronology())) {
            throw new DateTimeException("Period requires ISO chronology: " + eVar);
        }
        d.h(eVar, "amount");
        int iP = 0;
        int iP2 = 0;
        int iP3 = 0;
        for (i iVar : eVar.getUnits()) {
            long j11 = eVar.get(iVar);
            if (iVar == ChronoUnit.YEARS) {
                iP = d.p(j11);
            } else if (iVar == ChronoUnit.MONTHS) {
                iP2 = d.p(j11);
            } else {
                if (iVar != ChronoUnit.DAYS) {
                    throw new DateTimeException("Unit must be Years, Months or Days, but was " + iVar);
                }
                iP3 = d.p(j11);
            }
        }
        return create(iP, iP2, iP3);
    }

    public static Period of(int i11, int i12, int i13) {
        return create(i11, i12, i13);
    }

    public static Period ofDays(int i11) {
        return create(0, 0, i11);
    }

    public static Period ofMonths(int i11) {
        return create(0, i11, 0);
    }

    public static Period ofWeeks(int i11) {
        return create(0, 0, d.k(i11, 7));
    }

    public static Period ofYears(int i11) {
        return create(i11, 0, 0);
    }

    public static Period parse(CharSequence charSequence) {
        d.h(charSequence, "text");
        Matcher matcher = PATTERN.matcher(charSequence);
        if (matcher.matches()) {
            int i11 = "-".equals(matcher.group(1)) ? -1 : 1;
            String strGroup = matcher.group(2);
            String strGroup2 = matcher.group(3);
            String strGroup3 = matcher.group(4);
            String strGroup4 = matcher.group(5);
            if (strGroup != null || strGroup2 != null || strGroup3 != null || strGroup4 != null) {
                try {
                    return create(parseNumber(charSequence, strGroup, i11), parseNumber(charSequence, strGroup2, i11), d.i(parseNumber(charSequence, strGroup4, i11), d.k(parseNumber(charSequence, strGroup3, i11), 7)));
                } catch (NumberFormatException e11) {
                    throw ((DateTimeParseException) new DateTimeParseException("Text cannot be parsed to a Period", charSequence, 0).initCause(e11));
                }
            }
        }
        throw new DateTimeParseException("Text cannot be parsed to a Period", charSequence, 0);
    }

    private static int parseNumber(CharSequence charSequence, String str, int i11) {
        if (str == null) {
            return 0;
        }
        try {
            return d.k(Integer.parseInt(str), i11);
        } catch (ArithmeticException e11) {
            throw ((DateTimeParseException) new DateTimeParseException("Text cannot be parsed to a Period", charSequence, 0).initCause(e11));
        }
    }

    private Object readResolve() {
        return ((this.years | this.months) | this.days) == 0 ? ZERO : this;
    }

    @Override // org.threeten.bp.chrono.c, org.threeten.bp.temporal.e
    public org.threeten.bp.temporal.a addTo(org.threeten.bp.temporal.a aVar) {
        d.h(aVar, "temporal");
        int i11 = this.years;
        if (i11 != 0) {
            aVar = this.months != 0 ? aVar.plus(toTotalMonths(), ChronoUnit.MONTHS) : aVar.plus(i11, ChronoUnit.YEARS);
        } else {
            int i12 = this.months;
            if (i12 != 0) {
                aVar = aVar.plus(i12, ChronoUnit.MONTHS);
            }
        }
        int i13 = this.days;
        return i13 != 0 ? aVar.plus(i13, ChronoUnit.DAYS) : aVar;
    }

    @Override // org.threeten.bp.chrono.c
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Period)) {
            return false;
        }
        Period period = (Period) obj;
        return this.years == period.years && this.months == period.months && this.days == period.days;
    }

    @Override // org.threeten.bp.chrono.c, org.threeten.bp.temporal.e
    public long get(i iVar) {
        int i11;
        if (iVar == ChronoUnit.YEARS) {
            i11 = this.years;
        } else if (iVar == ChronoUnit.MONTHS) {
            i11 = this.months;
        } else {
            if (iVar != ChronoUnit.DAYS) {
                throw new UnsupportedTemporalTypeException("Unsupported unit: " + iVar);
            }
            i11 = this.days;
        }
        return i11;
    }

    @Override // org.threeten.bp.chrono.c
    public org.threeten.bp.chrono.e getChronology() {
        return IsoChronology.INSTANCE;
    }

    public int getDays() {
        return this.days;
    }

    public int getMonths() {
        return this.months;
    }

    @Override // org.threeten.bp.chrono.c, org.threeten.bp.temporal.e
    public List<i> getUnits() {
        return Collections.unmodifiableList(Arrays.asList(ChronoUnit.YEARS, ChronoUnit.MONTHS, ChronoUnit.DAYS));
    }

    public int getYears() {
        return this.years;
    }

    @Override // org.threeten.bp.chrono.c
    public int hashCode() {
        return this.years + Integer.rotateLeft(this.months, 8) + Integer.rotateLeft(this.days, 16);
    }

    @Override // org.threeten.bp.chrono.c
    public boolean isNegative() {
        return this.years < 0 || this.months < 0 || this.days < 0;
    }

    @Override // org.threeten.bp.chrono.c
    public boolean isZero() {
        return this == ZERO;
    }

    public Period minusDays(long j11) {
        return j11 == Long.MIN_VALUE ? plusDays(LocationRequestCompat.PASSIVE_INTERVAL).plusDays(1L) : plusDays(-j11);
    }

    public Period minusMonths(long j11) {
        return j11 == Long.MIN_VALUE ? plusMonths(LocationRequestCompat.PASSIVE_INTERVAL).plusMonths(1L) : plusMonths(-j11);
    }

    public Period minusYears(long j11) {
        return j11 == Long.MIN_VALUE ? plusYears(LocationRequestCompat.PASSIVE_INTERVAL).plusYears(1L) : plusYears(-j11);
    }

    public Period plusDays(long j11) {
        return j11 == 0 ? this : create(this.years, this.months, d.p(d.j(this.days, j11)));
    }

    public Period plusMonths(long j11) {
        return j11 == 0 ? this : create(this.years, d.p(d.j(this.months, j11)), this.days);
    }

    public Period plusYears(long j11) {
        return j11 == 0 ? this : create(d.p(d.j(this.years, j11)), this.months, this.days);
    }

    @Override // org.threeten.bp.chrono.c, org.threeten.bp.temporal.e
    public org.threeten.bp.temporal.a subtractFrom(org.threeten.bp.temporal.a aVar) {
        d.h(aVar, "temporal");
        int i11 = this.years;
        if (i11 != 0) {
            aVar = this.months != 0 ? aVar.minus(toTotalMonths(), ChronoUnit.MONTHS) : aVar.minus(i11, ChronoUnit.YEARS);
        } else {
            int i12 = this.months;
            if (i12 != 0) {
                aVar = aVar.minus(i12, ChronoUnit.MONTHS);
            }
        }
        int i13 = this.days;
        return i13 != 0 ? aVar.minus(i13, ChronoUnit.DAYS) : aVar;
    }

    @Override // org.threeten.bp.chrono.c
    public String toString() {
        if (this == ZERO) {
            return "P0D";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append('P');
        int i11 = this.years;
        if (i11 != 0) {
            sb2.append(i11);
            sb2.append('Y');
        }
        int i12 = this.months;
        if (i12 != 0) {
            sb2.append(i12);
            sb2.append('M');
        }
        int i13 = this.days;
        if (i13 != 0) {
            sb2.append(i13);
            sb2.append('D');
        }
        return sb2.toString();
    }

    public long toTotalMonths() {
        return (((long) this.years) * 12) + ((long) this.months);
    }

    public Period withDays(int i11) {
        return i11 == this.days ? this : create(this.years, this.months, i11);
    }

    public Period withMonths(int i11) {
        return i11 == this.months ? this : create(this.years, i11, this.days);
    }

    public Period withYears(int i11) {
        return i11 == this.years ? this : create(i11, this.months, this.days);
    }

    @Override // org.threeten.bp.chrono.c
    public Period minus(e eVar) {
        Period periodFrom = from(eVar);
        return create(d.n(this.years, periodFrom.years), d.n(this.months, periodFrom.months), d.n(this.days, periodFrom.days));
    }

    @Override // org.threeten.bp.chrono.c
    public Period multipliedBy(int i11) {
        return (this == ZERO || i11 == 1) ? this : create(d.k(this.years, i11), d.k(this.months, i11), d.k(this.days, i11));
    }

    @Override // org.threeten.bp.chrono.c
    public Period negated() {
        return multipliedBy(-1);
    }

    @Override // org.threeten.bp.chrono.c
    public Period normalized() {
        long totalMonths = toTotalMonths();
        long j11 = totalMonths / 12;
        int i11 = (int) (totalMonths % 12);
        return (j11 == ((long) this.years) && i11 == this.months) ? this : create(d.p(j11), i11, this.days);
    }

    @Override // org.threeten.bp.chrono.c
    public Period plus(e eVar) {
        Period periodFrom = from(eVar);
        return create(d.i(this.years, periodFrom.years), d.i(this.months, periodFrom.months), d.i(this.days, periodFrom.days));
    }
}
