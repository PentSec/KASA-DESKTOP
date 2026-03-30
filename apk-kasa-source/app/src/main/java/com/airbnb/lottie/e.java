package com.airbnb.lottie;

import android.content.Context;
import android.graphics.Rect;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import com.airbnb.lottie.model.layer.Layer;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: LottieComposition.java */
/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, List<Layer>> f2283c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Map<String, h> f2284d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map<String, i.b> f2285e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<i.g> f2286f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private SparseArrayCompat<i.c> f2287g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private LongSparseArray<Layer> f2288h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<Layer> f2289i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Rect f2290j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f2291k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f2292l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f2293m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f2294n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f2281a = new p();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashSet<String> f2282b = new HashSet<>();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f2295o = 0;

    /* JADX INFO: compiled from: LottieComposition.java */
    @Deprecated
    public static class b {

        /* JADX INFO: compiled from: LottieComposition.java */
        private static final class a implements i<e>, com.airbnb.lottie.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final o f2296a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private boolean f2297b;

            @Override // com.airbnb.lottie.i
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onResult(e eVar) {
                if (this.f2297b) {
                    return;
                }
                this.f2296a.a(eVar);
            }

            private a(o oVar) {
                this.f2297b = false;
                this.f2296a = oVar;
            }
        }

        @Deprecated
        public static com.airbnb.lottie.a a(Context context, String str, o oVar) {
            a aVar = new a(oVar);
            f.d(context, str).f(aVar);
            return aVar;
        }

        @Nullable
        @WorkerThread
        @Deprecated
        public static e b(Context context, String str) {
            return f.f(context, str).b();
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void a(String str) {
        n.f.c(str);
        this.f2282b.add(str);
    }

    public Rect b() {
        return this.f2290j;
    }

    public SparseArrayCompat<i.c> c() {
        return this.f2287g;
    }

    public float d() {
        return (long) ((e() / this.f2293m) * 1000.0f);
    }

    public float e() {
        return this.f2292l - this.f2291k;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public float f() {
        return this.f2292l;
    }

    public Map<String, i.b> g() {
        return this.f2285e;
    }

    public float h() {
        return this.f2293m;
    }

    public Map<String, h> i() {
        return this.f2284d;
    }

    public List<Layer> j() {
        return this.f2289i;
    }

    @Nullable
    public i.g k(String str) {
        this.f2286f.size();
        for (int i11 = 0; i11 < this.f2286f.size(); i11++) {
            i.g gVar = this.f2286f.get(i11);
            if (gVar.a(str)) {
                return gVar;
            }
        }
        return null;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public int l() {
        return this.f2295o;
    }

    public p m() {
        return this.f2281a;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public List<Layer> n(String str) {
        return this.f2283c.get(str);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public float o() {
        return this.f2291k;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public boolean p() {
        return this.f2294n;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void q(int i11) {
        this.f2295o += i11;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void r(Rect rect, float f11, float f12, float f13, List<Layer> list, LongSparseArray<Layer> longSparseArray, Map<String, List<Layer>> map, Map<String, h> map2, SparseArrayCompat<i.c> sparseArrayCompat, Map<String, i.b> map3, List<i.g> list2) {
        this.f2290j = rect;
        this.f2291k = f11;
        this.f2292l = f12;
        this.f2293m = f13;
        this.f2289i = list;
        this.f2288h = longSparseArray;
        this.f2283c = map;
        this.f2284d = map2;
        this.f2287g = sparseArrayCompat;
        this.f2285e = map3;
        this.f2286f = list2;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public Layer s(long j11) {
        return this.f2288h.get(j11);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void t(boolean z11) {
        this.f2294n = z11;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("LottieComposition:\n");
        Iterator<Layer> it = this.f2289i.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().w("\t"));
        }
        return sb2.toString();
    }

    public void u(boolean z11) {
        this.f2281a.b(z11);
    }
}
