package org.threeten.bp.temporal;

import com.tplinkra.iot.authentication.AuthenticationConstants;
import io.netty.util.internal.StringUtil;
import java.io.InvalidObjectException;
import java.io.Serializable;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.threeten.bp.DateTimeException;
import org.threeten.bp.DayOfWeek;
import org.threeten.bp.Year;
import org.threeten.bp.format.ResolverStyle;

/* JADX INFO: loaded from: classes8.dex */
public final class WeekFields implements Serializable {
    private static final ConcurrentMap<String, WeekFields> CACHE = new ConcurrentHashMap(4, 0.75f, 2);
    public static final WeekFields ISO = new WeekFields(DayOfWeek.MONDAY, 4);
    public static final WeekFields SUNDAY_START = of(DayOfWeek.SUNDAY, 1);
    private static final long serialVersionUID = -1177360819670808121L;
    private final DayOfWeek firstDayOfWeek;
    private final int minimalDays;
    private final transient f dayOfWeek = a.g(this);
    private final transient f weekOfMonth = a.i(this);
    private final transient f weekOfYear = a.k(this);
    private final transient f weekOfWeekBasedYear = a.j(this);
    private final transient f weekBasedYear = a.h(this);

    static class a implements f {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final ValueRange f86044f = ValueRange.of(1, 7);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final ValueRange f86045g = ValueRange.of(0, 1, 4, 6);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final ValueRange f86046i = ValueRange.of(0, 1, 52, 54);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final ValueRange f86047k = ValueRange.of(1, 52, 53);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final ValueRange f86048o = ChronoField.YEAR.range();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f86049a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final WeekFields f86050b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final i f86051c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final i f86052d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final ValueRange f86053e;

        private a(String str, WeekFields weekFields, i iVar, i iVar2, ValueRange valueRange) {
            this.f86049a = str;
            this.f86050b = weekFields;
            this.f86051c = iVar;
            this.f86052d = iVar2;
            this.f86053e = valueRange;
        }

        private int a(int i11, int i12) {
            return ((i11 + 7) + (i12 - 1)) / 7;
        }

        private int b(b bVar, int i11) {
            return vk0.d.e(bVar.get(ChronoField.DAY_OF_WEEK) - i11, 7) + 1;
        }

        private int c(b bVar) {
            int iE = vk0.d.e(bVar.get(ChronoField.DAY_OF_WEEK) - this.f86050b.getFirstDayOfWeek().getValue(), 7) + 1;
            int i11 = bVar.get(ChronoField.YEAR);
            long jF = f(bVar, iE);
            if (jF == 0) {
                return i11 - 1;
            }
            if (jF < 53) {
                return i11;
            }
            return jF >= ((long) a(m(bVar.get(ChronoField.DAY_OF_YEAR), iE), (Year.isLeap((long) i11) ? 366 : 365) + this.f86050b.getMinimalDaysInFirstWeek())) ? i11 + 1 : i11;
        }

        private int d(b bVar) {
            int iE = vk0.d.e(bVar.get(ChronoField.DAY_OF_WEEK) - this.f86050b.getFirstDayOfWeek().getValue(), 7) + 1;
            long jF = f(bVar, iE);
            if (jF == 0) {
                return ((int) f(org.threeten.bp.chrono.e.from(bVar).date(bVar).minus(1L, (i) ChronoUnit.WEEKS), iE)) + 1;
            }
            if (jF >= 53) {
                int iA = a(m(bVar.get(ChronoField.DAY_OF_YEAR), iE), (Year.isLeap((long) bVar.get(ChronoField.YEAR)) ? 366 : 365) + this.f86050b.getMinimalDaysInFirstWeek());
                if (jF >= iA) {
                    return (int) (jF - ((long) (iA - 1)));
                }
            }
            return (int) jF;
        }

        private long e(b bVar, int i11) {
            int i12 = bVar.get(ChronoField.DAY_OF_MONTH);
            return a(m(i12, i11), i12);
        }

