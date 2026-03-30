package androidx.constraintlayout.motion.utils;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
class ArcCurveFit extends CurveFit {
    public static final int ARC_START_FLIP = 3;
    public static final int ARC_START_HORIZONTAL = 2;
    public static final int ARC_START_LINEAR = 0;
    public static final int ARC_START_VERTICAL = 1;
    private static final int START_HORIZONTAL = 2;
    private static final int START_LINEAR = 3;
    private static final int START_VERTICAL = 1;
    Arc[] mArcs;
    private final double[] mTime;

    private static class Arc {
        private static final double EPSILON = 0.001d;
        private static final String TAG = "Arc";
        private static double[] ourPercent = new double[91];
        boolean linear;
        double mArcDistance;
        double mArcVelocity;
        double mEllipseA;
        double mEllipseB;
        double mEllipseCenterX;
        double mEllipseCenterY;
        double[] mLut;
        double mOneOverDeltaTime;
        double mTime1;
        double mTime2;
        double mTmpCosAngle;
        double mTmpSinAngle;
        boolean mVertical;
        double mX1;
        double mX2;
        double mY1;
        double mY2;

        Arc(int i11, double d11, double d12, double d13, double d14, double d15, double d16) {
            this.linear = false;
            this.mVertical = i11 == 1;
            this.mTime1 = d11;
            this.mTime2 = d12;
            this.mOneOverDeltaTime = 1.0d / (d12 - d11);
            if (3 == i11) {
                this.linear = true;
            }
            double d17 = d15 - d13;
            double d18 = d16 - d14;
            if (!this.linear && Math.abs(d17) >= EPSILON && Math.abs(d18) >= EPSILON) {
                this.mLut = new double[101];
                boolean z11 = this.mVertical;
                this.mEllipseA = d17 * ((double) (z11 ? -1 : 1));
                this.mEllipseB = d18 * ((double) (z11 ? 1 : -1));
                this.mEllipseCenterX = z11 ? d15 : d13;
                this.mEllipseCenterY = z11 ? d14 : d16;
                buildTable(d13, d14, d15, d16);
                this.mArcVelocity = this.mArcDistance * this.mOneOverDeltaTime;
                return;
            }
            this.linear = true;
            this.mX1 = d13;
            this.mX2 = d15;
            this.mY1 = d14;
            this.mY2 = d16;
            double dHypot = Math.hypot(d18, d17);
            this.mArcDistance = dHypot;
            this.mArcVelocity = dHypot * this.mOneOverDeltaTime;
            double d19 = this.mTime2;
            double d21 = this.mTime1;
            this.mEllipseCenterX = d17 / (d19 - d21);
            this.mEllipseCenterY = d18 / (d19 - d21);
        }

        private void buildTable(double d11, double d12, double d13, double d14) {
            double dHypot;
            double d15 = d13 - d11;
            double d16 = d12 - d14;
            int i11 = 0;
            double d17 = 0.0d;
            double d18 = 0.0d;
            double d19 = 0.0d;
            while (true) {
                if (i11 >= ourPercent.length) {
                    break;
                }
                double d21 = d17;
                double radians = Math.toRadians((((double) i11) * 90.0d) / ((double) (r15.length - 1)));
                double dSin = Math.sin(radians) * d15;
                double dCos = Math.cos(radians) * d16;
                if (i11 > 0) {
                    dHypot = Math.hypot(dSin - d18, dCos - d19) + d21;
                    ourPercent[i11] = dHypot;
                } else {
                    dHypot = d21;
                }
                i11++;
                d19 = dCos;
                d17 = dHypot;
                d18 = dSin;
            }
            double d22 = d17;
            this.mArcDistance = d22;
            int i12 = 0;
            while (true) {
                double[] dArr = ourPercent;
                if (i12 >= dArr.length) {
                    break;
                }
                dArr[i12] = dArr[i12] / d22;
                i12++;
            }
            int i13 = 0;
            while (true) {
                if (i13 >= this.mLut.length) {
                    return;
                }
                double length = ((double) i13) / ((double) (r1.length - 1));
                int iBinarySearch = Arrays.binarySearch(ourPercent, length);
                if (iBinarySearch >= 0) {
                    this.mLut[i13] = iBinarySearch / (ourPercent.length - 1);
                } else if (iBinarySearch == -1) {
                    this.mLut[i13] = 0.0d;
                } else {
                    int i14 = -iBinarySearch;
                    int i15 = i14 - 2;
                    double[] dArr2 = ourPercent;
                    double d23 = dArr2[i15];
                    this.mLut[i13] = (((double) i15) + ((length - d23) / (dArr2[i14 - 1] - d23))) / ((double) (dArr2.length - 1));
                }
                i13++;
            }
        }

