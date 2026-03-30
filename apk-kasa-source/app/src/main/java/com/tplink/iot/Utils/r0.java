package com.tplink.iot.Utils;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: RecyclerScrollUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class r0 {

    /* JADX INFO: compiled from: RecyclerScrollUtils.java */
    class a extends RecyclerView.OnScrollListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f23560a;

        a(int i11) {
            this.f23560a = i11;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i11) {
            super.onScrollStateChanged(recyclerView, i11);
            if (i11 == 0) {
                recyclerView.removeOnScrollListener(this);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int i11, int i12) {
            if (recyclerView.getLayoutManager() == null || recyclerView.getLayoutManager().findViewByPosition(this.f23560a) == null) {
                return;
            }
            r0.b(recyclerView, this.f23560a);
            recyclerView.removeOnScrollListener(this);
        }
    }

    /* JADX INFO: compiled from: RecyclerScrollUtils.java */
    class b extends RecyclerView.OnScrollListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f23561a;

        b(int i11) {
            this.f23561a = i11;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i11) {
            super.onScrollStateChanged(recyclerView, i11);
            if (i11 == 0) {
                recyclerView.removeOnScrollListener(this);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(@NonNull RecyclerView recyclerView, int i11, int i12) {
            if (recyclerView.getLayoutManager() == null || recyclerView.getLayoutManager().findViewByPosition(this.f23561a) == null) {
                return;
            }
            r0.a(recyclerView, this.f23561a);
            recyclerView.removeOnScrollListener(this);
        }
    }

    public static void a(RecyclerView recyclerView, int i11) {
        int childLayoutPosition = recyclerView.getChildLayoutPosition(recyclerView.getChildAt(0));
        int childLayoutPosition2 = recyclerView.getChildLayoutPosition(recyclerView.getChildAt(recyclerView.getChildCount() - 1));
        if (i11 < childLayoutPosition) {
            recyclerView.scrollToPosition(i11);
            return;
        }
        if (i11 > childLayoutPosition2) {
            recyclerView.scrollToPosition(i11);
            recyclerView.addOnScrollListener(new b(i11));
            return;
        }
        int i12 = i11 - childLayoutPosition;
        if (i12 < 0 || i12 >= recyclerView.getChildCount()) {
            return;
        }
        recyclerView.scrollBy(0, recyclerView.getChildAt(i12).getTop());
    }

    public static void b(RecyclerView recyclerView, int i11) {
        int childLayoutPosition = recyclerView.getChildLayoutPosition(recyclerView.getChildAt(0));
        int childLayoutPosition2 = recyclerView.getChildLayoutPosition(recyclerView.getChildAt(recyclerView.getChildCount() - 1));
        if (i11 < childLayoutPosition) {
            recyclerView.smoothScrollToPosition(i11);
            return;
        }
        if (i11 > childLayoutPosition2) {
            recyclerView.smoothScrollToPosition(i11);
            recyclerView.addOnScrollListener(new a(i11));
            return;
        }
        int i12 = i11 - childLayoutPosition;
        if (i12 < 0 || i12 >= recyclerView.getChildCount()) {
            return;
        }
        recyclerView.smoothScrollBy(0, recyclerView.getChildAt(i12).getTop());
    }
}
