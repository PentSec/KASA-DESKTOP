package com.tplink.hellotp.util;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: UIUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f22964a = "a0";

    public static float a(float f11, Context context) {
        return TypedValue.applyDimension(1, f11, context.getResources().getDisplayMetrics());
    }

    public static float b(float f11, Context context) {
        return f11 / context.getResources().getDisplayMetrics().scaledDensity;
    }

    public static float c(float f11, Context context) {
        return TypedValue.applyDimension(2, f11, context.getResources().getDisplayMetrics());
    }

    public static int d(float f11) {
        return (int) TypedValue.applyDimension(1, f11, Resources.getSystem().getDisplayMetrics());
    }

    public static int e(int i11) {
        return (int) TypedValue.applyDimension(1, i11, Resources.getSystem().getDisplayMetrics());
    }

    public static DisplayMetrics f(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null) {
            return displayMetrics;
        }
        windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        return displayMetrics;
    }

    @Nullable
    public static Activity g(Context context) {
        if (context != null && (context instanceof ContextWrapper)) {
            return context instanceof Activity ? (Activity) context : g(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    @Nullable
    public static String h(Context context) {
        Activity activityG = g(context);
        if (activityG == null) {
            return null;
        }
        String name = activityG.getClass().getName();
        r.f(f22964a, "getActivityNameByContext: " + name);
        return name;
    }

    public static void i(View view) {
        InputMethodManager inputMethodManager = (InputMethodManager) view.getContext().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public static void j(View view) {
        if (view != null) {
            view.setSystemUiVisibility(5894);
        }
    }

    public static boolean k(Context context) {
        return context.getResources().getConfiguration().orientation == 1;
    }

    public static void l(Activity activity) {
        if (activity.getResources().getConfiguration().orientation == 2) {
            activity.setRequestedOrientation(6);
        } else {
            activity.setRequestedOrientation(7);
        }
    }

    public static void m(View view) {
        view.setSystemUiVisibility(0);
    }

    public static int n(int i11) {
        return (int) TypedValue.applyDimension(2, i11, Resources.getSystem().getDisplayMetrics());
    }

    public static void o(Activity activity) {
        activity.setRequestedOrientation(-1);
    }
}
