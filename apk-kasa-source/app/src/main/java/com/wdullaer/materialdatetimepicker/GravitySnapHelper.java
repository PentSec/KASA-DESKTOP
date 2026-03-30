package com.wdullaer.materialdatetimepicker;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSnapHelper;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes7.dex */
public class GravitySnapHelper extends LinearSnapHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private OrientationHelper f73831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private OrientationHelper f73832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f73833c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f73834d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f73835e;

    private int a(View view, OrientationHelper orientationHelper, boolean z11) {
        return (!this.f73834d || z11) ? orientationHelper.getDecoratedEnd(view) - orientationHelper.getEndAfterPadding() : b(view, orientationHelper, true);
    }

    private int b(View view, OrientationHelper orientationHelper, boolean z11) {
        return (!this.f73834d || z11) ? orientationHelper.getDecoratedStart(view) - orientationHelper.getStartAfterPadding() : a(view, orientationHelper, true);
    }

    private View c(RecyclerView.LayoutManager layoutManager, OrientationHelper orientationHelper) {
        int iFindLastVisibleItemPosition;
        float totalSpace;
        int decoratedMeasurement;
        if (!(layoutManager instanceof LinearLayoutManager) || (iFindLastVisibleItemPosition = ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition()) == -1) {
            return null;
        }
        View viewFindViewByPosition = layoutManager.findViewByPosition(iFindLastVisibleItemPosition);
        if (this.f73834d) {
            totalSpace = orientationHelper.getDecoratedEnd(viewFindViewByPosition);
            decoratedMeasurement = orientationHelper.getDecoratedMeasurement(viewFindViewByPosition);
        } else {
            totalSpace = orientationHelper.getTotalSpace() - orientationHelper.getDecoratedStart(viewFindViewByPosition);
            decoratedMeasurement = orientationHelper.getDecoratedMeasurement(viewFindViewByPosition);
        }
        float f11 = totalSpace / decoratedMeasurement;
        boolean z11 = ((LinearLayoutManager) layoutManager).findFirstCompletelyVisibleItemPosition() == 0;
        if (f11 > 0.5f && !z11) {
            return viewFindViewByPosition;
        }
        if (z11) {
            return null;
        }
        return layoutManager.findViewByPosition(iFindLastVisibleItemPosition - 1);
    }

    private View d(RecyclerView.LayoutManager layoutManager, OrientationHelper orientationHelper) {
        int iFindFirstVisibleItemPosition;
        float decoratedEnd;
        int decoratedMeasurement;
        if (!(layoutManager instanceof LinearLayoutManager) || (iFindFirstVisibleItemPosition = ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition()) == -1) {
            return null;
        }
        View viewFindViewByPosition = layoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
        if (this.f73834d) {
            decoratedEnd = orientationHelper.getTotalSpace() - orientationHelper.getDecoratedStart(viewFindViewByPosition);
            decoratedMeasurement = orientationHelper.getDecoratedMeasurement(viewFindViewByPosition);
        } else {
            decoratedEnd = orientationHelper.getDecoratedEnd(viewFindViewByPosition);
            decoratedMeasurement = orientationHelper.getDecoratedMeasurement(viewFindViewByPosition);
        }
        float f11 = decoratedEnd / decoratedMeasurement;
        boolean z11 = ((LinearLayoutManager) layoutManager).findLastCompletelyVisibleItemPosition() == layoutManager.getItemCount() - 1;
        if (f11 > 0.5f && !z11) {
            return viewFindViewByPosition;
        }
        if (z11) {
            return null;
        }
        return layoutManager.findViewByPosition(iFindFirstVisibleItemPosition + 1);
    }

    private OrientationHelper getHorizontalHelper(RecyclerView.LayoutManager layoutManager) {
        if (this.f73832b == null) {
            this.f73832b = OrientationHelper.createHorizontalHelper(layoutManager);
        }
        return this.f73832b;
    }

    private OrientationHelper getVerticalHelper(RecyclerView.LayoutManager layoutManager) {
        if (this.f73831a == null) {
            this.f73831a = OrientationHelper.createVerticalHelper(layoutManager);
        }
        return this.f73831a;
    }

    @Override // androidx.recyclerview.widget.SnapHelper
    public void attachToRecyclerView(@Nullable RecyclerView recyclerView) throws IllegalStateException {
        int i11;
        if (recyclerView != null && ((i11 = this.f73833c) == 8388611 || i11 == 8388613)) {
            this.f73834d = recyclerView.getContext().getResources().getConfiguration().getLayoutDirection() == 1;
        }
        super.attachToRecyclerView(recyclerView);
    }

    @Override // androidx.recyclerview.widget.LinearSnapHelper, androidx.recyclerview.widget.SnapHelper
    public int[] calculateDistanceToFinalSnap(@NonNull RecyclerView.LayoutManager layoutManager, @NonNull View view) {
        int[] iArr = new int[2];
        if (!layoutManager.canScrollHorizontally()) {
            iArr[0] = 0;
        } else if (this.f73833c == 8388611) {
            iArr[0] = b(view, getHorizontalHelper(layoutManager), false);
        } else {
            iArr[0] = a(view, getHorizontalHelper(layoutManager), false);
        }
        if (!layoutManager.canScrollVertically()) {
            iArr[1] = 0;
        } else if (this.f73833c == 48) {
            iArr[1] = b(view, getVerticalHelper(layoutManager), false);
        } else {
            iArr[1] = a(view, getVerticalHelper(layoutManager), false);
        }
        return iArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003d  */
    @Override // androidx.recyclerview.widget.LinearSnapHelper, androidx.recyclerview.widget.SnapHelper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View findSnapView(androidx.recyclerview.widget.RecyclerView.LayoutManager r3) {
        /*
            r2 = this;
            boolean r0 = r3 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r0 == 0) goto L3d
            int r0 = r2.f73833c
            r1 = 48
            if (r0 == r1) goto L34
            r1 = 80
            if (r0 == r1) goto L2b
            r1 = 8388611(0x800003, float:1.1754948E-38)
            if (r0 == r1) goto L22
            r1 = 8388613(0x800005, float:1.175495E-38)
            if (r0 == r1) goto L19
            goto L3d
        L19:
            androidx.recyclerview.widget.OrientationHelper r0 = r2.getHorizontalHelper(r3)
            android.view.View r3 = r2.c(r3, r0)
            goto L3e
        L22:
            androidx.recyclerview.widget.OrientationHelper r0 = r2.getHorizontalHelper(r3)
            android.view.View r3 = r2.d(r3, r0)
            goto L3e
        L2b:
            androidx.recyclerview.widget.OrientationHelper r0 = r2.getVerticalHelper(r3)
            android.view.View r3 = r2.c(r3, r0)
            goto L3e
        L34:
            androidx.recyclerview.widget.OrientationHelper r0 = r2.getVerticalHelper(r3)
            android.view.View r3 = r2.d(r3, r0)
            goto L3e
        L3d:
            r3 = 0
        L3e:
            if (r3 == 0) goto L42
            r0 = 1
            goto L43
        L42:
            r0 = 0
        L43:
            r2.f73835e = r0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wdullaer.materialdatetimepicker.GravitySnapHelper.findSnapView(androidx.recyclerview.widget.RecyclerView$LayoutManager):android.view.View");
    }
}
