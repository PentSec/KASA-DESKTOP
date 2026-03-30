package v;

import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: ChangeUpdateListener.java */
/* JADX INFO: loaded from: classes.dex */
abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final WeakReference<View> f90998a;

    /* JADX INFO: renamed from: v.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ChangeUpdateListener.java */
    protected class C0756a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f90999a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f91000b;

        public C0756a(int i11, int i12) {
            this.f90999a = i11;
            this.f91000b = i12;
        }
    }

    public a(View view) {
        this.f90998a = new WeakReference<>(view);
    }

    public float a(float f11, float f12, float f13) {
        return f12 - ((f12 - f11) * (1.0f - f13));
    }

    protected boolean b() {
        return this.f90998a.get() != null;
    }
}