        private long f(b bVar, int i11) {
            int i12 = bVar.get(ChronoField.DAY_OF_YEAR);
            return a(m(i12, i11), i12);
        }

        static a g(WeekFields weekFields) {
            return new a("DayOfWeek", weekFields, ChronoUnit.DAYS, ChronoUnit.WEEKS, f86044f);
        }

        static a h(WeekFields weekFields) {
            return new a("WeekBasedYear", weekFields, IsoFields.f86038e, ChronoUnit.FOREVER, f86048o);
        }

        static a i(WeekFields weekFields) {
            return new a("WeekOfMonth", weekFields, ChronoUnit.WEEKS, ChronoUnit.MONTHS, f86045g);
        }

        static a j(WeekFields weekFields) {
            return new a("WeekOfWeekBasedYear", weekFields, ChronoUnit.WEEKS, IsoFields.f86038e, f86047k);
        }

        static a k(WeekFields weekFields) {
            return new a("WeekOfYear", weekFields, ChronoUnit.WEEKS, ChronoUnit.YEARS, f86046i);
        }

        private ValueRange l(b bVar) {
            int iE = vk0.d.e(bVar.get(ChronoField.DAY_OF_WEEK) - this.f86050b.getFirstDayOfWeek().getValue(), 7) + 1;
            long jF = f(bVar, iE);
            if (jF == 0) {
                return l(org.threeten.bp.chrono.e.from(bVar).date(bVar).minus(2L, (i) ChronoUnit.WEEKS));
            }
            return jF >= ((long) a(m(bVar.get(ChronoField.DAY_OF_YEAR), iE), (Year.isLeap((long) bVar.get(ChronoField.YEAR)) ? 366 : 365) + this.f86050b.getMinimalDaysInFirstWeek())) ? l(org.threeten.bp.chrono.e.from(bVar).date(bVar).plus(2L, (i) ChronoUnit.WEEKS)) : ValueRange.of(1L, r0 - 1);
        }

        private int m(int i11, int i12) {
            int iE = vk0.d.e(i11 - i12, 7);
            return iE + 1 > this.f86050b.getMinimalDaysInFirstWeek() ? 7 - iE : -iE;
        }

        @Override // org.threeten.bp.temporal.f
        public <R extends org.threeten.bp.temporal.a> R adjustInto(R r11, long j11) {
            int iCheckValidIntValue = this.f86053e.checkValidIntValue(j11, this);
            if (iCheckValidIntValue == r11.get(this)) {
                return r11;
            }
            if (this.f86052d != ChronoUnit.FOREVER) {
                return (R) r11.plus(iCheckValidIntValue - r1, this.f86051c);
            }
            int i11 = r11.get(this.f86050b.weekOfWeekBasedYear);
            long j12 = (long) ((j11 - ((long) r1)) * 52.1775d);
            ChronoUnit chronoUnit = ChronoUnit.WEEKS;
            org.threeten.bp.temporal.a aVarPlus = r11.plus(j12, chronoUnit);
            if (aVarPlus.get(this) > iCheckValidIntValue) {
                return (R) aVarPlus.minus(aVarPlus.get(this.f86050b.weekOfWeekBasedYear), chronoUnit);
            }
            if (aVarPlus.get(this) < iCheckValidIntValue) {
                aVarPlus = aVarPlus.plus(2L, chronoUnit);
            }
            R r12 = (R) aVarPlus.plus(i11 - aVarPlus.get(this.f86050b.weekOfWeekBasedYear), chronoUnit);
            return r12.get(this) > iCheckValidIntValue ? (R) r12.minus(1L, chronoUnit) : r12;
        }

