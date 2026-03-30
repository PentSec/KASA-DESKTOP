package a60;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.core.graphics.drawable.DrawableCompat;

/* JADX INFO: compiled from: SeekBarCompat.java */
/* JADX INFO: loaded from: classes6.dex */
public class c {
    public static Drawable a(ColorStateList colorStateList) {
        return d.a(colorStateList);
    }

    public static boolean b(View view) {
        return d.b(view);
    }

    public static boolean c(ViewParent viewParent) {
        return d.c(viewParent);
    }

    public static void d(View view, Drawable drawable) {
        d.d(view, drawable);
    }

    public static void e(Drawable drawable, int i11, int i12, int i13, int i14) {
        int i15 = (i13 - i11) / 8;
        DrawableCompat.setHotspotBounds(drawable, i11 + i15, i12 + i15, i13 - i15, i14 - i15);
    }

    public static void f(View view, b60.a aVar) {
        d.e(view, aVar);
    }

    public static void g(TextView textView, int i11) {
        d.f(textView, i11);
    }
}
