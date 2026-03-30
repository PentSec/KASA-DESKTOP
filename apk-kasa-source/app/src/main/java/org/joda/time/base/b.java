package org.joda.time.base;

import org.joda.convert.ToString;
import org.joda.time.Duration;
import org.joda.time.Period;
import org.joda.time.h;

/* JADX INFO: compiled from: AbstractDuration.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class b implements h {
    protected b() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && getMillis() == ((h) obj).getMillis();
    }

    public int hashCode() {
        long millis = getMillis();
        return (int) (millis ^ (millis >>> 32));
    }

    public boolean isEqual(h hVar) {
        if (hVar == null) {
            hVar = Duration.ZERO;
        }
        return compareTo(hVar) == 0;
    }

    public boolean isLongerThan(h hVar) {
        if (hVar == null) {
            hVar = Duration.ZERO;
        }
        return compareTo(hVar) > 0;
    }

    public boolean isShorterThan(h hVar) {
        if (hVar == null) {
            hVar = Duration.ZERO;
        }
        return compareTo(hVar) < 0;
    }

    public Duration toDuration() {
        return new Duration(getMillis());
    }

    public Period toPeriod() {
        return new Period(getMillis());
    }

    @ToString
    public String toString() {
        long millis = getMillis();
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("PT");
        boolean z11 = millis < 0;
        org.joda.time.format.h.f(stringBuffer, millis);
        while (true) {
            int i11 = 3;
            if (stringBuffer.length() >= (z11 ? 7 : 6)) {
                break;
            }
            if (!z11) {
                i11 = 2;
            }
            stringBuffer.insert(i11, "0");
        }
        if ((millis / 1000) * 1000 == millis) {
            stringBuffer.setLength(stringBuffer.length() - 3);
        } else {
            stringBuffer.insert(stringBuffer.length() - 3, ".");
        }
        stringBuffer.append('S');
        return stringBuffer.toString();
    }

    @Override // java.lang.Comparable
    public int compareTo(h hVar) {
        long millis = getMillis();
        long millis2 = hVar.getMillis();
        if (millis < millis2) {
            return -1;
        }
        return millis > millis2 ? 1 : 0;
    }
}