        @Override // org.threeten.bp.temporal.f
        public long getFrom(b bVar) {
            int iC;
            int iE = vk0.d.e(bVar.get(ChronoField.DAY_OF_WEEK) - this.f86050b.getFirstDayOfWeek().getValue(), 7) + 1;
            i iVar = this.f86052d;
            if (iVar == ChronoUnit.WEEKS) {
                return iE;
            }
            if (iVar == ChronoUnit.MONTHS) {
                int i11 = bVar.get(ChronoField.DAY_OF_MONTH);
                iC = a(m(i11, iE), i11);
            } else if (iVar == ChronoUnit.YEARS) {
                int i12 = bVar.get(ChronoField.DAY_OF_YEAR);
                iC = a(m(i12, iE), i12);
            } else if (iVar == IsoFields.f86038e) {
                iC = d(bVar);
            } else {
                if (iVar != ChronoUnit.FOREVER) {
                    throw new IllegalStateException("unreachable");
                }
                iC = c(bVar);
            }
            return iC;
        }

        @Override // org.threeten.bp.temporal.f
        public boolean isDateBased() {
            return true;
        }

        @Override // org.threeten.bp.temporal.f
        public boolean isSupportedBy(b bVar) {
            if (!bVar.isSupported(ChronoField.DAY_OF_WEEK)) {
                return false;
            }
            i iVar = this.f86052d;
            if (iVar == ChronoUnit.WEEKS) {
                return true;
            }
            if (iVar == ChronoUnit.MONTHS) {
                return bVar.isSupported(ChronoField.DAY_OF_MONTH);
            }
            if (iVar == ChronoUnit.YEARS) {
                return bVar.isSupported(ChronoField.DAY_OF_YEAR);
            }
            if (iVar == IsoFields.f86038e) {
                return bVar.isSupported(ChronoField.EPOCH_DAY);
            }
            if (iVar == ChronoUnit.FOREVER) {
                return bVar.isSupported(ChronoField.EPOCH_DAY);
            }
            return false;
        }

        @Override // org.threeten.bp.temporal.f
        public boolean isTimeBased() {
            return false;
        }

        @Override // org.threeten.bp.temporal.f
        public ValueRange range() {
            return this.f86053e;
        }

        @Override // org.threeten.bp.temporal.f
        public ValueRange rangeRefinedBy(b bVar) {
            ChronoField chronoField;
            i iVar = this.f86052d;
            if (iVar == ChronoUnit.WEEKS) {
                return this.f86053e;
            }
            if (iVar == ChronoUnit.MONTHS) {
                chronoField = ChronoField.DAY_OF_MONTH;
            } else {
                if (iVar != ChronoUnit.YEARS) {
                    if (iVar == IsoFields.f86038e) {
                        return l(bVar);
                    }
                    if (iVar == ChronoUnit.FOREVER) {
                        return bVar.range(ChronoField.YEAR);
                    }
                    throw new IllegalStateException("unreachable");
                }
                chronoField = ChronoField.DAY_OF_YEAR;
            }
            int iM = m(bVar.get(chronoField), vk0.d.e(bVar.get(ChronoField.DAY_OF_WEEK) - this.f86050b.getFirstDayOfWeek().getValue(), 7) + 1);
            ValueRange valueRangeRange = bVar.range(chronoField);
            return ValueRange.of(a(iM, (int) valueRangeRange.getMinimum()), a(iM, (int) valueRangeRange.getMaximum()));
        }

