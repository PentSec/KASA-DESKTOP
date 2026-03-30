package org.threeten.bp.chrono;

import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.Serializable;
import org.threeten.bp.LocalTime;
import org.threeten.bp.ZoneId;
import org.threeten.bp.chrono.a;
import org.threeten.bp.temporal.ChronoField;
import org.threeten.bp.temporal.ChronoUnit;
import org.threeten.bp.temporal.ValueRange;
import org.threeten.bp.temporal.i;

/* JADX INFO: loaded from: classes8.dex */
final class ChronoLocalDateTimeImpl<D extends org.threeten.bp.chrono.a> extends b<D> implements Serializable {
    private static final long serialVersionUID = 4556003607393004514L;
    private final D date;
    private final LocalTime time;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f85908a;

        static {
            int[] iArr = new int[ChronoUnit.values().length];
            f85908a = iArr;
            try {
                iArr[ChronoUnit.NANOS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f85908a[ChronoUnit.MICROS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f85908a[ChronoUnit.MILLIS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f85908a[ChronoUnit.SECONDS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f85908a[ChronoUnit.MINUTES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f85908a[ChronoUnit.HOURS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f85908a[ChronoUnit.HALF_DAYS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private ChronoLocalDateTimeImpl(D d11, LocalTime localTime) {
        vk0.d.h(d11, "date");
        vk0.d.h(localTime, "time");
        this.date = d11;
        this.time = localTime;
    }

    private ChronoLocalDateTimeImpl<D> d(long j11) {
        return n(this.date.plus(j11, ChronoUnit.DAYS), this.time);
    }

    private ChronoLocalDateTimeImpl<D> f(long j11) {
        return k(this.date, j11, 0L, 0L, 0L);
    }

    private ChronoLocalDateTimeImpl<D> g(long j11) {
        return k(this.date, 0L, j11, 0L, 0L);
    }

    private ChronoLocalDateTimeImpl<D> h(long j11) {
        return k(this.date, 0L, 0L, 0L, j11);
    }

    private ChronoLocalDateTimeImpl<D> k(D d11, long j11, long j12, long j13, long j14) {
        if ((j11 | j12 | j13 | j14) == 0) {
            return n(d11, this.time);
        }
        long nanoOfDay = this.time.toNanoOfDay();
        long j15 = (j14 % 86400000000000L) + ((j13 % 86400) * 1000000000) + ((j12 % 1440) * 60000000000L) + ((j11 % 24) * 3600000000000L) + nanoOfDay;
        long jD = (j14 / 86400000000000L) + (j13 / 86400) + (j12 / 1440) + (j11 / 24) + vk0.d.d(j15, 86400000000000L);
        long jG = vk0.d.g(j15, 86400000000000L);
        return n(d11.plus(jD, ChronoUnit.DAYS), jG == nanoOfDay ? this.time : LocalTime.ofNanoOfDay(jG));
    }

    private ChronoLocalDateTimeImpl<D> n(org.threeten.bp.temporal.a aVar, LocalTime localTime) {
        D d11 = this.date;
        return (d11 == aVar && this.time == localTime) ? this : new ChronoLocalDateTimeImpl<>(d11.getChronology().ensureChronoLocalDate(aVar), localTime);
    }

    static <R extends org.threeten.bp.chrono.a> ChronoLocalDateTimeImpl<R> of(R r11, LocalTime localTime) {
        return new ChronoLocalDateTimeImpl<>(r11, localTime);
    }

    static b<?> readExternal(ObjectInput objectInput) throws IOException, ClassNotFoundException {
        return ((org.threeten.bp.chrono.a) objectInput.readObject()).atTime((LocalTime) objectInput.readObject());
    }

    private Object writeReplace() {
        return new Ser((byte) 12, this);
    }

    @Override // org.threeten.bp.chrono.b
    public d<D> atZone(ZoneId zoneId) {
        return ChronoZonedDateTimeImpl.ofBest(this, zoneId, null);
    }

    @Override // vk0.c, org.threeten.bp.temporal.b
    public int get(org.threeten.bp.temporal.f fVar) {
        return fVar instanceof ChronoField ? fVar.isTimeBased() ? this.time.get(fVar) : this.date.get(fVar) : range(fVar).checkValidIntValue(getLong(fVar), fVar);
    }

    @Override // org.threeten.bp.temporal.b
    public long getLong(org.threeten.bp.temporal.f fVar) {
        return fVar instanceof ChronoField ? fVar.isTimeBased() ? this.time.getLong(fVar) : this.date.getLong(fVar) : fVar.getFrom(this);
    }

    @Override // org.threeten.bp.temporal.b
    public boolean isSupported(org.threeten.bp.temporal.f fVar) {
        return fVar instanceof ChronoField ? fVar.isDateBased() || fVar.isTimeBased() : fVar != null && fVar.isSupportedBy(this);
    }

    ChronoLocalDateTimeImpl<D> plusSeconds(long j11) {
        return k(this.date, 0L, 0L, j11, 0L);
    }

    @Override // vk0.c, org.threeten.bp.temporal.b
    public ValueRange range(org.threeten.bp.temporal.f fVar) {
        return fVar instanceof ChronoField ? fVar.isTimeBased() ? this.time.range(fVar) : this.date.range(fVar) : fVar.rangeRefinedBy(this);
    }

    @Override // org.threeten.bp.chrono.b
    public D toLocalDate() {
        return this.date;
    }

    @Override // org.threeten.bp.chrono.b
    public LocalTime toLocalTime() {
        return this.time;
    }

    @Override // org.threeten.bp.temporal.a
    public long until(org.threeten.bp.temporal.a aVar, i iVar) {
        b<?> bVarLocalDateTime = toLocalDate().getChronology().localDateTime(aVar);
        if (!(iVar instanceof ChronoUnit)) {
            return iVar.between(this, bVarLocalDateTime);
        }
        ChronoUnit chronoUnit = (ChronoUnit) iVar;
        if (!chronoUnit.isTimeBased()) {
            org.threeten.bp.chrono.a localDate = bVarLocalDateTime.toLocalDate();
            if (bVarLocalDateTime.toLocalTime().isBefore(this.time)) {
                localDate = localDate.minus(1L, (i) ChronoUnit.DAYS);
            }
            return this.date.until(localDate, iVar);
        }
        ChronoField chronoField = ChronoField.EPOCH_DAY;
        long jM = bVarLocalDateTime.getLong(chronoField) - this.date.getLong(chronoField);
        switch (a.f85908a[chronoUnit.ordinal()]) {
            case 1:
                jM = vk0.d.m(jM, 86400000000000L);
                break;
            case 2:
                jM = vk0.d.m(jM, 86400000000L);
                break;
            case 3:
                jM = vk0.d.m(jM, 86400000L);
                break;
            case 4:
                jM = vk0.d.l(jM, 86400);
                break;
            case 5:
                jM = vk0.d.l(jM, 1440);
                break;
            case 6:
                jM = vk0.d.l(jM, 24);
                break;
            case 7:
                jM = vk0.d.l(jM, 2);
                break;
        }
        return vk0.d.j(jM, this.time.until(bVarLocalDateTime.toLocalTime(), iVar));
    }

    void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeObject(this.date);
        objectOutput.writeObject(this.time);
    }

    @Override // org.threeten.bp.chrono.b, org.threeten.bp.temporal.a
    public ChronoLocalDateTimeImpl<D> plus(long j11, i iVar) {
        if (iVar instanceof ChronoUnit) {
            switch (a.f85908a[((ChronoUnit) iVar).ordinal()]) {
                case 1:
                    return h(j11);
                case 2:
                    return d(j11 / 86400000000L).h((j11 % 86400000000L) * 1000);
                case 3:
                    return d(j11 / 86400000).h((j11 % 86400000) * 1000000);
                case 4:
                    return plusSeconds(j11);
                case 5:
                    return g(j11);
                case 6:
                    return f(j11);
                case 7:
                    return d(j11 / 256).f((j11 % 256) * 12);
                default:
                    return n(this.date.plus(j11, iVar), this.time);
            }
        }
        return this.date.getChronology().ensureChronoLocalDateTime(iVar.addTo(this, j11));
    }

    public boolean isSupported(i iVar) {
        return iVar instanceof ChronoUnit ? iVar.isDateBased() || iVar.isTimeBased() : iVar != null && iVar.isSupportedBy(this);
    }

    @Override // org.threeten.bp.chrono.b, vk0.b, org.threeten.bp.temporal.a
    public ChronoLocalDateTimeImpl<D> with(org.threeten.bp.temporal.c cVar) {
        if (cVar instanceof org.threeten.bp.chrono.a) {
            return n((org.threeten.bp.chrono.a) cVar, this.time);
        }
        if (cVar instanceof LocalTime) {
            return n(this.date, (LocalTime) cVar);
        }
        if (cVar instanceof ChronoLocalDateTimeImpl) {
            return this.date.getChronology().ensureChronoLocalDateTime((ChronoLocalDateTimeImpl) cVar);
        }
        return this.date.getChronology().ensureChronoLocalDateTime((ChronoLocalDateTimeImpl) cVar.adjustInto(this));
    }

    @Override // org.threeten.bp.chrono.b, org.threeten.bp.temporal.a
    public ChronoLocalDateTimeImpl<D> with(org.threeten.bp.temporal.f fVar, long j11) {
        if (fVar instanceof ChronoField) {
            if (fVar.isTimeBased()) {
                return n(this.date, this.time.with(fVar, j11));
            }
            return n(this.date.with(fVar, j11), this.time);
        }
        return this.date.getChronology().ensureChronoLocalDateTime(fVar.adjustInto(this, j11));
    }
}
