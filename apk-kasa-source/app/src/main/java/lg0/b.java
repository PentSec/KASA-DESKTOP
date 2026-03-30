package lg0;

import android.view.animation.Interpolator;

/* JADX INFO: compiled from: LookupTableInterpolator.java */
/* JADX INFO: loaded from: classes8.dex */
abstract class b implements Interpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f81853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f81854b;

    public b(float[] fArr) {
        this.f81853a = fArr;
        this.f81854b = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f11) {
        if (f11 >= 1.0f) {
            return 1.0f;
        }
        if (f11 <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f81853a;
        int iMin = Math.min((int) ((fArr.length - 1) * f11), fArr.length - 2);
        float f12 = this.f81854b;
        float f13 = (f11 - (iMin * f12)) / f12;
        float[] fArr2 = this.f81853a;
        float f14 = fArr2[iMin];
        return f14 + (f13 * (fArr2[iMin + 1] - f14));
    }
}
