package com.handmark.pulltorefresh.library;

import android.annotation.TargetApi;
import android.view.View;
import com.handmark.pulltorefresh.library.PullToRefreshBase;

/* JADX INFO: compiled from: OverscrollHelper.java */
/* JADX INFO: loaded from: classes2.dex */
@TargetApi(9)
public final class c {

    /* JADX INFO: compiled from: OverscrollHelper.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9507a;

        static {
            int[] iArr = new int[PullToRefreshBase.Orientation.values().length];
            f9507a = iArr;
            try {
                iArr[PullToRefreshBase.Orientation.HORIZONTAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9507a[PullToRefreshBase.Orientation.VERTICAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    static boolean a(View view) {
        return view.getOverScrollMode() != 2;
    }

    public static void b(PullToRefreshBase<?> pullToRefreshBase, int i11, int i12, int i13, int i14, int i15, int i16, float f11, boolean z11) {
        int scrollX;
        if (a.f9507a[pullToRefreshBase.getPullToRefreshScrollDirection().ordinal()] != 1) {
            i12 = i14;
            scrollX = pullToRefreshBase.getScrollY();
            i11 = i13;
        } else {
            scrollX = pullToRefreshBase.getScrollX();
        }
        if (!pullToRefreshBase.o() || pullToRefreshBase.s()) {
            return;
        }
        PullToRefreshBase.Mode mode = pullToRefreshBase.getMode();
        if (!mode.permitsPullToRefresh() || z11 || i11 == 0) {
            if (z11 && PullToRefreshBase.State.OVERSCROLLING == pullToRefreshBase.getState()) {
                pullToRefreshBase.D(PullToRefreshBase.State.RESET, new boolean[0]);
                return;
            }
            return;
        }
        int i17 = i11 + i12;
        if (i17 < (-i16)) {
            if (mode.showHeaderLoadingLayout()) {
                if (scrollX == 0) {
                    pullToRefreshBase.D(PullToRefreshBase.State.OVERSCROLLING, new boolean[0]);
                }
                pullToRefreshBase.setHeaderScroll((int) (f11 * (scrollX + i17)));
                return;
            }
            return;
        }
        if (i17 <= i15 + i16) {
            if (Math.abs(i17) <= i16 || Math.abs(i17 - i15) <= i16) {
                pullToRefreshBase.D(PullToRefreshBase.State.RESET, new boolean[0]);
                return;
            }
            return;
        }
        if (mode.showFooterLoadingLayout()) {
            if (scrollX == 0) {
                pullToRefreshBase.D(PullToRefreshBase.State.OVERSCROLLING, new boolean[0]);
            }
            pullToRefreshBase.setHeaderScroll((int) (f11 * ((scrollX + i17) - i15)));
        }
    }

    public static void c(PullToRefreshBase<?> pullToRefreshBase, int i11, int i12, int i13, int i14, int i15, boolean z11) {
        b(pullToRefreshBase, i11, i12, i13, i14, i15, 0, 1.0f, z11);
    }

    public static void d(PullToRefreshBase<?> pullToRefreshBase, int i11, int i12, int i13, int i14, boolean z11) {
        c(pullToRefreshBase, i11, i12, i13, i14, 0, z11);
    }
}
