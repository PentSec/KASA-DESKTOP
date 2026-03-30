package com.aspsine.irecyclerview;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

/* JADX INFO: loaded from: classes.dex */
public class WrapperAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RecyclerView.Adapter f2602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RefreshHeaderLayout f2603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final FrameLayout f2604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final LinearLayout f2605d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final LinearLayout f2606e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private RecyclerView.AdapterDataObserver f2607f;

    class a extends RecyclerView.AdapterDataObserver {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onChanged() {
            WrapperAdapter.this.notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int i11, int i12) {
            WrapperAdapter.this.notifyItemRangeChanged(i11 + 2, i12);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeInserted(int i11, int i12) {
            WrapperAdapter.this.notifyItemRangeInserted(i11 + 2, i12);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeMoved(int i11, int i12, int i13) {
            WrapperAdapter.this.notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeRemoved(int i11, int i12) {
            WrapperAdapter.this.notifyItemRangeRemoved(i11 + 2, i12);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int i11, int i12, Object obj) {
            WrapperAdapter.this.notifyItemRangeChanged(i11 + 2, i12, obj);
        }
    }

    class b extends GridLayoutManager.SpanSizeLookup {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView f2609a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ GridLayoutManager f2610b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ GridLayoutManager.SpanSizeLookup f2611c;

        b(RecyclerView recyclerView, GridLayoutManager gridLayoutManager, GridLayoutManager.SpanSizeLookup spanSizeLookup) {
            this.f2609a = recyclerView;
            this.f2610b = gridLayoutManager;
            this.f2611c = spanSizeLookup;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int i11) {
            if (WrapperAdapter.this.o(((WrapperAdapter) this.f2609a.getAdapter()).getItemViewType(i11))) {
                return this.f2610b.getSpanCount();
            }
            GridLayoutManager.SpanSizeLookup spanSizeLookup = this.f2611c;
            if (spanSizeLookup != null) {
                return spanSizeLookup.getSpanSize(i11 - 2);
            }
            return 1;
        }
    }

    static class c extends RecyclerView.ViewHolder {
        public c(View view) {
            super(view);
        }
    }

    static class d extends RecyclerView.ViewHolder {
        public d(View view) {
            super(view);
        }
    }

    static class e extends RecyclerView.ViewHolder {
        public e(View view) {
            super(view);
        }
    }

    static class f extends RecyclerView.ViewHolder {
        public f(View view) {
            super(view);
        }
    }

    public WrapperAdapter(RecyclerView.Adapter adapter, RefreshHeaderLayout refreshHeaderLayout, LinearLayout linearLayout, LinearLayout linearLayout2, FrameLayout frameLayout) {
        a aVar = new a();
        this.f2607f = aVar;
        this.f2602a = adapter;
        this.f2603b = refreshHeaderLayout;
        this.f2605d = linearLayout;
        this.f2606e = linearLayout2;
        this.f2604c = frameLayout;
        adapter.registerAdapterDataObserver(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean o(int i11) {
        return i11 == Integer.MIN_VALUE || i11 == -2147483647 || i11 == 2147483646 || i11 == Integer.MAX_VALUE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f2602a.getItemCount() + 4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        if (i11 == 0) {
            return Integer.MIN_VALUE;
        }
        if (i11 == 1) {
            return -2147483647;
        }
        if (1 < i11 && i11 < this.f2602a.getItemCount() + 2) {
            return this.f2602a.getItemViewType(i11 - 2);
        }
        if (i11 == this.f2602a.getItemCount() + 2) {
            return 2147483646;
        }
        if (i11 == this.f2602a.getItemCount() + 3) {
            return Integer.MAX_VALUE;
        }
        throw new IllegalArgumentException("Wrong type! Position = " + i11);
    }

    public RecyclerView.Adapter n() {
        return this.f2602a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            gridLayoutManager.setSpanSizeLookup(new b(recyclerView, gridLayoutManager, gridLayoutManager.getSpanSizeLookup()));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i11) {
        if (1 >= i11 || i11 >= this.f2602a.getItemCount() + 2) {
            return;
        }
        this.f2602a.onBindViewHolder(viewHolder, i11 - 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i11) {
        return i11 == Integer.MIN_VALUE ? new f(this.f2603b) : i11 == -2147483647 ? new d(this.f2605d) : i11 == 2147483646 ? new c(this.f2606e) : i11 == Integer.MAX_VALUE ? new e(this.f2604c) : this.f2602a.onCreateViewHolder(viewGroup, i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        super.onViewAttachedToWindow(viewHolder);
        if (o(getItemViewType(viewHolder.getAdapterPosition()))) {
            ViewGroup.LayoutParams layoutParams = viewHolder.itemView.getLayoutParams();
            if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
                ((StaggeredGridLayoutManager.LayoutParams) layoutParams).setFullSpan(true);
            }
        }
    }
}
