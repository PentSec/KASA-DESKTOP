package androidx.constraintlayout.motion.utils;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class Oscillator {
    public static final int BOUNCE = 6;
    public static final int COS_WAVE = 5;
    public static final int REVERSE_SAW_WAVE = 4;
    public static final int SAW_WAVE = 3;
    public static final int SIN_WAVE = 0;
    public static final int SQUARE_WAVE = 1;
    public static String TAG = "Oscillator";
    public static final int TRIANGLE_WAVE = 2;
    double[] mArea;
    int mType;
    float[] mPeriod = new float[0];
    double[] mPosition = new double[0];
    double PI2 = 6.283185307179586d;
    private boolean mNormalized = false;

    public void addPoint(double d11, float f11) {
        int length = this.mPeriod.length + 1;
        int iBinarySearch = Arrays.binarySearch(this.mPosition, d11);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 1;
        }
        this.mPosition = Arrays.copyOf(this.mPosition, length);
        this.mPeriod = Arrays.copyOf(this.mPeriod, length);
        this.mArea = new double[length];
        double[] dArr = this.mPosition;
        System.arraycopy(dArr, iBinarySearch, dArr, iBinarySearch + 1, (length - iBinarySearch) - 1);
        this.mPosition[iBinarySearch] = d11;
        this.mPeriod[iBinarySearch] = f11;
        this.mNormalized = false;
    }

    double getDP(double d11) {
        if (d11 <= 0.0d) {
            d11 = 1.0E-5d;
        } else if (d11 >= 1.0d) {
            d11 = 0.999999d;
        }
        int iBinarySearch = Arrays.binarySearch(this.mPosition, d11);
        if (iBinarySearch > 0 || iBinarySearch == 0) {
            return 0.0d;
        }
        int i11 = (-iBinarySearch) - 1;
        float[] fArr = this.mPeriod;
        float f11 = fArr[i11];
        int i12 = i11 - 1;
        float f12 = fArr[i12];
        double d12 = f11 - f12;
        double[] dArr = this.mPosition;
        double d13 = dArr[i11];
        double d14 = dArr[i12];
        double d15 = d12 / (d13 - d14);
        return (((double) f12) - (d15 * d14)) + (d11 * d15);
    }

    double getP(double d11) {
        if (d11 < 0.0d) {
            d11 = 0.0d;
        } else if (d11 > 1.0d) {
            d11 = 1.0d;
        }
        int iBinarySearch = Arrays.binarySearch(this.mPosition, d11);
        if (iBinarySearch > 0) {
            return 1.0d;
        }
        if (iBinarySearch == 0) {
            return 0.0d;
        }
        int i11 = (-iBinarySearch) - 1;
        float[] fArr = this.mPeriod;
        float f11 = fArr[i11];
        int i12 = i11 - 1;
        float f12 = fArr[i12];
        double d12 = f11 - f12;
        double[] dArr = this.mPosition;
        double d13 = dArr[i11];
        double d14 = dArr[i12];
        double d15 = d12 / (d13 - d14);
        return this.mArea[i12] + ((((double) f12) - (d15 * d14)) * (d11 - d14)) + ((d15 * ((d11 * d11) - (d14 * d14))) / 2.0d);
    }

    public double getSlope(double d11) {
        double dp2;
        double dSignum;
        double dp3;
        double dp4;
        double dSin;
        switch (this.mType) {
            case 1:
                return 0.0d;
            case 2:
                dp2 = getDP(d11) * 4.0d;
                dSignum = Math.signum((((getP(d11) * 4.0d) + 3.0d) % 4.0d) - 2.0d);
                return dp2 * dSignum;
            case 3:
                dp3 = getDP(d11);
                return dp3 * 2.0d;
            case 4:
                dp3 = -getDP(d11);
                return dp3 * 2.0d;
            case 5:
                dp4 = (-this.PI2) * getDP(d11);
                dSin = Math.sin(this.PI2 * getP(d11));
                return dp4 * dSin;
            case 6:
                dp2 = getDP(d11) * 4.0d;
                dSignum = (((getP(d11) * 4.0d) + 2.0d) % 4.0d) - 2.0d;
                return dp2 * dSignum;
            default:
                dp4 = this.PI2 * getDP(d11);
                dSin = Math.cos(this.PI2 * getP(d11));
                return dp4 * dSin;
        }
    }

    public double getValue(double d11) {
        double dAbs;
        switch (this.mType) {
            case 1:
                return Math.signum(0.5d - (getP(d11) % 1.0d));
            case 2:
                dAbs = Math.abs((((getP(d11) * 4.0d) + 1.0d) % 4.0d) - 2.0d);
                break;
            case 3:
                return (((getP(d11) * 2.0d) + 1.0d) % 2.0d) - 1.0d;
            case 4:
                dAbs = ((getP(d11) * 2.0d) + 1.0d) % 2.0d;
                break;
            case 5:
                return Math.cos(this.PI2 * getP(d11));
            case 6:
                double dAbs2 = 1.0d - Math.abs(((getP(d11) * 4.0d) % 4.0d) - 2.0d);
                dAbs = dAbs2 * dAbs2;
                break;
            default:
                return Math.sin(this.PI2 * getP(d11));
        }
        return 1.0d - dAbs;
    }

    public void normalize() {
        double d11 = 0.0d;
        int i11 = 0;
        while (true) {
            float[] fArr = this.mPeriod;
            if (i11 >= fArr.length) {
                break;
            }
            d11 += (double) fArr[i11];
            i11++;
        }
        double d12 = 0.0d;
        int i12 = 1;
        while (true) {
            float[] fArr2 = this.mPeriod;
            if (i12 >= fArr2.length) {
                break;
            }
            int i13 = i12 - 1;
            float f11 = (fArr2[i13] + fArr2[i12]) / 2.0f;
            double[] dArr = this.mPosition;
            d12 += (dArr[i12] - dArr[i13]) * ((double) f11);
            i12++;
        }
        int i14 = 0;
        while (true) {
            float[] fArr3 = this.mPeriod;
            if (i14 >= fArr3.length) {
                break;
            }
            fArr3[i14] = (float) (((double) fArr3[i14]) * (d11 / d12));
            i14++;
        }
        this.mArea[0] = 0.0d;
        int i15 = 1;
        while (true) {
            float[] fArr4 = this.mPeriod;
            if (i15 >= fArr4.length) {
                this.mNormalized = true;
                return;
            }
            int i16 = i15 - 1;
            float f12 = (fArr4[i16] + fArr4[i15]) / 2.0f;
            double[] dArr2 = this.mPosition;
            double d13 = dArr2[i15] - dArr2[i16];
            double[] dArr3 = this.mArea;
            dArr3[i15] = dArr3[i16] + (d13 * ((double) f12));
            i15++;
        }
    }

    public void setType(int i11) {
        this.mType = i11;
    }

    public String toString() {
        return "pos =" + Arrays.toString(this.mPosition) + " period=" + Arrays.toString(this.mPeriod);
    }
}
