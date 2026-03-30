package com.bumptech.glide.integration.recyclerview;

import android.widget.AbsListView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public final class RecyclerToListViewScrollListener extends RecyclerView.OnScrollListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbsListView.OnScrollListener f2736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f2738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2739d;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public void onScrollStateChanged(RecyclerView recyclerView, int i11) {
        int i12;
        if (i11 != 0) {
            i12 = 1;
            if (i11 != 1) {
                i12 = 2;
                if (i11 != 2) {
                    i12 = Integer.MIN_VALUE;
                }
            }
        } else {
            i12 = 0;
        }
        this.f2736a.onScrollStateChanged(null, i12);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public void onScrolled(RecyclerView recyclerView, int i11, int i12) {
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int iAbs = Math.abs(iFindFirstVisibleItemPosition - linearLayoutManager.findLastVisibleItemPosition());
        int itemCount = recyclerView.getAdapter().getItemCount();
        if (iFindFirstVisibleItemPosition == this.f2737b && iAbs == this.f2738c && itemCount == this.f2739d) {
            return;
        }
        this.f2736a.onScroll(null, iFindFirstVisibleItemPosition, iAbs, itemCount);
        this.f2737b = iFindFirstVisibleItemPosition;
        this.f2738c = iAbs;
        this.f2739d = itemCount;
    }
}
