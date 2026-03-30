package g;

import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: BaseKeyframeAnimation.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a<K, A> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d<K> f76218c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    protected o.c<A> f76220e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List<b> f76216a = new ArrayList(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f76217b = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected float f76219d = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private A f76221f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f76222g = -1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f76223h = -1.0f;

    /* JADX INFO: compiled from: BaseKeyframeAnimation.java */
    public interface b {
        void e();
    }

    /* JADX INFO: compiled from: BaseKeyframeAnimation.java */
    private static final class c<T> implements d<T> {
        private c() {
        }

        @Override // g.a.d
        public o.a<T> a() {
            throw new IllegalStateException("not implemented");
        }

        @Override // g.a.d
        public float b() {
            return 0.0f;
        }

        @Override // g.a.d
        public boolean c(float f11) {
            throw new IllegalStateException("not implemented");
        }

        @Override // g.a.d
        public boolean d(float f11) {
            return false;
        }

        @Override // g.a.d
        public float e() {
            return 1.0f;
        }

        @Override // g.a.d
        public boolean isEmpty() {
            return true;
        }
    }

    /* JADX INFO: compiled from: BaseKeyframeAnimation.java */
    private interface d<T> {
        o.a<T> a();

        @FloatRange(from = 0.0d, to = 1.0d)
        float b();

        boolean c(float f11);

        boolean d(float f11);

        @FloatRange(from = 0.0d, to = 1.0d)
        float e();

        boolean isEmpty();
    }

    /* JADX INFO: compiled from: BaseKeyframeAnimation.java */
    private static final class e<T> implements d<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<? extends o.a<T>> f76224a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private o.a<T> f76226c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f76227d = -1.0f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NonNull
        private o.a<T> f76225b = f(0.0f);

        e(List<? extends o.a<T>> list) {
            this.f76224a = list;
        }

        private o.a<T> f(float f11) {
            List<? extends o.a<T>> list = this.f76224a;
            o.a<T> aVar = list.get(list.size() - 1);
            if (f11 >= aVar.e()) {
                return aVar;
            }
            for (int size = this.f76224a.size() - 2; size >= 1; size--) {
                o.a<T> aVar2 = this.f76224a.get(size);
                if (this.f76225b != aVar2 && aVar2.a(f11)) {
                    return aVar2;
                }
            }
            return this.f76224a.get(0);
        }

        @Override // g.a.d
        @NonNull
        public o.a<T> a() {
            return this.f76225b;
        }

        @Override // g.a.d
        public float b() {
            return this.f76224a.get(0).e();
        }

        @Override // g.a.d
        public boolean c(float f11) {
            o.a<T> aVar = this.f76226c;
            o.a<T> aVar2 = this.f76225b;
            if (aVar == aVar2 && this.f76227d == f11) {
                return true;
            }
            this.f76226c = aVar2;
            this.f76227d = f11;
            return false;
        }

        @Override // g.a.d
        public boolean d(float f11) {
            if (this.f76225b.a(f11)) {
                return !this.f76225b.h();
            }
            this.f76225b = f(f11);
            return true;
        }

        @Override // g.a.d
        public float e() {
            return this.f76224a.get(r0.size() - 1).b();
        }

        @Override // g.a.d
        public boolean isEmpty() {
            return false;
        }
    }

    /* JADX INFO: compiled from: BaseKeyframeAnimation.java */
    private static final class f<T> implements d<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        private final o.a<T> f76228a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f76229b = -1.0f;

        f(List<? extends o.a<T>> list) {
            this.f76228a = list.get(0);
        }

        @Override // g.a.d
        public o.a<T> a() {
            return this.f76228a;
        }

        @Override // g.a.d
        public float b() {
            return this.f76228a.e();
        }

        @Override // g.a.d
        public boolean c(float f11) {
            if (this.f76229b == f11) {
                return true;
            }
            this.f76229b = f11;
            return false;
        }

        @Override // g.a.d
        public boolean d(float f11) {
            return !this.f76228a.h();
        }

        @Override // g.a.d
        public float e() {
            return this.f76228a.b();
        }

        @Override // g.a.d
        public boolean isEmpty() {
            return false;
        }
    }

    a(List<? extends o.a<K>> list) {
        this.f76218c = n(list);
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    private float g() {
        if (this.f76222g == -1.0f) {
            this.f76222g = this.f76218c.b();
        }
        return this.f76222g;
    }

    private static <T> d<T> n(List<? extends o.a<T>> list) {
        return list.isEmpty() ? new c() : list.size() == 1 ? new f(list) : new e(list);
    }

    public void a(b bVar) {
        this.f76216a.add(bVar);
    }

    protected o.a<K> b() {
        com.airbnb.lottie.d.a("BaseKeyframeAnimation#getCurrentKeyframe");
        o.a<K> aVarA = this.f76218c.a();
        com.airbnb.lottie.d.b("BaseKeyframeAnimation#getCurrentKeyframe");
        return aVarA;
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    float c() {
        if (this.f76223h == -1.0f) {
            this.f76223h = this.f76218c.e();
        }
        return this.f76223h;
    }

    protected float d() {
        o.a<K> aVarB = b();
        if (aVarB.h()) {
            return 0.0f;
        }
        return aVarB.f83717d.getInterpolation(e());
    }

    float e() {
        if (this.f76217b) {
            return 0.0f;
        }
        o.a<K> aVarB = b();
        if (aVarB.h()) {
            return 0.0f;
        }
        return (this.f76219d - aVarB.e()) / (aVarB.b() - aVarB.e());
    }

    public float f() {
        return this.f76219d;
    }

    public A h() {
        float fD = d();
        if (this.f76220e == null && this.f76218c.c(fD)) {
            return this.f76221f;
        }
        A aI = i(b(), fD);
        this.f76221f = aI;
        return aI;
    }

    abstract A i(o.a<K> aVar, float f11);

    public void j() {
        for (int i11 = 0; i11 < this.f76216a.size(); i11++) {
            this.f76216a.get(i11).e();
        }
    }

    public void k() {
        this.f76217b = true;
    }

    public void l(@FloatRange(from = 0.0d, to = 1.0d) float f11) {
        if (this.f76218c.isEmpty()) {
            return;
        }
        if (f11 < g()) {
            f11 = g();
        } else if (f11 > c()) {
            f11 = c();
        }
        if (f11 == this.f76219d) {
            return;
        }
        this.f76219d = f11;
        if (this.f76218c.d(f11)) {
            j();
        }
    }

    public void m(@Nullable o.c<A> cVar) {
        o.c<A> cVar2 = this.f76220e;
        if (cVar2 != null) {
            cVar2.c(null);
        }
        this.f76220e = cVar;
        if (cVar != null) {
            cVar.c(this);
        }
    }
}
