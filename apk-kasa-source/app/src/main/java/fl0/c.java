package fl0;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.ScaleDrawable;
import androidx.annotation.NonNull;
import androidx.appcompat.graphics.drawable.DrawableWrapper;

/* JADX INFO: compiled from: SkinCompatDrawableUtils.java */
/* JADX INFO: loaded from: classes8.dex */
class c {
    public static boolean a(@NonNull Drawable drawable) {
        if (!(drawable instanceof DrawableContainer)) {
            if (hl0.a.c(drawable)) {
                return a(hl0.a.a(drawable));
            }
            if (hl0.a.d(drawable)) {
                return a(hl0.a.b(drawable));
            }
            if (drawable instanceof DrawableWrapper) {
                return a(((DrawableWrapper) drawable).getWrappedDrawable());
            }
            if (drawable instanceof ScaleDrawable) {
                return a(((ScaleDrawable) drawable).getDrawable());
            }
            return true;
        }
        Drawable.ConstantState constantState = drawable.getConstantState();
        if (!(constantState instanceof DrawableContainer.DrawableContainerState)) {
            return true;
        }
        for (Drawable drawable2 : ((DrawableContainer.DrawableContainerState) constantState).getChildren()) {
            if (!a(drawable2)) {
                return false;
            }
        }
        return true;
    }

    static void b(@NonNull Drawable drawable) {
    }
}
