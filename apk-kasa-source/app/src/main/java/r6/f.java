package r6;

import android.view.animation.Interpolator;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.ArrayList;
import java.util.Arrays;
import r6.e;

/* JADX INFO: compiled from: KeyframeSet.java */
/* JADX INFO: loaded from: classes3.dex */
class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f87671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    e f87672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    e f87673c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Interpolator f87674d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ArrayList<e> f87675e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    j f87676f;

    public f(e... eVarArr) {
        this.f87671a = eVarArr.length;
        ArrayList<e> arrayList = new ArrayList<>();
        this.f87675e = arrayList;
        arrayList.addAll(Arrays.asList(eVarArr));
        this.f87672b = this.f87675e.get(0);
        e eVar = this.f87675e.get(this.f87671a - 1);
        this.f87673c = eVar;
        this.f87674d = eVar.f();
    }

    public static f c(float... fArr) {
        int length = fArr.length;
        e.a[] aVarArr = new e.a[Math.max(length, 2)];
        if (length == 1) {
            aVarArr[0] = (e.a) e.j(0.0f);
            aVarArr[1] = (e.a) e.k(1.0f, fArr[0]);
        } else {
            aVarArr[0] = (e.a) e.k(0.0f, fArr[0]);
            for (int i11 = 1; i11 < length; i11++) {
                aVarArr[i11] = (e.a) e.k(i11 / (length - 1), fArr[i11]);
            }
        }
        return new c(aVarArr);
    }

    /* JADX INFO: renamed from: a */
    public f clone() {
        throw null;
    }

    public Object b(float f11) {
        throw null;
    }

    public void d(j jVar) {
        this.f87676f = jVar;
    }

    public String toString() {
        String str = SSLClient.WHITE_SPACE;
        for (int i11 = 0; i11 < this.f87671a; i11++) {
            str = str + this.f87675e.get(i11).g() + "  ";
        }
        return str;
    }
}
