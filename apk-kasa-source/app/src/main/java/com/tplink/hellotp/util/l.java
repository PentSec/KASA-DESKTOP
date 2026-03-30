package com.tplink.hellotp.util;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: DrawableUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f23006a = "l";

    @Nullable
    private static <D extends Drawable> Animatable a(D d11) {
        if (d11 instanceof Animatable) {
            return (Animatable) d11;
        }
        return null;
    }

    @Nullable
    public static <V extends ImageView> Animatable b(V v11) {
        StateListDrawable stateListDrawableF;
        Animatable animatableA = a(v11.getDrawable());
        return (animatableA == null && (stateListDrawableF = f(v11)) != null) ? a(d(v11, stateListDrawableF)) : animatableA;
    }

    public static int c(Context context, String str) {
        try {
            return context.getResources().getIdentifier(str, "drawable", context.getPackageName());
        } catch (Exception unused) {
            return 0;
        }
    }

    @Nullable
    private static <V extends ImageView, D extends StateListDrawable> Drawable d(V v11, D d11) {
        return e(v11.getDrawableState(), d11);
    }

    @Nullable
    public static <D extends StateListDrawable> Drawable e(int[] iArr, D d11) {
        if (Build.VERSION.SDK_INT >= 29) {
            return d11.getStateDrawable(d11.findStateDrawableIndex(iArr));
        }
        try {
            return (Drawable) StateListDrawable.class.getMethod("getStateDrawable", Integer.TYPE).invoke(d11, Integer.valueOf(((Integer) StateListDrawable.class.getMethod("getStateDrawableIndex", int[].class).invoke(d11, iArr)).intValue()));
        } catch (IllegalAccessException e11) {
            r.b(f23006a, r.d(e11));
            return null;
        } catch (NoSuchMethodException e12) {
            r.b(f23006a, r.d(e12));
            return null;
        } catch (InvocationTargetException e13) {
            r.b(f23006a, r.d(e13));
            return null;
        }
    }

    @Nullable
    private static <V extends ImageView> StateListDrawable f(V v11) {
        if (v11.getDrawable() instanceof StateListDrawable) {
            return (StateListDrawable) v11.getDrawable();
        }
        return null;
    }
}
