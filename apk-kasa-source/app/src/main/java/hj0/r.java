package hj0;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BigInteger f77419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f77420b;

    public r(BigInteger bigInteger, int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("scale may not be negative");
        }
        this.f77419a = bigInteger;
        this.f77420b = i11;
    }

    private void c(r rVar) {
        if (this.f77420b != rVar.f77420b) {
            throw new IllegalArgumentException("Only SimpleBigDecimal of same scale allowed in arithmetic operations");
        }
    }

    public r a(r rVar) {
        c(rVar);
        return new r(this.f77419a.add(rVar.f77419a), this.f77420b);
    }

    public r b(int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("scale may not be negative");
        }
        int i12 = this.f77420b;
        return i11 == i12 ? this : new r(this.f77419a.shiftLeft(i11 - i12), i11);
    }

    public int d(BigInteger bigInteger) {
        return this.f77419a.compareTo(bigInteger.shiftLeft(this.f77420b));
    }

    public BigInteger e() {
        return this.f77419a.shiftRight(this.f77420b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.f77419a.equals(rVar.f77419a) && this.f77420b == rVar.f77420b;
    }

    public int f() {
        return this.f77420b;
    }

    public r g() {
        return new r(this.f77419a.negate(), this.f77420b);
    }

    public BigInteger h() {
        return a(new r(c.f77352b, 1).b(this.f77420b)).e();
    }

    public int hashCode() {
        return this.f77419a.hashCode() ^ this.f77420b;
    }

    public r i(r rVar) {
        return a(rVar.g());
    }

    public r j(BigInteger bigInteger) {
        return new r(this.f77419a.subtract(bigInteger.shiftLeft(this.f77420b)), this.f77420b);
    }

    public String toString() {
        if (this.f77420b == 0) {
            return this.f77419a.toString();
        }
        BigInteger bigIntegerE = e();
        BigInteger bigIntegerSubtract = this.f77419a.subtract(bigIntegerE.shiftLeft(this.f77420b));
        if (this.f77419a.signum() == -1) {
            bigIntegerSubtract = c.f77352b.shiftLeft(this.f77420b).subtract(bigIntegerSubtract);
        }
        if (bigIntegerE.signum() == -1 && !bigIntegerSubtract.equals(c.f77351a)) {
            bigIntegerE = bigIntegerE.add(c.f77352b);
        }
        String string = bigIntegerE.toString();
        char[] cArr = new char[this.f77420b];
        String string2 = bigIntegerSubtract.toString(2);
        int length = string2.length();
        int i11 = this.f77420b - length;
        for (int i12 = 0; i12 < i11; i12++) {
            cArr[i12] = '0';
        }
        for (int i13 = 0; i13 < length; i13++) {
            cArr[i11 + i13] = string2.charAt(i13);
        }
        String str = new String(cArr);
        StringBuffer stringBuffer = new StringBuffer(string);
        stringBuffer.append(".");
        stringBuffer.append(str);
        return stringBuffer.toString();
    }
}
