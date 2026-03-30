package androidx.constraintlayout.motion.utils;

import android.util.Log;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class Easing {
    private static final String ACCELERATE = "cubic(0.4, 0.05, 0.8, 0.7)";
    private static final String DECELERATE = "cubic(0.0, 0.0, 0.2, 0.95)";
    private static final String LINEAR = "cubic(1, 1, 0, 0)";
    private static final String STANDARD = "cubic(0.4, 0.0, 0.2, 1)";
    String str = "identity";
    static Easing sDefault = new Easing();
    private static final String STANDARD_NAME = "standard";
    private static final String ACCELERATE_NAME = "accelerate";
    private static final String DECELERATE_NAME = "decelerate";
    private static final String LINEAR_NAME = "linear";
    public static String[] NAMED_EASING = {STANDARD_NAME, ACCELERATE_NAME, DECELERATE_NAME, LINEAR_NAME};

    public static Easing getInterpolator(String str) {
        if (str == null) {
            return null;
        }
        if (str.startsWith("cubic")) {
            return new CubicEasing(str);
        }
        switch (str) {
            case "accelerate":
                return new CubicEasing(ACCELERATE);
            case "decelerate":
                return new CubicEasing(DECELERATE);
            case "linear":
                return new CubicEasing(LINEAR);
            case "standard":
                return new CubicEasing(STANDARD);
            default:
                Log.e("ConstraintSet", "transitionEasing syntax error syntax:transitionEasing=\"cubic(1.0,0.5,0.0,0.6)\" or " + Arrays.toString(NAMED_EASING));
                return sDefault;
        }
    }

    public double getDiff(double d11) {
        return 1.0d;
    }

    public String toString() {
        return this.str;
    }

    static class CubicEasing extends Easing {
        private static double d_error = 1.0E-4d;
        private static double error = 0.01d;

        /* JADX INFO: renamed from: x1, reason: collision with root package name */
        double f682x1;

        /* JADX INFO: renamed from: x2, reason: collision with root package name */
        double f683x2;

        /* JADX INFO: renamed from: y1, reason: collision with root package name */
        double f684y1;

        /* JADX INFO: renamed from: y2, reason: collision with root package name */
        double f685y2;

        CubicEasing(String str) {
            this.str = str;
            int iIndexOf = str.indexOf(40);
            int iIndexOf2 = str.indexOf(44, iIndexOf);
            this.f682x1 = Double.parseDouble(str.substring(iIndexOf + 1, iIndexOf2).trim());
            int i11 = iIndexOf2 + 1;
            int iIndexOf3 = str.indexOf(44, i11);
            this.f684y1 = Double.parseDouble(str.substring(i11, iIndexOf3).trim());
            int i12 = iIndexOf3 + 1;
            int iIndexOf4 = str.indexOf(44, i12);
            this.f683x2 = Double.parseDouble(str.substring(i12, iIndexOf4).trim());
            int i13 = iIndexOf4 + 1;
            this.f685y2 = Double.parseDouble(str.substring(i13, str.indexOf(41, i13)).trim());
        }

        private double getDiffX(double d11) {
            double d12 = 1.0d - d11;
            double d13 = this.f682x1;
            double d14 = this.f683x2;
            return (d12 * 3.0d * d12 * d13) + (d12 * 6.0d * d11 * (d14 - d13)) + (3.0d * d11 * d11 * (1.0d - d14));
        }

        private double getDiffY(double d11) {
            double d12 = 1.0d - d11;
            double d13 = this.f684y1;
            double d14 = this.f685y2;
            return (d12 * 3.0d * d12 * d13) + (d12 * 6.0d * d11 * (d14 - d13)) + (3.0d * d11 * d11 * (1.0d - d14));
        }

        private double getX(double d11) {
            double d12 = 1.0d - d11;
            double d13 = 3.0d * d12;
            return (this.f682x1 * d12 * d13 * d11) + (this.f683x2 * d13 * d11 * d11) + (d11 * d11 * d11);
        }

        private double getY(double d11) {
            double d12 = 1.0d - d11;
            double d13 = 3.0d * d12;
            return (this.f684y1 * d12 * d13 * d11) + (this.f685y2 * d13 * d11 * d11) + (d11 * d11 * d11);
        }

        @Override // androidx.constraintlayout.motion.utils.Easing
        public double get(double d11) {
            if (d11 <= 0.0d) {
                return 0.0d;
            }
            if (d11 >= 1.0d) {
                return 1.0d;
            }
            double d12 = 0.5d;
            double d13 = 0.5d;
            while (d12 > error) {
                d12 *= 0.5d;
                d13 = getX(d13) < d11 ? d13 + d12 : d13 - d12;
            }
            double d14 = d13 - d12;
            double x11 = getX(d14);
            double d15 = d13 + d12;
            double x12 = getX(d15);
            double y11 = getY(d14);
            return (((getY(d15) - y11) * (d11 - x11)) / (x12 - x11)) + y11;
        }

        @Override // androidx.constraintlayout.motion.utils.Easing
        public double getDiff(double d11) {
            double d12 = 0.5d;
            double d13 = 0.5d;
            while (d12 > d_error) {
                d12 *= 0.5d;
                d13 = getX(d13) < d11 ? d13 + d12 : d13 - d12;
            }
            double d14 = d13 - d12;
            double d15 = d13 + d12;
            return (getY(d15) - getY(d14)) / (getX(d15) - getX(d14));
        }

        void setup(double d11, double d12, double d13, double d14) {
            this.f682x1 = d11;
            this.f684y1 = d12;
            this.f683x2 = d13;
            this.f685y2 = d14;
        }

        public CubicEasing(double d11, double d12, double d13, double d14) {
            setup(d11, d12, d13, d14);
        }
    }

    public double get(double d11) {
        return d11;
    }
}
