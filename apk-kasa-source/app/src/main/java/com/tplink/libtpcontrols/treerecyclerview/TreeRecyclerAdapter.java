package com.tplink.libtpcontrols.treerecyclerview;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import k60.b;

/* JADX INFO: loaded from: classes6.dex */
public abstract class TreeRecyclerAdapter extends RecyclerView.Adapter<TreeViewHolder> implements b {
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NonNull TreeViewHolder treeViewHolder, int i11) {
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public TreeViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return o(viewGroup, i11, this);
    }

    public abstract TreeViewHolder o(ViewGroup viewGroup, int i11, b bVar);
}
