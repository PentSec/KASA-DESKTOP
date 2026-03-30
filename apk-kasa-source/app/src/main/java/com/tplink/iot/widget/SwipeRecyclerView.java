package com.tplink.iot.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes6.dex */
public class SwipeRecyclerView extends FrameLayout implements SwipeRefreshLayout.OnRefreshListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f62767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RecyclerView f62768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SwipeRefreshLayout f62769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RecyclerView.LayoutManager f62770d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private GridLayoutManager.SpanSizeLookup f62771e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f62772f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private d f62773g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f62774i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f62775k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f62776o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f62777p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f62778q;

    class a extends RecyclerView.OnScrollListener {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int i11) {
            super.onScrollStateChanged(recyclerView, i11);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int i11, int i12) {
            super.onScrolled(recyclerView, i11, i12);
            if (!SwipeRecyclerView.this.f62776o || SwipeRecyclerView.this.o() || SwipeRecyclerView.this.f62775k) {
                return;
            }
            SwipeRecyclerView.this.f62770d = recyclerView.getLayoutManager();
            if (SwipeRecyclerView.this.f62770d instanceof LinearLayoutManager) {
                SwipeRecyclerView swipeRecyclerView = SwipeRecyclerView.this;
                swipeRecyclerView.f62778q = ((LinearLayoutManager) swipeRecyclerView.f62770d).findLastVisibleItemPosition();
            } else if (SwipeRecyclerView.this.f62770d instanceof GridLayoutManager) {
                SwipeRecyclerView swipeRecyclerView2 = SwipeRecyclerView.this;
                swipeRecyclerView2.f62778q = ((GridLayoutManager) swipeRecyclerView2.f62770d).findLastCompletelyVisibleItemPosition();
            } else if (SwipeRecyclerView.this.f62770d instanceof StaggeredGridLayoutManager) {
                int[] iArr = new int[((StaggeredGridLayoutManager) SwipeRecyclerView.this.f62770d).getSpanCount()];
                ((StaggeredGridLayoutManager) SwipeRecyclerView.this.f62770d).findLastVisibleItemPositions(iArr);
                SwipeRecyclerView swipeRecyclerView3 = SwipeRecyclerView.this;
                swipeRecyclerView3.f62778q = swipeRecyclerView3.n(iArr);
            }
            int itemCount = SwipeRecyclerView.this.f62773g == null ? 0 : SwipeRecyclerView.this.f62773g.getItemCount();
            if (itemCount <= 1 || SwipeRecyclerView.this.f62778q != itemCount - 1) {
                return;
            }
            SwipeRecyclerView.j(SwipeRecyclerView.this);
        }
    }

    public interface c {
    }

    private class d extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        RecyclerView.Adapter<RecyclerView.ViewHolder> f62781a;

        class a extends GridLayoutManager.SpanSizeLookup {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ GridLayoutManager f62783a;

            a(GridLayoutManager gridLayoutManager) {
                this.f62783a = gridLayoutManager;
            }

            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public int getSpanSize(int i11) {
                boolean zM = d.this.m(i11);
                if (SwipeRecyclerView.this.f62771e != null && !zM) {
                    return SwipeRecyclerView.this.f62771e.getSpanSize(i11);
                }
                if (zM) {
                    return this.f62783a.getSpanCount();
                }
                return 1;
            }
        }

        public d(RecyclerView.Adapter<RecyclerView.ViewHolder> adapter) {
            this.f62781a = adapter;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            RecyclerView.Adapter<RecyclerView.ViewHolder> adapter = this.f62781a;
            if (adapter == null) {
                return 0;
            }
            return adapter.getItemCount();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public long getItemId(int i11) {
            return this.f62781a.getItemId(i11);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int i11) {
            if (m(i11)) {
                return 256;
            }
            return this.f62781a.getItemViewType(i11);
        }

        public boolean m(int i11) {
            return false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onAttachedToRecyclerView(RecyclerView recyclerView) {
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            if (layoutManager instanceof GridLayoutManager) {
                GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
                gridLayoutManager.setSpanSizeLookup(new a(gridLayoutManager));
            }
            this.f62781a.onAttachedToRecyclerView(recyclerView);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i11) {
            if (m(i11)) {
                return;
            }
            this.f62781a.onBindViewHolder(viewHolder, i11);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i11) {
            return this.f62781a.onCreateViewHolder(viewGroup, i11);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
            this.f62781a.onDetachedFromRecyclerView(recyclerView);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public boolean onFailedToRecycleView(RecyclerView.ViewHolder viewHolder) {
            return this.f62781a.onFailedToRecycleView(viewHolder);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
            ViewGroup.LayoutParams layoutParams = viewHolder.itemView.getLayoutParams();
            if (layoutParams != null && (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) && m(viewHolder.getLayoutPosition())) {
                ((StaggeredGridLayoutManager.LayoutParams) layoutParams).setFullSpan(true);
            }
            this.f62781a.onViewAttachedToWindow(viewHolder);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
            this.f62781a.onViewDetachedFromWindow(viewHolder);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
            this.f62781a.onViewRecycled(viewHolder);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void registerAdapterDataObserver(RecyclerView.AdapterDataObserver adapterDataObserver) {
            this.f62781a.registerAdapterDataObserver(adapterDataObserver);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void unregisterAdapterDataObserver(RecyclerView.AdapterDataObserver adapterDataObserver) {
            this.f62781a.unregisterAdapterDataObserver(adapterDataObserver);
        }
    }

    public SwipeRecyclerView(Context context) {
        this(context, null);
    }

    static /* synthetic */ c j(SwipeRecyclerView swipeRecyclerView) {
        swipeRecyclerView.getClass();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int n(int[] iArr) {
        int i11 = iArr[0];
        for (int i12 : iArr) {
            if (i12 > i11) {
                i11 = i12;
            }
        }
        return i11;
    }

    private void p() {
        this.f62774i = false;
        this.f62777p = true;
        this.f62775k = false;
        this.f62776o = true;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.layout_swipe_recyclerview, this);
        this.f62769c = (SwipeRefreshLayout) viewInflate.findViewById(R.id.SwipeRefreshLayout);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.RecyclerView);
        this.f62768b = recyclerView;
        this.f62770d = recyclerView.getLayoutManager();
        this.f62769c.setOnRefreshListener(this);
        this.f62768b.setOnScrollListener(new a());
    }

    public boolean getLoadMoreEnable() {
        return this.f62776o;
    }

    public RecyclerView getRecyclerView() {
        return this.f62768b;
    }

    public boolean getRefreshEnable() {
        return this.f62777p;
    }

    public SwipeRefreshLayout getSwipeRefreshLayout() {
        return this.f62769c;
    }

    public boolean o() {
        return this.f62769c.isRefreshing();
    }

    public void q() {
        this.f62775k = false;
        d dVar = this.f62773g;
        if (dVar != null) {
            dVar.notifyItemRemoved(dVar.getItemCount());
        }
    }

    public void setAdapter(RecyclerView.Adapter adapter) {
        if (adapter != null) {
            if (this.f62772f == null) {
                this.f62772f = new b();
            }
            d dVar = new d(adapter);
            this.f62773g = dVar;
            this.f62768b.setAdapter(dVar);
            adapter.registerAdapterDataObserver(this.f62772f);
            this.f62772f.onChanged();
        }
    }

    public void setEmptyView(View view) {
        View view2 = this.f62767a;
        if (view2 != null) {
            removeView(view2);
        }
        this.f62767a = view;
        b bVar = this.f62772f;
        if (bVar != null) {
            bVar.onChanged();
        }
    }

    public void setLoadMoreEnable(boolean z11) {
        if (!z11) {
            q();
        }
        this.f62776o = z11;
    }

    public void setRefreshEnable(boolean z11) {
        this.f62777p = z11;
        this.f62769c.setEnabled(z11);
    }

    public void setRefreshing(boolean z11) {
        this.f62769c.setRefreshing(z11);
    }

    public void setSpanSizeLookup(GridLayoutManager.SpanSizeLookup spanSizeLookup) {
        this.f62771e = spanSizeLookup;
    }

    class b extends RecyclerView.AdapterDataObserver {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onChanged() {
            super.onChanged();
            RecyclerView.Adapter adapter = SwipeRecyclerView.this.f62768b.getAdapter();
            if (adapter != null && SwipeRecyclerView.this.f62767a != null) {
                if (adapter.getItemCount() == 0) {
                    SwipeRecyclerView.this.f62774i = true;
                    if (SwipeRecyclerView.this.f62767a.getParent() == null) {
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                        layoutParams.gravity = 17;
                        SwipeRecyclerView swipeRecyclerView = SwipeRecyclerView.this;
                        swipeRecyclerView.addView(swipeRecyclerView.f62767a, layoutParams);
                    }
                    SwipeRecyclerView.this.f62768b.setVisibility(8);
                    SwipeRecyclerView.this.f62767a.setVisibility(0);
                } else {
                    SwipeRecyclerView.this.f62774i = false;
                    SwipeRecyclerView.this.f62767a.setVisibility(8);
                    SwipeRecyclerView.this.f62768b.setVisibility(0);
                }
            }
            SwipeRecyclerView.this.f62773g.notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int i11, int i12) {
            super.onItemRangeChanged(i11, i12);
            SwipeRecyclerView.this.f62773g.notifyItemRangeChanged(i11, i12);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeInserted(int i11, int i12) {
            super.onItemRangeInserted(i11, i12);
            SwipeRecyclerView.this.f62773g.notifyItemRangeInserted(i11, i12);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeMoved(int i11, int i12, int i13) {
            super.onItemRangeMoved(i11, i12, i13);
            SwipeRecyclerView.this.f62773g.notifyItemRangeRemoved(i11, i13);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeRemoved(int i11, int i12) {
            super.onItemRangeRemoved(i11, i12);
            SwipeRecyclerView.this.f62773g.notifyItemRangeRemoved(i11, i12);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int i11, int i12, Object obj) {
            super.onItemRangeChanged(i11, i12, obj);
            SwipeRecyclerView.this.f62773g.notifyItemRangeChanged(i11, i12, obj);
        }
    }

    public SwipeRecyclerView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SwipeRecyclerView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f62778q = 0;
        p();
    }

    public void setOnLoadListener(c cVar) {
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
    public void onRefresh() {
    }
}
