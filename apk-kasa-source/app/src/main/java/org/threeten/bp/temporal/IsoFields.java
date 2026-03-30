package org.threeten.bp.temporal;

import androidx.databinding.library.baseAdapters.BR;
import com.tplinkra.iot.authentication.AuthenticationConstants;
import java.util.Locale;
import java.util.Map;
import org.threeten.bp.DayOfWeek;
import org.threeten.bp.Duration;
import org.threeten.bp.LocalDate;
import org.threeten.bp.chrono.IsoChronology;
import org.threeten.bp.format.ResolverStyle;

/* JADX INFO: loaded from: classes8.dex */
public final class IsoFields {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f86034a = Field.DAY_OF_QUARTER;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f86035b = Field.QUARTER_OF_YEAR;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f86036c = Field.WEEK_OF_WEEK_BASED_YEAR;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f86037d = Field.WEEK_BASED_YEAR;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i f86038e = Unit.WEEK_BASED_YEARS;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final i f86039f = Unit.QUARTER_YEARS;

    private enum Field implements f {
        DAY_OF_QUARTER { // from class: org.threeten.bp.temporal.IsoFields.Field.1
            @Override // org.threeten.bp.temporal.IsoFields.Field, org.threeten.bp.temporal.f
            public <R extends org.threeten.bp.temporal.a> R adjustInto(R r11, long j11) {
                long from = getFrom(r11);
                range().checkValidValue(j11, this);
                ChronoField chronoField = ChronoField.DAY_OF_YEAR;
                return (R) r11.with(chronoField, r11.getLong(chronoField) + (j11 - from));
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field
            public i getBaseUnit() {
                return ChronoUnit.DAYS;
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field, org.threeten.bp.temporal.f
            public long getFrom(b bVar) {
                if (!bVar.isSupported(this)) {
                    throw new UnsupportedTemporalTypeException("Unsupported field: DayOfQuarter");
                }
                return bVar.get(ChronoField.DAY_OF_YEAR) - Field.f86040a[((bVar.get(ChronoField.MONTH_OF_YEAR) - 1) / 3) + (IsoChronology.INSTANCE.isLeapYear(bVar.getLong(ChronoField.YEAR)) ? 4 : 0)];
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field
            public i getRangeUnit() {
                return IsoFields.f86039f;
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field, org.threeten.bp.temporal.f
            public boolean isSupportedBy(b bVar) {
                return bVar.isSupported(ChronoField.DAY_OF_YEAR) && bVar.isSupported(ChronoField.MONTH_OF_YEAR) && bVar.isSupported(ChronoField.YEAR) && Field.f(bVar);
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field, org.threeten.bp.temporal.f
            public ValueRange range() {
                return ValueRange.of(1L, 90L, 92L);
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field, org.threeten.bp.temporal.f
            public ValueRange rangeRefinedBy(b bVar) {
                if (!bVar.isSupported(this)) {
                    throw new UnsupportedTemporalTypeException("Unsupported field: DayOfQuarter");
                }
                long j11 = bVar.getLong(Field.QUARTER_OF_YEAR);
                if (j11 == 1) {
                    return IsoChronology.INSTANCE.isLeapYear(bVar.getLong(ChronoField.YEAR)) ? ValueRange.of(1L, 91L) : ValueRange.of(1L, 90L);
                }
                return j11 == 2 ? ValueRange.of(1L, 91L) : (j11 == 3 || j11 == 4) ? ValueRange.of(1L, 92L) : range();
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field, org.threeten.bp.temporal.f
            public b resolve(Map<f, Long> map, b bVar, ResolverStyle resolverStyle) {
                LocalDate localDatePlusDays;
                ChronoField chronoField = ChronoField.YEAR;
                Long l11 = map.get(chronoField);
                f fVar = Field.QUARTER_OF_YEAR;
                Long l12 = map.get(fVar);
                if (l11 == null || l12 == null) {
                    return null;
                }
                int iCheckValidIntValue = chronoField.checkValidIntValue(l11.longValue());
                long jLongValue = map.get(Field.DAY_OF_QUARTER).longValue();
                if (resolverStyle == ResolverStyle.LENIENT) {
                    localDatePlusDays = LocalDate.of(iCheckValidIntValue, 1, 1).plusMonths(vk0.d.l(vk0.d.o(l12.longValue(), 1L), 3)).plusDays(vk0.d.o(jLongValue, 1L));
                } else {
                    int iCheckValidIntValue2 = fVar.range().checkValidIntValue(l12.longValue(), fVar);
                    if (resolverStyle == ResolverStyle.STRICT) {
                        int i11 = 91;
                        if (iCheckValidIntValue2 == 1) {
                            if (!IsoChronology.INSTANCE.isLeapYear(iCheckValidIntValue)) {
                                i11 = 90;
                            }
                        } else if (iCheckValidIntValue2 != 2) {
                            i11 = 92;
                        }
                        ValueRange.of(1L, i11).checkValidValue(jLongValue, this);
                    } else {
                        range().checkValidValue(jLongValue, this);
                    }
                    localDatePlusDays = LocalDate.of(iCheckValidIntValue, ((iCheckValidIntValue2 - 1) * 3) + 1, 1).plusDays(jLongValue - 1);
                }
                map.remove(this);
                map.remove(chronoField);
                map.remove(fVar);
                return localDatePlusDays;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "DayOfQuarter";
            }
        },
        QUARTER_OF_YEAR { // from class: org.threeten.bp.temporal.IsoFields.Field.2
            @Override // org.threeten.bp.temporal.IsoFields.Field, org.threeten.bp.temporal.f
            public <R extends org.threeten.bp.temporal.a> R adjustInto(R r11, long j11) {
                long from = getFrom(r11);
                range().checkValidValue(j11, this);
                ChronoField chronoField = ChronoField.MONTH_OF_YEAR;
                return (R) r11.with(chronoField, r11.getLong(chronoField) + ((j11 - from) * 3));
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field
            public i getBaseUnit() {
                return IsoFields.f86039f;
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field, org.threeten.bp.temporal.f
            public long getFrom(b bVar) {
                if (bVar.isSupported(this)) {
                    return (bVar.getLong(ChronoField.MONTH_OF_YEAR) + 2) / 3;
                }
                throw new UnsupportedTemporalTypeException("Unsupported field: QuarterOfYear");
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field
            public i getRangeUnit() {
                return ChronoUnit.YEARS;
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field, org.threeten.bp.temporal.f
            public boolean isSupportedBy(b bVar) {
                return bVar.isSupported(ChronoField.MONTH_OF_YEAR) && Field.f(bVar);
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field, org.threeten.bp.temporal.f
            public ValueRange range() {
                return ValueRange.of(1L, 4L);
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field, org.threeten.bp.temporal.f
            public ValueRange rangeRefinedBy(b bVar) {
                return range();
            }

            @Override // java.lang.Enum
            public String toString() {
                return "QuarterOfYear";
            }
        },
        WEEK_OF_WEEK_BASED_YEAR { // from class: org.threeten.bp.temporal.IsoFields.Field.3
            @Override // org.threeten.bp.temporal.IsoFields.Field, org.threeten.bp.temporal.f
            public <R extends org.threeten.bp.temporal.a> R adjustInto(R r11, long j11) {
                range().checkValidValue(j11, this);
                return (R) r11.plus(vk0.d.o(j11, getFrom(r11)), ChronoUnit.WEEKS);
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field
            public i getBaseUnit() {
                return ChronoUnit.WEEKS;
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field
            public String getDisplayName(Locale locale) {
                vk0.d.h(locale, AuthenticationConstants.FACET_LOCALE);
                return "Week";
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field, org.threeten.bp.temporal.f
            public long getFrom(b bVar) {
                if (bVar.isSupported(this)) {
                    return Field.a(LocalDate.from(bVar));
                }
                throw new UnsupportedTemporalTypeException("Unsupported field: WeekOfWeekBasedYear");
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field
            public i getRangeUnit() {
                return IsoFields.f86038e;
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field, org.threeten.bp.temporal.f
            public boolean isSupportedBy(b bVar) {
                return bVar.isSupported(ChronoField.EPOCH_DAY) && Field.f(bVar);
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field, org.threeten.bp.temporal.f
            public ValueRange range() {
                return ValueRange.of(1L, 52L, 53L);
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field, org.threeten.bp.temporal.f
            public ValueRange rangeRefinedBy(b bVar) {
                if (bVar.isSupported(this)) {
                    return Field.d(LocalDate.from(bVar));
                }
                throw new UnsupportedTemporalTypeException("Unsupported field: WeekOfWeekBasedYear");
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field, org.threeten.bp.temporal.f
            public b resolve(Map<f, Long> map, b bVar, ResolverStyle resolverStyle) {
                f fVar;
                LocalDate localDateWith;
                long j11;
                f fVar2 = Field.WEEK_BASED_YEAR;
                Long l11 = map.get(fVar2);
                ChronoField chronoField = ChronoField.DAY_OF_WEEK;
                Long l12 = map.get(chronoField);
                if (l11 == null || l12 == null) {
                    return null;
                }
                int iCheckValidIntValue = fVar2.range().checkValidIntValue(l11.longValue(), fVar2);
                long jLongValue = map.get(Field.WEEK_OF_WEEK_BASED_YEAR).longValue();
                if (resolverStyle == ResolverStyle.LENIENT) {
                    long jLongValue2 = l12.longValue();
                    if (jLongValue2 > 7) {
                        long j12 = jLongValue2 - 1;
                        j11 = j12 / 7;
                        jLongValue2 = (j12 % 7) + 1;
                    } else if (jLongValue2 < 1) {
                        j11 = (jLongValue2 / 7) - 1;
                        jLongValue2 = (jLongValue2 % 7) + 7;
                    } else {
                        j11 = 0;
                    }
                    fVar = fVar2;
                    localDateWith = LocalDate.of(iCheckValidIntValue, 1, 4).plusWeeks(jLongValue - 1).plusWeeks(j11).with((f) chronoField, jLongValue2);
                } else {
                    fVar = fVar2;
                    int iCheckValidIntValue2 = chronoField.checkValidIntValue(l12.longValue());
                    if (resolverStyle == ResolverStyle.STRICT) {
                        Field.d(LocalDate.of(iCheckValidIntValue, 1, 4)).checkValidValue(jLongValue, this);
                    } else {
                        range().checkValidValue(jLongValue, this);
                    }
                    localDateWith = LocalDate.of(iCheckValidIntValue, 1, 4).plusWeeks(jLongValue - 1).with((f) chronoField, iCheckValidIntValue2);
                }
                map.remove(this);
                map.remove(fVar);
                map.remove(chronoField);
                return localDateWith;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "WeekOfWeekBasedYear";
            }
        },
        WEEK_BASED_YEAR { // from class: org.threeten.bp.temporal.IsoFields.Field.4
            @Override // org.threeten.bp.temporal.IsoFields.Field, org.threeten.bp.temporal.f
            public <R extends org.threeten.bp.temporal.a> R adjustInto(R r11, long j11) {
                if (!isSupportedBy(r11)) {
                    throw new UnsupportedTemporalTypeException("Unsupported field: WeekBasedYear");
                }
                int iCheckValidIntValue = range().checkValidIntValue(j11, Field.WEEK_BASED_YEAR);
                LocalDate localDateFrom = LocalDate.from((b) r11);
                int i11 = localDateFrom.get(ChronoField.DAY_OF_WEEK);
                int iA = Field.a(localDateFrom);
                if (iA == 53 && Field.c(iCheckValidIntValue) == 52) {
                    iA = 52;
                }
                return (R) r11.with(LocalDate.of(iCheckValidIntValue, 1, 4).plusDays((i11 - r6.get(r0)) + ((iA - 1) * 7)));
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field
            public i getBaseUnit() {
                return IsoFields.f86038e;
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field, org.threeten.bp.temporal.f
            public long getFrom(b bVar) {
                if (bVar.isSupported(this)) {
                    return Field.b(LocalDate.from(bVar));
                }
                throw new UnsupportedTemporalTypeException("Unsupported field: WeekBasedYear");
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field
            public i getRangeUnit() {
                return ChronoUnit.FOREVER;
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field, org.threeten.bp.temporal.f
            public boolean isSupportedBy(b bVar) {
                return bVar.isSupported(ChronoField.EPOCH_DAY) && Field.f(bVar);
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field, org.threeten.bp.temporal.f
            public ValueRange range() {
                return ChronoField.YEAR.range();
            }

            @Override // org.threeten.bp.temporal.IsoFields.Field, org.threeten.bp.temporal.f
            public ValueRange rangeRefinedBy(b bVar) {
                return ChronoField.YEAR.range();
            }

            @Override // java.lang.Enum
            public String toString() {
                return "WeekBasedYear";
            }
        };


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final int[] f86040a = {0, 90, BR.setting, 273, 0, 91, BR.settingEnabled, 274};

        /* JADX INFO: Access modifiers changed from: private */
        public static int a(LocalDate localDate) {
            int iOrdinal = localDate.getDayOfWeek().ordinal();
            int dayOfYear = localDate.getDayOfYear() - 1;
            int i11 = (3 - iOrdinal) + dayOfYear;
            int i12 = (i11 - ((i11 / 7) * 7)) - 3;
            if (i12 < -3) {
                i12 += 7;
            }
            if (dayOfYear < i12) {
                return (int) d(localDate.withDayOfYear(180).minusYears(1L)).getMaximum();
            }
            int i13 = ((dayOfYear - i12) / 7) + 1;
            if (i13 == 53) {
                if (!(i12 == -3 || (i12 == -2 && localDate.isLeapYear()))) {
                    return 1;
                }
            }
            return i13;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int b(LocalDate localDate) {
            int year = localDate.getYear();
            int dayOfYear = localDate.getDayOfYear();
            if (dayOfYear <= 3) {
                return dayOfYear - localDate.getDayOfWeek().ordinal() < -2 ? year - 1 : year;
            }
            if (dayOfYear >= 363) {
                return ((dayOfYear - 363) - (localDate.isLeapYear() ? 1 : 0)) - localDate.getDayOfWeek().ordinal() >= 0 ? year + 1 : year;
            }
            return year;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static int c(int i11) {
            LocalDate localDateOf = LocalDate.of(i11, 1, 1);
            if (localDateOf.getDayOfWeek() != DayOfWeek.THURSDAY) {
                return (localDateOf.getDayOfWeek() == DayOfWeek.WEDNESDAY && localDateOf.isLeapYear()) ? 53 : 52;
            }
            return 53;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static ValueRange d(LocalDate localDate) {
            return ValueRange.of(1L, c(b(localDate)));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean f(b bVar) {
            return org.threeten.bp.chrono.e.from(bVar).equals(IsoChronology.INSTANCE);
        }

        @Override // org.threeten.bp.temporal.f
        public abstract /* synthetic */ <R extends org.threeten.bp.temporal.a> R adjustInto(R r11, long j11);

        public abstract /* synthetic */ i getBaseUnit();

        public String getDisplayName(Locale locale) {
            vk0.d.h(locale, AuthenticationConstants.FACET_LOCALE);
            return toString();
        }

        @Override // org.threeten.bp.temporal.f
        public abstract /* synthetic */ long getFrom(b bVar);

        public abstract /* synthetic */ i getRangeUnit();

        @Override // org.threeten.bp.temporal.f
        public boolean isDateBased() {
            return true;
        }

        @Override // org.threeten.bp.temporal.f
        public abstract /* synthetic */ boolean isSupportedBy(b bVar);

        @Override // org.threeten.bp.temporal.f
        public boolean isTimeBased() {
            return false;
        }

        @Override // org.threeten.bp.temporal.f
        public abstract /* synthetic */ ValueRange range();

        @Override // org.threeten.bp.temporal.f
        public abstract /* synthetic */ ValueRange rangeRefinedBy(b bVar);

        @Override // org.threeten.bp.temporal.f
        public b resolve(Map<f, Long> map, b bVar, ResolverStyle resolverStyle) {
            return null;
        }

        /* synthetic */ Field(a aVar) {
            this();
        }
    }

    private enum Unit implements i {
        WEEK_BASED_YEARS("WeekBasedYears", Duration.ofSeconds(31556952)),
        QUARTER_YEARS("QuarterYears", Duration.ofSeconds(7889238));

        private final Duration duration;
        private final String name;

        Unit(String str, Duration duration) {
            this.name = str;
            this.duration = duration;
        }

        @Override // org.threeten.bp.temporal.i
        public <R extends org.threeten.bp.temporal.a> R addTo(R r11, long j11) {
            int i11 = a.f86043a[ordinal()];
            if (i11 == 1) {
                return (R) r11.with(IsoFields.f86037d, vk0.d.j(r11.get(r0), j11));
            }
            if (i11 == 2) {
                return (R) r11.plus(j11 / 256, ChronoUnit.YEARS).plus((j11 % 256) * 3, ChronoUnit.MONTHS);
            }
            throw new IllegalStateException("Unreachable");
        }

        @Override // org.threeten.bp.temporal.i
        public long between(org.threeten.bp.temporal.a aVar, org.threeten.bp.temporal.a aVar2) {
            int i11 = a.f86043a[ordinal()];
            if (i11 == 1) {
                f fVar = IsoFields.f86037d;
                return vk0.d.o(aVar2.getLong(fVar), aVar.getLong(fVar));
            }
            if (i11 == 2) {
                return aVar.until(aVar2, ChronoUnit.MONTHS) / 3;
            }
            throw new IllegalStateException("Unreachable");
        }

        @Override // org.threeten.bp.temporal.i
        public Duration getDuration() {
            return this.duration;
        }

        @Override // org.threeten.bp.temporal.i
        public boolean isDateBased() {
            return true;
        }

        @Override // org.threeten.bp.temporal.i
        public boolean isDurationEstimated() {
            return true;
        }

        @Override // org.threeten.bp.temporal.i
        public boolean isSupportedBy(org.threeten.bp.temporal.a aVar) {
            return aVar.isSupported(ChronoField.EPOCH_DAY);
        }

        @Override // org.threeten.bp.temporal.i
        public boolean isTimeBased() {
            return false;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.name;
        }
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86043a;

        static {
            int[] iArr = new int[Unit.values().length];
            f86043a = iArr;
            try {
                iArr[Unit.WEEK_BASED_YEARS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86043a[Unit.QUARTER_YEARS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }
}
