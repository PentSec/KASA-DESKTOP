package com.tplink.hellotp.util;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.tplink.cloud.bean.ota.AppPlatform;

/* JADX INFO: compiled from: StatusBarUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public class y {
    public static void a(Activity activity, int i11) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        View viewFindViewById;
        if (i11 == 0 || activity == null || activity.getWindow() == null || activity.getWindow().getDecorView() == null || (viewGroup = (ViewGroup) activity.getWindow().getDecorView().findViewById(R.id.content)) == null || (viewGroup2 = (ViewGroup) viewGroup.getChildAt(0)) == null || viewGroup2.getChildCount() == 0 || (viewFindViewById = viewGroup2.findViewById(i11)) == null) {
            return;
        }
        int iB = b(activity);
        int paddingLeft = viewFindViewById.getPaddingLeft();
        int paddingTop = viewFindViewById.getPaddingTop();
        int paddingTop2 = viewFindViewById.getPaddingTop();
        if (paddingTop < iB) {
            paddingTop2 += iB;
        }
        viewFindViewById.setPadding(paddingLeft, paddingTop2, viewFindViewById.getPaddingLeft(), viewFindViewById.getPaddingBottom());
    }

    public static int b(Activity activity) {
        int iC = c(activity);
        if (iC == 0) {
            iC = d(activity);
        }
        return iC == 0 ? (int) a0.a(24.0f, activity) : iC;
    }

    private static int c(Activity activity) {
        View decorView;
        if (activity == null || activity.getWindow() == null || (decorView = activity.getWindow().getDecorView()) == null) {
            return 0;
        }
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        return rect.top;
    }

    public static int d(Context context) {
        int identifier;
        if (context != null && (identifier = context.getResources().getIdentifier("status_bar_height", "dimen", AppPlatform.ANDROID)) > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static void e(Activity activity, boolean z11) {
        if (activity == null || activity.getWindow() == null || activity.getWindow().getDecorView() == null) {
            return;
        }
        Window window = activity.getWindow();
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        window.setStatusBarColor(0);
        window.getDecorView().setSystemUiVisibility(window.getDecorView().getSystemUiVisibility() | 1024 | 256);
    }
}
