package rw;

import android.view.animation.Interpolator;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: ValueAnimatorCompat.java */
/* JADX INFO: loaded from: classes5.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f88490a;

    /* JADX INFO: compiled from: ValueAnimatorCompat.java */
    class a implements d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f88491a;

        a(b bVar) {
            this.f88491a = bVar;
        }

        @Override // rw.e.d.a
        public void a() {
            this.f88491a.a(e.this);
        }
    }

    /* JADX INFO: compiled from: ValueAnimatorCompat.java */
    public interface b {
        void a(e eVar);
    }

    /* JADX INFO: compiled from: ValueAnimatorCompat.java */
    interface c {
        @NonNull
        e createAnimator();
    }

    /* JADX INFO: compiled from: ValueAnimatorCompat.java */
    static abstract class d {

        /* JADX INFO: compiled from: ValueAnimatorCompat.java */
        interface a {
            void a();
        }

        d() {
        }

        abstract void a(a aVar);

        abstract void b();

        abstract float c();

        abstract boolean d();

        abstract void e(long j11);

        abstract void f(float f11, float f12);

        abstract void g(Interpolator interpolator);

        abstract void h();
    }

    e(d dVar) {
        this.f88490a = dVar;
    }

    public void a(b bVar) {
        if (bVar != null) {
            this.f88490a.a(new a(bVar));
        } else {
            this.f88490a.a(null);
        }
    }

    public void b() {
        this.f88490a.b();
    }

    public float c() {
        return this.f88490a.c();
    }

    public boolean d() {
        return this.f88490a.d();
    }

    public void e(long j11) {
        this.f88490a.e(j11);
    }

    public void f(float f11, float f12) {
        this.f88490a.f(f11, f12);
    }

    public void g(Interpolator interpolator) {
        this.f88490a.g(interpolator);
    }

    public void h() {
        this.f88490a.h();
    }
}