        double getDX() {
            double d11 = this.mEllipseA * this.mTmpCosAngle;
            double dHypot = this.mArcVelocity / Math.hypot(d11, (-this.mEllipseB) * this.mTmpSinAngle);
            if (this.mVertical) {
                d11 = -d11;
            }
            return d11 * dHypot;
        }

        double getDY() {
            double d11 = this.mEllipseA * this.mTmpCosAngle;
            double d12 = (-this.mEllipseB) * this.mTmpSinAngle;
            double dHypot = this.mArcVelocity / Math.hypot(d11, d12);
            return this.mVertical ? (-d12) * dHypot : d12 * dHypot;
        }

        public double getLinearDX(double d11) {
            return this.mEllipseCenterX;
        }

        public double getLinearDY(double d11) {
            return this.mEllipseCenterY;
        }

        public double getLinearX(double d11) {
            double d12 = (d11 - this.mTime1) * this.mOneOverDeltaTime;
            double d13 = this.mX1;
            return d13 + (d12 * (this.mX2 - d13));
        }

        public double getLinearY(double d11) {
            double d12 = (d11 - this.mTime1) * this.mOneOverDeltaTime;
            double d13 = this.mY1;
            return d13 + (d12 * (this.mY2 - d13));
        }

        double getX() {
            return this.mEllipseCenterX + (this.mEllipseA * this.mTmpSinAngle);
        }

        double getY() {
            return this.mEllipseCenterY + (this.mEllipseB * this.mTmpCosAngle);
        }

        double lookup(double d11) {
            if (d11 <= 0.0d) {
                return 0.0d;
            }
            if (d11 >= 1.0d) {
                return 1.0d;
            }
            double[] dArr = this.mLut;
            double length = d11 * ((double) (dArr.length - 1));
            int i11 = (int) length;
            double d12 = length - ((double) i11);
            double d13 = dArr[i11];
            return d13 + (d12 * (dArr[i11 + 1] - d13));
        }

