package com.tplink.iot.widget.springview.widget;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.WebView;
import android.widget.ListView;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;

/* JADX INFO: compiled from: SpringHelper.java */
/* JADX INFO: loaded from: classes6.dex */
class a {
    public static boolean a(AppBarLayout appBarLayout) {
        if (appBarLayout == null) {
            return false;
        }
        for (int i11 = 0; i11 < appBarLayout.getChildCount(); i11++) {
            if (b(appBarLayout.getChildAt(i11))) {
                return true;
            }
        }
        return false;
    }

    private static boolean b(View view) {
        if (view.getLayoutParams() instanceof AppBarLayout.LayoutParams) {
            return (((AppBarLayout.LayoutParams) view.getLayoutParams()).getScrollFlags() & 1) == 1;
        }
        qb0.a.f("SpringView", "view检查出现异常");
        return false;
    }

    public static AppBarLayout c(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && !(parent instanceof CoordinatorLayout)) {
            parent = parent.getParent();
        }
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            for (int childCount = coordinatorLayout.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = coordinatorLayout.getChildAt(childCount);
                if (childAt instanceof AppBarLayout) {
                    return (AppBarLayout) childAt;
                }
            }
        }
        return null;
    }

    public static View d(View view) {
        if (e(view)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                View viewD = d(viewGroup.getChildAt(i11));
                if (viewD != null) {
                    return viewD;
                }
            }
        }
        return null;
    }

    public static boolean e(View view) {
        return (view instanceof ListView) || (view instanceof ScrollView) || (view instanceof NestedScrollView) || (view instanceof RecyclerView) || (view instanceof WebView) || view.canScrollVertically(-1) || view.canScrollVertically(1);
    }
}
