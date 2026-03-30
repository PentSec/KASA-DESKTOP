package t6;

import android.view.View;

/* JADX INFO: compiled from: ViewHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: t6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ViewHelper.java */
    private static final class C0734a {
        static float a(View view) {
            return view.getX();
        }

        static float b(View view) {
            return view.getY();
        }

        static void c(View view, float f11) {
            view.setX(f11);
        }

        static void d(View view, float f11) {
            view.setY(f11);
        }
    }

    public static float a(View view) {
        return u6.a.f90644x ? u6.a.N(view).v() : C0734a.a(view);
    }

    public static float b(View view) {
        return u6.a.f90644x ? u6.a.N(view).w() : C0734a.b(view);
    }

    public static void c(View view, float f11) {
        if (u6.a.f90644x) {
            u6.a.N(view).K(f11);
        } else {
            C0734a.c(view, f11);
        }
    }

    public static void d(View view, float f11) {
        if (u6.a.f90644x) {
            u6.a.N(view).L(f11);
        } else {
            C0734a.d(view, f11);
        }
    }
}
