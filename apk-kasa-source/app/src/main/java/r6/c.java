package r6;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import r6.e;

/* JADX INFO: compiled from: FloatKeyframeSet.java */
/* JADX INFO: loaded from: classes3.dex */
class c extends f {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f87662g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f87663h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f87664i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f87665j;

    public c(e.a... aVarArr) {
        super(aVarArr);
        this.f87665j = true;
    }

    @Override // r6.f
    public Object b(float f11) {
        return Float.valueOf(f(f11));
    }

    @Override // r6.f
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public c clone() {
        ArrayList<e> arrayList = this.f87675e;
        int size = arrayList.size();
        e.a[] aVarArr = new e.a[size];
        for (int i11 = 0; i11 < size; i11++) {
            aVarArr[i11] = (e.a) arrayList.get(i11).d();
        }
        return new c(aVarArr);
    }

    public float f(float f11) {
        int i11 = this.f87671a;
        if (i11 == 2) {
            if (this.f87665j) {
                this.f87665j = false;
                this.f87662g = ((e.a) this.f87675e.get(0)).r();
                float fR = ((e.a) this.f87675e.get(1)).r();
                this.f87663h = fR;
                this.f87664i = fR - this.f87662g;
            }
            Interpolator interpolator = this.f87674d;
            if (interpolator != null) {
                f11 = interpolator.getInterpolation(f11);
            }
            j jVar = this.f87676f;
            return jVar == null ? this.f87662g + (f11 * this.f87664i) : ((Number) jVar.evaluate(f11, Float.valueOf(this.f87662g), Float.valueOf(this.f87663h))).floatValue();
        }
        if (f11 <= 0.0f) {
            e.a aVar = (e.a) this.f87675e.get(0);
            e.a aVar2 = (e.a) this.f87675e.get(1);
            float fR2 = aVar.r();
            float fR3 = aVar2.r();
            float fE = aVar.e();
            float fE2 = aVar2.e();
            Interpolator interpolatorF = aVar2.f();
            if (interpolatorF != null) {
                f11 = interpolatorF.getInterpolation(f11);
            }
            float f12 = (f11 - fE) / (fE2 - fE);
            j jVar2 = this.f87676f;
            return jVar2 == null ? fR2 + (f12 * (fR3 - fR2)) : ((Number) jVar2.evaluate(f12, Float.valueOf(fR2), Float.valueOf(fR3))).floatValue();
        }
        if (f11 >= 1.0f) {
            e.a aVar3 = (e.a) this.f87675e.get(i11 - 2);
            e.a aVar4 = (e.a) this.f87675e.get(this.f87671a - 1);
            float fR4 = aVar3.r();
            float fR5 = aVar4.r();
            float fE3 = aVar3.e();
            float fE4 = aVar4.e();
            Interpolator interpolatorF2 = aVar4.f();
            if (interpolatorF2 != null) {
                f11 = interpolatorF2.getInterpolation(f11);
            }
            float f13 = (f11 - fE3) / (fE4 - fE3);
            j jVar3 = this.f87676f;
            return jVar3 == null ? fR4 + (f13 * (fR5 - fR4)) : ((Number) jVar3.evaluate(f13, Float.valueOf(fR4), Float.valueOf(fR5))).floatValue();
        }
        e.a aVar5 = (e.a) this.f87675e.get(0);
        int i12 = 1;
        while (true) {
            int i13 = this.f87671a;
            if (i12 >= i13) {
                return ((Number) this.f87675e.get(i13 - 1).g()).floatValue();
            }
            e.a aVar6 = (e.a) this.f87675e.get(i12);
            if (f11 < aVar6.e()) {
                Interpolator interpolatorF3 = aVar6.f();
                if (interpolatorF3 != null) {
                    f11 = interpolatorF3.getInterpolation(f11);
                }
                float fE5 = (f11 - aVar5.e()) / (aVar6.e() - aVar5.e());
                float fR6 = aVar5.r();
                float fR7 = aVar6.r();
                j jVar4 = this.f87676f;
                return jVar4 == null ? fR6 + (fE5 * (fR7 - fR6)) : ((Number) jVar4.evaluate(fE5, Float.valueOf(fR6), Float.valueOf(fR7))).floatValue();
            }
            i12++;
            aVar5 = aVar6;
        }
    }
}
