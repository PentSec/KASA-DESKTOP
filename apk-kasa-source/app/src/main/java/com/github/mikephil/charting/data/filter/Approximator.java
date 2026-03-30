package com.github.mikephil.charting.data.filter;

import android.annotation.TargetApi;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class Approximator {

    private class Line {

        /* JADX INFO: renamed from: dx, reason: collision with root package name */
        private float f3846dx;

        /* JADX INFO: renamed from: dy, reason: collision with root package name */
        private float f3847dy;
        private float exsy;
        private float length;
        private float[] points;
        private float sxey;

        public Line(float f11, float f12, float f13, float f14) {
            this.f3846dx = f11 - f13;
            this.f3847dy = f12 - f14;
            this.sxey = f11 * f14;
            this.exsy = f13 * f12;
            this.length = (float) Math.sqrt((r3 * r3) + (r0 * r0));
            this.points = new float[]{f11, f12, f13, f14};
        }

        public float distance(float f11, float f12) {
            return Math.abs((((this.f3847dy * f11) - (this.f3846dx * f12)) + this.sxey) - this.exsy) / this.length;
        }

        public float[] getPoints() {
            return this.points;
        }
    }

    float[] concat(float[]... fArr) {
        int length = 0;
        for (float[] fArr2 : fArr) {
            length += fArr2.length;
        }
        float[] fArr3 = new float[length];
        int i11 = 0;
        for (float[] fArr4 : fArr) {
            for (float f11 : fArr4) {
                fArr3[i11] = f11;
                i11++;
            }
        }
        return fArr3;
    }

    @TargetApi(9)
    public float[] reduceWithDouglasPeucker(float[] fArr, float f11) {
        Line line = new Line(fArr[0], fArr[1], fArr[fArr.length - 2], fArr[fArr.length - 1]);
        float f12 = 0.0f;
        int i11 = 0;
        for (int i12 = 2; i12 < fArr.length - 2; i12 += 2) {
            float fDistance = line.distance(fArr[i12], fArr[i12 + 1]);
            if (fDistance > f12) {
                i11 = i12;
                f12 = fDistance;
            }
        }
        if (f12 <= f11) {
            return line.getPoints();
        }
        float[] fArrReduceWithDouglasPeucker = reduceWithDouglasPeucker(Arrays.copyOfRange(fArr, 0, i11 + 2), f11);
        float[] fArrReduceWithDouglasPeucker2 = reduceWithDouglasPeucker(Arrays.copyOfRange(fArr, i11, fArr.length), f11);
        return concat(fArrReduceWithDouglasPeucker, Arrays.copyOfRange(fArrReduceWithDouglasPeucker2, 2, fArrReduceWithDouglasPeucker2.length));
    }
}
