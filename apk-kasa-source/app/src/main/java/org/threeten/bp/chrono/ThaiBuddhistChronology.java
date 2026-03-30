package org.threeten.bp.chrono;

import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.threeten.bp.Clock;
import org.threeten.bp.DateTimeException;
import org.threeten.bp.DayOfWeek;
import org.threeten.bp.Instant;
import org.threeten.bp.LocalDate;
import org.threeten.bp.ZoneId;
import org.threeten.bp.format.ResolverStyle;
import org.threeten.bp.temporal.ChronoField;
import org.threeten.bp.temporal.ChronoUnit;
import org.threeten.bp.temporal.ValueRange;
import org.threeten.bp.temporal.i;

/* JADX INFO: loaded from: classes8.dex */
public final class ThaiBuddhistChronology extends e implements Serializable {
    private static final HashMap<String, String[]> ERA_FULL_NAMES;
    private static final HashMap<String, String[]> ERA_NARROW_NAMES;
    private static final HashMap<String, String[]> ERA_SHORT_NAMES;
    private static final String FALLBACK_LANGUAGE = "en";
    public static final ThaiBuddhistChronology INSTANCE = new ThaiBuddhistChronology();
    private static final String TARGET_LANGUAGE = "th";
    static final int YEARS_DIFFERENCE = 543;
    private static final long serialVersionUID = 2775954514031616474L;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f85915a;

