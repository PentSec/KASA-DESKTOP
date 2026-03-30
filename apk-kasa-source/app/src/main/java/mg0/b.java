package mg0;

import android.util.SparseArray;
import android.util.SparseBooleanArray;

/* JADX INFO: compiled from: NavigatorHelper.java */
/* JADX INFO: loaded from: classes8.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SparseBooleanArray f82876a = new SparseBooleanArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SparseArray<Float> f82877b = new SparseArray<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f82878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f82879d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f82880e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f82881f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f82882g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f82883h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f82884i;

    /* JADX INFO: compiled from: NavigatorHelper.java */
    public interface a {
        void a(int i11, int i12, float f11, boolean z11);

        void b(int i11, int i12);

        void c(int i11, int i12);

        void d(int i11, int i12, float f11, boolean z11);
    }

    private void a(int i11) {
        a aVar = this.f82884i;
        if (aVar != null) {
            aVar.b(i11, this.f82878c);
        }
        this.f82876a.put(i11, true);
    }

    private void b(int i11, float f11, boolean z11, boolean z12) {
        if (this.f82883h || i11 == this.f82879d || this.f82882g == 1 || z12) {
            a aVar = this.f82884i;
            if (aVar != null) {
                aVar.a(i11, this.f82878c, f11, z11);
            }
            this.f82877b.put(i11, Float.valueOf(1.0f - f11));
        }
    }

    private void c(int i11, float f11, boolean z11, boolean z12) {
        if (!this.f82883h && i11 != this.f82880e && this.f82882g != 1) {
            int i12 = this.f82879d;
            if (((i11 != i12 - 1 && i11 != i12 + 1) || this.f82877b.get(i11, Float.valueOf(0.0f)).floatValue() == 1.0f) && !z12) {
                return;
            }
        }
        a aVar = this.f82884i;
        if (aVar != null) {
            aVar.d(i11, this.f82878c, f11, z11);
        }
        this.f82877b.put(i11, Float.valueOf(f11));
    }

    private void d(int i11) {
        a aVar = this.f82884i;
        if (aVar != null) {
            aVar.c(i11, this.f82878c);
        }
        this.f82876a.put(i11, false);
    }

    public int e() {
        return this.f82879d;
    }

    public int f() {
        return this.f82882g;
    }

    public int g() {
        return this.f82878c;
    }

    public void h(int i11) {
        this.f82882g = i11;
    }

    public void i(int i11, float f11, int i12) {
        boolean z11;
        float f12 = i11 + f11;
        float f13 = this.f82881f;
        boolean z12 = f13 <= f12;
        if (this.f82882g == 0) {
            for (int i13 = 0; i13 < this.f82878c; i13++) {
                if (i13 != this.f82879d) {
                    if (!this.f82876a.get(i13)) {
                        a(i13);
                    }
                    if (this.f82877b.get(i13, Float.valueOf(0.0f)).floatValue() != 1.0f) {
                        c(i13, 1.0f, false, true);
                    }
                }
            }
            b(this.f82879d, 1.0f, false, true);
            d(this.f82879d);
        } else {
            if (f12 == f13) {
                return;
            }
            int i14 = i11 + 1;
            if (f11 == 0.0f && z12) {
                i14 = i11 - 1;
                z11 = false;
            } else {
                z11 = true;
            }
            for (int i15 = 0; i15 < this.f82878c; i15++) {
                if (i15 != i11 && i15 != i14 && this.f82877b.get(i15, Float.valueOf(0.0f)).floatValue() != 1.0f) {
                    c(i15, 1.0f, z12, true);
                }
            }
            if (!z11) {
                float f14 = 1.0f - f11;
                c(i14, f14, true, false);
                b(i11, f14, true, false);
            } else if (z12) {
                c(i11, f11, true, false);
                b(i14, f11, true, false);
            } else {
                float f15 = 1.0f - f11;
                c(i14, f15, false, false);
                b(i11, f15, false, false);
            }
        }
        this.f82881f = f12;
    }

    public void j(int i11) {
        this.f82880e = this.f82879d;
        this.f82879d = i11;
        d(i11);
        for (int i12 = 0; i12 < this.f82878c; i12++) {
            if (i12 != this.f82879d && !this.f82876a.get(i12)) {
                a(i12);
            }
        }
    }

    public void k(a aVar) {
        this.f82884i = aVar;
    }

    public void l(boolean z11) {
        this.f82883h = z11;
    }

    public void m(int i11) {
        this.f82878c = i11;
        this.f82876a.clear();
        this.f82877b.clear();
    }
}