        @Override // org.threeten.bp.temporal.f
        public b resolve(Map<f, Long> map, b bVar, ResolverStyle resolverStyle) {
            long j11;
            int iB;
            long jCheckValidIntValue;
            org.threeten.bp.chrono.a aVarDate;
            long jCheckValidIntValue2;
            org.threeten.bp.chrono.a aVarDate2;
            long jCheckValidIntValue3;
            int iB2;
            long jF;
            int value = this.f86050b.getFirstDayOfWeek().getValue();
            if (this.f86052d == ChronoUnit.WEEKS) {
                map.put(ChronoField.DAY_OF_WEEK, Long.valueOf(vk0.d.e((value - 1) + (this.f86053e.checkValidIntValue(map.remove(this).longValue(), this) - 1), 7) + 1));
                return null;
            }
            ChronoField chronoField = ChronoField.DAY_OF_WEEK;
            if (!map.containsKey(chronoField)) {
                return null;
            }
            if (this.f86052d == ChronoUnit.FOREVER) {
                if (!map.containsKey(this.f86050b.weekOfWeekBasedYear)) {
                    return null;
                }
                org.threeten.bp.chrono.e eVarFrom = org.threeten.bp.chrono.e.from(bVar);
                int iE = vk0.d.e(chronoField.checkValidIntValue(map.get(chronoField).longValue()) - value, 7) + 1;
                int iCheckValidIntValue = range().checkValidIntValue(map.get(this).longValue(), this);
                if (resolverStyle == ResolverStyle.LENIENT) {
                    aVarDate2 = eVarFrom.date(iCheckValidIntValue, 1, this.f86050b.getMinimalDaysInFirstWeek());
                    jCheckValidIntValue3 = map.get(this.f86050b.weekOfWeekBasedYear).longValue();
                    iB2 = b(aVarDate2, value);
                    jF = f(aVarDate2, iB2);
                } else {
                    aVarDate2 = eVarFrom.date(iCheckValidIntValue, 1, this.f86050b.getMinimalDaysInFirstWeek());
                    jCheckValidIntValue3 = this.f86050b.weekOfWeekBasedYear.range().checkValidIntValue(map.get(this.f86050b.weekOfWeekBasedYear).longValue(), this.f86050b.weekOfWeekBasedYear);
                    iB2 = b(aVarDate2, value);
                    jF = f(aVarDate2, iB2);
                }
                org.threeten.bp.chrono.a aVarPlus = aVarDate2.plus(((jCheckValidIntValue3 - jF) * 7) + ((long) (iE - iB2)), (i) ChronoUnit.DAYS);
                if (resolverStyle == ResolverStyle.STRICT && aVarPlus.getLong(this) != map.get(this).longValue()) {
                    throw new DateTimeException("Strict mode rejected date parsed to a different year");
                }
                map.remove(this);
                map.remove(this.f86050b.weekOfWeekBasedYear);
                map.remove(chronoField);
                return aVarPlus;
            }
            ChronoField chronoField2 = ChronoField.YEAR;
            if (!map.containsKey(chronoField2)) {
                return null;
            }
            int iE2 = vk0.d.e(chronoField.checkValidIntValue(map.get(chronoField).longValue()) - value, 7) + 1;
            int iCheckValidIntValue2 = chronoField2.checkValidIntValue(map.get(chronoField2).longValue());
            org.threeten.bp.chrono.e eVarFrom2 = org.threeten.bp.chrono.e.from(bVar);
            i iVar = this.f86052d;
            ChronoUnit chronoUnit = ChronoUnit.MONTHS;
            if (iVar != chronoUnit) {
                if (iVar != ChronoUnit.YEARS) {
                    throw new IllegalStateException("unreachable");
                }
                long jLongValue = map.remove(this).longValue();
                org.threeten.bp.chrono.a aVarDate3 = eVarFrom2.date(iCheckValidIntValue2, 1, 1);
                if (resolverStyle == ResolverStyle.LENIENT) {
                    iB = b(aVarDate3, value);
                    jCheckValidIntValue = jLongValue - f(aVarDate3, iB);
                    j11 = 7;
                } else {
                    j11 = 7;
                    iB = b(aVarDate3, value);
                    jCheckValidIntValue = ((long) this.f86053e.checkValidIntValue(jLongValue, this)) - f(aVarDate3, iB);
                }
                org.threeten.bp.chrono.a aVarPlus2 = aVarDate3.plus((jCheckValidIntValue * j11) + ((long) (iE2 - iB)), (i) ChronoUnit.DAYS);
                if (resolverStyle == ResolverStyle.STRICT && aVarPlus2.getLong(chronoField2) != map.get(chronoField2).longValue()) {
                    throw new DateTimeException("Strict mode rejected date parsed to a different year");
                }
                map.remove(this);
                map.remove(chronoField2);
                map.remove(chronoField);
                return aVarPlus2;
            }
            ChronoField chronoField3 = ChronoField.MONTH_OF_YEAR;
            if (!map.containsKey(chronoField3)) {
                return null;
            }
            long jLongValue2 = map.remove(this).longValue();
            if (resolverStyle == ResolverStyle.LENIENT) {
                aVarDate = eVarFrom2.date(iCheckValidIntValue2, 1, 1).plus(map.get(chronoField3).longValue() - 1, (i) chronoUnit);
                int iB3 = b(aVarDate, value);
                jCheckValidIntValue2 = ((jLongValue2 - e(aVarDate, iB3)) * 7) + ((long) (iE2 - iB3));
            } else {
                aVarDate = eVarFrom2.date(iCheckValidIntValue2, chronoField3.checkValidIntValue(map.get(chronoField3).longValue()), 8);
                int iB4 = b(aVarDate, value);
                jCheckValidIntValue2 = ((long) (iE2 - iB4)) + ((((long) this.f86053e.checkValidIntValue(jLongValue2, this)) - e(aVarDate, iB4)) * 7);
            }
            org.threeten.bp.chrono.a aVarPlus3 = aVarDate.plus(jCheckValidIntValue2, (i) ChronoUnit.DAYS);
            if (resolverStyle == ResolverStyle.STRICT && aVarPlus3.getLong(chronoField3) != map.get(chronoField3).longValue()) {
                throw new DateTimeException("Strict mode rejected date parsed to a different month");
            }
            map.remove(this);
            map.remove(chronoField2);
            map.remove(chronoField3);
            map.remove(chronoField);
            return aVarPlus3;
        }

