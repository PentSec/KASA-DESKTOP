package org.joda.time;

import org.joda.time.base.BaseInterval;
import org.joda.time.chrono.ISOChronology;
import org.joda.time.format.n;

/* JADX INFO: loaded from: classes8.dex */
public final class Interval extends BaseInterval {
    private static final long serialVersionUID = 4922451897541386752L;

    public Interval(long j11, long j12) {
        super(j11, j12, null);
    }

    public static Interval parse(String str) {
        return new Interval(str);
    }

    public static Interval parseWithOffset(String str) {
        DateTime dateTimeF;
        int iIndexOf = str.indexOf(47);
        if (iIndexOf < 0) {
            throw new IllegalArgumentException("Format requires a '/' separator: " + str);
        }
        String strSubstring = str.substring(0, iIndexOf);
        if (strSubstring.length() <= 0) {
            throw new IllegalArgumentException("Format invalid: " + str);
        }
        String strSubstring2 = str.substring(iIndexOf + 1);
        if (strSubstring2.length() <= 0) {
            throw new IllegalArgumentException("Format invalid: " + str);
        }
        org.joda.time.format.b bVarW = org.joda.time.format.i.i().w();
        n nVarA = org.joda.time.format.j.a();
        char cCharAt = strSubstring.charAt(0);
        Period periodH = null;
        if (cCharAt == 'P' || cCharAt == 'p') {
            periodH = nVarA.j(PeriodType.standard()).h(strSubstring);
            dateTimeF = null;
        } else {
            dateTimeF = bVarW.f(strSubstring);
        }
        char cCharAt2 = strSubstring2.charAt(0);
        if (cCharAt2 != 'P' && cCharAt2 != 'p') {
            DateTime dateTimeF2 = bVarW.f(strSubstring2);
            return periodH != null ? new Interval(periodH, dateTimeF2) : new Interval(dateTimeF, dateTimeF2);
        }
        if (periodH == null) {
            return new Interval(dateTimeF, nVarA.j(PeriodType.standard()).h(strSubstring2));
        }
        throw new IllegalArgumentException("Interval composed of two durations: " + str);
    }

    public boolean abuts(j jVar) {
        if (jVar != null) {
            return jVar.getEndMillis() == getStartMillis() || getEndMillis() == jVar.getStartMillis();
        }
        long jB = c.b();
        return getStartMillis() == jB || getEndMillis() == jB;
    }

    public Interval gap(j jVar) {
        j jVarL = c.l(jVar);
        long startMillis = jVarL.getStartMillis();
        long endMillis = jVarL.getEndMillis();
        long startMillis2 = getStartMillis();
        long endMillis2 = getEndMillis();
        if (startMillis2 > endMillis) {
            return new Interval(endMillis, startMillis2, getChronology());
        }
        if (startMillis > endMillis2) {
            return new Interval(endMillis2, startMillis, getChronology());
        }
        return null;
    }

    public Interval overlap(j jVar) {
        j jVarL = c.l(jVar);
        if (overlaps(jVarL)) {
            return new Interval(Math.max(getStartMillis(), jVarL.getStartMillis()), Math.min(getEndMillis(), jVarL.getEndMillis()), getChronology());
        }
        return null;
    }

    public Interval withChronology(a aVar) {
        return getChronology() == aVar ? this : new Interval(getStartMillis(), getEndMillis(), aVar);
    }

    public Interval withDurationAfterStart(h hVar) {
        long jF = c.f(hVar);
        if (jF == toDurationMillis()) {
            return this;
        }
        a chronology = getChronology();
        long startMillis = getStartMillis();
        return new Interval(startMillis, chronology.add(startMillis, jF, 1), chronology);
    }

    public Interval withDurationBeforeEnd(h hVar) {
        long jF = c.f(hVar);
        if (jF == toDurationMillis()) {
            return this;
        }
        a chronology = getChronology();
        long endMillis = getEndMillis();
        return new Interval(chronology.add(endMillis, jF, -1), endMillis, chronology);
    }

    public Interval withEnd(i iVar) {
        return withEndMillis(c.h(iVar));
    }

    public Interval withEndMillis(long j11) {
        return j11 == getEndMillis() ? this : new Interval(getStartMillis(), j11, getChronology());
    }

    public Interval withPeriodAfterStart(l lVar) {
        if (lVar == null) {
            return withDurationAfterStart(null);
        }
        a chronology = getChronology();
        long startMillis = getStartMillis();
        return new Interval(startMillis, chronology.add(lVar, startMillis, 1), chronology);
    }

    public Interval withPeriodBeforeEnd(l lVar) {
        if (lVar == null) {
            return withDurationBeforeEnd(null);
        }
        a chronology = getChronology();
        long endMillis = getEndMillis();
        return new Interval(chronology.add(lVar, endMillis, -1), endMillis, chronology);
    }

    public Interval withStart(i iVar) {
        return withStartMillis(c.h(iVar));
    }

    public Interval withStartMillis(long j11) {
        return j11 == getStartMillis() ? this : new Interval(j11, getEndMillis(), getChronology());
    }

    public Interval(long j11, long j12, DateTimeZone dateTimeZone) {
        super(j11, j12, ISOChronology.getInstance(dateTimeZone));
    }

    public Interval(long j11, long j12, a aVar) {
        super(j11, j12, aVar);
    }

    public Interval(i iVar, i iVar2) {
        super(iVar, iVar2);
    }

    public Interval(i iVar, h hVar) {
        super(iVar, hVar);
    }

    public Interval(h hVar, i iVar) {
        super(hVar, iVar);
    }

    public Interval(i iVar, l lVar) {
        super(iVar, lVar);
    }

    public Interval(l lVar, i iVar) {
        super(lVar, iVar);
    }

    public Interval(Object obj) {
        super(obj, (a) null);
    }

    public Interval(Object obj, a aVar) {
        super(obj, aVar);
    }

    @Override // org.joda.time.base.d
    public Interval toInterval() {
        return this;
    }
}
