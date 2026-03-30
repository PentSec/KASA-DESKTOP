package eh0;

import io.netty.util.internal.StringUtil;

/* JADX INFO: compiled from: Range.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class b {
    public boolean containsDouble(Number number) {
        if (number == null) {
            return false;
        }
        return containsDouble(number.doubleValue());
    }

    public boolean containsFloat(Number number) {
        if (number == null) {
            return false;
        }
        return containsFloat(number.floatValue());
    }

    public boolean containsInteger(Number number) {
        if (number == null) {
            return false;
        }
        return containsInteger(number.intValue());
    }

    public boolean containsLong(Number number) {
        if (number == null) {
            return false;
        }
        return containsLong(number.longValue());
    }

    public abstract boolean containsNumber(Number number);

    public boolean containsRange(b bVar) {
        return bVar != null && containsNumber(bVar.getMinimumNumber()) && containsNumber(bVar.getMaximumNumber());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return getMinimumNumber().equals(bVar.getMinimumNumber()) && getMaximumNumber().equals(bVar.getMaximumNumber());
    }

    public double getMaximumDouble() {
        return getMaximumNumber().doubleValue();
    }

    public float getMaximumFloat() {
        return getMaximumNumber().floatValue();
    }

    public int getMaximumInteger() {
        return getMaximumNumber().intValue();
    }

    public long getMaximumLong() {
        return getMaximumNumber().longValue();
    }

    public abstract Number getMaximumNumber();

    public double getMinimumDouble() {
        return getMinimumNumber().doubleValue();
    }

    public float getMinimumFloat() {
        return getMinimumNumber().floatValue();
    }

    public int getMinimumInteger() {
        return getMinimumNumber().intValue();
    }

    public long getMinimumLong() {
        return getMinimumNumber().longValue();
    }

    public abstract Number getMinimumNumber();

    public int hashCode() {
        return ((((629 + getClass().hashCode()) * 37) + getMinimumNumber().hashCode()) * 37) + getMaximumNumber().hashCode();
    }

    public boolean overlapsRange(b bVar) {
        if (bVar == null) {
            return false;
        }
        return bVar.containsNumber(getMinimumNumber()) || bVar.containsNumber(getMaximumNumber()) || containsNumber(bVar.getMinimumNumber());
    }

    public String toString() {
        fh0.b bVar = new fh0.b(32);
        bVar.j("Range[");
        bVar.h(getMinimumNumber());
        bVar.d(StringUtil.COMMA);
        bVar.h(getMaximumNumber());
        bVar.d(']');
        return bVar.toString();
    }

    public boolean containsDouble(double d11) {
        return a.a(getMinimumDouble(), d11) <= 0 && a.a(getMaximumDouble(), d11) >= 0;
    }

    public boolean containsFloat(float f11) {
        return a.b(getMinimumFloat(), f11) <= 0 && a.b(getMaximumFloat(), f11) >= 0;
    }

    public boolean containsInteger(int i11) {
        return i11 >= getMinimumInteger() && i11 <= getMaximumInteger();
    }

    public boolean containsLong(long j11) {
        return j11 >= getMinimumLong() && j11 <= getMaximumLong();
    }
}