        static {
            int[] iArr = new int[ChronoField.values().length];
            f85915a = iArr;
            try {
                iArr[ChronoField.PROLEPTIC_MONTH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f85915a[ChronoField.YEAR_OF_ERA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f85915a[ChronoField.YEAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static {
        HashMap<String, String[]> map = new HashMap<>();
        ERA_NARROW_NAMES = map;
        HashMap<String, String[]> map2 = new HashMap<>();
        ERA_SHORT_NAMES = map2;
        HashMap<String, String[]> map3 = new HashMap<>();
        ERA_FULL_NAMES = map3;
        map.put(FALLBACK_LANGUAGE, new String[]{"BB", "BE"});
        map.put(TARGET_LANGUAGE, new String[]{"BB", "BE"});
        map2.put(FALLBACK_LANGUAGE, new String[]{"B.B.", "B.E."});
        map2.put(TARGET_LANGUAGE, new String[]{"พ.ศ.", "ปีก่อนคริสต์กาลที่"});
        map3.put(FALLBACK_LANGUAGE, new String[]{"Before Buddhist", "Budhhist Era"});
        map3.put(TARGET_LANGUAGE, new String[]{"พุทธศักราช", "ปีก่อนคริสต์กาลที่"});
    }

    private ThaiBuddhistChronology() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    @Override // org.threeten.bp.chrono.e
    public List<f> eras() {
        return Arrays.asList(ThaiBuddhistEra.values());
    }

    @Override // org.threeten.bp.chrono.e
    public String getCalendarType() {
        return "buddhist";
    }

    @Override // org.threeten.bp.chrono.e
    public String getId() {
        return "ThaiBuddhist";
    }

    @Override // org.threeten.bp.chrono.e
    public boolean isLeapYear(long j11) {
        return IsoChronology.INSTANCE.isLeapYear(j11 - 543);
    }

    @Override // org.threeten.bp.chrono.e
    public b<ThaiBuddhistDate> localDateTime(org.threeten.bp.temporal.b bVar) {
        return super.localDateTime(bVar);
    }

    @Override // org.threeten.bp.chrono.e
    public int prolepticYear(f fVar, int i11) {
        if (fVar instanceof ThaiBuddhistEra) {
            return fVar == ThaiBuddhistEra.BE ? i11 : 1 - i11;
        }
        throw new ClassCastException("Era must be BuddhistEra");
    }

    @Override // org.threeten.bp.chrono.e
    public ValueRange range(ChronoField chronoField) {
        int i11 = a.f85915a[chronoField.ordinal()];
        if (i11 == 1) {
            ValueRange valueRangeRange = ChronoField.PROLEPTIC_MONTH.range();
            return ValueRange.of(valueRangeRange.getMinimum() + 6516, valueRangeRange.getMaximum() + 6516);
        }
        if (i11 == 2) {
            ValueRange valueRangeRange2 = ChronoField.YEAR.range();
            return ValueRange.of(1L, 1 + (-(valueRangeRange2.getMinimum() + 543)), valueRangeRange2.getMaximum() + 543);
        }
        if (i11 != 3) {
            return chronoField.range();
        }
        ValueRange valueRangeRange3 = ChronoField.YEAR.range();
        return ValueRange.of(valueRangeRange3.getMinimum() + 543, valueRangeRange3.getMaximum() + 543);
    }

    @Override // org.threeten.bp.chrono.e
    public /* bridge */ /* synthetic */ org.threeten.bp.chrono.a resolveDate(Map map, ResolverStyle resolverStyle) {
        return resolveDate((Map<org.threeten.bp.temporal.f, Long>) map, resolverStyle);
    }

    @Override // org.threeten.bp.chrono.e
    public d<ThaiBuddhistDate> zonedDateTime(org.threeten.bp.temporal.b bVar) {
        return super.zonedDateTime(bVar);
    }

    @Override // org.threeten.bp.chrono.e
    public ThaiBuddhistDate dateEpochDay(long j11) {
        return new ThaiBuddhistDate(LocalDate.ofEpochDay(j11));
    }

    @Override // org.threeten.bp.chrono.e
    public ThaiBuddhistEra eraOf(int i11) {
        return ThaiBuddhistEra.of(i11);
    }

    @Override // org.threeten.bp.chrono.e
    public ThaiBuddhistDate resolveDate(Map<org.threeten.bp.temporal.f, Long> map, ResolverStyle resolverStyle) {
        ChronoField chronoField = ChronoField.EPOCH_DAY;
        if (map.containsKey(chronoField)) {
            return dateEpochDay(map.remove(chronoField).longValue());
        }
        ChronoField chronoField2 = ChronoField.PROLEPTIC_MONTH;
        Long lRemove = map.remove(chronoField2);
        if (lRemove != null) {
            if (resolverStyle != ResolverStyle.LENIENT) {
                chronoField2.checkValidValue(lRemove.longValue());
            }
            updateResolveMap(map, ChronoField.MONTH_OF_YEAR, vk0.d.f(lRemove.longValue(), 12) + 1);
            updateResolveMap(map, ChronoField.YEAR, vk0.d.d(lRemove.longValue(), 12L));
        }
        ChronoField chronoField3 = ChronoField.YEAR_OF_ERA;
        Long lRemove2 = map.remove(chronoField3);
        if (lRemove2 != null) {
            if (resolverStyle != ResolverStyle.LENIENT) {
                chronoField3.checkValidValue(lRemove2.longValue());
            }
            Long lRemove3 = map.remove(ChronoField.ERA);
            if (lRemove3 == null) {
                ChronoField chronoField4 = ChronoField.YEAR;
                Long l11 = map.get(chronoField4);
                if (resolverStyle != ResolverStyle.STRICT) {
                    updateResolveMap(map, chronoField4, (l11 == null || l11.longValue() > 0) ? lRemove2.longValue() : vk0.d.o(1L, lRemove2.longValue()));
                } else if (l11 != null) {
                    updateResolveMap(map, chronoField4, l11.longValue() > 0 ? lRemove2.longValue() : vk0.d.o(1L, lRemove2.longValue()));
                } else {
                    map.put(chronoField3, lRemove2);
                }
            } else if (lRemove3.longValue() == 1) {
                updateResolveMap(map, ChronoField.YEAR, lRemove2.longValue());
            } else {
                if (lRemove3.longValue() != 0) {
                    throw new DateTimeException("Invalid value for era: " + lRemove3);
                }
                updateResolveMap(map, ChronoField.YEAR, vk0.d.o(1L, lRemove2.longValue()));
            }
        } else {
            ChronoField chronoField5 = ChronoField.ERA;
            if (map.containsKey(chronoField5)) {
                chronoField5.checkValidValue(map.get(chronoField5).longValue());
            }
        }
        ChronoField chronoField6 = ChronoField.YEAR;
        if (!map.containsKey(chronoField6)) {
            return null;
        }
        ChronoField chronoField7 = ChronoField.MONTH_OF_YEAR;
        if (map.containsKey(chronoField7)) {
            ChronoField chronoField8 = ChronoField.DAY_OF_MONTH;
            if (map.containsKey(chronoField8)) {
                int iCheckValidIntValue = chronoField6.checkValidIntValue(map.remove(chronoField6).longValue());
                if (resolverStyle == ResolverStyle.LENIENT) {
                    return date(iCheckValidIntValue, 1, 1).plusMonths(vk0.d.o(map.remove(chronoField7).longValue(), 1L)).plusDays(vk0.d.o(map.remove(chronoField8).longValue(), 1L));
                }
                int iCheckValidIntValue2 = range(chronoField7).checkValidIntValue(map.remove(chronoField7).longValue(), chronoField7);
                int iCheckValidIntValue3 = range(chronoField8).checkValidIntValue(map.remove(chronoField8).longValue(), chronoField8);
                if (resolverStyle == ResolverStyle.SMART && iCheckValidIntValue3 > 28) {
                    iCheckValidIntValue3 = Math.min(iCheckValidIntValue3, date(iCheckValidIntValue, iCheckValidIntValue2, 1).lengthOfMonth());
                }
                return date(iCheckValidIntValue, iCheckValidIntValue2, iCheckValidIntValue3);
            }
            ChronoField chronoField9 = ChronoField.ALIGNED_WEEK_OF_MONTH;
            if (map.containsKey(chronoField9)) {
                ChronoField chronoField10 = ChronoField.ALIGNED_DAY_OF_WEEK_IN_MONTH;
                if (map.containsKey(chronoField10)) {
                    int iCheckValidIntValue4 = chronoField6.checkValidIntValue(map.remove(chronoField6).longValue());
                    if (resolverStyle == ResolverStyle.LENIENT) {
                        return date(iCheckValidIntValue4, 1, 1).plus(vk0.d.o(map.remove(chronoField7).longValue(), 1L), (i) ChronoUnit.MONTHS).plus(vk0.d.o(map.remove(chronoField9).longValue(), 1L), (i) ChronoUnit.WEEKS).plus(vk0.d.o(map.remove(chronoField10).longValue(), 1L), (i) ChronoUnit.DAYS);
                    }
                    int iCheckValidIntValue5 = chronoField7.checkValidIntValue(map.remove(chronoField7).longValue());
                    ThaiBuddhistDate thaiBuddhistDatePlus = date(iCheckValidIntValue4, iCheckValidIntValue5, 1).plus(((chronoField9.checkValidIntValue(map.remove(chronoField9).longValue()) - 1) * 7) + (chronoField10.checkValidIntValue(map.remove(chronoField10).longValue()) - 1), (i) ChronoUnit.DAYS);
                    if (resolverStyle != ResolverStyle.STRICT || thaiBuddhistDatePlus.get(chronoField7) == iCheckValidIntValue5) {
                        return thaiBuddhistDatePlus;
                    }
                    throw new DateTimeException("Strict mode rejected date parsed to a different month");
                }
                ChronoField chronoField11 = ChronoField.DAY_OF_WEEK;
                if (map.containsKey(chronoField11)) {
                    int iCheckValidIntValue6 = chronoField6.checkValidIntValue(map.remove(chronoField6).longValue());
                    if (resolverStyle == ResolverStyle.LENIENT) {
                        return date(iCheckValidIntValue6, 1, 1).plus(vk0.d.o(map.remove(chronoField7).longValue(), 1L), (i) ChronoUnit.MONTHS).plus(vk0.d.o(map.remove(chronoField9).longValue(), 1L), (i) ChronoUnit.WEEKS).plus(vk0.d.o(map.remove(chronoField11).longValue(), 1L), (i) ChronoUnit.DAYS);
                    }
                    int iCheckValidIntValue7 = chronoField7.checkValidIntValue(map.remove(chronoField7).longValue());
                    ThaiBuddhistDate thaiBuddhistDateWith = date(iCheckValidIntValue6, iCheckValidIntValue7, 1).plus(chronoField9.checkValidIntValue(map.remove(chronoField9).longValue()) - 1, (i) ChronoUnit.WEEKS).with(org.threeten.bp.temporal.d.a(DayOfWeek.of(chronoField11.checkValidIntValue(map.remove(chronoField11).longValue()))));
                    if (resolverStyle != ResolverStyle.STRICT || thaiBuddhistDateWith.get(chronoField7) == iCheckValidIntValue7) {
                        return thaiBuddhistDateWith;
                    }
                    throw new DateTimeException("Strict mode rejected date parsed to a different month");
                }
            }
        }
        ChronoField chronoField12 = ChronoField.DAY_OF_YEAR;
        if (map.containsKey(chronoField12)) {
            int iCheckValidIntValue8 = chronoField6.checkValidIntValue(map.remove(chronoField6).longValue());
            if (resolverStyle == ResolverStyle.LENIENT) {
                return dateYearDay(iCheckValidIntValue8, 1).plusDays(vk0.d.o(map.remove(chronoField12).longValue(), 1L));
            }
            return dateYearDay(iCheckValidIntValue8, chronoField12.checkValidIntValue(map.remove(chronoField12).longValue()));
        }
        ChronoField chronoField13 = ChronoField.ALIGNED_WEEK_OF_YEAR;
        if (!map.containsKey(chronoField13)) {
            return null;
        }
        ChronoField chronoField14 = ChronoField.ALIGNED_DAY_OF_WEEK_IN_YEAR;
        if (map.containsKey(chronoField14)) {
            int iCheckValidIntValue9 = chronoField6.checkValidIntValue(map.remove(chronoField6).longValue());
            if (resolverStyle == ResolverStyle.LENIENT) {
                return date(iCheckValidIntValue9, 1, 1).plus(vk0.d.o(map.remove(chronoField13).longValue(), 1L), (i) ChronoUnit.WEEKS).plus(vk0.d.o(map.remove(chronoField14).longValue(), 1L), (i) ChronoUnit.DAYS);
            }
            ThaiBuddhistDate thaiBuddhistDatePlusDays = date(iCheckValidIntValue9, 1, 1).plusDays(((chronoField13.checkValidIntValue(map.remove(chronoField13).longValue()) - 1) * 7) + (chronoField14.checkValidIntValue(map.remove(chronoField14).longValue()) - 1));
            if (resolverStyle != ResolverStyle.STRICT || thaiBuddhistDatePlusDays.get(chronoField6) == iCheckValidIntValue9) {
                return thaiBuddhistDatePlusDays;
            }
            throw new DateTimeException("Strict mode rejected date parsed to a different year");
        }
        ChronoField chronoField15 = ChronoField.DAY_OF_WEEK;
        if (!map.containsKey(chronoField15)) {
            return null;
        }
        int iCheckValidIntValue10 = chronoField6.checkValidIntValue(map.remove(chronoField6).longValue());
        if (resolverStyle == ResolverStyle.LENIENT) {
            return date(iCheckValidIntValue10, 1, 1).plus(vk0.d.o(map.remove(chronoField13).longValue(), 1L), (i) ChronoUnit.WEEKS).plus(vk0.d.o(map.remove(chronoField15).longValue(), 1L), (i) ChronoUnit.DAYS);
        }
        ThaiBuddhistDate thaiBuddhistDateWith2 = date(iCheckValidIntValue10, 1, 1).plus(chronoField13.checkValidIntValue(map.remove(chronoField13).longValue()) - 1, (i) ChronoUnit.WEEKS).with(org.threeten.bp.temporal.d.a(DayOfWeek.of(chronoField15.checkValidIntValue(map.remove(chronoField15).longValue()))));
        if (resolverStyle != ResolverStyle.STRICT || thaiBuddhistDateWith2.get(chronoField6) == iCheckValidIntValue10) {
            return thaiBuddhistDateWith2;
        }
        throw new DateTimeException("Strict mode rejected date parsed to a different month");
    }

    @Override // org.threeten.bp.chrono.e
    public d<ThaiBuddhistDate> zonedDateTime(Instant instant, ZoneId zoneId) {
        return super.zonedDateTime(instant, zoneId);
    }

    @Override // org.threeten.bp.chrono.e
    public ThaiBuddhistDate dateYearDay(f fVar, int i11, int i12) {
        return (ThaiBuddhistDate) super.dateYearDay(fVar, i11, i12);
    }

    @Override // org.threeten.bp.chrono.e
    public ThaiBuddhistDate date(f fVar, int i11, int i12, int i13) {
        return (ThaiBuddhistDate) super.date(fVar, i11, i12, i13);
    }

    @Override // org.threeten.bp.chrono.e
    public ThaiBuddhistDate dateNow() {
        return (ThaiBuddhistDate) super.dateNow();
    }

    @Override // org.threeten.bp.chrono.e
    public ThaiBuddhistDate dateYearDay(int i11, int i12) {
        return new ThaiBuddhistDate(LocalDate.ofYearDay(i11 - 543, i12));
    }

    @Override // org.threeten.bp.chrono.e
    public ThaiBuddhistDate date(int i11, int i12, int i13) {
        return new ThaiBuddhistDate(LocalDate.of(i11 - 543, i12, i13));
    }

    @Override // org.threeten.bp.chrono.e
    public ThaiBuddhistDate dateNow(ZoneId zoneId) {
        return (ThaiBuddhistDate) super.dateNow(zoneId);
    }

    @Override // org.threeten.bp.chrono.e
    public ThaiBuddhistDate date(org.threeten.bp.temporal.b bVar) {
        if (bVar instanceof ThaiBuddhistDate) {
            return (ThaiBuddhistDate) bVar;
        }
        return new ThaiBuddhistDate(LocalDate.from(bVar));
    }

    @Override // org.threeten.bp.chrono.e
    public ThaiBuddhistDate dateNow(Clock clock) {
        vk0.d.h(clock, RtspHeaders.Values.CLOCK);
        return (ThaiBuddhistDate) super.dateNow(clock);
    }
}
