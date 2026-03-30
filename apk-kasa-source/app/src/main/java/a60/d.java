package a60;

import android.annotation.TargetApi;
import android.content.res.ColorStateList;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.widget.TextView;

/* JADX INFO: compiled from: SeekBarCompatDontCrash.java */
/* JADX INFO: loaded from: classes6.dex */
@TargetApi(21)
class d {

    /* JADX INFO: compiled from: SeekBarCompatDontCrash.java */
    static class a extends ViewOutlineProvider {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b60.a f122a;

        a(b60.a aVar) {
            this.f122a = aVar;
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (this.f122a.p().isConvex()) {
                outline.setConvexPath(this.f122a.p());
            }
        }
    }

    public static Drawable a(ColorStateList colorStateList) {
        return new RippleDrawable(colorStateList, null, null);
    }

    public static boolean b(View view) {
        return view.isHardwareAccelerated();
    }

    public static boolean c(ViewParent viewParent) {
        while (viewParent != null && (viewParent instanceof ViewGroup)) {
            if (((ViewGroup) viewParent).shouldDelayChildPressedState()) {
                return true;
            }
            viewParent = viewParent.getParent();
        }
        return false;
    }

    public static void d(View view, Drawable drawable) {
        view.setBackground(drawable);
    }

    public static void e(View view, b60.a aVar) {
        view.setOutlineProvider(new a(aVar));
    }

    public static void f(TextView textView, int i11) {
        textView.setTextDirection(i11);
    }
}