        public String toString() {
            return this.f86049a + "[" + this.f86050b.toString() + "]";
        }
    }

    private WeekFields(DayOfWeek dayOfWeek, int i11) {
        vk0.d.h(dayOfWeek, "firstDayOfWeek");
        if (i11 < 1 || i11 > 7) {
            throw new IllegalArgumentException("Minimal number of days is invalid");
        }
        this.firstDayOfWeek = dayOfWeek;
        this.minimalDays = i11;
    }

    public static WeekFields of(Locale locale) {
        vk0.d.h(locale, AuthenticationConstants.FACET_LOCALE);
        return of(DayOfWeek.SUNDAY.plus(r4.getFirstDayOfWeek() - 1), new GregorianCalendar(new Locale(locale.getLanguage(), locale.getCountry())).getMinimalDaysInFirstWeek());
    }

    private Object readResolve() throws InvalidObjectException {
        try {
            return of(this.firstDayOfWeek, this.minimalDays);
        } catch (IllegalArgumentException e11) {
            throw new InvalidObjectException("Invalid WeekFields" + e11.getMessage());
        }
    }

    public f dayOfWeek() {
        return this.dayOfWeek;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof WeekFields) && hashCode() == obj.hashCode();
    }

    public DayOfWeek getFirstDayOfWeek() {
        return this.firstDayOfWeek;
    }

    public int getMinimalDaysInFirstWeek() {
        return this.minimalDays;
    }

    public int hashCode() {
        return (this.firstDayOfWeek.ordinal() * 7) + this.minimalDays;
    }

    public String toString() {
        return "WeekFields[" + this.firstDayOfWeek + StringUtil.COMMA + this.minimalDays + ']';
    }

    public f weekBasedYear() {
        return this.weekBasedYear;
    }

    public f weekOfMonth() {
        return this.weekOfMonth;
    }

    public f weekOfWeekBasedYear() {
        return this.weekOfWeekBasedYear;
    }

    public f weekOfYear() {
        return this.weekOfYear;
    }

    public static WeekFields of(DayOfWeek dayOfWeek, int i11) {
        String str = dayOfWeek.toString() + i11;
        ConcurrentMap<String, WeekFields> concurrentMap = CACHE;
        WeekFields weekFields = concurrentMap.get(str);
        if (weekFields != null) {
            return weekFields;
        }
        concurrentMap.putIfAbsent(str, new WeekFields(dayOfWeek, i11));
        return concurrentMap.get(str);
    }
}
