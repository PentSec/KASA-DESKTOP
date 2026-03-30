package org.apache.commons.lang3.math;

import com.tplink.libtpmediastatistics.SSLClient;
import java.math.BigInteger;
import org.apache.commons.lang3.f;
import org.eclipse.paho.client.mqttv3.MqttTopic;

/* JADX INFO: loaded from: classes8.dex */
public final class Fraction extends Number implements Comparable<Fraction> {
    private static final long serialVersionUID = 65382027393090L;
    private final int denominator;
    private final int numerator;
    public static final Fraction ZERO = new Fraction(0, 1);
    public static final Fraction ONE = new Fraction(1, 1);
    public static final Fraction ONE_HALF = new Fraction(1, 2);
    public static final Fraction ONE_THIRD = new Fraction(1, 3);
    public static final Fraction TWO_THIRDS = new Fraction(2, 3);
    public static final Fraction ONE_QUARTER = new Fraction(1, 4);
    public static final Fraction TWO_QUARTERS = new Fraction(2, 4);
    public static final Fraction THREE_QUARTERS = new Fraction(3, 4);
    public static final Fraction ONE_FIFTH = new Fraction(1, 5);
    public static final Fraction TWO_FIFTHS = new Fraction(2, 5);
    public static final Fraction THREE_FIFTHS = new Fraction(3, 5);
    public static final Fraction FOUR_FIFTHS = new Fraction(4, 5);
    private transient int hashCode = 0;
    private transient String toString = null;
    private transient String toProperString = null;

    private Fraction(int i11, int i12) {
        this.numerator = i11;
        this.denominator = i12;
    }

    private static int addAndCheck(int i11, int i12) {
        long j11 = ((long) i11) + ((long) i12);
        if (j11 < -2147483648L || j11 > 2147483647L) {
            throw new ArithmeticException("overflow: add");
        }
        return (int) j11;
    }

    private Fraction addSub(Fraction fraction, boolean z11) {
        f.b(fraction != null, "The fraction must not be null", new Object[0]);
        if (this.numerator == 0) {
            return z11 ? fraction : fraction.negate();
        }
        if (fraction.numerator == 0) {
            return this;
        }
        int iGreatestCommonDivisor = greatestCommonDivisor(this.denominator, fraction.denominator);
        if (iGreatestCommonDivisor == 1) {
            int iMulAndCheck = mulAndCheck(this.numerator, fraction.denominator);
            int iMulAndCheck2 = mulAndCheck(fraction.numerator, this.denominator);
            return new Fraction(z11 ? addAndCheck(iMulAndCheck, iMulAndCheck2) : subAndCheck(iMulAndCheck, iMulAndCheck2), mulPosAndCheck(this.denominator, fraction.denominator));
        }
        BigInteger bigIntegerMultiply = BigInteger.valueOf(this.numerator).multiply(BigInteger.valueOf(fraction.denominator / iGreatestCommonDivisor));
        BigInteger bigIntegerMultiply2 = BigInteger.valueOf(fraction.numerator).multiply(BigInteger.valueOf(this.denominator / iGreatestCommonDivisor));
        BigInteger bigIntegerAdd = z11 ? bigIntegerMultiply.add(bigIntegerMultiply2) : bigIntegerMultiply.subtract(bigIntegerMultiply2);
        int iIntValue = bigIntegerAdd.mod(BigInteger.valueOf(iGreatestCommonDivisor)).intValue();
        int iGreatestCommonDivisor2 = iIntValue == 0 ? iGreatestCommonDivisor : greatestCommonDivisor(iIntValue, iGreatestCommonDivisor);
        BigInteger bigIntegerDivide = bigIntegerAdd.divide(BigInteger.valueOf(iGreatestCommonDivisor2));
        if (bigIntegerDivide.bitLength() <= 31) {
            return new Fraction(bigIntegerDivide.intValue(), mulPosAndCheck(this.denominator / iGreatestCommonDivisor, fraction.denominator / iGreatestCommonDivisor2));
        }
        throw new ArithmeticException("overflow: numerator too large after multiply");
    }

