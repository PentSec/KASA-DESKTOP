package org.threeten.bp.chrono;

import androidx.core.location.LocationRequestCompat;
import java.io.Serializable;
import org.threeten.bp.DateTimeException;
import org.threeten.bp.LocalDate;
import org.threeten.bp.LocalTime;
import org.threeten.bp.chrono.a;
import org.threeten.bp.temporal.ChronoUnit;
import org.threeten.bp.temporal.i;

/* JADX INFO: loaded from: classes8.dex */
abstract class ChronoDateImpl<D extends org.threeten.bp.chrono.a> extends org.threeten.bp.chrono.a implements Serializable {
    private static final long serialVersionUID = 6282433883239719096L;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f85907a;

        static {
            int[] iArr = new int[ChronoUnit.values().length];
            f85907a = iArr;
            try {
                iArr[ChronoUnit.DAYS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f85907a[ChronoUnit.WEEKS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f85907a[ChronoUnit.MONTHS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f85907a[ChronoUnit.YEARS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f85907a[ChronoUnit.DECADES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f85907a[ChronoUnit.CENTURIES.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f85907a[ChronoUnit.MILLENNIA.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    ChronoDateImpl() {
    }

    @Override // org.threeten.bp.chrono.a
    public b<?> atTime(LocalTime localTime) {
        return ChronoLocalDateTimeImpl.of(this, localTime);
    }

    @Override // org.threeten.bp.temporal.b
    public abstract /* synthetic */ long getLong(org.threeten.bp.temporal.f fVar);

    ChronoDateImpl<D> minusDays(long j11) {
        return j11 == Long.MIN_VALUE ? plusDays(LocationRequestCompat.PASSIVE_INTERVAL).plusDays(1L) : plusDays(-j11);
    }

    ChronoDateImpl<D> minusMonths(long j11) {
        return j11 == Long.MIN_VALUE ? plusMonths(LocationRequestCompat.PASSIVE_INTERVAL).plusMonths(1L) : plusMonths(-j11);
    }

    ChronoDateImpl<D> minusWeeks(long j11) {
        return j11 == Long.MIN_VALUE ? plusWeeks(LocationRequestCompat.PASSIVE_INTERVAL).plusWeeks(1L) : plusWeeks(-j11);
    }

    ChronoDateImpl<D> minusYears(long j11) {
        return j11 == Long.MIN_VALUE ? plusYears(LocationRequestCompat.PASSIVE_INTERVAL).plusYears(1L) : plusYears(-j11);
    }

    abstract ChronoDateImpl<D> plusDays(long j11);

    abstract ChronoDateImpl<D> plusMonths(long j11);

    ChronoDateImpl<D> plusWeeks(long j11) {
        return plusDays(vk0.d.l(j11, 7));
    }

    abstract ChronoDateImpl<D> plusYears(long j11);

    @Override // org.threeten.bp.temporal.a
    public long until(org.threeten.bp.temporal.a aVar, i iVar) {
        org.threeten.bp.chrono.a aVarDate = getChronology().date(aVar);
        return iVar instanceof ChronoUnit ? LocalDate.from((org.threeten.bp.temporal.b) this).until(aVarDate, iVar) : iVar.between(this, aVarDate);
    }

    @Override // org.threeten.bp.chrono.a, org.threeten.bp.temporal.a
    public ChronoDateImpl<D> plus(long j11, i iVar) {
        if (iVar instanceof ChronoUnit) {
            switch (a.f85907a[((ChronoUnit) iVar).ordinal()]) {
                case 1:
                    return plusDays(j11);
                case 2:
                    return plusDays(vk0.d.l(j11, 7));
                case 3:
                    return plusMonths(j11);
                case 4:
                    return plusYears(j11);
                case 5:
                    return plusYears(vk0.d.l(j11, 10));
                case 6:
                    return plusYears(vk0.d.l(j11, 100));
                case 7:
                    return plusYears(vk0.d.l(j11, 1000));
                default:
                    throw new DateTimeException(iVar + " not valid for chronology " + getChronology().getId());
            }
        }
        return (ChronoDateImpl) getChronology().ensureChronoLocalDate(iVar.addTo(this, j11));
    }

    @Override // org.threeten.bp.chrono.a
    public c until(org.threeten.bp.chrono.a aVar) {
        throw new UnsupportedOperationException("Not supported in ThreeTen backport");
    }
}
