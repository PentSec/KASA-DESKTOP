package com.tplink.hellotp.ui.adapter;

import android.content.Context;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
public class SimpleSectionedRecyclerViewAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f22281a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f22283c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f22284d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private LayoutInflater f22285e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private RecyclerView.Adapter f22286f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f22282b = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private SparseArray<c> f22287g = new SparseArray<>();

    public static class SectionViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public TextView f22288a;

        public SectionViewHolder(View view, int i11) {
            super(view);
            this.f22288a = (TextView) view.findViewById(i11);
        }
    }

    class a extends RecyclerView.AdapterDataObserver {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onChanged() {
            SimpleSectionedRecyclerViewAdapter simpleSectionedRecyclerViewAdapter = SimpleSectionedRecyclerViewAdapter.this;
            simpleSectionedRecyclerViewAdapter.f22282b = simpleSectionedRecyclerViewAdapter.f22286f.getItemCount() > 0;
            SimpleSectionedRecyclerViewAdapter.this.notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int i11, int i12) {
            SimpleSectionedRecyclerViewAdapter simpleSectionedRecyclerViewAdapter = SimpleSectionedRecyclerViewAdapter.this;
            simpleSectionedRecyclerViewAdapter.f22282b = simpleSectionedRecyclerViewAdapter.f22286f.getItemCount() > 0;
            SimpleSectionedRecyclerViewAdapter simpleSectionedRecyclerViewAdapter2 = SimpleSectionedRecyclerViewAdapter.this;
            simpleSectionedRecyclerViewAdapter2.notifyItemRangeChanged(simpleSectionedRecyclerViewAdapter2.p(i11), i12);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeInserted(int i11, int i12) {
            SimpleSectionedRecyclerViewAdapter simpleSectionedRecyclerViewAdapter = SimpleSectionedRecyclerViewAdapter.this;
            simpleSectionedRecyclerViewAdapter.f22282b = simpleSectionedRecyclerViewAdapter.f22286f.getItemCount() > 0;
            SimpleSectionedRecyclerViewAdapter simpleSectionedRecyclerViewAdapter2 = SimpleSectionedRecyclerViewAdapter.this;
            simpleSectionedRecyclerViewAdapter2.notifyItemRangeInserted(simpleSectionedRecyclerViewAdapter2.p(i11), i12);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeRemoved(int i11, int i12) {
            SimpleSectionedRecyclerViewAdapter simpleSectionedRecyclerViewAdapter = SimpleSectionedRecyclerViewAdapter.this;
            simpleSectionedRecyclerViewAdapter.f22282b = simpleSectionedRecyclerViewAdapter.f22286f.getItemCount() >= 0;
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
            int i11 = cVar.f22291a;
            int i12 = cVar2.f22291a;
            if (i11 == i12) {
                return 0;
            }
            return i11 < i12 ? -1 : 1;
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f22291a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f22292b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        CharSequence f22293c;

        public c(int i11, CharSequence charSequence) {
            this.f22291a = i11;
            this.f22293c = charSequence;
        }

        public int a() {
            return this.f22291a;
        }

        public int b() {
            return this.f22292b;
        }

        public void c(int i11) {
            this.f22292b = i11;
        }
    }

    public SimpleSectionedRecyclerViewAdapter(Context context, int i11, int i12, RecyclerView.Adapter adapter) {
        this.f22285e = (LayoutInflater) context.getSystemService("layout_inflater");
        this.f22283c = i11;
        this.f22284d = i12;
        this.f22286f = adapter;
        this.f22281a = context;
        adapter.registerAdapterDataObserver(new a());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.f22282b) {
            return this.f22286f.getItemCount() + this.f22287g.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i11) {
        return o(i11) ? Integer.MAX_VALUE - this.f22287g.indexOfKey(i11) : this.f22286f.getItemId(q(i11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        if (o(i11)) {
            return 0;
        }
        return this.f22286f.getItemViewType(q(i11)) + 1;
    }

    public boolean o(int i11) {
        return this.f22287g.get(i11) != null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i11) {
        if (o(i11)) {
            ((SectionViewHolder) viewHolder).f22288a.setText(this.f22287g.get(i11).f22293c);
        } else {
            this.f22286f.onBindViewHolder(viewHolder, q(i11));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i11) {
        return i11 == 0 ? new SectionViewHolder(LayoutInflater.from(this.f22281a).inflate(this.f22283c, viewGroup, false), this.f22284d) : this.f22286f.onCreateViewHolder(viewGroup, i11 - 1);
    }

    public int p(int i11) {
        int i12 = 0;
        for (int i13 = 0; i13 < this.f22287g.size() && this.f22287g.valueAt(i13).f22291a <= i11; i13++) {
            i12++;
        }
        return i11 + i12;
    }

    public int q(int i11) {
        if (o(i11)) {
            return -1;
        }
        int i12 = 0;
        for (int i13 = 0; i13 < this.f22287g.size() && this.f22287g.valueAt(i13).f22292b <= i11; i13++) {
            i12--;
        }
        return i11 + i12;
    }

    public void r(c[] cVarArr) {
        this.f22287g.clear();
        Arrays.sort(cVarArr, new b());
        int i11 = 0;
        for (c cVar : cVarArr) {
            int i12 = cVar.f22291a + i11;
            cVar.f22292b = i12;
            this.f22287g.append(i12, cVar);
            i11++;
        }
        notifyDataSetChanged();
    }
}
