package r6;

import android.view.animation.Interpolator;

/* JADX INFO: compiled from: Keyframe.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class e implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    float f87666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Class f87667b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Interpolator f87668c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f87669d = false;

    public static e j(float f11) {
        return new a(f11);
    }

    public static e k(float f11, float f12) {
        return new a(f11, f12);
    }

    @Override // 
    public abstract e d();

    public float e() {
        return this.f87666a;
    }

    public Interpolator f() {
        return this.f87668c;
    }

    public abstract Object g();

    public boolean h() {
        return this.f87669d;
    }

    public void m(Interpolator interpolator) {
        this.f87668c = interpolator;
    }

    public abstract void n(Object obj);

    /* JADX INFO: compiled from: Keyframe.java */
    static class a extends e {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f87670e;

        a(float f11, float f12) {
            this.f87666a = f11;
            this.f87670e = f12;
            this.f87667b = Float.TYPE;
            this.f87669d = true;
        }

        @Override // r6.e
        public Object g() {
            return Float.valueOf(this.f87670e);
        }

        @Override // r6.e
        public void n(Object obj) {
            if (obj == null || obj.getClass() != Float.class) {
                return;
            }
            this.f87670e = ((Float) obj).floatValue();
            this.f87669d = true;
        }

        @Override // r6.e
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public a d() {
            a aVar = new a(e(), this.f87670e);
            aVar.m(f());
            return aVar;
        }

        public float r() {
            return this.f87670e;
        }

        a(float f11) {
            this.f87666a = f11;
            this.f87667b = Float.TYPE;
        }
    }
}