    public static Fraction getFraction(int i11, int i12) {
        if (i12 == 0) {
            throw new ArithmeticException("The denominator must not be zero");
        }
        if (i12 < 0) {
            if (i11 == Integer.MIN_VALUE || i12 == Integer.MIN_VALUE) {
                throw new ArithmeticException("overflow: can't negate");
            }
            i11 = -i11;
            i12 = -i12;
        }
        return new Fraction(i11, i12);
    }

    public static Fraction getReducedFraction(int i11, int i12) {
        if (i12 == 0) {
            throw new ArithmeticException("The denominator must not be zero");
        }
        if (i11 == 0) {
            return ZERO;
        }
        if (i12 == Integer.MIN_VALUE && (i11 & 1) == 0) {
            i11 /= 2;
            i12 /= 2;
        }
        if (i12 < 0) {
            if (i11 == Integer.MIN_VALUE || i12 == Integer.MIN_VALUE) {
                throw new ArithmeticException("overflow: can't negate");
            }
            i11 = -i11;
            i12 = -i12;
        }
        int iGreatestCommonDivisor = greatestCommonDivisor(i11, i12);
        return new Fraction(i11 / iGreatestCommonDivisor, i12 / iGreatestCommonDivisor);
    }

    private static int greatestCommonDivisor(int i11, int i12) {
        int i13;
        if (i11 == 0 || i12 == 0) {
            if (i11 == Integer.MIN_VALUE || i12 == Integer.MIN_VALUE) {
                throw new ArithmeticException("overflow: gcd is 2^31");
            }
            return Math.abs(i11) + Math.abs(i12);
        }
        if (Math.abs(i11) == 1 || Math.abs(i12) == 1) {
            return 1;
        }
        if (i11 > 0) {
            i11 = -i11;
        }
        if (i12 > 0) {
            i12 = -i12;
        }
        int i14 = 0;
        while (true) {
            i13 = i11 & 1;
            if (i13 != 0 || (i12 & 1) != 0 || i14 >= 31) {
                break;
            }
            i11 /= 2;
            i12 /= 2;
            i14++;
        }
        if (i14 == 31) {
            throw new ArithmeticException("overflow: gcd is 2^31");
        }
        int i15 = i13 == 1 ? i12 : -(i11 / 2);
        while (true) {
            if ((i15 & 1) == 0) {
                i15 /= 2;
            } else {
                if (i15 > 0) {
                    i11 = -i15;
                } else {
                    i12 = i15;
                }
                i15 = (i12 - i11) / 2;
                if (i15 == 0) {
                    return (-i11) * (1 << i14);
                }
            }
        }
    }

    private static int mulAndCheck(int i11, int i12) {
        long j11 = ((long) i11) * ((long) i12);
        if (j11 < -2147483648L || j11 > 2147483647L) {
            throw new ArithmeticException("overflow: mul");
        }
        return (int) j11;
    }

    private static int mulPosAndCheck(int i11, int i12) {
        long j11 = ((long) i11) * ((long) i12);
        if (j11 <= 2147483647L) {
            return (int) j11;
        }
        throw new ArithmeticException("overflow: mulPos");
    }

    private static int subAndCheck(int i11, int i12) {
        long j11 = ((long) i11) - ((long) i12);
        if (j11 < -2147483648L || j11 > 2147483647L) {
            throw new ArithmeticException("overflow: add");
        }
        return (int) j11;
    }

    public Fraction abs() {
        return this.numerator >= 0 ? this : negate();
    }

    public Fraction add(Fraction fraction) {
        return addSub(fraction, true);
    }