        void setPoint(double d11) {
            double dLookup = lookup((this.mVertical ? this.mTime2 - d11 : d11 - this.mTime1) * this.mOneOverDeltaTime) * 1.5707963267948966d;
            this.mTmpSinAngle = Math.sin(dLookup);
            this.mTmpCosAngle = Math.cos(dLookup);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public ArcCurveFit(int[] r25, double[] r26, double[][] r27) {
        /*
            r24 = this;
            r0 = r24
            r1 = r26
            r24.<init>()
            r0.mTime = r1
            int r2 = r1.length
            r3 = 1
            int r2 = r2 - r3
            androidx.constraintlayout.motion.utils.ArcCurveFit$Arc[] r2 = new androidx.constraintlayout.motion.utils.ArcCurveFit.Arc[r2]
            r0.mArcs = r2
            r2 = 0
            r4 = r2
            r5 = r3
            r6 = r5
        L14:
            androidx.constraintlayout.motion.utils.ArcCurveFit$Arc[] r7 = r0.mArcs
            int r8 = r7.length
            if (r4 >= r8) goto L4d
            r8 = r25[r4]
            r9 = 3
            if (r8 == 0) goto L2d
            if (r8 == r3) goto L2a
            r10 = 2
            if (r8 == r10) goto L28
            if (r8 == r9) goto L26
            goto L2e
        L26:
            if (r5 != r3) goto L2a
        L28:
            r5 = r10
            goto L2b
        L2a:
            r5 = r3
        L2b:
            r6 = r5
            goto L2e
        L2d:
            r6 = r9
        L2e:
            androidx.constraintlayout.motion.utils.ArcCurveFit$Arc r22 = new androidx.constraintlayout.motion.utils.ArcCurveFit$Arc
            r10 = r1[r4]
            int r23 = r4 + 1
            r12 = r1[r23]
            r8 = r27[r4]
            r14 = r8[r2]
            r16 = r8[r3]
            r8 = r27[r23]
            r18 = r8[r2]
            r20 = r8[r3]
            r8 = r22
            r9 = r6
            r8.<init>(r9, r10, r12, r14, r16, r18, r20)
            r7[r4] = r22
            r4 = r23
            goto L14
        L4d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.utils.ArcCurveFit.<init>(int[], double[], double[][]):void");
    }

    @Override // androidx.constraintlayout.motion.utils.CurveFit
    public void getPos(double d11, double[] dArr) {
        Arc[] arcArr = this.mArcs;
        double d12 = arcArr[0].mTime1;
        if (d11 < d12) {
            d11 = d12;
        }
        if (d11 > arcArr[arcArr.length - 1].mTime2) {
            d11 = arcArr[arcArr.length - 1].mTime2;
        }
        int i11 = 0;
        while (true) {
            Arc[] arcArr2 = this.mArcs;
            if (i11 >= arcArr2.length) {
                return;
            }
            Arc arc = arcArr2[i11];
            if (d11 <= arc.mTime2) {
                if (arc.linear) {
                    dArr[0] = arc.getLinearX(d11);
                    dArr[1] = this.mArcs[i11].getLinearY(d11);
                    return;
                } else {
                    arc.setPoint(d11);
                    dArr[0] = this.mArcs[i11].getX();
                    dArr[1] = this.mArcs[i11].getY();
                    return;
                }
            }
            i11++;
        }
    }

    @Override // androidx.constraintlayout.motion.utils.CurveFit
    public void getSlope(double d11, double[] dArr) {
        Arc[] arcArr = this.mArcs;
        double d12 = arcArr[0].mTime1;
        if (d11 < d12) {
            d11 = d12;
        } else if (d11 > arcArr[arcArr.length - 1].mTime2) {
            d11 = arcArr[arcArr.length - 1].mTime2;
        }
        int i11 = 0;
        while (true) {
            Arc[] arcArr2 = this.mArcs;
            if (i11 >= arcArr2.length) {
                return;
            }
            Arc arc = arcArr2[i11];
            if (d11 <= arc.mTime2) {
                if (arc.linear) {
                    dArr[0] = arc.getLinearDX(d11);
                    dArr[1] = this.mArcs[i11].getLinearDY(d11);
                    return;
                } else {
                    arc.setPoint(d11);
                    dArr[0] = this.mArcs[i11].getDX();
                    dArr[1] = this.mArcs[i11].getDY();
                    return;
                }
            }
            i11++;
        }
    }

    @Override // androidx.constraintlayout.motion.utils.CurveFit
    public double[] getTimePoints() {
        return this.mTime;
    }

    @Override // androidx.constraintlayout.motion.utils.CurveFit
    public void getPos(double d11, float[] fArr) {
        Arc[] arcArr = this.mArcs;
        double d12 = arcArr[0].mTime1;
        if (d11 < d12) {
            d11 = d12;
        } else if (d11 > arcArr[arcArr.length - 1].mTime2) {
            d11 = arcArr[arcArr.length - 1].mTime2;
        }
        int i11 = 0;
        while (true) {
            Arc[] arcArr2 = this.mArcs;
            if (i11 >= arcArr2.length) {
                return;
            }
            Arc arc = arcArr2[i11];
            if (d11 <= arc.mTime2) {
                if (arc.linear) {
                    fArr[0] = (float) arc.getLinearX(d11);
                    fArr[1] = (float) this.mArcs[i11].getLinearY(d11);
                    return;
                } else {
                    arc.setPoint(d11);
                    fArr[0] = (float) this.mArcs[i11].getX();
                    fArr[1] = (float) this.mArcs[i11].getY();
                    return;
                }
            }
            i11++;
        }
    }

    @Override // androidx.constraintlayout.motion.utils.CurveFit
    public double getSlope(double d11, int i11) {
        Arc[] arcArr = this.mArcs;
        int i12 = 0;
        double d12 = arcArr[0].mTime1;
        if (d11 < d12) {
            d11 = d12;
        }
        if (d11 > arcArr[arcArr.length - 1].mTime2) {
            d11 = arcArr[arcArr.length - 1].mTime2;
        }
        while (true) {
            Arc[] arcArr2 = this.mArcs;
            if (i12 >= arcArr2.length) {
                return Double.NaN;
            }
            Arc arc = arcArr2[i12];
            if (d11 <= arc.mTime2) {
                if (arc.linear) {
                    if (i11 == 0) {
                        return arc.getLinearDX(d11);
                    }
                    return arc.getLinearDY(d11);
                }
                arc.setPoint(d11);
                if (i11 == 0) {
                    return this.mArcs[i12].getDX();
                }
                return this.mArcs[i12].getDY();
            }
            i12++;
        }
    }

    @Override // androidx.constraintlayout.motion.utils.CurveFit
    public double getPos(double d11, int i11) {
        Arc[] arcArr = this.mArcs;
        int i12 = 0;
        double d12 = arcArr[0].mTime1;
        if (d11 < d12) {
            d11 = d12;
        } else if (d11 > arcArr[arcArr.length - 1].mTime2) {
            d11 = arcArr[arcArr.length - 1].mTime2;
        }
        while (true) {
            Arc[] arcArr2 = this.mArcs;
            if (i12 >= arcArr2.length) {
                return Double.NaN;
            }
            Arc arc = arcArr2[i12];
            if (d11 <= arc.mTime2) {
                if (arc.linear) {
                    if (i11 == 0) {
                        return arc.getLinearX(d11);
                    }
                    return arc.getLinearY(d11);
                }
                arc.setPoint(d11);
                if (i11 == 0) {
                    return this.mArcs[i12].getX();
                }
                return this.mArcs[i12].getY();
            }
            i12++;
        }
    }
}
