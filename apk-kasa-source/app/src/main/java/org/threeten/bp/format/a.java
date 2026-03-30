package org.threeten.bp.format;

import com.tplink.libtpmediastatistics.SSLClient;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.threeten.bp.DateTimeException;
import org.threeten.bp.Instant;
import org.threeten.bp.LocalDate;
import org.threeten.bp.LocalTime;
import org.threeten.bp.Period;
import org.threeten.bp.ZoneId;
import org.threeten.bp.ZoneOffset;
import org.threeten.bp.chrono.IsoChronology;
import org.threeten.bp.temporal.ChronoField;
import org.threeten.bp.temporal.h;

/* JADX INFO: compiled from: DateTimeBuilder.java */
/* JADX INFO: loaded from: classes8.dex */
final class a extends vk0.c implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Map<org.threeten.bp.temporal.f, Long> f85971a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    org.threeten.bp.chrono.e f85972b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ZoneId f85973c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    org.threeten.bp.chrono.a f85974d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    LocalTime f85975e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f85976f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Period f85977g;

    private a B(org.threeten.bp.temporal.f fVar, long j11) {
        this.f85971a.put(fVar, Long.valueOf(j11));
        return this;
    }

    private boolean D(ResolverStyle resolverStyle) {
        int i11 = 0;
        loop0: while (i11 < 100) {
            Iterator<Map.Entry<org.threeten.bp.temporal.f, Long>> it = this.f85971a.entrySet().iterator();
            while (it.hasNext()) {
                org.threeten.bp.temporal.f key = it.next().getKey();
                org.threeten.bp.temporal.b bVarResolve = key.resolve(this.f85971a, this, resolverStyle);
                if (bVarResolve != null) {
                    if (bVarResolve instanceof org.threeten.bp.chrono.d) {
                        org.threeten.bp.chrono.d dVar = (org.threeten.bp.chrono.d) bVarResolve;
                        ZoneId zoneId = this.f85973c;
                        if (zoneId == null) {
                            this.f85973c = dVar.getZone();
                        } else if (!zoneId.equals(dVar.getZone())) {
                            throw new DateTimeException("ChronoZonedDateTime must use the effective parsed zone: " + this.f85973c);
                        }
                        bVarResolve = dVar.toLocalDateTime();
                    }
                    if (bVarResolve instanceof org.threeten.bp.chrono.a) {
                        H(key, (org.threeten.bp.chrono.a) bVarResolve);
                    } else if (bVarResolve instanceof LocalTime) {
                        G(key, (LocalTime) bVarResolve);
                    } else {
                        if (!(bVarResolve instanceof org.threeten.bp.chrono.b)) {
                            throw new DateTimeException("Unknown type: " + bVarResolve.getClass().getName());
                        }
                        org.threeten.bp.chrono.b bVar = (org.threeten.bp.chrono.b) bVarResolve;
                        H(key, bVar.toLocalDate());
                        G(key, bVar.toLocalTime());
                    }
                } else if (!this.f85971a.containsKey(key)) {
                    break;
                }
                i11++;
            }
        }
        if (i11 != 100) {
            return i11 > 0;
        }
        throw new DateTimeException("Badly written field");
    }

    private void E() {
        if (this.f85975e == null) {
            if (this.f85971a.containsKey(ChronoField.INSTANT_SECONDS) || this.f85971a.containsKey(ChronoField.SECOND_OF_DAY) || this.f85971a.containsKey(ChronoField.SECOND_OF_MINUTE)) {
                Map<org.threeten.bp.temporal.f, Long> map = this.f85971a;
                ChronoField chronoField = ChronoField.NANO_OF_SECOND;
                if (map.containsKey(chronoField)) {
                    long jLongValue = this.f85971a.get(chronoField).longValue();
                    this.f85971a.put(ChronoField.MICRO_OF_SECOND, Long.valueOf(jLongValue / 1000));
                    this.f85971a.put(ChronoField.MILLI_OF_SECOND, Long.valueOf(jLongValue / 1000000));
                } else {
                    this.f85971a.put(chronoField, 0L);
                    this.f85971a.put(ChronoField.MICRO_OF_SECOND, 0L);
                    this.f85971a.put(ChronoField.MILLI_OF_SECOND, 0L);
                }
            }
        }
    }

    private void F() {
        LocalTime localTime;
        org.threeten.bp.chrono.a aVar = this.f85974d;
        if (aVar == null || (localTime = this.f85975e) == null) {
            return;
        }
        if (this.f85973c != null) {
            vk0.c cVarAtZone = aVar.atTime(localTime).atZone(this.f85973c);
            org.threeten.bp.temporal.f fVar = ChronoField.INSTANT_SECONDS;
            this.f85971a.put(fVar, Long.valueOf(cVarAtZone.getLong(fVar)));
        } else {
            Long l11 = this.f85971a.get(ChronoField.OFFSET_SECONDS);
            if (l11 != null) {
                vk0.c cVarAtZone2 = this.f85974d.atTime(this.f85975e).atZone(ZoneOffset.ofTotalSeconds(l11.intValue()));
                org.threeten.bp.temporal.f fVar2 = ChronoField.INSTANT_SECONDS;
                this.f85971a.put(fVar2, Long.valueOf(cVarAtZone2.getLong(fVar2)));
            }
        }
    }

    private void G(org.threeten.bp.temporal.f fVar, LocalTime localTime) {
        long nanoOfDay = localTime.toNanoOfDay();
        Long lPut = this.f85971a.put(ChronoField.NANO_OF_DAY, Long.valueOf(nanoOfDay));
        if (lPut == null || lPut.longValue() == nanoOfDay) {
            return;
        }
        throw new DateTimeException("Conflict found: " + LocalTime.ofNanoOfDay(lPut.longValue()) + " differs from " + localTime + " while resolving  " + fVar);
    }

    private void H(org.threeten.bp.temporal.f fVar, org.threeten.bp.chrono.a aVar) {
        if (!this.f85972b.equals(aVar.getChronology())) {
            throw new DateTimeException("ChronoLocalDate must use the effective parsed chronology: " + this.f85972b);
        }
        long epochDay = aVar.toEpochDay();
        Long lPut = this.f85971a.put(ChronoField.EPOCH_DAY, Long.valueOf(epochDay));
        if (lPut == null || lPut.longValue() == epochDay) {
            return;
        }
        throw new DateTimeException("Conflict found: " + LocalDate.ofEpochDay(lPut.longValue()) + " differs from " + LocalDate.ofEpochDay(epochDay) + " while resolving  " + fVar);
    }

    private void J(ResolverStyle resolverStyle) {
        Map<org.threeten.bp.temporal.f, Long> map = this.f85971a;
        ChronoField chronoField = ChronoField.HOUR_OF_DAY;
        Long l11 = map.get(chronoField);
        Map<org.threeten.bp.temporal.f, Long> map2 = this.f85971a;
        ChronoField chronoField2 = ChronoField.MINUTE_OF_HOUR;
        Long l12 = map2.get(chronoField2);
        Map<org.threeten.bp.temporal.f, Long> map3 = this.f85971a;
        ChronoField chronoField3 = ChronoField.SECOND_OF_MINUTE;
        Long l13 = map3.get(chronoField3);
        Map<org.threeten.bp.temporal.f, Long> map4 = this.f85971a;
        ChronoField chronoField4 = ChronoField.NANO_OF_SECOND;
        Long l14 = map4.get(chronoField4);
        if (l11 == null) {
            return;
        }
        if (l12 != null || (l13 == null && l14 == null)) {
            if (l12 == null || l13 != null || l14 == null) {
                if (resolverStyle != ResolverStyle.LENIENT) {
                    if (resolverStyle == ResolverStyle.SMART && l11.longValue() == 24 && ((l12 == null || l12.longValue() == 0) && ((l13 == null || l13.longValue() == 0) && (l14 == null || l14.longValue() == 0)))) {
                        l11 = 0L;
                        this.f85977g = Period.ofDays(1);
                    }
                    int iCheckValidIntValue = chronoField.checkValidIntValue(l11.longValue());
                    if (l12 != null) {
                        int iCheckValidIntValue2 = chronoField2.checkValidIntValue(l12.longValue());
                        if (l13 != null) {
                            int iCheckValidIntValue3 = chronoField3.checkValidIntValue(l13.longValue());
                            if (l14 != null) {
                                f(LocalTime.of(iCheckValidIntValue, iCheckValidIntValue2, iCheckValidIntValue3, chronoField4.checkValidIntValue(l14.longValue())));
                            } else {
                                f(LocalTime.of(iCheckValidIntValue, iCheckValidIntValue2, iCheckValidIntValue3));
                            }
                        } else if (l14 == null) {
                            f(LocalTime.of(iCheckValidIntValue, iCheckValidIntValue2));
                        }
                    } else if (l13 == null && l14 == null) {
                        f(LocalTime.of(iCheckValidIntValue, 0));
                    }
                } else {
                    long jLongValue = l11.longValue();
                    if (l12 == null) {
                        int iP = vk0.d.p(vk0.d.d(jLongValue, 24L));
                        f(LocalTime.of(vk0.d.f(jLongValue, 24), 0));
                        this.f85977g = Period.ofDays(iP);
                    } else if (l13 != null) {
                        if (l14 == null) {
                            l14 = 0L;
                        }
                        long j11 = vk0.d.j(vk0.d.j(vk0.d.j(vk0.d.m(jLongValue, 3600000000000L), vk0.d.m(l12.longValue(), 60000000000L)), vk0.d.m(l13.longValue(), 1000000000L)), l14.longValue());
                        int iD = (int) vk0.d.d(j11, 86400000000000L);
                        f(LocalTime.ofNanoOfDay(vk0.d.g(j11, 86400000000000L)));
                        this.f85977g = Period.ofDays(iD);
                    } else {
                        long j12 = vk0.d.j(vk0.d.m(jLongValue, 3600L), vk0.d.m(l12.longValue(), 60L));
                        int iD2 = (int) vk0.d.d(j12, 86400L);
                        f(LocalTime.ofSecondOfDay(vk0.d.g(j12, 86400L)));
                        this.f85977g = Period.ofDays(iD2);
                    }
                }
                this.f85971a.remove(chronoField);
                this.f85971a.remove(chronoField2);
                this.f85971a.remove(chronoField3);
                this.f85971a.remove(chronoField4);
            }
        }
    }

    private void k(LocalDate localDate) {
        if (localDate != null) {
            g(localDate);
            for (org.threeten.bp.temporal.f fVar : this.f85971a.keySet()) {
                if ((fVar instanceof ChronoField) && fVar.isDateBased()) {
                    try {
                        long j11 = localDate.getLong(fVar);
                        Long l11 = this.f85971a.get(fVar);
                        if (j11 != l11.longValue()) {
                            throw new DateTimeException("Conflict found: Field " + fVar + SSLClient.WHITE_SPACE + j11 + " differs from " + fVar + SSLClient.WHITE_SPACE + l11 + " derived from " + localDate);
                        }
                    } catch (DateTimeException unused) {
                        continue;
                    }
                }
            }
        }
    }

    private void n() {
        LocalTime localTime;
        if (this.f85971a.size() > 0) {
            org.threeten.bp.chrono.a aVar = this.f85974d;
            if (aVar != null && (localTime = this.f85975e) != null) {
                r(aVar.atTime(localTime));
                return;
            }
            if (aVar != null) {
                r(aVar);
                return;
            }
            org.threeten.bp.temporal.b bVar = this.f85975e;
            if (bVar != null) {
                r(bVar);
            }
        }
    }

    private void r(org.threeten.bp.temporal.b bVar) {
        Iterator<Map.Entry<org.threeten.bp.temporal.f, Long>> it = this.f85971a.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<org.threeten.bp.temporal.f, Long> next = it.next();
            org.threeten.bp.temporal.f key = next.getKey();
            long jLongValue = next.getValue().longValue();
            if (bVar.isSupported(key)) {
                try {
                    long j11 = bVar.getLong(key);
                    if (j11 != jLongValue) {
                        throw new DateTimeException("Cross check failed: " + key + SSLClient.WHITE_SPACE + j11 + " vs " + key + SSLClient.WHITE_SPACE + jLongValue);
                    }
                    it.remove();
                } catch (RuntimeException unused) {
                    continue;
                }
            }
        }
    }

    private Long u(org.threeten.bp.temporal.f fVar) {
        return this.f85971a.get(fVar);
    }

    private void v(ResolverStyle resolverStyle) {
        if (this.f85972b instanceof IsoChronology) {
            k(IsoChronology.INSTANCE.resolveDate(this.f85971a, resolverStyle));
            return;
        }
        Map<org.threeten.bp.temporal.f, Long> map = this.f85971a;
        ChronoField chronoField = ChronoField.EPOCH_DAY;
        if (map.containsKey(chronoField)) {
            k(LocalDate.ofEpochDay(this.f85971a.remove(chronoField).longValue()));
        }
    }

    private void w() {
        if (this.f85971a.containsKey(ChronoField.INSTANT_SECONDS)) {
            ZoneId zoneId = this.f85973c;
            if (zoneId != null) {
                x(zoneId);
                return;
            }
            Long l11 = this.f85971a.get(ChronoField.OFFSET_SECONDS);
            if (l11 != null) {
                x(ZoneOffset.ofTotalSeconds(l11.intValue()));
            }
        }
    }

    private void x(ZoneId zoneId) {
        Map<org.threeten.bp.temporal.f, Long> map = this.f85971a;
        ChronoField chronoField = ChronoField.INSTANT_SECONDS;
        org.threeten.bp.chrono.d<?> dVarZonedDateTime = this.f85972b.zonedDateTime(Instant.ofEpochSecond(map.remove(chronoField).longValue()), zoneId);
        if (this.f85974d == null) {
            g(dVarZonedDateTime.toLocalDate());
        } else {
            H(chronoField, dVarZonedDateTime.toLocalDate());
        }
        d(ChronoField.SECOND_OF_DAY, dVarZonedDateTime.toLocalTime().toSecondOfDay());
    }

    private void z(ResolverStyle resolverStyle) {
        Map<org.threeten.bp.temporal.f, Long> map = this.f85971a;
        ChronoField chronoField = ChronoField.CLOCK_HOUR_OF_DAY;
        if (map.containsKey(chronoField)) {
            long jLongValue = this.f85971a.remove(chronoField).longValue();
            if (resolverStyle != ResolverStyle.LENIENT && (resolverStyle != ResolverStyle.SMART || jLongValue != 0)) {
                chronoField.checkValidValue(jLongValue);
            }
            ChronoField chronoField2 = ChronoField.HOUR_OF_DAY;
            if (jLongValue == 24) {
                jLongValue = 0;
            }
            d(chronoField2, jLongValue);
        }
        Map<org.threeten.bp.temporal.f, Long> map2 = this.f85971a;
        ChronoField chronoField3 = ChronoField.CLOCK_HOUR_OF_AMPM;
        if (map2.containsKey(chronoField3)) {
            long jLongValue2 = this.f85971a.remove(chronoField3).longValue();
            if (resolverStyle != ResolverStyle.LENIENT && (resolverStyle != ResolverStyle.SMART || jLongValue2 != 0)) {
                chronoField3.checkValidValue(jLongValue2);
            }
            d(ChronoField.HOUR_OF_AMPM, jLongValue2 != 12 ? jLongValue2 : 0L);
        }
        ResolverStyle resolverStyle2 = ResolverStyle.LENIENT;
        if (resolverStyle != resolverStyle2) {
            Map<org.threeten.bp.temporal.f, Long> map3 = this.f85971a;
            ChronoField chronoField4 = ChronoField.AMPM_OF_DAY;
            if (map3.containsKey(chronoField4)) {
                chronoField4.checkValidValue(this.f85971a.get(chronoField4).longValue());
            }
            Map<org.threeten.bp.temporal.f, Long> map4 = this.f85971a;
            ChronoField chronoField5 = ChronoField.HOUR_OF_AMPM;
            if (map4.containsKey(chronoField5)) {
                chronoField5.checkValidValue(this.f85971a.get(chronoField5).longValue());
            }
        }
        Map<org.threeten.bp.temporal.f, Long> map5 = this.f85971a;
        ChronoField chronoField6 = ChronoField.AMPM_OF_DAY;
        if (map5.containsKey(chronoField6)) {
            Map<org.threeten.bp.temporal.f, Long> map6 = this.f85971a;
            ChronoField chronoField7 = ChronoField.HOUR_OF_AMPM;
            if (map6.containsKey(chronoField7)) {
                d(ChronoField.HOUR_OF_DAY, (this.f85971a.remove(chronoField6).longValue() * 12) + this.f85971a.remove(chronoField7).longValue());
            }
        }
        Map<org.threeten.bp.temporal.f, Long> map7 = this.f85971a;
        ChronoField chronoField8 = ChronoField.NANO_OF_DAY;
        if (map7.containsKey(chronoField8)) {
            long jLongValue3 = this.f85971a.remove(chronoField8).longValue();
            if (resolverStyle != resolverStyle2) {
                chronoField8.checkValidValue(jLongValue3);
            }
            d(ChronoField.SECOND_OF_DAY, jLongValue3 / 1000000000);
            d(ChronoField.NANO_OF_SECOND, jLongValue3 % 1000000000);
        }
        Map<org.threeten.bp.temporal.f, Long> map8 = this.f85971a;
        ChronoField chronoField9 = ChronoField.MICRO_OF_DAY;
        if (map8.containsKey(chronoField9)) {
            long jLongValue4 = this.f85971a.remove(chronoField9).longValue();
            if (resolverStyle != resolverStyle2) {
                chronoField9.checkValidValue(jLongValue4);
            }
            d(ChronoField.SECOND_OF_DAY, jLongValue4 / 1000000);
            d(ChronoField.MICRO_OF_SECOND, jLongValue4 % 1000000);
        }
        Map<org.threeten.bp.temporal.f, Long> map9 = this.f85971a;
        ChronoField chronoField10 = ChronoField.MILLI_OF_DAY;
        if (map9.containsKey(chronoField10)) {
            long jLongValue5 = this.f85971a.remove(chronoField10).longValue();
            if (resolverStyle != resolverStyle2) {
                chronoField10.checkValidValue(jLongValue5);
            }
            d(ChronoField.SECOND_OF_DAY, jLongValue5 / 1000);
            d(ChronoField.MILLI_OF_SECOND, jLongValue5 % 1000);
        }
        Map<org.threeten.bp.temporal.f, Long> map10 = this.f85971a;
        ChronoField chronoField11 = ChronoField.SECOND_OF_DAY;
        if (map10.containsKey(chronoField11)) {
            long jLongValue6 = this.f85971a.remove(chronoField11).longValue();
            if (resolverStyle != resolverStyle2) {
                chronoField11.checkValidValue(jLongValue6);
            }
            d(ChronoField.HOUR_OF_DAY, jLongValue6 / 3600);
            d(ChronoField.MINUTE_OF_HOUR, (jLongValue6 / 60) % 60);
            d(ChronoField.SECOND_OF_MINUTE, jLongValue6 % 60);
        }
        Map<org.threeten.bp.temporal.f, Long> map11 = this.f85971a;
        ChronoField chronoField12 = ChronoField.MINUTE_OF_DAY;
        if (map11.containsKey(chronoField12)) {
            long jLongValue7 = this.f85971a.remove(chronoField12).longValue();
            if (resolverStyle != resolverStyle2) {
                chronoField12.checkValidValue(jLongValue7);
            }
            d(ChronoField.HOUR_OF_DAY, jLongValue7 / 60);
            d(ChronoField.MINUTE_OF_HOUR, jLongValue7 % 60);
        }
        if (resolverStyle != resolverStyle2) {
            Map<org.threeten.bp.temporal.f, Long> map12 = this.f85971a;
            ChronoField chronoField13 = ChronoField.MILLI_OF_SECOND;
            if (map12.containsKey(chronoField13)) {
                chronoField13.checkValidValue(this.f85971a.get(chronoField13).longValue());
            }
            Map<org.threeten.bp.temporal.f, Long> map13 = this.f85971a;
            ChronoField chronoField14 = ChronoField.MICRO_OF_SECOND;
            if (map13.containsKey(chronoField14)) {
                chronoField14.checkValidValue(this.f85971a.get(chronoField14).longValue());
            }
        }
        Map<org.threeten.bp.temporal.f, Long> map14 = this.f85971a;
        ChronoField chronoField15 = ChronoField.MILLI_OF_SECOND;
        if (map14.containsKey(chronoField15)) {
            Map<org.threeten.bp.temporal.f, Long> map15 = this.f85971a;
            ChronoField chronoField16 = ChronoField.MICRO_OF_SECOND;
            if (map15.containsKey(chronoField16)) {
                d(chronoField16, (this.f85971a.remove(chronoField15).longValue() * 1000) + (this.f85971a.get(chronoField16).longValue() % 1000));
            }
        }
        Map<org.threeten.bp.temporal.f, Long> map16 = this.f85971a;
        ChronoField chronoField17 = ChronoField.MICRO_OF_SECOND;
        if (map16.containsKey(chronoField17)) {
            Map<org.threeten.bp.temporal.f, Long> map17 = this.f85971a;
            ChronoField chronoField18 = ChronoField.NANO_OF_SECOND;
            if (map17.containsKey(chronoField18)) {
                d(chronoField17, this.f85971a.get(chronoField18).longValue() / 1000);
                this.f85971a.remove(chronoField17);
            }
        }
        if (this.f85971a.containsKey(chronoField15)) {
            Map<org.threeten.bp.temporal.f, Long> map18 = this.f85971a;
            ChronoField chronoField19 = ChronoField.NANO_OF_SECOND;
            if (map18.containsKey(chronoField19)) {
                d(chronoField15, this.f85971a.get(chronoField19).longValue() / 1000000);
                this.f85971a.remove(chronoField15);
            }
        }
        if (this.f85971a.containsKey(chronoField17)) {
            d(ChronoField.NANO_OF_SECOND, this.f85971a.remove(chronoField17).longValue() * 1000);
        } else if (this.f85971a.containsKey(chronoField15)) {
            d(ChronoField.NANO_OF_SECOND, this.f85971a.remove(chronoField15).longValue() * 1000000);
        }
    }

    public a C(ResolverStyle resolverStyle, Set<org.threeten.bp.temporal.f> set) {
        org.threeten.bp.chrono.a aVar;
        if (set != null) {
            this.f85971a.keySet().retainAll(set);
        }
        w();
        v(resolverStyle);
        z(resolverStyle);
        if (D(resolverStyle)) {
            w();
            v(resolverStyle);
            z(resolverStyle);
        }
        J(resolverStyle);
        n();
        Period period = this.f85977g;
        if (period != null && !period.isZero() && (aVar = this.f85974d) != null && this.f85975e != null) {
            this.f85974d = aVar.plus((org.threeten.bp.temporal.e) this.f85977g);
            this.f85977g = Period.ZERO;
        }
        E();
        F();
        return this;
    }

    a d(org.threeten.bp.temporal.f fVar, long j11) {
        vk0.d.h(fVar, "field");
        Long lU = u(fVar);
        if (lU == null || lU.longValue() == j11) {
            return B(fVar, j11);
        }
        throw new DateTimeException("Conflict found: " + fVar + SSLClient.WHITE_SPACE + lU + " differs from " + fVar + SSLClient.WHITE_SPACE + j11 + ": " + this);
    }

    void f(LocalTime localTime) {
        this.f85975e = localTime;
    }

    void g(org.threeten.bp.chrono.a aVar) {
        this.f85974d = aVar;
    }

    @Override // org.threeten.bp.temporal.b
    public long getLong(org.threeten.bp.temporal.f fVar) {
        vk0.d.h(fVar, "field");
        Long lU = u(fVar);
        if (lU != null) {
            return lU.longValue();
        }
        org.threeten.bp.chrono.a aVar = this.f85974d;
        if (aVar != null && aVar.isSupported(fVar)) {
            return this.f85974d.getLong(fVar);
        }
        LocalTime localTime = this.f85975e;
        if (localTime != null && localTime.isSupported(fVar)) {
            return this.f85975e.getLong(fVar);
        }
        throw new DateTimeException("Field not found: " + fVar);
    }

    public <R> R h(h<R> hVar) {
        return hVar.a(this);
    }

    @Override // org.threeten.bp.temporal.b
    public boolean isSupported(org.threeten.bp.temporal.f fVar) {
        org.threeten.bp.chrono.a aVar;
        LocalTime localTime;
        if (fVar == null) {
            return false;
        }
        return this.f85971a.containsKey(fVar) || ((aVar = this.f85974d) != null && aVar.isSupported(fVar)) || ((localTime = this.f85975e) != null && localTime.isSupported(fVar));
    }

    @Override // vk0.c, org.threeten.bp.temporal.b
    public <R> R query(h<R> hVar) {
        if (hVar == org.threeten.bp.temporal.g.g()) {
            return (R) this.f85973c;
        }
        if (hVar == org.threeten.bp.temporal.g.a()) {
            return (R) this.f85972b;
        }
        if (hVar == org.threeten.bp.temporal.g.b()) {
            org.threeten.bp.chrono.a aVar = this.f85974d;
            if (aVar != null) {
                return (R) LocalDate.from((org.threeten.bp.temporal.b) aVar);
            }
            return null;
        }
        if (hVar == org.threeten.bp.temporal.g.c()) {
            return (R) this.f85975e;
        }
        if (hVar == org.threeten.bp.temporal.g.f() || hVar == org.threeten.bp.temporal.g.d()) {
            return hVar.a(this);
        }
        if (hVar == org.threeten.bp.temporal.g.e()) {
            return null;
        }
        return hVar.a(this);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("DateTimeBuilder[");
        if (this.f85971a.size() > 0) {
            sb2.append("fields=");
            sb2.append(this.f85971a);
        }
        sb2.append(", ");
        sb2.append(this.f85972b);
        sb2.append(", ");
        sb2.append(this.f85973c);
        sb2.append(", ");
        sb2.append(this.f85974d);
        sb2.append(", ");
        sb2.append(this.f85975e);
        sb2.append(']');
        return sb2.toString();
    }
}