    public Fraction divideBy(Fraction fraction) {
        f.b(fraction != null, "The fraction must not be null", new Object[0]);
        if (fraction.numerator != 0) {
            return multiplyBy(fraction.invert());
        }
        throw new ArithmeticException("The fraction to divide by must not be zero");
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return ((double) this.numerator) / ((double) this.denominator);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Fraction)) {
            return false;
        }
        Fraction fraction = (Fraction) obj;
        return getNumerator() == fraction.getNumerator() && getDenominator() == fraction.getDenominator();
    }

    @Override // java.lang.Number
    public float floatValue() {
        return this.numerator / this.denominator;
    }

    public int getDenominator() {
        return this.denominator;
    }

    public int getNumerator() {
        return this.numerator;
    }

    public int getProperNumerator() {
        return Math.abs(this.numerator % this.denominator);
    }

    public int getProperWhole() {
        return this.numerator / this.denominator;
    }

    public int hashCode() {
        if (this.hashCode == 0) {
            this.hashCode = ((getNumerator() + 629) * 37) + getDenominator();
        }
        return this.hashCode;
    }

    @Override // java.lang.Number
    public int intValue() {
        return this.numerator / this.denominator;
    }

    public Fraction invert() {
        int i11 = this.numerator;
        if (i11 == 0) {
            throw new ArithmeticException("Unable to invert zero.");
        }
        if (i11 != Integer.MIN_VALUE) {
            return i11 < 0 ? new Fraction(-this.denominator, -i11) : new Fraction(this.denominator, i11);
        }
        throw new ArithmeticException("overflow: can't negate numerator");
    }

    @Override // java.lang.Number
    public long longValue() {
        return ((long) this.numerator) / ((long) this.denominator);
    }

    public Fraction multiplyBy(Fraction fraction) {
        f.b(fraction != null, "The fraction must not be null", new Object[0]);
        int i11 = this.numerator;
        if (i11 == 0 || fraction.numerator == 0) {
            return ZERO;
        }
        int iGreatestCommonDivisor = greatestCommonDivisor(i11, fraction.denominator);
        int iGreatestCommonDivisor2 = greatestCommonDivisor(fraction.numerator, this.denominator);
        return getReducedFraction(mulAndCheck(this.numerator / iGreatestCommonDivisor, fraction.numerator / iGreatestCommonDivisor2), mulPosAndCheck(this.denominator / iGreatestCommonDivisor2, fraction.denominator / iGreatestCommonDivisor));
    }

    public Fraction negate() {
        int i11 = this.numerator;
        if (i11 != Integer.MIN_VALUE) {
            return new Fraction(-i11, this.denominator);
        }
        throw new ArithmeticException("overflow: too large to negate");
    }

    public Fraction pow(int i11) {
        if (i11 == 1) {
            return this;
        }
        if (i11 == 0) {
            return ONE;
        }
        if (i11 < 0) {
            return i11 == Integer.MIN_VALUE ? invert().pow(2).pow(-(i11 / 2)) : invert().pow(-i11);
        }
        Fraction fractionMultiplyBy = multiplyBy(this);
        return i11 % 2 == 0 ? fractionMultiplyBy.pow(i11 / 2) : fractionMultiplyBy.pow(i11 / 2).multiplyBy(this);
    }

    public Fraction reduce() {
        int i11 = this.numerator;
        if (i11 == 0) {
            Fraction fraction = ZERO;
            return equals(fraction) ? this : fraction;
        }
        int iGreatestCommonDivisor = greatestCommonDivisor(Math.abs(i11), this.denominator);
        return iGreatestCommonDivisor == 1 ? this : getFraction(this.numerator / iGreatestCommonDivisor, this.denominator / iGreatestCommonDivisor);
    }

    public Fraction subtract(Fraction fraction) {
        return addSub(fraction, false);
    }

    public String toProperString() {
        if (this.toProperString == null) {
            int i11 = this.numerator;
            if (i11 == 0) {
                this.toProperString = "0";
            } else {
                int i12 = this.denominator;
                if (i11 == i12) {
                    this.toProperString = "1";
                } else if (i11 == i12 * (-1)) {
                    this.toProperString = "-1";
                } else {
                    if (i11 > 0) {
                        i11 = -i11;
                    }
                    if (i11 < (-i12)) {
                        int properNumerator = getProperNumerator();
                        if (properNumerator == 0) {
                            this.toProperString = Integer.toString(getProperWhole());
                        } else {
                            this.toProperString = getProperWhole() + SSLClient.WHITE_SPACE + properNumerator + MqttTopic.TOPIC_LEVEL_SEPARATOR + getDenominator();
                        }
                    } else {
                        this.toProperString = getNumerator() + MqttTopic.TOPIC_LEVEL_SEPARATOR + getDenominator();
                    }
                }
            }
        }
        return this.toProperString;
    }

    public String toString() {
        if (this.toString == null) {
            this.toString = getNumerator() + MqttTopic.TOPIC_LEVEL_SEPARATOR + getDenominator();
        }
        return this.toString;
    }

    @Override // java.lang.Comparable
    public int compareTo(Fraction fraction) {
        if (this == fraction) {
            return 0;
        }
        int i11 = this.numerator;
        int i12 = fraction.numerator;
        if (i11 == i12 && this.denominator == fraction.denominator) {
            return 0;
        }
        return Long.compare(((long) i11) * ((long) fraction.denominator), ((long) i12) * ((long) this.denominator));
    }

    public static Fraction getFraction(int i11, int i12, int i13) {
        if (i13 == 0) {
            throw new ArithmeticException("The denominator must not be zero");
        }
        if (i13 < 0) {
            throw new ArithmeticException("The denominator must not be negative");
        }
        if (i12 < 0) {
            throw new ArithmeticException("The numerator must not be negative");
        }
        long j11 = i11 < 0 ? (((long) i11) * ((long) i13)) - ((long) i12) : (((long) i11) * ((long) i13)) + ((long) i12);
        if (j11 >= -2147483648L && j11 <= 2147483647L) {
            return new Fraction((int) j11, i13);
        }
        throw new ArithmeticException("Numerator too large to represent as an Integer.");
    }

    public static Fraction getFraction(double d11) {
        int i11;
        int i12 = d11 < 0.0d ? -1 : 1;
        double dAbs = Math.abs(d11);
        if (dAbs > 2.147483647E9d || Double.isNaN(dAbs)) {
            throw new ArithmeticException("The value must not be greater than Integer.MAX_VALUE or NaN");
        }
        int i13 = (int) dAbs;
        double d12 = dAbs - ((double) i13);
        int i14 = (int) d12;
        double d13 = d12 - ((double) i14);
        double d14 = d12;
        double d15 = Double.MAX_VALUE;
        int i15 = 1;
        int i16 = 1;
        double d16 = 1.0d;
        int i17 = 0;
        int i18 = 0;
        int i19 = 1;
        while (true) {
            int i21 = (int) (d16 / d13);
            double d17 = d16 - (((double) i21) * d13);
            int i22 = (i14 * i19) + i17;
            int i23 = (i14 * i18) + i15;
            double d18 = d13;
            double d19 = d14;
            double dAbs2 = Math.abs(d19 - (((double) i22) / ((double) i23)));
            i11 = i16 + 1;
            if (d15 <= dAbs2 || i23 > 10000 || i23 <= 0 || i11 >= 25) {
                break;
            }
            d15 = dAbs2;
            d14 = d19;
            i15 = i18;
            i16 = i11;
            d13 = d17;
            i18 = i23;
            i14 = i21;
            i17 = i19;
            i19 = i22;
            d16 = d18;
        }
        if (i11 != 25) {
            return getReducedFraction((i19 + (i13 * i18)) * i12, i18);
        }
        throw new ArithmeticException("Unable to convert double to fraction");
    }

    public static Fraction getFraction(String str) {
        f.b(str != null, "The string must not be null", new Object[0]);
        if (str.indexOf(46) >= 0) {
            return getFraction(Double.parseDouble(str));
        }
        int iIndexOf = str.indexOf(32);
        if (iIndexOf > 0) {
            int i11 = Integer.parseInt(str.substring(0, iIndexOf));
            String strSubstring = str.substring(iIndexOf + 1);
            int iIndexOf2 = strSubstring.indexOf(47);
            if (iIndexOf2 >= 0) {
                return getFraction(i11, Integer.parseInt(strSubstring.substring(0, iIndexOf2)), Integer.parseInt(strSubstring.substring(iIndexOf2 + 1)));
            }
            throw new NumberFormatException("The fraction could not be parsed as the format X Y/Z");
        }
        int iIndexOf3 = str.indexOf(47);
        if (iIndexOf3 < 0) {
            return getFraction(Integer.parseInt(str), 1);
        }
        return getFraction(Integer.parseInt(str.substring(0, iIndexOf3)), Integer.parseInt(str.substring(iIndexOf3 + 1)));
    }
}
