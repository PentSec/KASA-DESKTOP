package com.tplink.iot.Utils;

import android.content.Context;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SnapHelper;
import com.tplink.libbaseui.base.core.AppContext;

/* JADX INFO: loaded from: classes3.dex */
public class MultiScreenSnapHelper extends SnapHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private OrientationHelper f23041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RecyclerView f23042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f23043c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f23044d = 1000;

    class a extends LinearSmoothScroller {
        a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller
        protected float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
            return 40.0f / displayMetrics.densityDpi;
        }

        @Override // androidx.recyclerview.widget.LinearSmoothScroller, androidx.recyclerview.widget.RecyclerView.SmoothScroller
        protected void onTargetFound(View view, RecyclerView.State state, RecyclerView.SmoothScroller.Action action) {
            MultiScreenSnapHelper multiScreenSnapHelper = MultiScreenSnapHelper.this;
            int[] iArrCalculateDistanceToFinalSnap = multiScreenSnapHelper.calculateDistanceToFinalSnap(multiScreenSnapHelper.f23042b.getLayoutManager(), view);
            int i11 = iArrCalculateDistanceToFinalSnap[0];
            int i12 = iArrCalculateDistanceToFinalSnap[1];
            int iCalculateTimeForDeceleration = calculateTimeForDeceleration(Math.max(Math.abs(i11), Math.abs(i12)));
            if (iCalculateTimeForDeceleration > 0) {
                action.update(i11, i12, iCalculateTimeForDeceleration, this.mDecelerateInterpolator);
            }
        }
    }

    private int b(View view, OrientationHelper orientationHelper) {
        return orientationHelper.getDecoratedStart(view) - orientationHelper.getStartAfterPadding();
    }

    private int c(RecyclerView.LayoutManager layoutManager, OrientationHelper orientationHelper) {
        LinearLayoutManager linearLayoutManager;
        int iFindFirstVisibleItemPosition;
        if (!(layoutManager instanceof LinearLayoutManager) || (iFindFirstVisibleItemPosition = (linearLayoutManager = (LinearLayoutManager) layoutManager).findFirstVisibleItemPosition()) == -1 || linearLayoutManager.findLastCompletelyVisibleItemPosition() == layoutManager.getItemCount() - 1) {
            return -1;
        }
        View viewFindViewByPosition = layoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
        int iFindLastVisibleItemPosition = ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
        View viewFindViewByPosition2 = layoutManager.findViewByPosition(iFindLastVisibleItemPosition);
        int i11 = this.f23043c;
        int i12 = i11 - (iFindFirstVisibleItemPosition % i11);
        int i13 = (iFindLastVisibleItemPosition % i11) + 1;
        if (i12 > i13) {
            return (iFindFirstVisibleItemPosition / i11) * i11;
        }
        if (i13 > i12) {
            return (iFindLastVisibleItemPosition / i11) * i11;
        }
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        viewFindViewByPosition.getLocalVisibleRect(rect);
        viewFindViewByPosition2.getLocalVisibleRect(rect2);
        if (rect.height() * rect.width() >= rect2.height() * rect2.width()) {
            int i14 = this.f23043c;
            return (iFindFirstVisibleItemPosition / i14) * i14;
        }
        int i15 = this.f23043c;
        return (iFindLastVisibleItemPosition / i15) * i15;
    }

    private OrientationHelper getHorizontalHelper(RecyclerView.LayoutManager layoutManager) {
        if (this.f23041a == null) {
            this.f23041a = OrientationHelper.createHorizontalHelper(layoutManager);
        }
        return this.f23041a;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public void attachToRecyclerView(@Nullable RecyclerView recyclerView) throws IllegalStateException {
        this.f23042b = recyclerView;
        super.attachToRecyclerView(recyclerView);
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public int[] calculateDistanceToFinalSnap(@NonNull RecyclerView.LayoutManager layoutManager, @NonNull View view) {
        int[] iArr = new int[2];
        if (layoutManager.canScrollHorizontally()) {
            iArr[0] = b(view, getHorizontalHelper(layoutManager));
        } else {
            iArr[0] = 0;
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    @Nullable
    protected LinearSmoothScroller createSnapScroller(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider) {
            return new a(this.f23042b.getContext());
        }
        return null;
    }

    public void d(int i11) {
        this.f23043c = i11;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public View findSnapView(RecyclerView.LayoutManager layoutManager) {
        int iC = c(layoutManager, getHorizontalHelper(layoutManager));
        if (this.f23043c == 4 && n00.a.d(AppContext.f64084c) && iC != -1) {
            iC += this.f23043c - 1;
        }
        return layoutManager.findViewByPosition(iC);
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public int findTargetSnapPosition(RecyclerView.LayoutManager layoutManager, int i11, int i12) {
        int iC = c(layoutManager, getHorizontalHelper(layoutManager));
        if (this.f23043c == 4 && n00.a.d(AppContext.f64084c)) {
            if (iC == -1) {
                return ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition() + 3;
            }
            iC += 3;
        }
        if (iC == -1) {
            return ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
        }
        if (n00.a.d(AppContext.f64084c)) {
            i11 = -i11;
        }
        int i13 = this.f23044d;
        if (i11 > i13) {
            iC += this.f23043c;
        } else if (i11 < (-i13)) {
            iC -= this.f23043c;
        }
        int itemCount = layoutManager.getItemCount();
        if (this.f23043c == 4 && n00.a.d(AppContext.f64084c)) {
            if (iC > itemCount) {
                return 3 + (itemCount - this.f23043c);
            }
            if (iC < 0 && itemCount > 0) {
                return 3;
            }
        } else {
            if (iC > itemCount) {
                return itemCount - this.f23043c;
            }
            if (iC < 0 && itemCount > 0) {
                return 0;
            }
        }
        return iC;
    }
}
