package com.tplink.libwidgetui.common;

import android.content.Context;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes6.dex */
public class SimpleSectionedRecyclerViewAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f71472a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f71474c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f71475d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private LayoutInflater f71476e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private RecyclerView.Adapter f71477f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f71473b = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private SparseArray<c> f71478g = new SparseArray<>();

    public static class SectionViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public TextView f71479a;

        public SectionViewHolder(View view, int i11) {
            super(view);
            this.f71479a = (TextView) view.findViewById(i11);
        }
    }

    class a extends RecyclerView.AdapterDataObserver {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onChanged() {
            SimpleSectionedRecyclerViewAdapter simpleSectionedRecyclerViewAdapter = SimpleSectionedRecyclerViewAdapter.this;
            simpleSectionedRecyclerViewAdapter.f71473b = simpleSectionedRecyclerViewAdapter.f71477f.getItemCount() > 0;
            SimpleSectionedRecyclerViewAdapter.this.notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int i11, int i12) {
            SimpleSectionedRecyclerViewAdapter simpleSectionedRecyclerViewAdapter = SimpleSectionedRecyclerViewAdapter.this;
            simpleSectionedRecyclerViewAdapter.f71473b = simpleSectionedRecyclerViewAdapter.f71477f.getItemCount() > 0;
            SimpleSectionedRecyclerViewAdapter simpleSectionedRecyclerViewAdapter2 = SimpleSectionedRecyclerViewAdapter.this;
            simpleSectionedRecyclerViewAdapter2.notifyItemRangeChanged(simpleSectionedRecyclerViewAdapter2.p(i11), i12);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeInserted(int i11, int i12) {
            SimpleSectionedRecyclerViewAdapter simpleSectionedRecyclerViewAdapter = SimpleSectionedRecyclerViewAdapter.this;
            simpleSectionedRecyclerViewAdapter.f71473b = simpleSectionedRecyclerViewAdapter.f71477f.getItemCount() > 0;
            SimpleSectionedRecyclerViewAdapter simpleSectionedRecyclerViewAdapter2 = SimpleSectionedRecyclerViewAdapter.this;
            simpleSectionedRecyclerViewAdapter2.notifyItemRangeInserted(simpleSectionedRecyclerViewAdapter2.p(i11), i12);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeRemoved(int i11, int i12) {
            SimpleSectionedRecyclerViewAdapter simpleSectionedRecyclerViewAdapter = SimpleSectionedRecyclerViewAdapter.this;
            simpleSectionedRecyclerViewAdapter.f71473b = simpleSectionedRecyclerViewAdapter.f71477f.getItemCount() > 0;
            SimpleSectionedRecyclerViewAdapter simpleSectionedRecyclerViewAdapter2 = SimpleSectionedRecyclerViewAdapter.this;
            simpleSectionedRecyclerViewAdapter2.notifyItemRangeRemoved(simpleSectionedRecyclerViewAdapter2.p(i11), i12);
        }
    }

    class b implements Comparator<c> {
        b() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(c cVar, c cVar2) {
            int i11 = cVar.f71482a;
            int i12 = cVar2.f71482a;
            if (i11 == i12) {
                return 0;
            }
            return i11 < i12 ? -1 : 1;
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f71482a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f71483b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        CharSequence f71484c;

        public c(int i11, CharSequence charSequence) {
            this.f71482a = i11;
            this.f71484c = charSequence;
        }
    }

    public SimpleSectionedRecyclerViewAdapter(Context context, int i11, int i12, RecyclerView.Adapter adapter) {
        this.f71476e = (LayoutInflater) context.getSystemService("layout_inflater");
        this.f71474c = i11;
        this.f71475d = i12;
        this.f71477f = adapter;
        this.f71472a = context;
        adapter.registerAdapterDataObserver(new a());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.f71473b) {
            return this.f71477f.getItemCount() + this.f71478g.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i11) {
        return o(i11) ? Integer.MAX_VALUE - this.f71478g.indexOfKey(i11) : this.f71477f.getItemId(q(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        if (o(i11)) {
            return 0;
        }
        return this.f71477f.getItemViewType(q(i11)) + 1;
    }

    public boolean o(int i11) {
        return this.f71478g.get(i11) != null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i11) {
        if (o(i11)) {
            ((SectionViewHolder) viewHolder).f71479a.setText(this.f71478g.get(i11).f71484c);
        } else {
            this.f71477f.onBindViewHolder(viewHolder, q(i11));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i11) {
        return i11 == 0 ? new SectionViewHolder(LayoutInflater.from(this.f71472a).inflate(this.f71474c, viewGroup, false), this.f71475d) : this.f71477f.onCreateViewHolder(viewGroup, i11 - 1);
    }

    public int p(int i11) {
        int i12 = 0;
        for (int i13 = 0; i13 < this.f71478g.size() && this.f71478g.valueAt(i13).f71482a <= i11; i13++) {
            i12++;
        }
        return i11 + i12;
    }

    public int q(int i11) {
        if (o(i11)) {
            return -1;
        }
        int i12 = 0;
        for (int i13 = 0; i13 < this.f71478g.size() && this.f71478g.valueAt(i13).f71483b <= i11; i13++) {
            i12--;
        }
        return i11 + i12;
    }

    public void r(c[] cVarArr) {
        this.f71478g.clear();
        Arrays.sort(cVarArr, new b());
        int i11 = 0;
        for (c cVar : cVarArr) {
            int i12 = cVar.f71482a + i11;
            cVar.f71483b = i12;
            this.f71478g.append(i12, cVar);
            i11++;
        }
        notifyDataSetChanged();
    }
}
