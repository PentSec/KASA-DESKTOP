package k;

/* JADX INFO: compiled from: GradientColor.java */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float[] f80353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int[] f80354b;

    public c(float[] fArr, int[] iArr) {
        this.f80353a = fArr;
        this.f80354b = iArr;
    }

    public int[] a() {
        return this.f80354b;
    }

    public float[] b() {
        return this.f80353a;
    }

    public int c() {
        return this.f80354b.length;
    }

    public void d(c cVar, c cVar2, float f11) {
        if (cVar.f80354b.length == cVar2.f80354b.length) {
            for (int i11 = 0; i11 < cVar.f80354b.length; i11++) {
                this.f80353a[i11] = n.i.j(cVar.f80353a[i11], cVar2.f80353a[i11], f11);
                this.f80354b[i11] = n.d.c(f11, cVar.f80354b[i11], cVar2.f80354b[i11]);
            }
            return;
        }
        throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + cVar.f80354b.length + " vs " + cVar2.f80354b.length + ")");
    }
}
