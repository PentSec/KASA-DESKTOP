package org.threeten.bp.chrono;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.threeten.bp.DateTimeException;
import org.threeten.bp.temporal.ChronoField;
import org.threeten.bp.temporal.ChronoUnit;
import org.threeten.bp.temporal.UnsupportedTemporalTypeException;
import org.threeten.bp.temporal.g;
import org.threeten.bp.temporal.i;

/* JADX INFO: loaded from: classes8.dex */
final class ChronoPeriodImpl extends c implements Serializable {
    private static final long serialVersionUID = 275618735781L;
    private final e chronology;
    private final int days;
    private final int months;
    private final int years;

    public ChronoPeriodImpl(e eVar, int i11, int i12, int i13) {
        this.chronology = eVar;
        this.years = i11;
        this.months = i12;
        this.days = i13;
    }

    @Override // org.threeten.bp.chrono.c, org.threeten.bp.temporal.e
    public org.threeten.bp.temporal.a addTo(org.threeten.bp.temporal.a aVar) {
        vk0.d.h(aVar, "temporal");
        e eVar = (e) aVar.query(g.a());
        if (eVar != null && !this.chronology.equals(eVar)) {
            throw new DateTimeException("Invalid chronology, required: " + this.chronology.getId() + ", but was: " + eVar.getId());
        }
        int i11 = this.years;
        if (i11 != 0) {
            aVar = aVar.plus(i11, ChronoUnit.YEARS);
        }
        int i12 = this.months;
        if (i12 != 0) {
            aVar = aVar.plus(i12, ChronoUnit.MONTHS);
        }
        int i13 = this.days;
        return i13 != 0 ? aVar.plus(i13, ChronoUnit.DAYS) : aVar;
    }

    @Override // org.threeten.bp.chrono.c
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChronoPeriodImpl)) {
            return false;
        }
        ChronoPeriodImpl chronoPeriodImpl = (ChronoPeriodImpl) obj;
        return this.years == chronoPeriodImpl.years && this.months == chronoPeriodImpl.months && this.days == chronoPeriodImpl.days && this.chronology.equals(chronoPeriodImpl.chronology);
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
    public e getChronology() {
        return this.chronology;
    }

    @Override // org.threeten.bp.chrono.c, org.threeten.bp.temporal.e
    public List<i> getUnits() {
        return Collections.unmodifiableList(Arrays.asList(ChronoUnit.YEARS, ChronoUnit.MONTHS, ChronoUnit.DAYS));
    }

    @Override // org.threeten.bp.chrono.c
    public int hashCode() {
        return this.chronology.hashCode() + Integer.rotateLeft(this.years, 16) + Integer.rotateLeft(this.months, 8) + this.days;
    }

    @Override // org.threeten.bp.chrono.c
    public c minus(org.threeten.bp.temporal.e eVar) {
        if (eVar instanceof ChronoPeriodImpl) {
            ChronoPeriodImpl chronoPeriodImpl = (ChronoPeriodImpl) eVar;
            if (chronoPeriodImpl.getChronology().equals(getChronology())) {
                return new ChronoPeriodImpl(this.chronology, vk0.d.n(this.years, chronoPeriodImpl.years), vk0.d.n(this.months, chronoPeriodImpl.months), vk0.d.n(this.days, chronoPeriodImpl.days));
            }
        }
        throw new DateTimeException("Unable to subtract amount: " + eVar);
    }

    @Override // org.threeten.bp.chrono.c
    public c multipliedBy(int i11) {
        return new ChronoPeriodImpl(this.chronology, vk0.d.k(this.years, i11), vk0.d.k(this.months, i11), vk0.d.k(this.days, i11));
    }

    @Override // org.threeten.bp.chrono.c
    public c normalized() {
        e eVar = this.chronology;
        ChronoField chronoField = ChronoField.MONTH_OF_YEAR;
        if (!eVar.range(chronoField).isFixed()) {
            return this;
        }
        long maximum = (this.chronology.range(chronoField).getMaximum() - this.chronology.range(chronoField).getMinimum()) + 1;
        long j11 = (((long) this.years) * maximum) + ((long) this.months);
        return new ChronoPeriodImpl(this.chronology, vk0.d.p(j11 / maximum), vk0.d.p(j11 % maximum), this.days);
    }

    @Override // org.threeten.bp.chrono.c
    public c plus(org.threeten.bp.temporal.e eVar) {
        if (eVar instanceof ChronoPeriodImpl) {
            ChronoPeriodImpl chronoPeriodImpl = (ChronoPeriodImpl) eVar;
            if (chronoPeriodImpl.getChronology().equals(getChronology())) {
                return new ChronoPeriodImpl(this.chronology, vk0.d.i(this.years, chronoPeriodImpl.years), vk0.d.i(this.months, chronoPeriodImpl.months), vk0.d.i(this.days, chronoPeriodImpl.days));
            }
        }
        throw new DateTimeException("Unable to add amount: " + eVar);
    }

    @Override // org.threeten.bp.chrono.c, org.threeten.bp.temporal.e
    public org.threeten.bp.temporal.a subtractFrom(org.threeten.bp.temporal.a aVar) {
        vk0.d.h(aVar, "temporal");
        e eVar = (e) aVar.query(g.a());
        if (eVar != null && !this.chronology.equals(eVar)) {
            throw new DateTimeException("Invalid chronology, required: " + this.chronology.getId() + ", but was: " + eVar.getId());
        }
        int i11 = this.years;
        if (i11 != 0) {
            aVar = aVar.minus(i11, ChronoUnit.YEARS);
        }
        int i12 = this.months;
        if (i12 != 0) {
            aVar = aVar.minus(i12, ChronoUnit.MONTHS);
        }
        int i13 = this.days;
        return i13 != 0 ? aVar.minus(i13, ChronoUnit.DAYS) : aVar;
    }

    @Override // org.threeten.bp.chrono.c
    public String toString() {
        if (isZero()) {
            return this.chronology + " P0D";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.chronology);
        sb2.append(' ');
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
}
